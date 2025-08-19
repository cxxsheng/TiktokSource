package com.byted.dlna.source.impl;

import android.text.TextUtils;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.CastMonitor;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.TeaEventTrack;
import com.byted.cast.common.Utils;
import com.byted.cast.common.api.ICastSource;
import com.byted.cast.common.api.IResultListener;
import com.byted.cast.common.bean.DeviceInfo;
import com.byted.cast.common.bean.SinkDeviceInfo;
import com.byted.cast.common.source.ISinkDeviceInfoListener;
import com.byted.cast.common.source.ServiceInfo;
import com.byted.cast.common.threadpool.CastThreadExecutorsUtils;
import com.byted.cast.common.threadpool.CastThreadFactory;
import com.byted.cast.common.utils.DLNAOptionUtils;
import com.byted.cast.linkcommon.cybergarage.upnp.ControlPoint;
import com.byted.cast.linkcommon.cybergarage.upnp.Device;
import com.byted.cast.linkcommon.cybergarage.upnp.UPnP;
import com.byted.cast.linkcommon.cybergarage.upnp.device.DeviceChangeListener;
import com.byted.cast.linkcommon.cybergarage.upnp.device.NotifyListener;
import com.byted.cast.linkcommon.cybergarage.upnp.device.SearchResponseListener;
import com.byted.cast.linkcommon.cybergarage.upnp.ssdp.SSDPPacket;
import com.byted.dlna.source.api.DLNAServiceInfo;
import com.byted.dlna.source.api.IDLNABrowseListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.cast.sourcecommon.monitor.SourceMonitor;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import org.json.JSONException;

/* loaded from: classes43.dex */
public class DeviceManager implements NotifyListener, SearchResponseListener, DeviceChangeListener {
    public ControlPoint controlPoint;
    public List<String> deviceKeys;
    public List<Device> deviceList = new CopyOnWriteArrayList();
    public List<Device> invalidDeviceList = new CopyOnWriteArrayList();
    public List<Device> invalidDeviceListForAnalyze = new CopyOnWriteArrayList();
    public WeakReference<IDLNABrowseListener> listenerWeakReference;
    public ICastSource mBdLeSource;
    public ContextManager.CastContext mCastContext;
    public SourceCustomizedService mCustomizedService;
    public DLNASourceImpl mDlnaSource;
    public CastLogger mLogger;
    public CastMonitor mMonitor;
    public String mReConnectServiceId;
    public ExecutorService mSingleThreadBrowseExecutor;
    public SourceMonitor mSourceMonitor;
    public TeaEventTrack mTeaEventTrack;
    public List<String> rootKeys;

    @Override // com.byted.cast.linkcommon.cybergarage.upnp.device.NotifyListener
    public void deviceNotifyReceived(SSDPPacket sSDPPacket) {
    }

    @Override // com.byted.cast.linkcommon.cybergarage.upnp.device.SearchResponseListener
    public void deviceSearchResponseReceived(SSDPPacket sSDPPacket) {
    }

    private void createSubscriberThreadPool() {
        if (this.mSingleThreadBrowseExecutor == null) {
            this.mSingleThreadBrowseExecutor = CastThreadExecutorsUtils.newSingleThreadExecutor(new CastThreadFactory("DlnaSubscriber"));
        }
    }

