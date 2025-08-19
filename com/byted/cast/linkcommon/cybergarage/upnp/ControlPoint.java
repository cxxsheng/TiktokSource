package com.byted.cast.linkcommon.cybergarage.upnp;

import android.text.TextUtils;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.CastMonitor;
import com.byted.cast.common.CommandExecuteStatus;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.Dispatcher;
import com.byted.cast.common.TeaEventTrack;
import com.byted.cast.common.Utils;
import com.byted.cast.common.threadpool.CastThreadExecutorsUtils;
import com.byted.cast.common.utils.DLNAOptionUtils;
import com.byted.cast.linkcommon.cybergarage.http.HTTPRequest;
import com.byted.cast.linkcommon.cybergarage.http.HTTPRequestListener;
import com.byted.cast.linkcommon.cybergarage.http.HTTPServer;
import com.byted.cast.linkcommon.cybergarage.http.HTTPServerList;
import com.byted.cast.linkcommon.cybergarage.http.HTTPServerType;
import com.byted.cast.linkcommon.cybergarage.net.HostInterface;
import com.byted.cast.linkcommon.cybergarage.upnp.control.RenewSubscriber;
import com.byted.cast.linkcommon.cybergarage.upnp.device.DeviceChangeListener;
import com.byted.cast.linkcommon.cybergarage.upnp.device.Disposer;
import com.byted.cast.linkcommon.cybergarage.upnp.device.NotifyListener;
import com.byted.cast.linkcommon.cybergarage.upnp.device.SearchResponseListener;
import com.byted.cast.linkcommon.cybergarage.upnp.device.USN;
import com.byted.cast.linkcommon.cybergarage.upnp.event.CustomizedEventListener;
import com.byted.cast.linkcommon.cybergarage.upnp.event.EventListener;
import com.byted.cast.linkcommon.cybergarage.upnp.event.NotifyRequest;
import com.byted.cast.linkcommon.cybergarage.upnp.event.Property;
import com.byted.cast.linkcommon.cybergarage.upnp.event.PropertyList;
import com.byted.cast.linkcommon.cybergarage.upnp.event.SubscriptionRequest;
import com.byted.cast.linkcommon.cybergarage.upnp.event.SubscriptionResponse;
import com.byted.cast.linkcommon.cybergarage.upnp.ssdp.SSDPNotifySocketList;
import com.byted.cast.linkcommon.cybergarage.upnp.ssdp.SSDPPacket;
import com.byted.cast.linkcommon.cybergarage.upnp.ssdp.SSDPSearchRequest;
import com.byted.cast.linkcommon.cybergarage.upnp.ssdp.SSDPSearchResponseSocketList;
import com.byted.cast.linkcommon.cybergarage.util.Debug;
import com.byted.cast.linkcommon.cybergarage.util.ListenerList;
import com.byted.cast.linkcommon.cybergarage.util.Mutex;
import com.byted.cast.linkcommon.cybergarage.xml.Node;
import com.byted.cast.linkcommon.cybergarage.xml.NodeList;
import com.byted.cast.linkcommon.cybergarage.xml.Parser;
import com.byted.cast.linkcommon.cybergarage.xml.ParserException;
import com.byted.cast.linkcommon.cybergarage.xml.ParserType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.net.InetAddress;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.json.JSONException;

/* loaded from: classes43.dex */
public class ControlPoint implements HTTPRequestListener {
    public final NodeList devNodeList;
    public final ReentrantReadWriteLock devNodeListLock;
    public ListenerList deviceChangeListenerList;
    public Disposer deviceDisposer;
    public ListenerList deviceNotifyListenerList;
    public ListenerList deviceSearchResponseListenerList;
    public ListenerList eventListenerList;
    public String eventSubURI;
    public long expiredDeviceMonitoringInterval;
    public int httpPort;
    public String httpServerIp;
    public HTTPServerList httpServerList;
    public ContextManager.CastContext mCastContext;
    public Device mCurrentDevice;
    public ArrayList<CustomizedEventListener> mCustomizedEventListeners;
    public boolean mIsSearchSendSuccess;
    public boolean mIsStart;
    public CastLogger mLogger;
    public CastMonitor mMonitor;
    public int mSsdpCycleSearchCount;
    public TeaEventTrack mTeaEventTrack;
    public CopyOnWriteArrayList<String> mTimeConsumingDeviceList;
    public ExecutorService mTimeConsumingSingleThreadPool;
    public Mutex mutex;
    public boolean nmprMode;
    public RenewSubscriber renewSubscriber;
    public int searchMx;
    public SSDPNotifySocketList ssdpNotifySocketList;
    public Map<String, SSDPPacket> ssdpPackets;
    public int ssdpPort;
    public SSDPSearchResponseSocketList ssdpSearchResponseSocketList;
    public Object userData;

    public void resetSsdpCycleSearchCount() {
        this.mSsdpCycleSearchCount = 0;
    }

    static {
        UPnP.initialize();
    }

    private HTTPServerList getHTTPServerList() {
        return this.httpServerList;
    }

    private SSDPNotifySocketList getSSDPNotifySocketList() {
        return this.ssdpNotifySocketList;
    }

    private SSDPSearchResponseSocketList getSSDPSearchResponseSocketList() {
        return this.ssdpSearchResponseSocketList;
    }

    public void finalize() {
        stop();
    }

    public Disposer getDeviceDisposer() {
        return this.deviceDisposer;
    }

    public String getEventSubURI() {
        return this.eventSubURI;
    }

    public long getExpiredDeviceMonitoringInterval() {
        return this.expiredDeviceMonitoringInterval;
    }

    public int getHTTPPort() {
        return this.httpPort;
    }

    public String getHttpServerIp() {
        return this.httpServerIp;
    }

    public RenewSubscriber getRenewSubscriber() {
        return this.renewSubscriber;
    }

    public int getSSDPPort() {
        return this.ssdpPort;
    }

    public int getSearchMx() {
        return this.searchMx;
    }

    public Object getUserData() {
        return this.userData;
    }

    public boolean isNMPRMode() {
        return this.nmprMode;
    }

    public boolean isSendSearchSuccess() {
        return this.mIsSearchSendSuccess;
    }

    public boolean isStart() {
        return this.mIsStart;
    }

