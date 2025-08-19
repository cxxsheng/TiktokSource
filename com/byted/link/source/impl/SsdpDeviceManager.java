package com.byted.link.source.impl;

import android.text.TextUtils;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.CastMonitor;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.api.IWriteCacheListener;
import com.byted.cast.common.bean.DeviceInfo;
import com.byted.cast.common.source.ServiceInfo;
import com.byted.link.source.api.IBrowseListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.cast.discovery.ssdp.CastControlPoint;
import com.ss.cast.discovery.ssdp.CastDevice;
import com.ss.cast.discovery.ssdp.CastDeviceChangeListener;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;

/* loaded from: classes43.dex */
public class SsdpDeviceManager implements CastDeviceChangeListener {
    public static final String TAG = "SsdpDeviceManager";
    public final BDLinkSourceImpl mBDLinkSourceImpl;
    public WeakReference<IBrowseListener> mBrowseListener;
    public final CastControlPoint mControlPoint;
    public CastLogger mLogger;
    public CastMonitor mMonitor;
    public final List<ServiceInfo> mSsdpDeviceList = new CopyOnWriteArrayList();
    public WeakReference<IWriteCacheListener> mSsdpWriteCacheListener;

    public List<ServiceInfo> getServiceInfoList() {
        return this.mSsdpDeviceList;
    }

    public void clearBrowseResult() {
        this.mLogger.d(TAG, " clearBrowseResult clear device");
        this.mSsdpDeviceList.clear();
        CastControlPoint castControlPoint = this.mControlPoint;
        if (castControlPoint != null) {
            castControlPoint.clearDeviceList();
        }
    }

    public void onBrowseAlreadyExistDeviceList() throws JSONException {
        IBrowseListener iBrowseListener;
        if (this.mSsdpDeviceList.isEmpty()) {
            this.mLogger.d(TAG, " onBrowseAlreadyExistDeviceList deviceList is empty");
            return;
        }
        WeakReference<IBrowseListener> weakReference = this.mBrowseListener;
        if (weakReference != null && (iBrowseListener = weakReference.get()) != null) {
            HashMap map = new HashMap();
            map.put("ssdp_type", "exist");
            this.mMonitor.getSourceMonitor().trackSsdpBrowseEvent("ssdp_start_browse_success", map);
            iBrowseListener.onSsdpBrowse(8, this.mSsdpDeviceList);
            return;
        }
        this.mLogger.d(TAG, " onBrowseAlreadyExistDeviceList listener is null");
    }

    public void setBrowseListener(IBrowseListener iBrowseListener) {
        this.mBrowseListener = new WeakReference<>(iBrowseListener);
    }

    public void setSsdpWriteCacheListener(IWriteCacheListener iWriteCacheListener) {
        this.mSsdpWriteCacheListener = new WeakReference<>(iWriteCacheListener);
    }

    public void ensureDeviceRemoved(ServiceInfo serviceInfo) throws JSONException {
        IBrowseListener iBrowseListener;
        if (serviceInfo != null && hasDevice(serviceInfo.ip, serviceInfo.port)) {
            CastLogger castLogger = this.mLogger;
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ensureDeviceRemoved: serviceInfo: ");
            sb.append(serviceInfo);
            castLogger.d(str, StringBuilderCache.release(sb));
            HashMap map = new HashMap();
            map.put("serviceInfo", serviceInfo.toString());
            map.put("ssdp_type", "remove");
            this.mMonitor.getSourceMonitor().trackSsdpBrowseEvent("ssdp_start_browse_success", map);
            this.mSsdpDeviceList.remove(serviceInfo);
            WeakReference<IBrowseListener> weakReference = this.mBrowseListener;
            if (weakReference != null && (iBrowseListener = weakReference.get()) != null) {
                iBrowseListener.onSsdpBrowse(8, this.mSsdpDeviceList);
            } else {
                this.mLogger.d(str, " deviceRemoved listener is null");
            }
        }
    }

    public void onDiskCacheFoundService(ServiceInfo serviceInfo) throws JSONException {
        WeakReference<IBrowseListener> weakReference;
        IBrowseListener iBrowseListener;
        IWriteCacheListener iWriteCacheListener;
        if (serviceInfo == null) {
            return;
        }
        CastLogger castLogger = this.mLogger;
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDiskCacheFoundService: serviceInfo: ");
        sb.append(serviceInfo);
        castLogger.d(str, StringBuilderCache.release(sb));
        if (!hasDevice(serviceInfo.ip, serviceInfo.port) && (weakReference = this.mBrowseListener) != null && (iBrowseListener = weakReference.get()) != null) {
            this.mSsdpDeviceList.add(serviceInfo);
            HashMap map = new HashMap();
            map.put("serviceInfo", serviceInfo.toString());
            map.put("ssdp_type", "diskcache");
            this.mMonitor.getSourceMonitor().trackSsdpBrowseEvent("ssdp_start_browse_success", map);
            iBrowseListener.onSsdpBrowse(8, this.mSsdpDeviceList);
            WeakReference<IWriteCacheListener> weakReference2 = this.mSsdpWriteCacheListener;
            if (weakReference2 != null && (iWriteCacheListener = weakReference2.get()) != null) {
                iWriteCacheListener.writeCache(serviceInfo);
            }
        }
    }