    public void clearBrowseResult() {
        IDLNABrowseListener iDLNABrowseListener;
        ExecutorService executorService;
        this.mLogger.d("DeviceManager", " clearBrowseResult clear device");
        List<Device> list = this.deviceList;
        if (list != null) {
            for (final Device device : list) {
                if (device.isSupportSubscriber() && (executorService = this.mSingleThreadBrowseExecutor) != null) {
                    executorService.execute(new Runnable() { // from class: com.byted.dlna.source.impl.DeviceManager.6
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            DeviceManager.this.controlPoint.unsubscribe(device.getService("urn:schemas-upnp-org:service:CustomizedService"));
                        }
                    });
                }
            }
            this.deviceList.clear();
        }
        List<Device> list2 = this.invalidDeviceList;
        if (list2 != null) {
            list2.clear();
        }
        WeakReference<IDLNABrowseListener> weakReference = this.listenerWeakReference;
        if (weakReference != null && (iDLNABrowseListener = weakReference.get()) != null) {
            iDLNABrowseListener.onBrowse(2, getServiceInfos());
        }
    }

    public void onBrowseAlreadyExistDeviceList() {
        IDLNABrowseListener iDLNABrowseListener;
        List<Device> list = this.deviceList;
        if (list != null && !list.isEmpty()) {
            WeakReference<IDLNABrowseListener> weakReference = this.listenerWeakReference;
            if (weakReference != null && (iDLNABrowseListener = weakReference.get()) != null) {
                iDLNABrowseListener.onBrowse(1, getServiceInfos());
                trackDlnaBrowseAllResult();
                this.mLogger.d("DeviceManager", "_DLNA_SEARCH onBrowseAlreadyExistDeviceList onBrowse success");
                return;
            } else {
                this.mLogger.w("DeviceManager", "_DLNA_SEARCH onBrowseAlreadyExistDeviceList listener is null");
                trackDlnaBrowseError(null, 22900005, " onBrowseAlreadyExistDeviceList listener is null", "");
                return;
            }
        }
        this.mLogger.d("DeviceManager", "_DLNA_SEARCH onBrowseAlreadyExistDeviceList deviceList is empty");
    }

    public void trackDlnaBrowseAllResult() throws JSONException {
        int size = this.deviceList.size() + this.invalidDeviceList.size();
        int size2 = this.deviceList.size();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getServiceInfos().toString());
        sb.append(getInvaildServiceInfos());
        String strRelease = StringBuilderCache.release(sb);
        SourceMonitor sourceMonitor = this.mSourceMonitor;
        sourceMonitor.getClass();
        HashMap map = new HashMap();
        map.put("browse_id", sourceMonitor.LIZLLL);
        map.put("device_count_before_filter", String.valueOf(size));
        map.put("device_count_after_filter", String.valueOf(size2));
        map.put("device_list_before_filter", strRelease);
        sourceMonitor.LIZIZ.sendSourceEvent("bddlna_browse_result_all", null, map, "");
    }

    private List<DLNAServiceInfo> getInvaildServiceInfos() {
        ArrayList arrayList = new ArrayList();
        for (Device device : this.invalidDeviceList) {
            CastLogger castLogger = this.mLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("_DLNA_SEARCH device name: ");
            sb.append(device.getFriendlyName());
            sb.append(", getModelName:");
            sb.append(device.getModelName());
            sb.append(", getModelNumber : ");
            sb.append(device.getModelNumber());
            castLogger.d("DeviceManager", StringBuilderCache.release(sb));
            DLNAServiceInfo dLNAServiceInfo = new DLNAServiceInfo();
            dLNAServiceInfo.name = device.getFriendlyName();
            dLNAServiceInfo.ip = device.getRemoteAddress();
            dLNAServiceInfo.port = device.getRemotePort();
            dLNAServiceInfo.manufacture = device.getManufacture();
            dLNAServiceInfo.updateDeviceParams("modelName", device.getModelName());
            dLNAServiceInfo.updateDeviceParams("modelNumber", device.getModelNumber());
            dLNAServiceInfo.updateDeviceParams("manufacturerURL", device.getManufactureURL());
            dLNAServiceInfo.updateDeviceParams("modelURL", device.getModelURL());
            dLNAServiceInfo.updateDeviceParams("deviceType", device.getDeviceType());
            if (!TextUtils.isEmpty(device.getDLNAVersion())) {
                dLNAServiceInfo.updateDeviceParams("com.ss.cast:sink-bddlna", device.getDLNAVersion());
            }
            arrayList.add(dLNAServiceInfo);
        }
        return arrayList;
    }

    public List<DLNAServiceInfo> getServiceInfos() {
        ArrayList arrayList = new ArrayList();
        for (Device device : this.deviceList) {
            CastLogger castLogger = this.mLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("_DLNA_SEARCH device name: ");
            sb.append(device.getFriendlyName());
            sb.append(", getModelName:");
            sb.append(device.getModelName());
            sb.append(", getModelNumber : ");
            sb.append(device.getModelNumber());
            castLogger.d("DeviceManager", StringBuilderCache.release(sb));
            DLNAServiceInfo dLNAServiceInfo = new DLNAServiceInfo();
            dLNAServiceInfo.name = device.getFriendlyName();
            dLNAServiceInfo.ip = device.getRemoteAddress();
            dLNAServiceInfo.port = device.getRemotePort();
            if (device.getSSDPPacket() != null) {
                dLNAServiceInfo.updateDeviceParams("Server", device.getSSDPPacket().getServer());
                String customizedService = device.getSSDPPacket().getCustomizedService();
                if (!TextUtils.isEmpty(customizedService)) {
                    dLNAServiceInfo.updateDeviceParams("customizedServiceVersion", customizedService);
                }
            }
            dLNAServiceInfo.manufacture = device.getManufacture();
            dLNAServiceInfo.data = device.getData();
            dLNAServiceInfo.updateDeviceParams("modelName", device.getModelName());
            dLNAServiceInfo.updateDeviceParams("modelNumber", device.getModelNumber());
            dLNAServiceInfo.updateDeviceParams("manufacturerURL", device.getManufactureURL());
            dLNAServiceInfo.updateDeviceParams("modelURL", device.getModelURL());
            dLNAServiceInfo.updateDeviceParams("UDN", device.getUDN());
            dLNAServiceInfo.updateDeviceParams("deviceId", device.getUDN());
            if (device.isBdLeDevice() && DLNAOptionUtils.isEnableBdLePrivateProtocol(this.mCastContext) && device.isGetDeviceSuccess) {
                dLNAServiceInfo.updateDeviceParams("isSupportPlayList", "true");
                dLNAServiceInfo.updateDeviceParams("isSupportBdle", "true");
                dLNAServiceInfo.updateDeviceParams("supportAbility", String.valueOf(device.bitmap));
                dLNAServiceInfo.updateDeviceParams("platform", device.platform);
                dLNAServiceInfo.updateDeviceParams("version", device.version);
                dLNAServiceInfo.updateDeviceParams("deviceModel", device.deviceModel);
                dLNAServiceInfo.updateDeviceParams("deviceBrand", device.deviceBrand);
                dLNAServiceInfo.updateDeviceParams("appName", device.appName);
                dLNAServiceInfo.updateDeviceParams("appVersion", device.appVersion);
                dLNAServiceInfo.updateDeviceParams("osVersion", device.osVersion);
                dLNAServiceInfo.updateDeviceParams("serviceId", device.deviceId);
            }
            if (!TextUtils.isEmpty(device.getDLNAVersion())) {
                dLNAServiceInfo.updateDeviceParams("com.ss.cast:sink-bddlna", device.getDLNAVersion());
            }
            List<String> list = this.rootKeys;
            if (list != null && !list.isEmpty()) {
                for (String str : this.rootKeys) {
                    String rootValue = device.getRootValue(str);
                    if (!TextUtils.isEmpty(rootValue)) {
                        dLNAServiceInfo.updateDeviceParams(str, rootValue);
                    }
                }
            }
            List<String> list2 = this.deviceKeys;
            if (list2 != null && !list2.isEmpty()) {
                for (String str2 : this.deviceKeys) {
                    String deviceValue = device.getDeviceValue(str2);
                    if (!TextUtils.isEmpty(deviceValue)) {
                        dLNAServiceInfo.updateDeviceParams(str2, deviceValue);
                    }
                }
            }
            dLNAServiceInfo.applicationUrl = device.getApplicationUrl();
            arrayList.add(dLNAServiceInfo);
        }
        return arrayList;
    }

    public void setBrowseListener(IDLNABrowseListener iDLNABrowseListener) {
        this.listenerWeakReference = new WeakReference<>(iDLNABrowseListener);
    }

    private Boolean isDIALDevice(Device device) {
        boolean z;
        if (Utils.enableCallBackDIAL(this.mCastContext).booleanValue() && (device.getDeviceType().contains("urn:dial-multiscreen-org") || !TextUtils.isEmpty(device.getApplicationUrl()))) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public Device getAnotherSameIpDevice(Device device) {
        if (device == null) {
            return null;
        }
        String remoteAddress = device.getRemoteAddress();
        for (Device device2 : this.deviceList) {
            if (TextUtils.equals(remoteAddress, device2.getRemoteAddress()) && !isSameDevice(device, device2)) {
                return device2;
            }
        }
        return null;
    }

    public boolean isSupportCustomizedService(Device device) {
        if (device == null) {
            this.mLogger.d("DeviceManager", " isSupportCustomizedService device is null");
            return false;
        }
        if (!DLNAOptionUtils.isEnableDlnaSourceCustomizedService(this.mCastContext)) {
            this.mLogger.d("DeviceManager", " isSupportCustomizedService not open dlna customize");
            return false;
        }
        if (device.getSSDPPacket() != null) {
            String customizedService = device.getSSDPPacket().getCustomizedService();
            if (TextUtils.isEmpty(customizedService)) {
                this.mLogger.d("DeviceManager", " isSupportCustomizedService version is null");
                return false;
            }
            try {
                if (Integer.parseInt(customizedService) >= 1) {
                    return true;
                }
            } catch (NumberFormatException e) {
                this.mLogger.e("DeviceManager", " isSupportCustomizedService ", e);
            }
        }
        return false;
    }

    public void removeBdleDevice(Device device) {
        WeakReference<IDLNABrowseListener> weakReference;
        IDLNABrowseListener iDLNABrowseListener;
        if (device == null) {
            return;
        }
        boolean z = false;
        for (Device device2 : this.deviceList) {
            if (!TextUtils.isEmpty(device.getUDN()) && TextUtils.equals(device.getUDN(), device2.getUDN())) {
                device2.isGetDeviceSuccess = false;
                z = true;
            }
        }
        if (z && (weakReference = this.listenerWeakReference) != null && (iDLNABrowseListener = weakReference.get()) != null) {
            iDLNABrowseListener.onBrowse(1, getServiceInfos());
        }
    }

    public void updateBdleCryptoUniqueKey(ServiceInfo serviceInfo) {
        Map<String, String> map;
        if (serviceInfo != null && (map = serviceInfo.deviceParams) != null && map.containsKey("cryptoUniqueKey")) {
            String str = serviceInfo.serviceIdentifierUDN;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            for (Device device : this.deviceList) {
                if (!TextUtils.isEmpty(device.getUDN()) && TextUtils.equals(device.getUDN(), str)) {
                    device.cryptoUniqueKey = serviceInfo.deviceParams.get("cryptoUniqueKey");
                }
            }
        }
    }

    public Device getDevice(DLNAServiceInfo dLNAServiceInfo) {
        for (Device device : this.deviceList) {
            if (TextUtils.equals(device.getFriendlyName(), dLNAServiceInfo.name) && TextUtils.equals(device.getRemoteAddress(), dLNAServiceInfo.ip) && dLNAServiceInfo.port == device.getRemotePort()) {
                return device;
            }
        }
        for (Device device2 : this.deviceList) {
            if (TextUtils.equals(device2.getFriendlyName(), dLNAServiceInfo.name) && TextUtils.equals(device2.getRemoteAddress(), dLNAServiceInfo.ip)) {
                return device2;
            }
        }
        if (DLNAOptionUtils.isEnableFindDeviceByName(this.mCastContext)) {
            for (Device device3 : this.deviceList) {
                if (TextUtils.equals(device3.getFriendlyName(), dLNAServiceInfo.name)) {
                    return device3;
                }
            }
        } else {
            Map<String, String> map = dLNAServiceInfo.deviceParams;
            if (map != null && !map.isEmpty()) {
                String str = map.get("UDN");
                if (!TextUtils.isEmpty(str)) {
                    for (Device device4 : this.deviceList) {
                        if (!TextUtils.isEmpty(device4.getUDN()) && TextUtils.equals(device4.getUDN(), str)) {
                            return device4;
                        }
                    }
                }
            }
        }
        this.mLogger.d("DeviceManager", "getDevice return device null");
        return null;
    }

    public void reConnect(Device device) throws JSONException {
        if (!TextUtils.isEmpty(this.mReConnectServiceId) && !TextUtils.isEmpty(device.getBdleServiceId()) && TextUtils.equals(this.mReConnectServiceId, device.getBdleServiceId())) {
            this.mLogger.d("DeviceManager", "_DLNA_SEARCH has reConnect");
            return;
        }
        this.mReConnectServiceId = device.getBdleServiceId();
        ServiceInfo serviceInfo = new ServiceInfo();
        serviceInfo.name = device.getFriendlyName();
        serviceInfo.ip = device.getRemoteAddress();
        serviceInfo.port = device.getLeCustomizedRemotePort();
        serviceInfo.serviceIdentifierUDN = device.getUDN();
        final HashMap map = new HashMap();
        map.put("cast_protocol", "BDDLNA".toLowerCase(Locale.ROOT));
        map.putAll(device.getDeviceMap());
        map.put("status", "start");
        this.mTeaEventTrack.trackSourceEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_SERVICE_RESTART, map);
        this.mMonitor.sendSourceEvent("bdle_service_restart", map, null, "");
        this.mLogger.d("DeviceManager", "_DLNA_SEARCH reConnect start");
        this.mBdLeSource.resetConnect(serviceInfo, new IResultListener() { // from class: com.byted.dlna.source.impl.DeviceManager.4
            @Override // com.byted.cast.common.api.IResultListener
            public final /* synthetic */ void onSuccess(Object obj) {
                IResultListener.CC.$default$onSuccess(this, obj);
            }

            @Override // com.byted.cast.common.api.IResultListener
            public void onSuccess() throws JSONException {
                DeviceManager.this.mLogger.d("DeviceManager", "_DLNA_SEARCH reConnect success");
                map.put("status", "success");
                DeviceManager.this.mTeaEventTrack.trackSourceEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_SERVICE_RESTART, map);
                DeviceManager.this.mMonitor.sendSourceEvent("bdle_service_restart", map, null, "");
            }

            @Override // com.byted.cast.common.api.IResultListener
            public void onFail(int i, String str) throws JSONException {
                DeviceManager.this.mLogger.d("DeviceManager", "_DLNA_SEARCH reConnect failed");
                map.put("err_code", String.valueOf(i));
                map.put("err_msg", str);
                map.put("status", "failure");
                DeviceManager.this.mTeaEventTrack.trackSourceEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_SERVICE_RESTART, map);
                DeviceManager.this.mMonitor.sendSourceEvent("bdle_service_restart", map, null, "");
            }
        });
    }

    public void setKeys(String str) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" setKeys keys is : ");
        sb.append(str);
        castLogger.d("DeviceManager", StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
        if (strArrSplit.length == 0) {
            return;
        }
        List<String> list = this.rootKeys;
        if (list == null) {
            this.rootKeys = new CopyOnWriteArrayList();
        } else {
            list.clear();
        }
        List<String> list2 = this.deviceKeys;
        if (list2 == null) {
            this.deviceKeys = new CopyOnWriteArrayList();
        } else {
            list2.clear();
        }
        for (String str2 : strArrSplit) {
            String[] strArrSplit2 = str2.split("\\.");
            int length = strArrSplit2.length;
            if (length == 3) {
                if ("root".equals(strArrSplit2[0]) && "device".equals(strArrSplit2[1])) {
                    this.deviceKeys.add(strArrSplit2[2]);
                }
            } else if (length == 2 && "root".equals(strArrSplit2[0])) {
                this.rootKeys.add(strArrSplit2[1]);
            }
        }
    }

    @Override // com.byted.cast.linkcommon.cybergarage.upnp.device.DeviceChangeListener
    public void deviceAdded(final Device device) throws JSONException {
        IDLNABrowseListener iDLNABrowseListener;
        final boolean zIsBdleServiceIdChange;
        final IDLNABrowseListener iDLNABrowseListener2;
        if (device == null) {
            this.mLogger.d("DeviceManager", "_DLNA_SEARCH Add device is null");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(device.getRemoteAddress());
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(device.getRemotePort());
        String strRelease = StringBuilderCache.release(sb);
        String deviceType = device.getDeviceType();
        CastLogger castLogger = this.mLogger;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("_DLNA_SEARCH Add device ");
        sb2.append(device.getFriendlyName());
        sb2.append(", address:");
        sb2.append(strRelease);
        sb2.append(" device type: ");
        sb2.append(deviceType);
        sb2.append(" applicationURL: ");
        sb2.append(device.getApplicationUrl());
        castLogger.d("DeviceManager", StringBuilderCache.release(sb2));
        if (!TextUtils.isEmpty(deviceType) && (deviceType.contains("urn:schemas-upnp-org:device:MediaRenderer") || isDIALDevice(device).booleanValue())) {
            boolean zIsDeviceIpChange = isDeviceIpChange(device, this.deviceList);
            Device currentDevice = this.mDlnaSource.getCurrentDevice();
            if (this.mDlnaSource.isUseBdLedService() && currentDevice != null) {
                CastLogger castLogger2 = this.mLogger;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("_DLNA_SEARCH dev serviceId: ");
                sb3.append(device.getBdleServiceId());
                sb3.append(" currentDevice serviceId: ");
                sb3.append(currentDevice.getBdleServiceId());
                castLogger2.d("DeviceManager", StringBuilderCache.release(sb3));
                zIsBdleServiceIdChange = isBdleServiceIdChange(device, currentDevice);
            } else {
                zIsBdleServiceIdChange = false;
            }
            if (hasDevice(device, this.deviceList) && !zIsDeviceIpChange && !zIsBdleServiceIdChange) {
                for (Device device2 : this.deviceList) {
                    if (isSameDevice(device2, device)) {
                        device.setData(device2.getData());
                        device.setSupportSubscriber(device2.isSupportSubscriber());
                    }
                }
                return;
            }
            WeakReference<IDLNABrowseListener> weakReference = this.listenerWeakReference;
            if (weakReference != null && (iDLNABrowseListener2 = weakReference.get()) != null) {
                if (zIsDeviceIpChange || zIsBdleServiceIdChange) {
                    Iterator<Device> it = this.deviceList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Device next = it.next();
                        if (isSameDevice(next, device)) {
                            this.deviceList.remove(next);
                            break;
                        }
                    }
                }
                if (this.mBdLeSource != null && device.isBdLeDevice() && DLNAOptionUtils.isEnableBdLePrivateProtocol(this.mCastContext)) {
                    ServiceInfo serviceInfo = new ServiceInfo();
                    serviceInfo.ip = device.getRemoteAddress();
                    serviceInfo.port = device.getLeCustomizedRemotePort();
                    serviceInfo.protocols = "BDDLNA";
                    serviceInfo.deviceParams = new HashMap<String, String>() { // from class: com.byted.dlna.source.impl.DeviceManager.1
                        {
                            put("short_connect", "true");
                        }
                    };
                    this.mBdLeSource.getSinkDeviceInfo(serviceInfo, new ISinkDeviceInfoListener() { // from class: com.byted.dlna.source.impl.DeviceManager.2
                        @Override // com.byted.cast.common.source.ISinkDeviceInfoListener
                        public void onSuccess(SinkDeviceInfo sinkDeviceInfo) throws JSONException {
                            DeviceManager.this.updateBdleDeviceInfo(device, sinkDeviceInfo);
                            for (Device device3 : DeviceManager.this.deviceList) {
                                if (DeviceManager.this.isSameDevice(device3, device)) {
                                    DeviceManager.this.deviceList.remove(device3);
                                }
                            }
                            DeviceManager.this.deviceList.add(device);
                            DeviceManager deviceManager = DeviceManager.this;
                            if (deviceManager.isSameDevice(deviceManager.mDlnaSource.getCurrentDevice(), device)) {
                                DeviceManager.this.mDlnaSource.updateCurrentDevice(device);
                            }
                            iDLNABrowseListener2.onBrowse(1, DeviceManager.this.getServiceInfos());
                            DeviceManager.this.trackDlnaBrowseAllResult();
                            DeviceManager.this.trackDlnaBrowse(device, "success", "add", true, null);
                            if (zIsBdleServiceIdChange) {
                                DeviceManager.this.reConnect(device);
                            }
                        }

                        @Override // com.byted.cast.common.source.ISinkDeviceInfoListener
                        public void onError(ServiceInfo serviceInfo2, int i, String str) throws JSONException {
                            for (Device device3 : DeviceManager.this.deviceList) {
                                if (DeviceManager.this.isSameDevice(device3, device)) {
                                    DeviceManager.this.deviceList.remove(device3);
                                }
                            }
                            DeviceManager.this.deviceList.add(device);
                            DeviceManager deviceManager = DeviceManager.this;
                            if (deviceManager.isSameDevice(deviceManager.mDlnaSource.getCurrentDevice(), device)) {
                                DeviceManager.this.mDlnaSource.updateCurrentDevice(device);
                            }
                            iDLNABrowseListener2.onBrowse(1, DeviceManager.this.getServiceInfos());
                            DeviceManager.this.trackDlnaBrowseAllResult();
                            DeviceManager.this.trackDlnaBrowse(device, "success", "add", true, null);
                        }
                    });
                    return;
                }
                DeviceInfo deviceInfo = this.mCustomizedService.getDeviceInfo(device);
                if (deviceInfo != null) {
                    device.setData(deviceInfo.data);
                    device.setSupportSubscriber(deviceInfo.isSupportSubscriber);
                    if (deviceInfo.isSupportSubscriber) {
                        createSubscriberThreadPool();
                        ExecutorService executorService = this.mSingleThreadBrowseExecutor;
                        if (executorService != null) {
                            executorService.execute(new Runnable() { // from class: com.byted.dlna.source.impl.DeviceManager.3
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public void run() {
                                    DeviceManager.this.controlPoint.subscribe(device.getService("urn:schemas-upnp-org:service:CustomizedService"));
                                }
                            });
                        }
                    }
                }
                if (deviceType.contains("urn:dial-multiscreen-org") && device.getRootNode() != null) {
                    device.setApplicationUrl(device.getRootNode().getApplicationUrl());
                }
                this.deviceList.add(device);
                if (isSameDevice(this.mDlnaSource.getCurrentDevice(), device)) {
                    this.mDlnaSource.updateCurrentDevice(device);
                }
                iDLNABrowseListener2.onBrowse(1, getServiceInfos());
                trackDlnaBrowseAllResult();
                trackDlnaBrowse(device, "success", "add", true, null);
                return;
            }
            this.mLogger.w("DeviceManager", "_DLNA_SEARCH deviceAdded listener is null");
            trackDlnaBrowseError(device, 22900005, " deviceAdded listener is null", "");
            return;
        }
        String deviceType2 = device.getDeviceType();
        if (!TextUtils.isEmpty(deviceType2) && !deviceType2.contains("urn:schemas-upnp-org:device:MediaRenderer")) {
            if (!hasDevice(device, this.invalidDeviceList)) {
                WeakReference<IDLNABrowseListener> weakReference2 = this.listenerWeakReference;
                if (weakReference2 != null && (iDLNABrowseListener = weakReference2.get()) != null) {
                    this.invalidDeviceList.add(device);
                    iDLNABrowseListener.onBrowseInvalidDevice(1, getInvaildServiceInfos());
                    trackDlnaBrowseAllResult();
                    trackDlnaBrowse(device, "success", "add", false, null);
                } else {
                    this.mLogger.d("DeviceManager", "_DLNA_SEARCH deviceAdded invalid listener is null");
                }
            }
            if (!hasDevice(device, this.invalidDeviceListForAnalyze)) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("device type is : ");
                sb4.append(device.getDeviceType());
                sb4.append(" friendlyName is : ");
                sb4.append(device.getFriendlyName());
                String strRelease2 = StringBuilderCache.release(sb4);
                CastLogger castLogger3 = this.mLogger;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("_DLNA_SEARCH");
                sb5.append(strRelease2);
                castLogger3.d("DeviceManager", StringBuilderCache.release(sb5));
                trackDlnaBrowseError(device, 22900006, strRelease2, "");
            }
        }
    }

    private boolean hasDevice(Device device, List<Device> list) {
        if (list != null && !list.isEmpty()) {
            Iterator<Device> it = list.iterator();
            while (it.hasNext()) {
                if (isSameDevice(it.next(), device)) {
                    return true;
                }
            }
            this.mLogger.d("DeviceManager", "_DLNA_SEARCH hasDevice return false ");
        }
        return false;
    }

    public void updateBdleDeviceInfo(Device device, SinkDeviceInfo sinkDeviceInfo) {
        if (device != null && sinkDeviceInfo != null) {
            device.bitmap = sinkDeviceInfo.bitmap;
            device.platform = sinkDeviceInfo.platform;
            device.version = sinkDeviceInfo.version;
            device.osVersion = sinkDeviceInfo.osVersion;
            device.deviceModel = sinkDeviceInfo.deviceModel;
            device.deviceBrand = sinkDeviceInfo.deviceBrand;
            device.appName = sinkDeviceInfo.appName;
            device.appVersion = sinkDeviceInfo.appVersion;
            device.deviceId = sinkDeviceInfo.deviceId;
            device.cryptoUniqueKey = sinkDeviceInfo.preSharedKey;
            device.isGetDeviceSuccess = true;
        }
    }

    private boolean isBdleServiceIdChange(Device device, Device device2) {
        if (device2 == null || device == null || TextUtils.isEmpty(device.getUDN()) || TextUtils.isEmpty(device2.getUDN()) || !TextUtils.equals(device.getUDN(), device2.getUDN()) || !device.isBdLeDevice() || !device2.isBdLeDevice() || TextUtils.isEmpty(device.getBdleServiceId()) || TextUtils.isEmpty(device2.getBdleServiceId())) {
            return false;
        }
        return !TextUtils.equals(device.getBdleServiceId(), device2.getBdleServiceId());
    }

    private boolean isDeviceIpChange(Device device, List<Device> list) {
        if (list != null && !list.isEmpty() && device != null) {
            for (Device device2 : list) {
                if (device2 != null && !TextUtils.isEmpty(device.getUDN()) && !TextUtils.isEmpty(device2.getUDN()) && TextUtils.equals(device.getUDN(), device2.getUDN())) {
                    if (device.isBdLeDevice() && device2.isBdLeDevice()) {
                        if (TextUtils.equals(device.getRemoteAddress(), device2.getRemoteAddress()) && device.getLeCustomizedRemotePort() == device2.getLeCustomizedRemotePort()) {
                            return false;
                        }
                        return true;
                    }
                    return !TextUtils.equals(device.getRemoteAddress(), device2.getRemoteAddress());
                }
            }
        }
        return false;
    }

    public boolean isSameDevice(Device device, Device device2) {
        if (device == device2) {
            return true;
        }
        if (device == null || device2 == null) {
            return false;
        }
        if (!TextUtils.isEmpty(device.getUDN()) && !TextUtils.isEmpty(device2.getUDN())) {
            return TextUtils.equals(device.getUDN(), device2.getUDN());
        }
        if (TextUtils.equals(device.getFriendlyName(), device2.getFriendlyName()) && TextUtils.equals(device.getRemoteAddress(), device2.getRemoteAddress())) {
            return true;
        }
        return false;
    }

    @Override // com.byted.cast.linkcommon.cybergarage.upnp.device.DeviceChangeListener
    public void deviceRemoved(final Device device, boolean z) throws JSONException {
        ExecutorService executorService;
        IDLNABrowseListener iDLNABrowseListener;
        if (device == null) {
            this.mLogger.d("DeviceManager", "_DLNA_SEARCH Remove device is null");
            return;
        }
        String deviceType = device.getDeviceType();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(device.getRemoteAddress());
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(device.getRemotePort());
        String strRelease = StringBuilderCache.release(sb);
        CastLogger castLogger = this.mLogger;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("_DLNA_SEARCH Remove device ");
        sb2.append(device.getFriendlyName());
        sb2.append(", address:");
        sb2.append(strRelease);
        sb2.append(" device type: ");
        sb2.append(deviceType);
        castLogger.d("DeviceManager", StringBuilderCache.release(sb2));
        if (!TextUtils.isEmpty(deviceType) && deviceType.contains("urn:schemas-upnp-org:device:MediaRenderer")) {
            for (Device device2 : this.deviceList) {
                if (isSameDevice(device2, device)) {
                    this.deviceList.remove(device2);
                    SourceMonitor sourceMonitor = this.mSourceMonitor;
                    sourceMonitor.getClass();
                    HashMap map = new HashMap();
                    map.put("protocol", "BDDLNA".toLowerCase(Locale.ROOT));
                    if (z) {
                        sourceMonitor.LIZIZ.sendSourceEvent("normal_offline", map, "");
                    } else {
                        sourceMonitor.LIZIZ.sendSourceEvent("abnormal_offline", map, "");
                    }
                    trackDlnaBrowse(device, "failure", "remove", true, Boolean.valueOf(z));
                    WeakReference<IDLNABrowseListener> weakReference = this.listenerWeakReference;
                    if (weakReference != null && (iDLNABrowseListener = weakReference.get()) != null) {
                        iDLNABrowseListener.onBrowse(1, getServiceInfos());
                    }
                    if (device2.isSupportSubscriber() && (executorService = this.mSingleThreadBrowseExecutor) != null) {
                        executorService.execute(new Runnable() { // from class: com.byted.dlna.source.impl.DeviceManager.5
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public void run() {
                                DeviceManager.this.controlPoint.unsubscribe(device.getService("urn:schemas-upnp-org:service:CustomizedService"));
                            }
                        });
                        return;
                    }
                    return;
                }
            }
        }
    }

    public void trackDlnaBrowseError(Device device, int i, String str, String str2) throws JSONException {
        HashMap<String, String> map;
        if (device != null) {
            map = new HashMap<>();
            map.put("manufacture", device.getManufacture());
            map.put("friendlyName", device.getFriendlyName());
            map.put("location", device.getLocation());
            map.put("urlBase", device.getURLBase());
            map.put("modelName", device.getModelName());
            map.put("err_exception", str2);
        } else {
            map = null;
        }
        this.mMonitor.getSourceMonitor().sendDlnaBrowseError(i, str, map);
        if (this.mTeaEventTrack != null) {
            HashMap<String, String> map2 = new HashMap<>();
            if (device != null) {
                map2.putAll(device.getDeviceMap());
            }
            map2.put("err_code", String.valueOf(i));
            map2.put("err_msg", str);
            map2.put("err_exception", str2);
            this.mTeaEventTrack.trackDlnaBrowse("failure", map2);
        }
    }

    public void trackDlnaBrowse(Device device, String str, String str2, boolean z, Boolean bool) throws JSONException {
        if (this.mTeaEventTrack != null) {
            HashMap<String, String> map = new HashMap<>();
            if (device != null) {
                map.putAll(device.getDeviceMap());
            }
            map.put("support_play", String.valueOf(z));
            map.put("dlna_browse_type", str2);
            map.put("dlna_remove_type", String.valueOf(bool));
            this.mTeaEventTrack.trackDlnaBrowse(str, map);
        }
    }

    public DeviceManager(ContextManager.CastContext castContext, ControlPoint controlPoint, SourceCustomizedService sourceCustomizedService, ICastSource iCastSource, DLNASourceImpl dLNASourceImpl) {
        UPnP.setEnable(9);
        this.controlPoint = controlPoint;
        controlPoint.addNotifyListener(this);
        controlPoint.addSearchResponseListener(this);
        controlPoint.addDeviceChangeListener(this);
        this.mCastContext = castContext;
        this.mMonitor = ContextManager.getMonitor(castContext);
        this.mLogger = ContextManager.getLogger(this.mCastContext);
        this.mTeaEventTrack = ContextManager.getTeaEventTrack(castContext);
        this.mSourceMonitor = SourceMonitor.getSourceMonitor(castContext);
        this.mCustomizedService = sourceCustomizedService;
        this.mBdLeSource = iCastSource;
        this.mDlnaSource = dLNASourceImpl;
    }
}