    public void lock() {
        this.mutex.lock();
    }

    public void renewSubscriberService() {
        renewSubscriberService(-1L);
    }

    public boolean start() {
        return start("upnp:rootdevice", 3);
    }

    public void unlock() {
        this.mutex.unlock();
    }

    public ControlPoint() {
        this(8008, 8058);
    }

    public int getDlnaCycleSearchCount() {
        int dlnaCycleSearchCount = DLNAOptionUtils.getDlnaCycleSearchCount(this.mCastContext);
        if (dlnaCycleSearchCount > 0) {
            return dlnaCycleSearchCount;
        }
        return 60;
    }

    private ExecutorService getTimeConsumingSingleThreadPool() {
        ExecutorService executorService = this.mTimeConsumingSingleThreadPool;
        if (executorService != null) {
            return executorService;
        }
        synchronized (this) {
            if (this.mTimeConsumingSingleThreadPool == null) {
                this.mTimeConsumingSingleThreadPool = CastThreadExecutorsUtils.newSingleThreadExecutor();
            }
        }
        return this.mTimeConsumingSingleThreadPool;
    }

    public void search() throws JSONException {
        if (SSDPPacketCache.isEnableCache(this.mCastContext)) {
            handleDeviceCache();
        }
        search("upnp:rootdevice", 3);
    }