    @Override // com.ss.cast.discovery.ssdp.CastDeviceChangeListener
    public void deviceAdded(CastDevice castDevice) throws JSONException {
        IBrowseListener iBrowseListener;
        IWriteCacheListener iWriteCacheListener;
        if (castDevice == null) {
            this.mLogger.d(TAG, " deviceAdded device is null ");
            return;
        }
        CastLogger castLogger = this.mLogger;
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" deviceAdded device is : ");
        sb.append(castDevice);
        castLogger.d(str, StringBuilderCache.release(sb));
        String ip = castDevice.getIp();
        int port = castDevice.getPort();
        if (hasDevice(ip, port)) {
            this.mLogger.d(str, " deviceAdded has add device no need update");
            return;
        }
        WeakReference<IBrowseListener> weakReference = this.mBrowseListener;
        if (weakReference != null && (iBrowseListener = weakReference.get()) != null) {
            BDLinkSourceImpl bDLinkSourceImpl = this.mBDLinkSourceImpl;
            if (bDLinkSourceImpl != null) {
                ServiceInfo serviceInfoGenerateServiceInfo = generateServiceInfo(castDevice, bDLinkSourceImpl.getSinkDeviceInfo(ip, port));
                this.mSsdpDeviceList.add(serviceInfoGenerateServiceInfo);
                HashMap map = new HashMap();
                map.put("serviceInfo", serviceInfoGenerateServiceInfo.toString());
                map.put("ssdp_type", "add");
                this.mMonitor.getSourceMonitor().trackSsdpBrowseEvent("ssdp_start_browse_success", map);
                iBrowseListener.onSsdpBrowse(8, this.mSsdpDeviceList);
                WeakReference<IWriteCacheListener> weakReference2 = this.mSsdpWriteCacheListener;
                if (weakReference2 != null && (iWriteCacheListener = weakReference2.get()) != null) {
                    iWriteCacheListener.writeCache(serviceInfoGenerateServiceInfo);
                    return;
                }
                return;
            }
            return;
        }
        this.mLogger.d(str, " deviceAdded listener is null");
    }

    @Override // com.ss.cast.discovery.ssdp.CastDeviceChangeListener
    public void deviceRemoved(CastDevice castDevice) throws JSONException {
        String string;
        IBrowseListener iBrowseListener;
        if (castDevice == null) {
            this.mLogger.d(TAG, " deviceRemoved device is null ");
            return;
        }
        CastLogger castLogger = this.mLogger;
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" deviceRemoved device is : ");
        sb.append(castDevice);
        castLogger.d(str, StringBuilderCache.release(sb));
        String ip = castDevice.getIp();
        int port = castDevice.getPort();
        if (!hasDevice(ip, port)) {
            this.mLogger.d(str, " deviceRemoved has device has remove");
            return;
        }
        ServiceInfo serviceInfo = null;
        for (ServiceInfo serviceInfo2 : this.mSsdpDeviceList) {
            if (serviceInfo2.ip.equals(ip) && serviceInfo2.port == port) {
                serviceInfo = serviceInfo2;
            }
        }
        HashMap map = new HashMap();
        if (serviceInfo != null) {
            string = serviceInfo.toString();
        } else {
            string = "";
        }
        map.put("serviceInfo", string);
        map.put("ssdp_type", "remove");
        this.mMonitor.getSourceMonitor().trackSsdpBrowseEvent("ssdp_start_browse_success", map);
        this.mSsdpDeviceList.remove(serviceInfo);
        WeakReference<IBrowseListener> weakReference = this.mBrowseListener;
        if (weakReference != null && (iBrowseListener = weakReference.get()) != null) {
            iBrowseListener.onSsdpBrowse(8, this.mSsdpDeviceList);
        } else {
            this.mLogger.d(TAG, " deviceRemoved listener is null");
        }
    }

    private boolean hasDevice(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        for (ServiceInfo serviceInfo : this.mSsdpDeviceList) {
            if (serviceInfo.ip.equals(str) && serviceInfo.port == i) {
                return true;
            }
        }
        return false;
    }

    private ServiceInfo generateServiceInfo(CastDevice castDevice, DeviceInfo deviceInfo) {
        String str;
        boolean z;
        boolean z2;
        String sinkVersion = castDevice.getSinkVersion();
        String myName = castDevice.getMyName();
        if (deviceInfo != null) {
            CastLogger castLogger = this.mLogger;
            String str2 = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("generateServiceInfo deviceInfo: ");
            sb.append(deviceInfo);
            castLogger.i(str2, StringBuilderCache.release(sb));
            str = deviceInfo.data;
            if (castDevice.getProtocol().contains("BDLink")) {
                myName = deviceInfo.name;
            }
        } else {
            str = "";
        }
        ServiceInfo serviceInfo = new ServiceInfo();
        serviceInfo.ip = castDevice.getIp();
        serviceInfo.port = castDevice.getPort();
        serviceInfo.name = myName;
        serviceInfo.data = str;
        Map<String, String> map = serviceInfo.deviceParams;
        boolean z3 = true;
        if (deviceInfo != null) {
            z = true;
        } else {
            z = false;
        }
        map.put("source_bdlink_has_device_info", String.valueOf(z));
        if (!TextUtils.isEmpty(sinkVersion)) {
            serviceInfo.deviceParams.put("com.ss.cast:sink-bdlink", sinkVersion);
        }
        if (deviceInfo != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        serviceInfo.setSupportDetect(z2);
        if (deviceInfo == null || !deviceInfo.supportPing()) {
            z3 = false;
        }
        serviceInfo.setSupportPing(z3);
        serviceInfo.setPrivateChannel(castDevice.getServiceType());
        return serviceInfo;
    }

    public SsdpDeviceManager(ContextManager.CastContext castContext, BDLinkSourceImpl bDLinkSourceImpl, CastControlPoint castControlPoint) {
        this.mLogger = ContextManager.getLogger(castContext);
        this.mMonitor = ContextManager.getMonitor(castContext);
        this.mBDLinkSourceImpl = bDLinkSourceImpl;
        this.mControlPoint = castControlPoint;
        castControlPoint.addDeviceChangeListener(this);
    }
}