    private void handleDeviceCache() throws JSONException {
        Map<String, SSDPPacket> map = this.ssdpPackets;
        if (map != null && map.size() != 0) {
            Dispatcher.getInstance().enqueue(new Runnable() { // from class: com.byted.cast.linkcommon.cybergarage.upnp.ControlPoint.3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Iterator<Map.Entry<String, SSDPPacket>> it = ControlPoint.this.ssdpPackets.entrySet().iterator();
                        while (it.hasNext()) {
                            ControlPoint.this.addCacheDevice(it.next().getValue());
                        }
                    } catch (Exception e) {
                        ControlPoint.this.mLogger.e(e.toString());
                    }
                }
            });
            this.mMonitor.sendSourceEvent("BDDLNA_Browse_Cache_Check", new ArrayList(this.ssdpPackets.keySet()).toString());
        }
    }

    public DeviceList getDeviceList() {
        this.devNodeListLock.readLock().lock();
        try {
            DeviceList deviceList = new DeviceList();
            int size = this.devNodeList.size();
            for (int i = 0; i < size; i++) {
                Device device = getDevice(this.devNodeList.getNode(i));
                if (device != null) {
                    deviceList.add(device);
                }
            }
            return deviceList;
        } finally {
            this.devNodeListLock.readLock().unlock();
        }
    }

    public void searchMediaRenderAndAvtransport() {
        SSDPSearchRequest sSDPSearchRequest = new SSDPSearchRequest(this.mCastContext, "urn:schemas-upnp-org:device:MediaRenderer:1", 3);
        SSDPSearchRequest sSDPSearchRequest2 = new SSDPSearchRequest(this.mCastContext, "urn:schemas-upnp-org:service:AVTransport:1", 3);
        SSDPSearchResponseSocketList sSDPSearchResponseSocketList = getSSDPSearchResponseSocketList();
        sSDPSearchResponseSocketList.postIpv4(sSDPSearchRequest, true);
        sSDPSearchResponseSocketList.postIpv4(sSDPSearchRequest2, true);
        if (DLNAOptionUtils.isEnableBroadcastSearch(this.mCastContext)) {
            sSDPSearchResponseSocketList.postIpv4(sSDPSearchRequest, false);
            sSDPSearchResponseSocketList.postIpv4(sSDPSearchRequest2, false);
        }
    }

    public void print() {
        DeviceList deviceList = getDeviceList();
        int size = deviceList.size();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Device Num = ");
        sb.append(size);
        Debug.message(StringBuilderCache.release(sb));
        for (int i = 0; i < size; i++) {
            Device device = deviceList.getDevice(i);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[");
            sb2.append(i);
            sb2.append("] ");
            sb2.append(device.getFriendlyName());
            sb2.append(", ");
            sb2.append(device.getLeaseTime());
            sb2.append(", ");
            sb2.append(device.getElapsedTime());
            Debug.message(StringBuilderCache.release(sb2));
        }
    }

    public boolean stop() {
        this.mLogger.i("ControlPoint", "_DLNA_SEARCH stop begin");
        unsubscribe();
        SSDPNotifySocketList sSDPNotifySocketList = getSSDPNotifySocketList();
        sSDPNotifySocketList.stop();
        sSDPNotifySocketList.close();
        sSDPNotifySocketList.clear();
        SSDPSearchResponseSocketList sSDPSearchResponseSocketList = getSSDPSearchResponseSocketList();
        sSDPSearchResponseSocketList.stop();
        sSDPSearchResponseSocketList.close();
        sSDPSearchResponseSocketList.clear();
        HTTPServerList hTTPServerList = getHTTPServerList();
        hTTPServerList.stop();
        hTTPServerList.close();
        hTTPServerList.clear();
        Disposer deviceDisposer = getDeviceDisposer();
        if (deviceDisposer != null) {
            deviceDisposer.stop();
            setDeviceDisposer(null);
        }
        RenewSubscriber renewSubscriber = getRenewSubscriber();
        if (renewSubscriber != null) {
            renewSubscriber.stop();
            setRenewSubscriber(null);
        }
        this.mIsStart = false;
        this.mLogger.i("ControlPoint", "_DLNA_SEARCH stop end");
        return true;
    }

    public void unsubscribe() {
        DeviceList deviceList = getDeviceList();
        int size = deviceList.size();
        for (int i = 0; i < size; i++) {
            unsubscribe(deviceList.getDevice(i));
        }
    }

    public void removeExpiredDevices() {
        DeviceList deviceList = getDeviceList();
        int size = deviceList.size();
        Device[] deviceArr = new Device[size];
        for (int i = 0; i < size; i++) {
            deviceArr[i] = deviceList.getDevice(i);
        }
        for (int i2 = 0; i2 < size; i2++) {
            if (deviceArr[i2].isExpired()) {
                Device device = deviceArr[i2];
                if (device != null && this.mCurrentDevice != null && TextUtils.equals(device.getUDN(), this.mCurrentDevice.getUDN())) {
                    this.mLogger.d("removeExpiredDevices Expired mCurrentDevice no need check ");
                } else {
                    CastLogger castLogger = this.mLogger;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("removeExpiredDevices Expired device = ");
                    sb.append(deviceArr[i2].getFriendlyName());
                    castLogger.d(StringBuilderCache.release(sb));
                    removeDevice(deviceArr[i2], true);
                }
            } else if (DLNAOptionUtils.isEnableDeviceOffline(this.mCastContext)) {
                Device device2 = deviceArr[i2];
                if (device2 != null && this.mCurrentDevice != null && TextUtils.equals(device2.getUDN(), this.mCurrentDevice.getUDN())) {
                    this.mLogger.d("removeExpiredDevices mCurrentDevice no need check ");
                } else if (!deviceArr[i2].getDeviceType().contains("urn:schemas-upnp-org:device:MediaRenderer")) {
                    this.mLogger.d("ControlPoint", " removeExpiredDevices  device is not MediaRender device");
                } else if (isDeviceOnline(deviceArr[i2], false, 0, 0) != 0) {
                    CastLogger castLogger2 = this.mLogger;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("removeExpiredDevices dev is ");
                    sb2.append(deviceArr[i2].toString());
                    castLogger2.d(StringBuilderCache.release(sb2));
                    removeDevice(deviceArr[i2], false);
                }
            }
        }
    }

    public void searchResponseReceived(SSDPPacket sSDPPacket) throws JSONException, IOException {
        checkAndAddSsdpPacket(sSDPPacket);
    }

    public void setCurrentDevice(Device device) {
        this.mCurrentDevice = device;
    }

    public void setDeviceDisposer(Disposer disposer) {
        this.deviceDisposer = disposer;
    }

    public void setEventSubURI(String str) {
        this.eventSubURI = str;
    }

    public void setExpiredDeviceMonitoringInterval(long j) {
        this.expiredDeviceMonitoringInterval = j;
    }

    public void setHTTPPort(int i) {
        this.httpPort = i;
    }

    public void setHttpServerIp(String str) {
        this.httpServerIp = str;
    }

    public void setNMPRMode(boolean z) {
        this.nmprMode = z;
    }

    public void setRenewSubscriber(RenewSubscriber renewSubscriber) {
        this.renewSubscriber = renewSubscriber;
    }

    public void setSSDPPort(int i) {
        this.ssdpPort = i;
    }

    public void setSearchMx(int i) {
        this.searchMx = i;
    }

    public void setSendSearchSuccess(boolean z) {
        this.mIsSearchSendSuccess = z;
    }

    public void setSsdpPackets(Map<String, SSDPPacket> map) {
        this.ssdpPackets = map;
    }

    public void setUserData(Object obj) {
        this.userData = obj;
    }

    public ControlPoint(ContextManager.CastContext castContext) {
        this(castContext, 8008, 8058);
    }

    public void addCustomizedEventListener(CustomizedEventListener customizedEventListener) {
        this.mCustomizedEventListeners.add(customizedEventListener);
    }

    public void addDeviceChangeListener(DeviceChangeListener deviceChangeListener) {
        this.deviceChangeListenerList.add(deviceChangeListener);
    }

    public void addEventListener(EventListener eventListener) {
        this.eventListenerList.add(eventListener);
    }

    public void addNotifyListener(NotifyListener notifyListener) {
        this.deviceNotifyListenerList.add(notifyListener);
    }

    public void addSearchResponseListener(SearchResponseListener searchResponseListener) {
        this.deviceSearchResponseListenerList.add(searchResponseListener);
    }

    public void removeCustomizedEventListener(CustomizedEventListener customizedEventListener) {
        this.mCustomizedEventListeners.remove(customizedEventListener);
    }

    public void removeDeviceChangeListener(DeviceChangeListener deviceChangeListener) {
        this.deviceChangeListenerList.remove(deviceChangeListener);
    }

    public void removeEventListener(EventListener eventListener) {
        this.eventListenerList.remove(eventListener);
    }

    public void removeNotifyListener(NotifyListener notifyListener) {
        this.deviceNotifyListenerList.remove(notifyListener);
    }

    public void removeSearchResponseListener(SearchResponseListener searchResponseListener) {
        this.deviceSearchResponseListenerList.remove(searchResponseListener);
    }

    public void search(String str) throws JSONException {
        search(str, 3);
    }

    private String getEventSubCallbackURL(String str) {
        return HostInterface.getHostURL(str, getHTTPPort(), getEventSubURI());
    }

    public boolean hasDevice(String str) {
        if (getDevice(str) != null) {
            return true;
        }
        return false;
    }

    public boolean isSubscribed(Service service) {
        if (service == null) {
            return false;
        }
        return service.isSubscribed();
    }

    public boolean start(String str) {
        return start(str, 3);
    }

    public boolean subscribe(Service service) {
        return subscribe(service, -1L);
    }

    private Device getDevice(Node node) {
        Node node2;
        if (node == null || (node2 = node.getNode("device")) == null) {
            return null;
        }
        return new Device(node, node2);
    }

    public Service getSubscriberService(String str) {
        DeviceList deviceList = getDeviceList();
        int size = deviceList.size();
        for (int i = 0; i < size; i++) {
            Service subscriberService = deviceList.getDevice(i).getSubscriberService(str);
            if (subscriberService != null) {
                return subscriberService;
            }
        }
        return null;
    }

    public boolean isSupportCustomizedService(NotifyRequest notifyRequest) {
        if (notifyRequest == null) {
            this.mLogger.d("ControlPoint", " isSupportCustomizedService is false , request is null");
            return false;
        }
        if (notifyRequest.getPrivateService() < 2) {
            return false;
        }
        return true;
    }

    public void notifyReceived(SSDPPacket sSDPPacket) {
        if (sSDPPacket.isRootDevice()) {
            if (sSDPPacket.isAlive()) {
                checkAndAddSsdpPacket(sSDPPacket);
            } else if (sSDPPacket.isByeBye()) {
                removeDevice(sSDPPacket);
            }
        }
        performNotifyListener(sSDPPacket);
    }

    public void performAddDeviceListener(Device device) {
        int size = this.deviceChangeListenerList.size();
        for (int i = 0; i < size; i++) {
            ((DeviceChangeListener) this.deviceChangeListenerList.get(i)).deviceAdded(device);
        }
    }

    public void performCustomizedEventListener(NotifyRequest notifyRequest) {
        for (int i = 0; i < this.mCustomizedEventListeners.size(); i++) {
            this.mCustomizedEventListeners.get(i).NotifyReceived(notifyRequest);
        }
    }

    public void performNotifyListener(SSDPPacket sSDPPacket) {
        int size = this.deviceNotifyListenerList.size();
        for (int i = 0; i < size; i++) {
            try {
                ((NotifyListener) this.deviceNotifyListenerList.get(i)).deviceNotifyReceived(sSDPPacket);
            } catch (Exception e) {
                Debug.warning("NotifyListener returned an error:", e);
            }
        }
    }

    public void removeDevice(String str) {
        removeDevice(getDevice(str), true);
    }

    public void renewSubscriberService(long j) {
        DeviceList deviceList = getDeviceList();
        int size = deviceList.size();
        for (int i = 0; i < size; i++) {
            renewSubscriberService(deviceList.getDevice(i), j);
        }
    }

    public boolean unsubscribe(Service service) {
        if (service == null) {
            return false;
        }
        SubscriptionRequest subscriptionRequest = new SubscriptionRequest(this.mCastContext);
        subscriptionRequest.setUnsubscribeRequest(service);
        if (!subscriptionRequest.post().isSuccessful()) {
            return false;
        }
        service.clearSID();
        return true;
    }

    private void addDevice(Node node) {
        this.devNodeListLock.writeLock().lock();
        try {
            this.devNodeList.add(node);
        } finally {
            this.devNodeListLock.writeLock().unlock();
        }
    }

    public void performSearchResponseListener(SSDPPacket sSDPPacket) {
        this.mLogger.i("ControlPoint", "performSearchResponseListener");
        int size = this.deviceSearchResponseListenerList.size();
        for (int i = 0; i < size; i++) {
            try {
                ((SearchResponseListener) this.deviceSearchResponseListenerList.get(i)).deviceSearchResponseReceived(sSDPPacket);
            } catch (Exception e) {
                Debug.warning("SearchResponseListener returned an error:", e);
            }
        }
    }

    public void unsubscribe(Device device) {
        ServiceList serviceList = device.getServiceList();
        int size = serviceList.size();
        for (int i = 0; i < size; i++) {
            Service service = serviceList.getService(i);
            if (service.hasSID()) {
                unsubscribe(service);
            }
        }
        DeviceList deviceList = device.getDeviceList();
        int size2 = deviceList.size();
        for (int i2 = 0; i2 < size2; i2++) {
            unsubscribe(deviceList.getDevice(i2));
        }
    }

    private void checkAndAddSsdpPacket(final SSDPPacket sSDPPacket) throws JSONException, IOException {
        if (sSDPPacket == null) {
            this.mLogger.d("ControlPoint", "_DLNA_SEARCH ssdpPacket is null");
            return;
        }
        if (!sSDPPacket.isRootDevice() && !sSDPPacket.isMediaRenderDevice() && !sSDPPacket.hasAvTransportService() && (!Utils.enableCallBackDIAL(this.mCastContext).booleanValue() || !sSDPPacket.isDIALDevice())) {
            CastLogger castLogger = this.mLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("_DLNA_SEARCH this device is not root device && is not mediaRender device && has no avtransport service, ssdpPacket is : ");
            sb.append(sSDPPacket);
            castLogger.d("ControlPoint", StringBuilderCache.release(sb));
            return;
        }
        if (this.mTimeConsumingDeviceList.contains(USN.getUDN(sSDPPacket.getUSN()))) {
            getTimeConsumingSingleThreadPool().execute(new Runnable() { // from class: com.byted.cast.linkcommon.cybergarage.upnp.ControlPoint.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() throws JSONException, IOException {
                    ControlPoint.this.mLogger.d("ControlPoint", "_DLNA_SEARCH checkAndAddSsdpPacket thread");
                    ControlPoint.this.addDevice(sSDPPacket);
                }
            });
        } else {
            addDevice(sSDPPacket);
        }
    }

    private void removeDevice(SSDPPacket sSDPPacket) {
        if (!sSDPPacket.isByeBye()) {
            return;
        }
        removeDevice(USN.getUDN(sSDPPacket.getUSN()));
        if (SSDPPacketCache.isEnableCache(this.mCastContext) && sSDPPacket.getLocation() != null) {
            SSDPPacketCache.ssdpPackets.remove(sSDPPacket.getLocation());
        }
    }

    public Device getDevice(String str) {
        this.devNodeListLock.readLock().lock();
        try {
            int size = this.devNodeList.size();
            for (int i = 0; i < size; i++) {
                Device device = getDevice(this.devNodeList.getNode(i));
                if (device == null || (!device.isDevice(str) && (device = device.getDevice(str)) == null)) {
                }
                return device;
            }
            this.devNodeListLock.readLock().unlock();
            return null;
        } finally {
            this.devNodeListLock.readLock().unlock();
        }
    }

    @Override // com.byted.cast.linkcommon.cybergarage.http.HTTPRequestListener
    public void httpRequestRecieved(HTTPRequest hTTPRequest) {
        if (Debug.isOn()) {
            hTTPRequest.print();
        }
        if (hTTPRequest.isNotifyRequest()) {
            NotifyRequest notifyRequest = new NotifyRequest(this.mCastContext, hTTPRequest);
            if (isSupportCustomizedService(notifyRequest)) {
                if (!DLNAOptionUtils.isEnableDlnaSourceCustomizedService(this.mCastContext)) {
                    this.mLogger.d("ControlPoint", " isSupportCustomizedService is false");
                    hTTPRequest.returnBadRequest();
                    return;
                } else {
                    performCustomizedEventListener(notifyRequest);
                    hTTPRequest.returnOK();
                    return;
                }
            }
            String sid = notifyRequest.getSID();
            long seq = notifyRequest.getSEQ();
            PropertyList propertyList = notifyRequest.getPropertyList();
            int size = propertyList.size();
            for (int i = 0; i < size; i++) {
                Property property = propertyList.getProperty(i);
                performEventListener(sid, seq, property.getName(), property.getValue());
            }
            hTTPRequest.returnOK();
            return;
        }
        hTTPRequest.returnBadRequest();
    }

    private int isGetTransportStateSuccess(Device device) throws JSONException {
        Service service = device.getService("urn:schemas-upnp-org:service:AVTransport");
        if (service == null) {
            this.mLogger.d("ControlPoint", " isGetTransportStateSuccess avtransport is null");
            return 22700006;
        }
        Action action = service.getAction("GetTransportInfo");
        if (action == null) {
            this.mLogger.d("ControlPoint", "isGetTransportStateSuccess action null");
            return 22700007;
        }
        action.setArgumentValue("InstanceID", "0");
        boolean zPostControlAction = action.postControlAction();
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isGetTransportStateSuccess result is : ");
        sb.append(zPostControlAction);
        sb.append(" dev name is : ");
        sb.append(device.getFriendlyName());
        castLogger.d("ControlPoint", StringBuilderCache.release(sb));
        if (!zPostControlAction) {
            CommandExecuteStatus commandExecuteStatus = action.getCommandExecuteStatus();
            if (commandExecuteStatus != null && commandExecuteStatus.getPlayErrorCode() != 0 && !TextUtils.isEmpty(commandExecuteStatus.getException())) {
                return commandExecuteStatus.getPlayErrorCode();
            }
            UPnPStatus controlStatus = action.getControlStatus();
            if (controlStatus != null && controlStatus.getCode() != 0 && !TextUtils.isEmpty(controlStatus.getDescription())) {
                return controlStatus.getCode() + 22550000;
            }
            UPnPStatus status = action.getStatus();
            if (status != null && status.getCode() != 0) {
                return status.getCode() + 22540000;
            }
            return 22700000;
        }
        return 0;
    }

    public void addCacheDevice(SSDPPacket sSDPPacket) throws IOException {
        this.mLogger.d("ControlPoint", "_DLNA_SEARCH addCacheDevice");
        if (!sSDPPacket.isRootDevice() && !sSDPPacket.isMediaRenderDevice() && !sSDPPacket.hasAvTransportService() && (!Utils.enableCallBackDIAL(this.mCastContext).booleanValue() || !sSDPPacket.isDIALDevice())) {
            CastLogger castLogger = this.mLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("_DLNA_SEARCH this device is not root device && is not mediaRender device && has no avtransport service, ssdpPacket is : ");
            sb.append(sSDPPacket);
            castLogger.d("ControlPoint", StringBuilderCache.release(sb));
            return;
        }
        String location = sSDPPacket.getLocation();
        try {
            Node node = UPnP.getXMLParser(this.mCastContext).parse(new URL(location), ParserType.DEVICE, false);
            Device device = getDevice(node);
            if (device == null) {
                CastLogger castLogger2 = this.mLogger;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("_DLNA_SEARCH addCacheDevice this device no device node ，ssdpPacket is : ");
                sb2.append(sSDPPacket);
                castLogger2.i("ControlPoint", StringBuilderCache.release(sb2));
                return;
            }
            if (SSDPPacketCache.isEnableCache(this.mCastContext)) {
                SSDPPacketCache.ssdpPackets.put(location, sSDPPacket);
            }
            device.setSSDPPacket(sSDPPacket);
            if (getDevice(USN.getUDN(sSDPPacket.getUSN())) != null) {
                this.mLogger.d("ControlPoint", " addCacheDevice request scpd failed");
                return;
            }
            device.setAddDeviceMode(1);
            addDevice(node);
            performAddDeviceListener(device);
        } catch (ParserException e) {
            CastLogger castLogger3 = this.mLogger;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("_DLNA_SEARCH addCacheDevice ParserException pe : ");
            sb3.append(e.getLocalizedMessage());
            castLogger3.d("ControlPoint", StringBuilderCache.release(sb3));
        } catch (MalformedURLException e2) {
            CastLogger castLogger4 = this.mLogger;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("_DLNA_SEARCH addCacheDevice location is : ");
            sb4.append(location);
            sb4.append(" MalformedURLException me : ");
            sb4.append(e2.getLocalizedMessage());
            castLogger4.d("ControlPoint", StringBuilderCache.release(sb4));
        }
    }

    public void addDevice(SSDPPacket sSDPPacket) throws JSONException, IOException {
        boolean z;
        this.mLogger.d("ControlPoint", "_DLNA_SEARCH addDevice");
        String udn = USN.getUDN(sSDPPacket.getUSN());
        Device device = getDevice(udn);
        if (device != null && device.isRootDevice()) {
            String location = sSDPPacket.getLocation();
            if (!TextUtils.equals(location, device.getLocation()) && !isBdleIpChange(device.getSSDPPacket(), sSDPPacket) && !isBdleServiceIdChange(device.getSSDPPacket(), sSDPPacket)) {
                this.mLogger.d("ControlPoint", "_DLNA_SEARCH location is change");
                z = true;
            } else {
                device.setSSDPPacket(sSDPPacket);
                performAddDeviceListener(device);
                CastLogger castLogger = this.mLogger;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("_DLNA_SEARCH this device has find ,location is : ");
                sb.append(location);
                castLogger.d("ControlPoint", StringBuilderCache.release(sb));
                return;
            }
        } else {
            z = false;
        }
        String location2 = sSDPPacket.getLocation();
        try {
            Node node = UPnP.getXMLParser(this.mCastContext).parse(new URL(location2), ParserType.DEVICE, true);
            Device device2 = getDevice(node);
            if (device2 == null) {
                CastLogger castLogger2 = this.mLogger;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("_DLNA_SEARCH this device no device node ，ssdpPacket is : ");
                sb2.append(sSDPPacket);
                castLogger2.i("ControlPoint", StringBuilderCache.release(sb2));
                this.mTimeConsumingDeviceList.add(udn);
                trackDlnaBrowseError(null, 22900002, " this device no device node ", "");
                return;
            }
            if (SSDPPacketCache.isEnableCache(this.mCastContext)) {
                SSDPPacketCache.ssdpPackets.put(location2, sSDPPacket);
            }
            device2.setSSDPPacket(sSDPPacket);
            device2.setAddDeviceMode(0);
            if (!z) {
                addDevice(node);
            } else {
                updateDevice(device.getRootNode(), node);
            }
            this.mTimeConsumingDeviceList.remove(udn);
            CastLogger castLogger3 = this.mLogger;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("_DLNA_SEARCH this device ，getFriendlyName is : ");
            sb3.append(device2.getFriendlyName());
            sb3.append("applicationURL, ");
            sb3.append(device2.getApplicationUrl());
            castLogger3.i("ControlPoint", StringBuilderCache.release(sb3));
            performAddDeviceListener(device2);
        } catch (ParserException e) {
            this.mLogger.e("ControlPoint", "_DLNA_SEARCH ParserException pe : ", e);
            this.mTimeConsumingDeviceList.add(udn);
            String localizedMessage = e.getLocalizedMessage();
            if (!TextUtils.isEmpty(localizedMessage) && localizedMessage.contains("HTTP comunication failed: no answer from peer. Unable to retrive resoure ->")) {
                trackDlnaBrowseError(null, 22900014, e.getMessage(), e.getLocalizedMessage());
            } else {
                trackDlnaBrowseError(null, 22900004, e.getMessage(), e.getLocalizedMessage());
            }
        } catch (MalformedURLException e2) {
            CastLogger castLogger4 = this.mLogger;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("_DLNA_SEARCH location is : ");
            sb4.append(location2);
            sb4.append(" MalformedURLException me : ");
            castLogger4.e("ControlPoint", StringBuilderCache.release(sb4), e2);
            trackDlnaBrowseError(null, 22900003, e2.getMessage(), e2.getLocalizedMessage());
            this.mTimeConsumingDeviceList.add(udn);
        }
    }

    public boolean subscribe(Service service, String str) {
        return subscribe(service, str, -1L);
    }

    public void removeDevice(Device device, boolean z) {
        if (device == null) {
            return;
        }
        removeDevice(device.getRootNode(), z);
    }

    public ControlPoint(int i, int i2) {
        this(null, i, i2, null);
    }

    public void performRemoveDeviceListener(Device device, boolean z) {
        int size = this.deviceChangeListenerList.size();
        for (int i = 0; i < size; i++) {
            ((DeviceChangeListener) this.deviceChangeListenerList.get(i)).deviceRemoved(device, z);
        }
    }

    private boolean isBdleIpChange(SSDPPacket sSDPPacket, SSDPPacket sSDPPacket2) {
        if (!DLNAOptionUtils.isEnableBdLePrivateProtocol(this.mCastContext)) {
            return false;
        }
        if (sSDPPacket != null && sSDPPacket2 != null && sSDPPacket2.getLeCustomizedPort() == sSDPPacket.getLeCustomizedPort() && !TextUtils.equals(sSDPPacket2.getRemoteAddress(), sSDPPacket.getRemoteAddress())) {
            return false;
        }
        return true;
    }

    private boolean isBdleServiceIdChange(SSDPPacket sSDPPacket, SSDPPacket sSDPPacket2) {
        if (!DLNAOptionUtils.isEnableBdLePrivateProtocol(this.mCastContext) || sSDPPacket == null || sSDPPacket2 == null || sSDPPacket.getBdleServiceId() == null || sSDPPacket2.getBdleServiceId() == null) {
            return false;
        }
        return !TextUtils.equals(sSDPPacket2.getBdleServiceId(), sSDPPacket.getBdleServiceId());
    }

    private void removeDevice(Node node, boolean z) {
        Device device = getDevice(node);
        if (device != null && device.isRootDevice()) {
            performRemoveDeviceListener(device, z);
        }
        this.devNodeListLock.writeLock().lock();
        try {
            this.devNodeList.remove(node);
        } finally {
            this.devNodeListLock.writeLock().unlock();
        }
    }

    private void updateDevice(Node node, Node node2) {
        this.devNodeListLock.writeLock().lock();
        try {
            this.devNodeList.remove(node);
            this.devNodeList.add(node2);
        } finally {
            this.devNodeListLock.writeLock().unlock();
        }
    }

    public void renewSubscriberService(Device device, long j) {
        ServiceList serviceList = device.getServiceList();
        int size = serviceList.size();
        for (int i = 0; i < size; i++) {
            Service service = serviceList.getService(i);
            if (service.isSubscribed() && !subscribe(service, service.getSID(), j)) {
                subscribe(service, j);
            }
        }
        DeviceList deviceList = device.getDeviceList();
        int size2 = deviceList.size();
        for (int i2 = 0; i2 < size2; i2++) {
            renewSubscriberService(deviceList.getDevice(i2), j);
        }
    }

    public void search(String str, int i) throws JSONException {
        final SSDPSearchRequest sSDPSearchRequest = new SSDPSearchRequest(this.mCastContext, str, i);
        final SSDPSearchResponseSocketList sSDPSearchResponseSocketList = getSSDPSearchResponseSocketList();
        boolean zIsEnableDlnaSearch = DLNAOptionUtils.isEnableDlnaSearch(this.mCastContext);
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("_DLNA_SEARCH dlna search enable:");
        sb.append(zIsEnableDlnaSearch);
        castLogger.d("ControlPoint", StringBuilderCache.release(sb));
        CastMonitor castMonitor = this.mMonitor;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("");
        sb2.append(zIsEnableDlnaSearch);
        castMonitor.sendSourceEvent("BDDLNA_Browse_Schedule", StringBuilderCache.release(sb2));
        if (zIsEnableDlnaSearch) {
            Dispatcher.getInstance().schedule("dlna_browse", new Runnable() { // from class: com.byted.cast.linkcommon.cybergarage.upnp.ControlPoint.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    if (!DLNAOptionUtils.isAlwaysSearch(ControlPoint.this.mCastContext)) {
                        ControlPoint controlPoint = ControlPoint.this;
                        if (controlPoint.mSsdpCycleSearchCount > controlPoint.getDlnaCycleSearchCount()) {
                            Dispatcher.getInstance().shutdownScheduleService("dlna_browse");
                            ControlPoint.this.mLogger.d("ControlPoint", "_DLNA_SEARCH shutdown cycle search");
                            return;
                        }
                    }
                    SSDPSearchResponseSocketList sSDPSearchResponseSocketList2 = sSDPSearchResponseSocketList;
                    if (sSDPSearchResponseSocketList2 == null) {
                        return;
                    }
                    ControlPoint.this.mSsdpCycleSearchCount++;
                    sSDPSearchResponseSocketList2.post(sSDPSearchRequest, true);
                    if (DLNAOptionUtils.isEnableBroadcastSearch(ControlPoint.this.mCastContext)) {
                        sSDPSearchResponseSocketList.postIpv4(sSDPSearchRequest, false);
                    }
                    ControlPoint.this.searchMediaRenderAndAvtransport();
                }
            }, DLNAOptionUtils.getDlnaCycleSearchInterval(this.mCastContext), 0);
            return;
        }
        sSDPSearchResponseSocketList.post(sSDPSearchRequest, true);
        if (DLNAOptionUtils.isEnableBroadcastSearch(this.mCastContext)) {
            sSDPSearchResponseSocketList.postIpv4(sSDPSearchRequest, false);
        }
        searchMediaRenderAndAvtransport();
    }

    public boolean subscribe(Service service, long j) {
        if (service == null) {
            return false;
        }
        if (service.isSubscribed()) {
            return subscribe(service, service.getSID(), j);
        }
        Device rootDevice = service.getRootDevice();
        if (rootDevice == null) {
            return false;
        }
        String interfaceAddress = rootDevice.getInterfaceAddress();
        SubscriptionRequest subscriptionRequest = new SubscriptionRequest(this.mCastContext);
        subscriptionRequest.setSubscribeRequest(service, getEventSubCallbackURL(interfaceAddress), j);
        if (service.isService("urn:schemas-upnp-org:service:CustomizedService")) {
            subscriptionRequest.setPrivateService(4);
        }
        SubscriptionResponse subscriptionResponsePost = subscriptionRequest.post();
        if (subscriptionResponsePost.isSuccessful()) {
            service.setSID(subscriptionResponsePost.getSID());
            service.setTimeout(subscriptionResponsePost.getTimeout());
            return true;
        }
        service.clearSID();
        return false;
    }

    public boolean start(String str, int i) throws JSONException {
        boolean z;
        this.mLogger.i("ControlPoint", "_DLNA_SEARCH start begin");
        stop();
        if (!DLNAOptionUtils.isEnableSourceDlnaIpv6(this.mCastContext)) {
            UPnP.setEnable(9);
            this.mLogger.d("ControlPoint", "_DLNA_SEARCH  close ipv6 ");
        }
        int hTTPPort = getHTTPPort();
        HTTPServerList hTTPServerList = getHTTPServerList();
        if (!hTTPServerList.open(hTTPPort)) {
            setHTTPPort(0);
            if (!hTTPServerList.open(getHTTPPort())) {
                this.mLogger.w("ControlPoint", "_DLNA_SEARCH httpserver open port failed");
                trackDlnaBrowseError(null, 22900007, "http server open failed", "");
            }
        }
        hTTPServerList.addRequestListener(this);
        hTTPServerList.start();
        for (int i2 = 0; i2 < hTTPServerList.size(); i2++) {
            HTTPServer hTTPServer = hTTPServerList.getHTTPServer(i2);
            if (hTTPServer != null) {
                String bindAddress = hTTPServer.getBindAddress();
                if (!TextUtils.isEmpty(bindAddress)) {
                    bindAddress = bindAddress.replace("/", "");
                }
                setHttpServerIp(bindAddress);
                setHTTPPort(hTTPServer.getBindPort());
            }
        }
        SSDPNotifySocketList sSDPNotifySocketList = getSSDPNotifySocketList();
        if (!sSDPNotifySocketList.open()) {
            this.mLogger.w("ControlPoint", "_DLNA_SEARCH ssdp notify socket open failed");
            trackDlnaBrowseError(null, 22900009, "ssdp notify socket open failed", "");
            z = false;
        } else {
            z = true;
        }
        sSDPNotifySocketList.setControlPoint(this);
        sSDPNotifySocketList.start();
        int sSDPPort = getSSDPPort();
        SSDPSearchResponseSocketList sSDPSearchResponseSocketList = getSSDPSearchResponseSocketList();
        if (!sSDPSearchResponseSocketList.open(sSDPPort)) {
            setSSDPPort(0);
            if (!sSDPSearchResponseSocketList.open(getSSDPPort())) {
                this.mLogger.i("ControlPoint", "_DLNA_SEARCH ssdp search response socket open failed");
                trackDlnaBrowseError(null, 22900013, "ssdp search response socket open failed", "");
                if (!z) {
                    return false;
                }
            }
        }
        sSDPSearchResponseSocketList.setControlPoint(this);
        sSDPSearchResponseSocketList.start();
        search(str, i);
        Disposer disposer = new Disposer(this);
        setDeviceDisposer(disposer);
        disposer.start();
        if (isNMPRMode()) {
            RenewSubscriber renewSubscriber = new RenewSubscriber(this);
            setRenewSubscriber(renewSubscriber);
            renewSubscriber.start();
        }
        this.mIsStart = true;
        this.mLogger.i("ControlPoint", "_DLNA_SEARCH start end");
        return true;
    }

    public ControlPoint(ContextManager.CastContext castContext, int i, int i2) {
        this(castContext, i, i2, null);
    }

    public int isCurrentDeviceOnline(Device device, int i, int i2) {
        int iIsDeviceOnline = isDeviceOnline(device, true, i, i2);
        if (iIsDeviceOnline != 0) {
            removeDevice(device, false);
            CastLogger castLogger = this.mLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" isCurrentDeviceOnline remove current device is : ");
            sb.append(device);
            castLogger.d("ControlPoint", StringBuilderCache.release(sb));
        }
        return iIsDeviceOnline;
    }

    public boolean subscribe(Service service, String str, long j) {
        SubscriptionRequest subscriptionRequest = new SubscriptionRequest(this.mCastContext);
        subscriptionRequest.setRenewRequest(service, str, j);
        if (service.isService("urn:schemas-upnp-org:service:CustomizedService")) {
            subscriptionRequest.setPrivateService(4);
        }
        SubscriptionResponse subscriptionResponsePost = subscriptionRequest.post();
        if (subscriptionResponsePost.isSuccessful()) {
            service.setSID(subscriptionResponsePost.getSID());
            service.setTimeout(subscriptionResponsePost.getTimeout());
            return true;
        }
        service.clearSID();
        return false;
    }

    public Device addDeviceByIp(String str, int i, String str2) throws IOException {
        this.mLogger.d("ControlPoint", "_DLNA_SEARCH addDeviceByIp");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("http://");
        sb.append(str);
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(i);
        sb.append("/");
        sb.append(str2);
        String strRelease = StringBuilderCache.release(sb);
        try {
            Node node = UPnP.getXMLParser(this.mCastContext).parse(new URL(strRelease), ParserType.DEVICE, true);
            Device device = getDevice(node);
            if (device == null) {
                this.mLogger.i("ControlPoint", "_DLNA_SEARCH addDeviceByIp this device no device node  ");
                return null;
            }
            device.setAddDeviceMode(2);
            device.setLocation(strRelease);
            Device device2 = getDevice(device.getUDN());
            if (device2 != null) {
                performAddDeviceListener(device2);
                return device2;
            }
            addDevice(node);
            performAddDeviceListener(device);
            return device;
        } catch (ParserException e) {
            CastLogger castLogger = this.mLogger;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("_DLNA_SEARCH addDeviceByIp ParserException pe : ");
            sb2.append(e.getLocalizedMessage());
            castLogger.d("ControlPoint", StringBuilderCache.release(sb2));
            return null;
        } catch (MalformedURLException e2) {
            CastLogger castLogger2 = this.mLogger;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("_DLNA_SEARCH addDeviceByIp MalformedURLException me : ");
            sb3.append(e2.getLocalizedMessage());
            castLogger2.d("ControlPoint", StringBuilderCache.release(sb3));
            return null;
        }
    }

    public void performEventListener(String str, long j, String str2, String str3) {
        int size = this.eventListenerList.size();
        for (int i = 0; i < size; i++) {
            ((EventListener) this.eventListenerList.get(i)).eventNotifyReceived(str, j, str2, str3);
        }
    }

    public int isDeviceOnline(Device device, boolean z, int i, int i2) {
        if (device == null) {
            this.mLogger.d("ControlPoint", " isDeviceOnline  device is null");
            return 22700001;
        }
        int dlnaDetectDeviceMode = DLNAOptionUtils.getDlnaDetectDeviceMode(this.mCastContext);
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" isDeviceOnline mode is ");
        sb.append(dlnaDetectDeviceMode);
        castLogger.d("ControlPoint", StringBuilderCache.release(sb));
        if (dlnaDetectDeviceMode != 1) {
            if (dlnaDetectDeviceMode != 2) {
                if (dlnaDetectDeviceMode != 3) {
                    return isRequestLocationSuccess(device, z, i, i2, false);
                }
                Service service = device.getService("urn:schemas-upnp-org:service:AVTransport");
                if (service == null) {
                    this.mLogger.d("ControlPoint", " isDeviceOnline  avtransport is null");
                    return 22700006;
                }
                if (service.isSCPDNodeRequestSuccess()) {
                    this.mLogger.d("ControlPoint", " isDeviceOnline request scpdNode success");
                    return 0;
                }
                this.mLogger.d("ControlPoint", " isDeviceOnline request scpdNode failed");
                return 22700008;
            }
            return isGetTransportStateSuccess(device);
        }
        return isRequestLocationSuccess(device, z, i, i2, true);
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

    public ControlPoint(ContextManager.CastContext castContext, int i, int i2, InetAddress[] inetAddressArr) {
        this.mTimeConsumingDeviceList = new CopyOnWriteArrayList<>();
        this.mCustomizedEventListeners = new ArrayList<>();
        this.mutex = new Mutex();
        this.ssdpPort = 0;
        this.httpPort = 0;
        this.httpServerIp = "";
        this.devNodeList = new NodeList();
        this.devNodeListLock = new ReentrantReadWriteLock();
        this.deviceNotifyListenerList = new ListenerList();
        this.deviceSearchResponseListenerList = new ListenerList();
        this.deviceChangeListenerList = new ListenerList();
        this.searchMx = 3;
        this.eventListenerList = new ListenerList();
        this.eventSubURI = "/evetSub";
        this.userData = null;
        this.mCastContext = castContext;
        this.mLogger = ContextManager.getLogger(castContext);
        this.mMonitor = ContextManager.getMonitor(castContext);
        this.mTeaEventTrack = ContextManager.getTeaEventTrack(castContext);
        this.ssdpNotifySocketList = new SSDPNotifySocketList(this.mCastContext, inetAddressArr);
        this.ssdpSearchResponseSocketList = new SSDPSearchResponseSocketList(inetAddressArr, castContext);
        this.httpServerList = new HTTPServerList(this.mCastContext, HTTPServerType.DLNA_SOURCE);
        setSSDPPort(i);
        setHTTPPort(i2);
        setDeviceDisposer(null);
        setExpiredDeviceMonitoringInterval(60L);
        setRenewSubscriber(null);
        setNMPRMode(false);
        setRenewSubscriber(null);
    }

    private int isRequestLocationSuccess(Device device, boolean z, int i, int i2, boolean z2) throws IOException {
        int iIsRequestLocationSuccess;
        String location = device.getLocation();
        if (TextUtils.isEmpty(location)) {
            this.mLogger.d("ControlPoint", " isRequestLocationSuccess location is null");
            return 22700002;
        }
        try {
            URL url = new URL(location);
            Parser xMLParser = UPnP.getXMLParser(this.mCastContext);
            if (z2) {
                iIsRequestLocationSuccess = xMLParser.isRequestLocationSuccessBySocket(url, z, i, i2);
            } else {
                iIsRequestLocationSuccess = xMLParser.isRequestLocationSuccess(url, z, i, i2);
            }
            CastLogger castLogger = this.mLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" isRequestLocationSuccess is online result is :");
            sb.append(iIsRequestLocationSuccess);
            sb.append(" dev name is : ");
            sb.append(device.getFriendlyName());
            castLogger.d("ControlPoint", StringBuilderCache.release(sb));
            return iIsRequestLocationSuccess;
        } catch (MalformedURLException unused) {
            CastLogger castLogger2 = this.mLogger;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" isRequestLocationSuccess dev offline name is : ");
            sb2.append(device.getFriendlyName());
            sb2.append("location is : ");
            sb2.append(location);
            castLogger2.d("ControlPoint", StringBuilderCache.release(sb2));
            return 22700003;
        }
    }
}
