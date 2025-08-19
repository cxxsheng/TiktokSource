package com.byted.cast.linkcommon.cybergarage.upnp;

import android.text.TextUtils;
import androidx.core.view.ViewCompat;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.Logger;
import com.byted.cast.common.Utils;
import com.byted.cast.common.utils.DLNAOptionUtils;
import com.byted.cast.linkcommon.cybergarage.cast.CastSSDPPacket;
import com.byted.cast.linkcommon.cybergarage.http.HTTP;
import com.byted.cast.linkcommon.cybergarage.http.HTTPRequest;
import com.byted.cast.linkcommon.cybergarage.http.HTTPRequestListener;
import com.byted.cast.linkcommon.cybergarage.http.HTTPResponse;
import com.byted.cast.linkcommon.cybergarage.http.HTTPServerList;
import com.byted.cast.linkcommon.cybergarage.net.HostInterface;
import com.byted.cast.linkcommon.cybergarage.soap.SOAPResponse;
import com.byted.cast.linkcommon.cybergarage.upnp.control.ActionListener;
import com.byted.cast.linkcommon.cybergarage.upnp.control.ActionRequest;
import com.byted.cast.linkcommon.cybergarage.upnp.control.ActionResponse;
import com.byted.cast.linkcommon.cybergarage.upnp.control.ControlRequest;
import com.byted.cast.linkcommon.cybergarage.upnp.control.CustomizedSubscriberListener;
import com.byted.cast.linkcommon.cybergarage.upnp.control.QueryListener;
import com.byted.cast.linkcommon.cybergarage.upnp.control.QueryRequest;
import com.byted.cast.linkcommon.cybergarage.upnp.device.Advertiser;
import com.byted.cast.linkcommon.cybergarage.upnp.device.InvalidDescriptionException;
import com.byted.cast.linkcommon.cybergarage.upnp.device.PresentationListener;
import com.byted.cast.linkcommon.cybergarage.upnp.device.ST;
import com.byted.cast.linkcommon.cybergarage.upnp.device.SearchListener;
import com.byted.cast.linkcommon.cybergarage.upnp.event.Subscriber;
import com.byted.cast.linkcommon.cybergarage.upnp.event.Subscription;
import com.byted.cast.linkcommon.cybergarage.upnp.event.SubscriptionRequest;
import com.byted.cast.linkcommon.cybergarage.upnp.event.SubscriptionResponse;
import com.byted.cast.linkcommon.cybergarage.upnp.ssdp.SSDPNotifyRequest;
import com.byted.cast.linkcommon.cybergarage.upnp.ssdp.SSDPNotifySocket;
import com.byted.cast.linkcommon.cybergarage.upnp.ssdp.SSDPPacket;
import com.byted.cast.linkcommon.cybergarage.upnp.ssdp.SSDPSearchResponse;
import com.byted.cast.linkcommon.cybergarage.upnp.ssdp.SSDPSearchResponseSocket;
import com.byted.cast.linkcommon.cybergarage.upnp.ssdp.SSDPSearchSocketList;
import com.byted.cast.linkcommon.cybergarage.upnp.xml.DeviceData;
import com.byted.cast.linkcommon.cybergarage.util.Debug;
import com.byted.cast.linkcommon.cybergarage.util.Mutex;
import com.byted.cast.linkcommon.cybergarage.util.TimerUtil;
import com.byted.cast.linkcommon.cybergarage.xml.Node;
import com.byted.cast.linkcommon.cybergarage.xml.ParserException;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.InetAddress;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes43.dex */
public class Device implements HTTPRequestListener, SearchListener {
    public static Calendar cal;
    public String appId;
    public String appName;
    public String appVersion;
    public String applicationUrl;
    public long bitmap;
    public int bootId;
    public ContextManager.CastContext castContext;
    public String cryptoUniqueKey;
    public String data;
    public String devUUID;
    public String deviceBrand;
    public String deviceId;
    public String deviceModel;
    public Node deviceNode;
    public HashMap<String, byte[]> iconBytesMap;
    public boolean isGetDeviceSuccess;
    public boolean isSupportSubscriber;
    public int mAddDeviceMode;
    public CustomizedSubscriberListener mCustomizedSubscriberListener;
    public boolean mIsDeviceStart;
    public CastLogger mLogger;
    public Mutex mutex;
    public String name;
    public String osVersion;
    public String platform;
    public PresentationListener presentationListener;
    public Node rootNode;
    public String sessionId;
    public Object userData;
    public String userId;
    public String version;
    public boolean wirelessMode;

    public static String com_byted_cast_linkcommon_cybergarage_upnp_Device_1541448860_java_net_InetAddress_getHostAddress(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(1541448860);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String hostAddress = inetAddress.getHostAddress();
        heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, hostAddress, extraInfo, true);
        return hostAddress;
    }

    public static String com_byted_cast_linkcommon_cybergarage_upnp_Device_816611699_java_net_InetAddress_getHostAddress(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(816611699);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String hostAddress = inetAddress.getHostAddress();
        heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, hostAddress, extraInfo, true);
        return hostAddress;
    }

    @Override // com.byted.cast.linkcommon.cybergarage.upnp.device.SearchListener
    public final /* synthetic */ void bdlinkDeviceSearchReceived(CastSSDPPacket castSSDPPacket) {
        SearchListener.CC.$default$bdlinkDeviceSearchReceived(this, castSSDPPacket);
    }

    public int getAddDeviceMode() {
        return this.mAddDeviceMode;
    }

    public String getApplicationUrl() {
        return this.applicationUrl;
    }

    public int getBootId() {
        return this.bootId;
    }

    public String getData() {
        return this.data;
    }

    public Node getDeviceNode() {
        return this.deviceNode;
    }

    public PresentationListener getPresentationListener() {
        return this.presentationListener;
    }

    public String getUUID() {
        return this.devUUID;
    }

    public Object getUserData() {
        return this.userData;
    }

    public boolean isDeviceStart() {
        return this.mIsDeviceStart;
    }

    public boolean isSupportSubscriber() {
        return this.isSupportSubscriber;
    }

    public boolean isWirelessMode() {
        return this.wirelessMode;
    }

    public void updateConfigId() {
        updateConfigId(this);
    }

    public Device() {
        this(null, null);
    }

    private String getNotifyDeviceTypeNT() {
        return getDeviceType();
    }

    public static final void notifyWait() throws InterruptedException {
        TimerUtil.waitRandom(300);
    }

    private void updateBootId() {
        this.bootId = UPnP.createBootId();
    }

    public String getST() {
        return getDeviceType();
    }

    public boolean hasPresentationListener() {
        if (this.presentationListener != null) {
            return true;
        }
        return false;
    }

    public void lock() {
        this.mutex.lock();
    }

    public boolean stop() {
        return stop(true);
    }

    public void unlock() {
        this.mutex.unlock();
    }

    static {
        UPnP.initialize();
        cal = Calendar.getInstance();
    }

    private Advertiser getAdvertiser() {
        return getDeviceData().getAdvertiser();
    }

    private String getDescriptionURI() {
        return getDeviceData().getDescriptionURI();
    }

    private String getNotifyDeviceNT() {
        if (!isRootDevice()) {
            return getUDN();
        }
        return "upnp:rootdevice";
    }

    private SSDPSearchSocketList getSSDPSearchSocketList() {
        return getDeviceData().getSSDPSearchSocketList();
    }

    public int getConfigId() {
        Node deviceNode = getDeviceNode();
        if (deviceNode == null) {
            return 0;
        }
        return deviceNode.getAttributeIntegerValue("configId");
    }

    public String getDLNAVersion() {
        return getDeviceNode().getNodeValue("bddlnaVersion");
    }

    public File getDescriptionFile() {
        return getDeviceData().getDescriptionFile();
    }

    public String getDeviceType() {
        return getDeviceNode().getNodeValue("deviceType");
    }

    public long getElapsedTime() {
        return (System.currentTimeMillis() - getTimeStamp()) / 1000;
    }

    public String getFriendlyName() {
        return getDeviceNode().getNodeValue("friendlyName");
    }

    public InetAddress[] getHTTPBindAddress() {
        return getDeviceData().getHTTPBindAddress();
    }

    public int getHTTPPort() {
        return getDeviceData().getHTTPPort();
    }

    public HTTPServerList getHTTPServerList() {
        return getDeviceData().getHTTPServerList();
    }

    public String getInterfaceAddress() {
        SSDPPacket sSDPPacket = getSSDPPacket();
        if (sSDPPacket == null) {
            return "";
        }
        return sSDPPacket.getLocalAddress();
    }

    public String getManufacture() {
        return getDeviceNode().getNodeValue("manufacturer");
    }

    public String getManufactureURL() {
        return getDeviceNode().getNodeValue("manufacturerURL");
    }

    public String getModelDescription() {
        return getDeviceNode().getNodeValue("modelDescription");
    }

    public String getModelName() {
        return getDeviceNode().getNodeValue("modelName");
    }

    public String getModelNumber() {
        return getDeviceNode().getNodeValue("modelNumber");
    }

    public String getModelURL() {
        return getDeviceNode().getNodeValue("modelURL");
    }

    public String getMulticastIPv4Address() {
        return getDeviceData().getMulticastIPv4Address();
    }

    public String getMulticastIPv6Address() {
        return getDeviceData().getMulticastIPv6Address();
    }

    public String getPresentationURL() {
        return getDeviceNode().getNodeValue("presentationURL");
    }

    public Node getRootNode() {
        Node node = this.rootNode;
        if (node != null) {
            return node;
        }
        Node node2 = this.deviceNode;
        if (node2 == null) {
            return null;
        }
        return node2.getRootNode();
    }

    public int getSSDPAnnounceCount() {
        if (!isNMPRMode() || !isWirelessMode()) {
            return 1;
        }
        return 4;
    }

    public InetAddress[] getSSDPBindAddress() {
        return getDeviceData().getSSDPBindAddress();
    }

    public String getSSDPIPv4MulticastAddress() {
        return getDeviceData().getMulticastIPv4Address();
    }

    public String getSSDPIPv6MulticastAddress() {
        return getDeviceData().getMulticastIPv6Address();
    }

    public int getSSDPPort() {
        return getDeviceData().getSSDPPort();
    }

    public String getSerialNumber() {
        return getDeviceNode().getNodeValue("serialNumber");
    }

    public long getTimeStamp() {
        SSDPPacket sSDPPacket = getSSDPPacket();
        if (sSDPPacket != null) {
            return sSDPPacket.getTimeStamp();
        }
        return 0L;
    }

    public String getUDN() {
        return getDeviceNode().getNodeValue("UDN");
    }

    public String getUPC() {
        return getDeviceNode().getNodeValue("UPC");
    }

    public boolean hasUDN() {
        String udn = getUDN();
        if (udn != null && udn.length() > 0) {
            return true;
        }
        return false;
    }

    public boolean isRunning() {
        if (getAdvertiser() != null) {
            return true;
        }
        return false;
    }

    public boolean removePresentationURL() {
        return getDeviceNode().removeNode("presentationURL");
    }

    private DeviceData getDeviceData() {
        Node deviceNode = getDeviceNode();
        DeviceData deviceData = (DeviceData) deviceNode.getUserData();
        if (deviceData == null) {
            DeviceData deviceData2 = new DeviceData(this.castContext);
            deviceNode.setUserData(deviceData2);
            deviceData2.setNode(deviceNode);
            return deviceData2;
        }
        return deviceData;
    }

    private String getNotifyDeviceTypeUSN() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getUDN());
        sb.append("::");
        sb.append(getDeviceType());
        return StringBuilderCache.release(sb);
    }

    private String getServer() {
        if (getSSDPPacket() != null) {
            return getSSDPPacket().getServer();
        }
        return "";
    }

    private boolean initializeLoadedDescription() throws InterruptedException {
        setDescriptionURI("/description.xml");
        setLeaseTime(1800);
        setHTTPPort(4004);
        if (!hasUDN()) {
            updateUDN();
            return true;
        }
        return true;
    }

    private void updateUDN() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uuid:");
        sb.append(getUUID());
        setUDN(StringBuilderCache.release(sb));
    }

    public String getBdleServiceId() {
        if (getSSDPPacket() != null) {
            return getSSDPPacket().getBdleServiceId();
        }
        return "";
    }

    public String getDescriptionFilePath() {
        File descriptionFile = getDescriptionFile();
        if (descriptionFile == null) {
            return "";
        }
        return descriptionFile.getAbsoluteFile().getParent();
    }

    public int getLeCustomizedRemotePort() {
        if (getSSDPPacket() != null) {
            return getSSDPPacket().getLeCustomizedPort();
        }
        return 0;
    }

    public int getLeaseTime() {
        SSDPPacket sSDPPacket = getSSDPPacket();
        if (sSDPPacket != null) {
            return sSDPPacket.getLeaseTime();
        }
        return getDeviceData().getLeaseTime();
    }

    public String getLocation() {
        SSDPPacket sSDPPacket = getSSDPPacket();
        if (sSDPPacket != null) {
            return sSDPPacket.getLocation();
        }
        return getDeviceData().getLocation();
    }

    public Device getParentDevice() {
        if (isRootDevice()) {
            return null;
        }
        return new Device(getDeviceNode().getParentNode().getParentNode());
    }

    public Device getRootDevice() {
        Node node;
        Node rootNode = getRootNode();
        if (rootNode == null || (node = rootNode.getNode("device")) == null) {
            return null;
        }
        return new Device(rootNode, node);
    }

    public SSDPPacket getSSDPPacket() {
        if (!isRootDevice()) {
            return null;
        }
        return getDeviceData().getSSDPPacket();
    }

    public String getURLBase() {
        if (isRootDevice()) {
            return getRootNode().getNodeValue("URLBase");
        }
        return "";
    }

    public boolean isBdLeDevice() {
        if (getSSDPPacket() != null) {
            return getSSDPPacket().isBdLeDevice();
        }
        return false;
    }

    public boolean isExpired() {
        if (getLeaseTime() + 60 < getElapsedTime()) {
            return true;
        }
        return false;
    }

    public boolean isNMPRMode() {
        Node deviceNode = getDeviceNode();
        if (deviceNode == null || deviceNode.getNode("INMPR03") == null) {
            return false;
        }
        return true;
    }

    public boolean isRootDevice() {
        return getRootNode().getNode("device").getNodeValue("UDN").equals(getUDN());
    }

    private String getLocationSuffix() {
        String location = getLocation();
        if (TextUtils.isEmpty(location)) {
            return "";
        }
        try {
            return new URL(location).getPath();
        } catch (MalformedURLException unused) {
            this.mLogger.d("cybergarageDevice", " getLocationSuffix MalformedURLException");
            return "";
        }
    }

    private String getNotifyDeviceUSN() {
        if (!isRootDevice()) {
            return getUDN();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getUDN());
        sb.append("::");
        sb.append("upnp:rootdevice");
        return StringBuilderCache.release(sb);
    }

    public DeviceList getDeviceList() {
        DeviceList deviceList = new DeviceList();
        Node node = getDeviceNode().getNode("deviceList");
        if (node == null) {
            return deviceList;
        }
        int nNodes = node.getNNodes();
        for (int i = 0; i < nNodes; i++) {
            Node node2 = node.getNode(i);
            if (isDeviceNode(node2)) {
                deviceList.add(new Device(node2));
            }
        }
        return deviceList;
    }

    public String getRemoteAddress() {
        String location = getLocation();
        if (!TextUtils.isEmpty(location)) {
            try {
                return new URL(location).getHost();
            } catch (MalformedURLException e) {
                e.printStackTrace();
            }
        }
        if (getSSDPPacket() != null) {
            return getSSDPPacket().getRemoteAddress();
        }
        return "";
    }

    public int getRemotePort() {
        String location = getLocation();
        if (!TextUtils.isEmpty(location)) {
            try {
                return new URL(location).getPort();
            } catch (MalformedURLException e) {
                e.printStackTrace();
            }
        }
        if (getSSDPPacket() != null) {
            return getSSDPPacket().getRemotePort();
        }
        return 0;
    }

    public ServiceList getServiceList() {
        ServiceList serviceList = new ServiceList();
        Node node = getDeviceNode().getNode("serviceList");
        if (node == null) {
            return serviceList;
        }
        int nNodes = node.getNNodes();
        for (int i = 0; i < nNodes; i++) {
            Node node2 = node.getNode(i);
            if (Service.isServiceNode(node2)) {
                serviceList.add(new Service(this.castContext, node2));
            }
        }
        return serviceList;
    }

    public Icon getSmallestIcon() {
        IconList iconList = getIconList();
        int size = iconList.size();
        Icon icon = null;
        for (int i = 0; i < size; i++) {
            Icon icon2 = iconList.getIcon(i);
            if (icon == null || icon2.getWidth() < icon.getWidth()) {
                icon = icon2;
            }
        }
        return icon;
    }

    private String getLinuxVersion() {
        String server;
        if (getSSDPPacket() == null) {
            server = "";
        } else {
            server = getSSDPPacket().getServer();
        }
        if (!TextUtils.isEmpty(server)) {
            for (String str : server.split("\\s+")) {
                if (str.toLowerCase(Locale.ROOT).contains("linux")) {
                    return str.substring(str.indexOf("/") + 1);
                }
            }
        }
        return "";
    }

    public void announce() throws InterruptedException {
        String[] strArr;
        notifyWait();
        InetAddress[] hTTPBindAddress = getHTTPBindAddress();
        if (hTTPBindAddress != null) {
            strArr = new String[hTTPBindAddress.length];
            for (int i = 0; i < hTTPBindAddress.length; i++) {
                strArr[i] = com_byted_cast_linkcommon_cybergarage_upnp_Device_1541448860_java_net_InetAddress_getHostAddress(hTTPBindAddress[i]);
            }
        } else {
            int nHostAddresses = HostInterface.getNHostAddresses();
            strArr = new String[nHostAddresses];
            for (int i2 = 0; i2 < nHostAddresses; i2++) {
                strArr[i2] = HostInterface.getHostAddress(i2);
            }
        }
        for (int i3 = 0; i3 < strArr.length; i3++) {
            String str = strArr[i3];
            if (str != null && str.length() != 0) {
                int sSDPAnnounceCount = getSSDPAnnounceCount();
                for (int i4 = 0; i4 < sSDPAnnounceCount; i4++) {
                    announce(strArr[i3]);
                }
            }
        }
    }

    public void byebye() {
        String[] strArr;
        InetAddress[] hTTPBindAddress = getHTTPBindAddress();
        if (hTTPBindAddress != null) {
            strArr = new String[hTTPBindAddress.length];
            for (int i = 0; i < hTTPBindAddress.length; i++) {
                InetAddress inetAddress = hTTPBindAddress[i];
                if (inetAddress != null) {
                    strArr[i] = com_byted_cast_linkcommon_cybergarage_upnp_Device_816611699_java_net_InetAddress_getHostAddress(inetAddress);
                }
            }
        } else {
            int nHostAddresses = HostInterface.getNHostAddresses();
            strArr = new String[nHostAddresses];
            for (int i2 = 0; i2 < nHostAddresses; i2++) {
                strArr[i2] = HostInterface.getHostAddress(i2);
            }
        }
        for (int i3 = 0; i3 < strArr.length; i3++) {
            String str = strArr[i3];
            if (str != null && str.length() > 0) {
                int sSDPAnnounceCount = getSSDPAnnounceCount();
                for (int i4 = 0; i4 < sSDPAnnounceCount; i4++) {
                    byebye(strArr[i3]);
                }
            }
        }
    }

    public IconList getIconList() {
        IconList iconList = new IconList();
        Node node = getDeviceNode().getNode("iconList");
        if (node == null) {
            return iconList;
        }
        int nNodes = node.getNNodes();
        for (int i = 0; i < nNodes; i++) {
            Node node2 = node.getNode(i);
            if (Icon.isIconNode(node2)) {
                Icon icon = new Icon(node2);
                if (icon.hasURL()) {
                    byte[] bArr = this.iconBytesMap.get(icon.getURL());
                    if (bArr != null) {
                        icon.setBytes(bArr);
                    }
                }
                iconList.add(icon);
            }
        }
        return iconList;
    }

    public String getServiceTypeAndId() {
        StringBuilder sb = new StringBuilder("ServiceListInfo:");
        ServiceList serviceList = getServiceList();
        int size = serviceList.size();
        for (int i = 0; i < size; i++) {
            Service service = serviceList.getService(i);
            if (service != null) {
                sb.append("[serviceType = ");
                sb.append(service.getServiceType());
                sb.append(", serviceId = ");
                sb.append(service.getServiceID());
                sb.append("]");
            }
        }
        DeviceList deviceList = getDeviceList();
        int size2 = deviceList.size();
        for (int i2 = 0; i2 < size2; i2++) {
            Device device = deviceList.getDevice(i2);
            if (device != null) {
                sb.append(device.getServiceTypeAndId());
            }
        }
        return sb.toString();
    }

    public boolean start() throws InterruptedException {
        if (DLNAOptionUtils.isOpenDlnaLowPerformanceMode()) {
            InetAddress[] hostAddress = HostInterface.getHostAddress();
            if (hostAddress.length > 0) {
                setHTTPBindAddress(hostAddress);
                setSSDPBindAddress(hostAddress);
            }
        }
        stop(true);
        int hTTPPort = getHTTPPort();
        HTTPServerList hTTPServerList = getHTTPServerList();
        if (!hTTPServerList.open(hTTPPort, false)) {
            setHTTPPort(0);
            if (!hTTPServerList.open(0, true)) {
                return false;
            }
        }
        hTTPServerList.addRequestListener(this);
        hTTPServerList.start();
        SSDPSearchSocketList sSDPSearchSocketList = getSSDPSearchSocketList();
        if (!sSDPSearchSocketList.open()) {
            return false;
        }
        sSDPSearchSocketList.addSearchListener(this);
        sSDPSearchSocketList.start();
        updateBootId();
        updateConfigId();
        this.mIsDeviceStart = true;
        announce();
        Advertiser advertiser = new Advertiser(this, this.castContext);
        setAdvertiser(advertiser);
        advertiser.start();
        this.mLogger.d("cybergarageDevice", "start success");
        return true;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Device{rootNode=");
        sb.append(this.rootNode);
        sb.append(", deviceNode=");
        sb.append(this.deviceNode);
        sb.append(", mutex=");
        sb.append(this.mutex);
        sb.append(", wirelessMode=");
        sb.append(this.wirelessMode);
        sb.append(", devUUID='");
        sb.append(this.devUUID);
        sb.append('\'');
        sb.append(", bootId=");
        sb.append(this.bootId);
        sb.append(", presentationListener=");
        sb.append(this.presentationListener);
        sb.append(", iconBytesMap=");
        sb.append(this.iconBytesMap);
        sb.append(", userData=");
        sb.append(this.userData);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public Map<String, String> getDeviceMap() {
        HashMap map = new HashMap();
        map.put("dlna_manufacture", getManufacture());
        map.put("manufacturer_url", getManufactureURL());
        map.put("friendly_name", getFriendlyName());
        map.put("model_name", getModelName());
        map.put("model_url", getModelURL());
        map.put("location", getLocation());
        map.put("url_base", getURLBase());
        map.put("device_type", getDeviceType());
        map.put("linux_version", getLinuxVersion());
        map.put("dlna_server", getServer());
        map.put("dlna_ip", getRemoteAddress());
        map.put("dlna_port", String.valueOf(getRemotePort()));
        map.put("dlna_location_suffix", getLocationSuffix());
        map.put("dlna_add_cache", String.valueOf(getAddDeviceMode()));
        map.put("platform", this.platform);
        map.put("version", this.version);
        map.put("osVersion", this.osVersion);
        map.put("deviceModel", this.deviceModel);
        map.put("deviceBrand", this.deviceBrand);
        map.put("appName", this.appName);
        map.put("appVersion", this.appVersion);
        map.put("deviceId", this.deviceId);
        map.put("serviceId", getBdleServiceId());
        return map;
    }

    private void setUUID(String str) {
        this.devUUID = str;
    }

    @Override // com.byted.cast.linkcommon.cybergarage.upnp.device.SearchListener
    public void deviceSearchReceived(SSDPPacket sSDPPacket) throws InterruptedException {
        deviceSearchResponse(sSDPPacket);
    }

    public void setAddDeviceMode(int i) {
        this.mAddDeviceMode = i;
    }

    public void setApplicationUrl(String str) {
        this.applicationUrl = str;
    }

    public void setCustomizedSubscriberListener(CustomizedSubscriberListener customizedSubscriberListener) {
        this.mCustomizedSubscriberListener = customizedSubscriberListener;
    }

    public void setData(String str) {
        this.data = str;
    }

    public void setDeviceNode(Node node) {
        this.deviceNode = node;
    }

    public void setRootNode(Node node) {
        this.rootNode = node;
    }

    public void setSupportSubscriber(boolean z) {
        this.isSupportSubscriber = z;
    }

    public void setUserData(Object obj) {
        this.userData = obj;
    }

    public void setWirelessMode(boolean z) {
        this.wirelessMode = z;
    }

    private void setAdvertiser(Advertiser advertiser) {
        getDeviceData().setAdvertiser(advertiser);
    }

    private void setDescriptionFile(File file) {
        getDeviceData().setDescriptionFile(file);
    }

    private void setDescriptionURI(String str) {
        getDeviceData().setDescriptionURI(str);
    }

    public void getSSDPIPv4MulticastAddress(String str) {
        getDeviceData().setMulticastIPv4Address(str);
    }

    public void getSSDPIPv6MulticastAddress(String str) {
        getDeviceData().setMulticastIPv6Address(str);
    }

    public StateVariable getStateVariable(String str) {
        return getStateVariable(null, str);
    }

    public void setHTTPBindAddress(InetAddress[] inetAddressArr) {
        getDeviceData().setHTTPBindAddress(inetAddressArr);
    }

    public void setHTTPPort(int i) {
        getDeviceData().setHTTPPort(i);
    }

    public void setLocation(String str) {
        getDeviceData().setLocation(str);
    }

    public void setMulticastIPv4Address(String str) {
        getDeviceData().setMulticastIPv4Address(str);
    }

    public void setMulticastIPv6Address(String str) {
        getDeviceData().setMulticastIPv6Address(str);
    }

    public void setSSDPBindAddress(InetAddress[] inetAddressArr) {
        getDeviceData().setSSDPBindAddress(inetAddressArr);
    }

    public void setSSDPPacket(SSDPPacket sSDPPacket) {
        getDeviceData().setSSDPPacket(sSDPPacket);
    }

    public void setSSDPPort(int i) {
        getDeviceData().setSSDPPort(i);
    }

    public Device(Node node) {
        this(null, node);
    }

    private void invalidActionControlRecieved(ControlRequest controlRequest) {
        ActionResponse actionResponse = new ActionResponse(this.castContext);
        actionResponse.setFaultResponse(401);
        controlRequest.post(actionResponse);
    }

    private void invalidArgumentsControlRecieved(ControlRequest controlRequest) {
        ActionResponse actionResponse = new ActionResponse(this.castContext);
        actionResponse.setFaultResponse(402);
        controlRequest.post(actionResponse);
    }

    private boolean isDescriptionURI(String str) {
        String descriptionURI = getDescriptionURI();
        if (str != null && descriptionURI != null) {
            return descriptionURI.equals(str);
        }
        return false;
    }

    public static boolean isDeviceNode(Node node) {
        return "device".equals(node.getName());
    }

    private void soapBadActionRecieved(HTTPRequest hTTPRequest) {
        SOAPResponse sOAPResponse = new SOAPResponse(this.castContext);
        sOAPResponse.setStatusCode(400);
        hTTPRequest.post(sOAPResponse);
    }

    private void updateURLBase(String str) {
        setURLBase(HostInterface.getHostURL(str, getHTTPPort(), ""));
    }

    public String getLocationURL(String str) {
        return HostInterface.getHostURL(str, getHTTPPort(), getDescriptionURI());
    }

    public boolean isDeviceType(String str) {
        if (str == null) {
            return false;
        }
        return str.equals(getDeviceType());
    }

    public void setDLNAVersion(String str) {
        getDeviceNode().setNode("bddlnaVersion", str);
    }

    public void setDeviceType(String str) {
        getDeviceNode().setNode("deviceType", str);
    }

    public void setFriendlyName(String str) {
        getDeviceNode().setNode("friendlyName", str);
    }

    public void setManufacture(String str) {
        getDeviceNode().setNode("manufacturer", str);
    }

    public void setManufactureURL(String str) {
        getDeviceNode().setNode("manufacturerURL", str);
    }

    public void setModelDescription(String str) {
        getDeviceNode().setNode("modelDescription", str);
    }

    public void setModelName(String str) {
        getDeviceNode().setNode("modelName", str);
    }

    public void setModelNumber(String str) {
        getDeviceNode().setNode("modelNumber", str);
    }

    public void setModelURL(String str) {
        getDeviceNode().setNode("modelURL", str);
    }

    public void setPresentationListener(PresentationListener presentationListener) {
        this.presentationListener = presentationListener;
        if (presentationListener != null) {
            setPresentationURL("/presentation");
        } else {
            removePresentationURL();
        }
    }

    public void setPresentationURL(String str) {
        getDeviceNode().setNode("presentationURL", str);
    }

    public void setSerialNumber(String str) {
        getDeviceNode().setNode("serialNumber", str);
    }

    public void setUPC(String str) {
        getDeviceNode().setNode("UPC", str);
    }

    public Device(File file) throws InvalidDescriptionException {
        this(null, null);
        loadDescription(file);
    }

    private boolean isPresentationRequest(HTTPRequest hTTPRequest) {
        String uri;
        String presentationURL;
        if (!hTTPRequest.isGetRequest() || (uri = hTTPRequest.getURI()) == null || (presentationURL = getPresentationURL()) == null) {
            return false;
        }
        return uri.startsWith(presentationURL);
    }

    private void soapActionRecieved(HTTPRequest hTTPRequest) throws JSONException {
        Service serviceByControlURL = getServiceByControlURL(hTTPRequest.getURI());
        if (serviceByControlURL != null) {
            deviceControlRequestRecieved(new ActionRequest(this.castContext, hTTPRequest), serviceByControlURL);
        } else {
            soapBadActionRecieved(hTTPRequest);
        }
    }

    public void addService(Service service) {
        Node node = getDeviceNode().getNode("serviceList");
        if (node == null) {
            node = new Node("serviceList");
            getDeviceNode().addNode(node);
        }
        node.addNode(service.getServiceNode());
    }

    public String getAbsoluteURL(String str) {
        String uRLBase;
        String location;
        Device rootDevice = getRootDevice();
        if (rootDevice != null) {
            uRLBase = rootDevice.getURLBase();
            location = rootDevice.getLocation();
        } else {
            uRLBase = null;
            location = null;
        }
        return getAbsoluteURL(str, uRLBase, location);
    }

    public String getDeviceValue(String str) {
        Node node;
        if (getDeviceNode() == null || (node = getDeviceNode().getNode(str)) == null) {
            return "";
        }
        return node.toString();
    }

    public Icon getIcon(int i) {
        IconList iconList = getIconList();
        if (i < 0 && iconList.size() - 1 < i) {
            return null;
        }
        return iconList.getIcon(i);
    }

    public String getRootValue(String str) {
        Node node;
        if (getRootNode() == null || (node = getRootNode().getNode(str)) == null) {
            return "";
        }
        return node.toString();
    }

    public boolean isIconBytesURI(String str) {
        if (this.iconBytesMap.get(str) == null) {
            Icon iconByURI = getIconByURI(str);
            if (iconByURI != null) {
                return iconByURI.hasBytes();
            }
            return false;
        }
        return true;
    }

    public String retryGetAbsoluteURL(String str) {
        String location;
        Device rootDevice = getRootDevice();
        if (rootDevice != null) {
            location = rootDevice.getLocation();
        } else {
            location = null;
        }
        return retryGetAbsoluteURL(str, location);
    }

    public void setLeaseTime(int i) throws InterruptedException {
        getDeviceData().setLeaseTime(i);
        Advertiser advertiser = getAdvertiser();
        if (advertiser != null) {
            announce();
            advertiser.restart();
        }
    }

    public void setNMPRMode(boolean z) {
        Node deviceNode = getDeviceNode();
        if (deviceNode == null) {
            return;
        }
        if (z) {
            deviceNode.setNode("INMPR03", "1.0");
            deviceNode.removeNode("URLBase");
        } else {
            deviceNode.removeNode("INMPR03");
        }
    }

    public void setUDN(String str) {
        Node deviceNode = getDeviceNode();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uuid:");
        sb.append(str);
        deviceNode.setNode("UDN", StringBuilderCache.release(sb));
    }

    public Device(InputStream inputStream) throws InvalidDescriptionException {
        this(null, null);
        loadDescription(inputStream);
    }

    private void httpPostRequestRecieved(HTTPRequest hTTPRequest) throws JSONException {
        if (hTTPRequest.isSOAPAction()) {
            soapActionRecieved(hTTPRequest);
            return;
        }
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" httpPostRequestRecieved return bad , httpReq is : ");
        sb.append(hTTPRequest);
        castLogger.d("cybergarageDevice", StringBuilderCache.release(sb));
        hTTPRequest.returnBadRequest();
    }

    private void setURLBase(String str) {
        if (isRootDevice()) {
            Node node = getRootNode().getNode("URLBase");
            if (node != null) {
                node.setValue(str);
                return;
            }
            Node node2 = new Node("URLBase");
            node2.setValue(str);
            getRootNode().hasNodes();
            getRootNode().insertNode(node2, 1);
        }
    }

    private boolean stop(boolean z) {
        this.mIsDeviceStart = false;
        if (z) {
            byebye();
        }
        HTTPServerList hTTPServerList = getHTTPServerList();
        hTTPServerList.stop();
        hTTPServerList.close();
        hTTPServerList.clear();
        SSDPSearchSocketList sSDPSearchSocketList = getSSDPSearchSocketList();
        sSDPSearchSocketList.stop();
        sSDPSearchSocketList.close();
        sSDPSearchSocketList.clear();
        Advertiser advertiser = getAdvertiser();
        if (advertiser != null) {
            advertiser.stop();
            setAdvertiser(null);
        }
        this.mLogger.d("cybergarageDevice", "stop success");
        return true;
    }

    public Device getDevice(String str) {
        DeviceList deviceList = getDeviceList();
        int size = deviceList.size();
        for (int i = 0; i < size; i++) {
            Device device = deviceList.getDevice(i);
            if (device.isDevice(str)) {
                return device;
            }
            Device device2 = device.getDevice(str);
            if (device2 != null) {
                return device2;
            }
        }
        return null;
    }

    public Device getDeviceByDescriptionURI(String str) {
        DeviceList deviceList = getDeviceList();
        int size = deviceList.size();
        for (int i = 0; i < size; i++) {
            Device device = deviceList.getDevice(i);
            if (device.isDescriptionURI(str)) {
                return device;
            }
            Device deviceByDescriptionURI = device.getDeviceByDescriptionURI(str);
            if (deviceByDescriptionURI != null) {
                return deviceByDescriptionURI;
            }
        }
        return null;
    }

    public Icon getIconByURI(String str) {
        IconList iconList = getIconList();
        if (iconList.size() <= 0) {
            return null;
        }
        int size = iconList.size();
        for (int i = 0; i < size; i++) {
            Icon icon = iconList.getIcon(i);
            if (icon.isURL(str)) {
                return icon;
            }
        }
        return null;
    }

    public Service getService(String str) {
        ServiceList serviceList = getServiceList();
        int size = serviceList.size();
        for (int i = 0; i < size; i++) {
            Service service = serviceList.getService(i);
            if (service.isService(str)) {
                return service;
            }
        }
        DeviceList deviceList = getDeviceList();
        int size2 = deviceList.size();
        for (int i2 = 0; i2 < size2; i2++) {
            Service service2 = deviceList.getDevice(i2).getService(str);
            if (service2 != null) {
                return service2;
            }
        }
        return null;
    }

    public Service getServiceByControlURL(String str) {
        ServiceList serviceList = getServiceList();
        int size = serviceList.size();
        for (int i = 0; i < size; i++) {
            Service service = serviceList.getService(i);
            if (service.isControlURL(str)) {
                return service;
            }
        }
        DeviceList deviceList = getDeviceList();
        int size2 = deviceList.size();
        for (int i2 = 0; i2 < size2; i2++) {
            Service serviceByControlURL = deviceList.getDevice(i2).getServiceByControlURL(str);
            if (serviceByControlURL != null) {
                return serviceByControlURL;
            }
        }
        return null;
    }

    public Service getServiceByEventSubURL(String str) {
        ServiceList serviceList = getServiceList();
        int size = serviceList.size();
        for (int i = 0; i < size; i++) {
            Service service = serviceList.getService(i);
            if (service.isEventSubURL(str)) {
                return service;
            }
        }
        DeviceList deviceList = getDeviceList();
        int size2 = deviceList.size();
        for (int i2 = 0; i2 < size2; i2++) {
            Service serviceByEventSubURL = deviceList.getDevice(i2).getServiceByEventSubURL(str);
            if (serviceByEventSubURL != null) {
                return serviceByEventSubURL;
            }
        }
        return null;
    }

    public Service getServiceBySCPDURL(String str) {
        ServiceList serviceList = getServiceList();
        int size = serviceList.size();
        for (int i = 0; i < size; i++) {
            Service service = serviceList.getService(i);
            if (service.isSCPDURL(str)) {
                return service;
            }
        }
        DeviceList deviceList = getDeviceList();
        int size2 = deviceList.size();
        for (int i2 = 0; i2 < size2; i2++) {
            Service serviceBySCPDURL = deviceList.getDevice(i2).getServiceBySCPDURL(str);
            if (serviceBySCPDURL != null) {
                return serviceBySCPDURL;
            }
        }
        return null;
    }

    public Service getSubscriberService(String str) {
        ServiceList serviceList = getServiceList();
        int size = serviceList.size();
        for (int i = 0; i < size; i++) {
            Service service = serviceList.getService(i);
            if (str.equals(service.getSID())) {
                return service;
            }
        }
        DeviceList deviceList = getDeviceList();
        int size2 = deviceList.size();
        for (int i2 = 0; i2 < size2; i2++) {
            Service subscriberService = deviceList.getDevice(i2).getSubscriberService(str);
            if (subscriberService != null) {
                return subscriberService;
            }
        }
        return null;
    }

    public boolean isDevice(String str) {
        if (str == null) {
            return false;
        }
        if (!str.endsWith(getUDN()) && !str.equals(getFriendlyName()) && !str.endsWith(getDeviceType())) {
            return false;
        }
        return true;
    }

    public boolean loadDescription(File file) throws InvalidDescriptionException {
        try {
            Node node = UPnP.getXMLParser(this.castContext).parse(file);
            this.rootNode = node;
            if (node != null) {
                Node node2 = node.getNode("device");
                this.deviceNode = node2;
                if (node2 != null) {
                    if (!initializeLoadedDescription()) {
                        return false;
                    }
                    setDescriptionFile(file);
                    return true;
                }
                throw new InvalidDescriptionException("Couldn't find a root device node", file);
            }
            throw new InvalidDescriptionException("Couldn't find a root node", file);
        } catch (ParserException e) {
            throw new InvalidDescriptionException(e);
        }
    }

    public void setActionListener(ActionListener actionListener) {
        ServiceList serviceList = getServiceList();
        int size = serviceList.size();
        for (int i = 0; i < size; i++) {
            serviceList.getService(i).setActionListener(actionListener);
        }
    }

    public void setQueryListener(QueryListener queryListener) {
        ServiceList serviceList = getServiceList();
        int size = serviceList.size();
        for (int i = 0; i < size; i++) {
            serviceList.getService(i).setQueryListener(queryListener);
        }
    }

    public Device(String str) {
        this(new File(str));
    }

    private void deviceEventSubscriptionRecieved(SubscriptionRequest subscriptionRequest) {
        Service serviceByEventSubURL = getServiceByEventSubURL(subscriptionRequest.getURI());
        if (serviceByEventSubURL == null) {
            subscriptionRequest.returnBadRequest();
            return;
        }
        if (serviceByEventSubURL.isService("urn:schemas-upnp-org:service:CustomizedService")) {
            if (!DLNAOptionUtils.isEnableDlnaSinkCustomizedService(this.castContext)) {
                Logger.d("cybergarageDevice", " deviceEventSubscriptionRecieved customized is not open");
                subscriptionRequest.returnBadRequest();
                return;
            } else {
                CustomizedSubscriberListener customizedSubscriberListener = this.mCustomizedSubscriberListener;
                if (customizedSubscriberListener != null) {
                    customizedSubscriberListener.onSubscriberReceived(subscriptionRequest);
                } else {
                    Logger.d("cybergarageDevice", " deviceEventSubscriptionRecieved mCustomizedSubscriberListener is null");
                    subscriptionRequest.returnBadRequest();
                }
            }
        }
        if (!subscriptionRequest.hasCallback() && !subscriptionRequest.hasSID()) {
            upnpBadSubscriptionRecieved(subscriptionRequest, 412);
            return;
        }
        if (subscriptionRequest.isUnsubscribeRequest()) {
            deviceEventUnsubscriptionRecieved(serviceByEventSubURL, subscriptionRequest);
            return;
        }
        if (subscriptionRequest.hasCallback()) {
            deviceEventNewSubscriptionRecieved(serviceByEventSubURL, subscriptionRequest);
        } else if (subscriptionRequest.hasSID()) {
            deviceEventRenewSubscriptionRecieved(serviceByEventSubURL, subscriptionRequest);
        } else {
            upnpBadSubscriptionRecieved(subscriptionRequest, 412);
        }
    }

    private synchronized byte[] getDescriptionData(String str) {
        if (!isNMPRMode()) {
            updateURLBase(str);
        }
        Node rootNode = getRootNode();
        if (rootNode == null) {
            return new byte[0];
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append("<?xml version=\"1.0\" encoding=\"utf-8\"?>");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append("\n");
        String strRelease2 = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease2);
        sb3.append(rootNode.toString());
        return StringBuilderCache.release(sb3).getBytes();
    }

    private void updateConfigId(Device device) {
        DeviceList deviceList = device.getDeviceList();
        int size = deviceList.size();
        int configId = 0;
        for (int i = 0; i < size; i++) {
            Device device2 = deviceList.getDevice(i);
            updateConfigId(device2);
            configId = (configId + device2.getConfigId()) & ViewCompat.MEASURED_SIZE_MASK;
        }
        ServiceList serviceList = device.getServiceList();
        int size2 = serviceList.size();
        for (int i2 = 0; i2 < size2; i2++) {
            Service service = serviceList.getService(i2);
            service.updateConfigId();
            configId = (configId + service.getConfigId()) & ViewCompat.MEASURED_SIZE_MASK;
        }
        Node deviceNode = getDeviceNode();
        if (deviceNode == null) {
            return;
        }
        deviceNode.setAttribute("configId", (configId + UPnP.caluculateConfigId(deviceNode.toString())) & ViewCompat.MEASURED_SIZE_MASK);
    }

    public void addDevice(Device device) {
        Node node = getDeviceNode().getNode("deviceList");
        if (node == null) {
            node = new Node("deviceList");
            getDeviceNode().addNode(node);
        }
        node.addNode(device.getDeviceNode());
        device.setRootNode(null);
        if (getRootNode() == null) {
            Node node2 = new Node("root");
            node2.setNameSpace("", "urn:schemas-upnp-org:device-1-0");
            Node node3 = new Node("specVersion");
            Node node4 = new Node("major");
            node4.setValue(ProfileManager.VERSION);
            Node node5 = new Node("minor");
            node5.setValue("0");
            node3.addNode(node4);
            node3.addNode(node5);
            node2.addNode(node3);
            setRootNode(node2);
        }
    }

    public boolean addIcon(Icon icon) {
        Node deviceNode = getDeviceNode();
        if (deviceNode == null) {
            return false;
        }
        Node node = deviceNode.getNode("iconList");
        if (node == null) {
            node = new Node("iconList");
            deviceNode.addNode(node);
        }
        Node node2 = new Node("icon");
        if (icon.getIconNode() != null) {
            node2.set(icon.getIconNode());
        }
        node.addNode(node2);
        if (icon.hasURL() && icon.hasBytes()) {
            this.iconBytesMap.put(icon.getURL(), icon.getBytes());
            return true;
        }
        return true;
    }

    public Action getAction(String str) {
        ServiceList serviceList = getServiceList();
        int size = serviceList.size();
        for (int i = 0; i < size; i++) {
            ActionList actionList = serviceList.getService(i).getActionList();
            int size2 = actionList.size();
            for (int i2 = 0; i2 < size2; i2++) {
                Action action = actionList.getAction(i2);
                String name = action.getName();
                if (name != null && name.equals(str)) {
                    return action;
                }
            }
        }
        DeviceList deviceList = getDeviceList();
        int size3 = deviceList.size();
        for (int i3 = 0; i3 < size3; i3++) {
            Action action2 = deviceList.getDevice(i3).getAction(str);
            if (action2 != null) {
                return action2;
            }
        }
        return null;
    }

    @Override // com.byted.cast.linkcommon.cybergarage.http.HTTPRequestListener
    public void httpRequestRecieved(HTTPRequest hTTPRequest) throws JSONException, IOException {
        if (!this.mIsDeviceStart) {
            CastLogger castLogger = this.mLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" httpRequestRecieved device is not start, httpReq is : ");
            sb.append(hTTPRequest);
            castLogger.d("cybergarageDevice", StringBuilderCache.release(sb));
            hTTPRequest.returnBadRequest();
            return;
        }
        if (hasPresentationListener() && isPresentationRequest(hTTPRequest)) {
            getPresentationListener().httpRequestRecieved(hTTPRequest);
            return;
        }
        if (!hTTPRequest.isGetRequest() && !hTTPRequest.isHeadRequest()) {
            if (hTTPRequest.isPostRequest()) {
                httpPostRequestRecieved(hTTPRequest);
                return;
            }
            if (!hTTPRequest.isSubscribeRequest() && !hTTPRequest.isUnsubscribeRequest()) {
                CastLogger castLogger2 = this.mLogger;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(" httpRequestRecieved return bad , httpReq is : ");
                sb2.append(hTTPRequest);
                castLogger2.d("cybergarageDevice", StringBuilderCache.release(sb2));
                hTTPRequest.returnBadRequest();
                return;
            }
            deviceEventSubscriptionRecieved(new SubscriptionRequest(this.castContext, hTTPRequest));
            return;
        }
        httpGetRequestRecieved(hTTPRequest);
    }

    public boolean isSupportEncrypt(ContextManager.CastContext castContext) {
        if (!DLNAOptionUtils.isEnableDlnaSourceCustomizedService(castContext)) {
            this.mLogger.d("cybergarageDevice", " isSupportEncrypt not open dlna customize");
            return false;
        }
        if (getSSDPPacket() != null) {
            String customizedService = getSSDPPacket().getCustomizedService();
            if (TextUtils.isEmpty(customizedService)) {
                this.mLogger.d("cybergarageDevice", " isSupportEncrypt version is null");
                return false;
            }
            try {
                if (Integer.parseInt(customizedService) >= 3) {
                    return true;
                }
            } catch (NumberFormatException e) {
                CastLogger castLogger = this.mLogger;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" isSupportEncrypt ");
                sb.append(e.getLocalizedMessage());
                castLogger.d("cybergarageDevice", StringBuilderCache.release(sb));
            }
        }
        return false;
    }

    public boolean loadDescription(String str) throws InvalidDescriptionException {
        try {
            Node node = UPnP.getXMLParser(this.castContext).parse(str);
            this.rootNode = node;
            if (node != null) {
                Node node2 = node.getNode("device");
                this.deviceNode = node2;
                if (node2 != null) {
                    if (!initializeLoadedDescription()) {
                        return false;
                    }
                    setDescriptionFile(null);
                    return true;
                }
                throw new InvalidDescriptionException("Couldn't find a root device node");
            }
            throw new InvalidDescriptionException("Couldn't find a root node");
        } catch (ParserException e) {
            throw new InvalidDescriptionException(e);
        }
    }

    private void httpGetRequestRecieved(HTTPRequest hTTPRequest) throws IOException {
        String uri = hTTPRequest.getURI();
        if (uri == null) {
            hTTPRequest.returnBadRequest();
            this.mLogger.d("cybergarageDevice", " httpGetRequestRecieved uri is null");
            return;
        }
        byte[] bytes = new byte[0];
        String str = "en";
        String mimeType = "text/xml; charset=\"utf-8\"";
        if (isDescriptionURI(uri)) {
            String localAddress = hTTPRequest.getLocalAddress();
            if (localAddress == null || localAddress.length() <= 0) {
                localAddress = HostInterface.getInterface();
            }
            bytes = getDescriptionData(localAddress);
        } else {
            Device deviceByDescriptionURI = getDeviceByDescriptionURI(uri);
            if (deviceByDescriptionURI != null) {
                bytes = deviceByDescriptionURI.getDescriptionData(hTTPRequest.getLocalAddress());
            } else {
                Service serviceBySCPDURL = getServiceBySCPDURL(uri);
                if (serviceBySCPDURL != null) {
                    bytes = serviceBySCPDURL.getSCPDData();
                } else if (isIconBytesURI(uri)) {
                    Icon iconByURI = getIconByURI(uri);
                    str = null;
                    if (iconByURI != null) {
                        mimeType = iconByURI.getMimeType();
                        bytes = iconByURI.getBytes();
                    } else {
                        mimeType = null;
                    }
                } else {
                    hTTPRequest.returnBadRequest();
                    CastLogger castLogger = this.mLogger;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(" httpGetRequestRecieved  return bad ,uri is : ");
                    sb.append(uri);
                    castLogger.d("cybergarageDevice", StringBuilderCache.release(sb));
                    return;
                }
            }
        }
        HTTPResponse hTTPResponse = new HTTPResponse(this.castContext);
        hTTPResponse.setStatusCode(CameraPositionSearchWaitTime.DEFAULT);
        if (mimeType != null) {
            hTTPResponse.setContentType(mimeType);
        }
        if (str != null) {
            hTTPResponse.setContentLanguage(str);
        }
        hTTPResponse.setContent(bytes);
        hTTPRequest.post(hTTPResponse);
    }

    public void announce(String str) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("announce bindAddr : ");
        sb.append(str);
        castLogger.d("cybergarageDevice", StringBuilderCache.release(sb));
        String locationURL = getLocationURL(str);
        SSDPNotifySocket sSDPNotifySocket = new SSDPNotifySocket(this.castContext);
        SSDPNotifyRequest sSDPNotifyRequest = new SSDPNotifyRequest(this.castContext);
        sSDPNotifyRequest.setServer(UPnP.getServerName());
        sSDPNotifyRequest.setLeaseTime(getLeaseTime());
        sSDPNotifyRequest.setLocation(locationURL);
        sSDPNotifyRequest.setNTS("ssdp:alive");
        sSDPNotifyRequest.setBootId(getBootId());
        sSDPNotifyRequest.setST(getST());
        if (DLNAOptionUtils.isEnableDlnaSinkCustomizedService(this.castContext)) {
            sSDPNotifyRequest.setPrivateService(4);
        }
        if (isRootDevice()) {
            String notifyDeviceNT = getNotifyDeviceNT();
            String notifyDeviceUSN = getNotifyDeviceUSN();
            sSDPNotifyRequest.setNT(notifyDeviceNT);
            sSDPNotifyRequest.setUSN(notifyDeviceUSN);
            sSDPNotifySocket.post(sSDPNotifyRequest, str, 0);
            if (DLNAOptionUtils.isEnableSinkDlnaUdpBroadcast(this.castContext)) {
                sSDPNotifySocket.postWithBroadcast(sSDPNotifyRequest, str, 0);
            }
            String udn = getUDN();
            sSDPNotifyRequest.setNT(udn);
            sSDPNotifyRequest.setUSN(udn);
            sSDPNotifySocket.post(sSDPNotifyRequest, str, 0);
            if (DLNAOptionUtils.isEnableSinkDlnaUdpBroadcast(this.castContext)) {
                sSDPNotifySocket.postWithBroadcast(sSDPNotifyRequest, str, 0);
            }
        }
        String notifyDeviceTypeNT = getNotifyDeviceTypeNT();
        String notifyDeviceTypeUSN = getNotifyDeviceTypeUSN();
        sSDPNotifyRequest.setNT(notifyDeviceTypeNT);
        sSDPNotifyRequest.setUSN(notifyDeviceTypeUSN);
        sSDPNotifySocket.post(sSDPNotifyRequest, str, 0);
        if (DLNAOptionUtils.isEnableSinkDlnaUdpBroadcast(this.castContext)) {
            sSDPNotifySocket.postWithBroadcast(sSDPNotifyRequest, str, 0);
        }
        ServiceList serviceList = getServiceList();
        int size = serviceList.size();
        for (int i = 0; i < size; i++) {
            serviceList.getService(i).announce(str);
        }
        DeviceList deviceList = getDeviceList();
        int size2 = deviceList.size();
        for (int i2 = 0; i2 < size2; i2++) {
            deviceList.getDevice(i2).announce(str);
        }
    }

    public void byebye(String str) {
        SSDPNotifySocket sSDPNotifySocket = new SSDPNotifySocket(this.castContext);
        SSDPNotifyRequest sSDPNotifyRequest = new SSDPNotifyRequest(this.castContext);
        sSDPNotifyRequest.setNTS("ssdp:byebye");
        if (isRootDevice()) {
            String notifyDeviceNT = getNotifyDeviceNT();
            String notifyDeviceUSN = getNotifyDeviceUSN();
            sSDPNotifyRequest.setNT(notifyDeviceNT);
            sSDPNotifyRequest.setUSN(notifyDeviceUSN);
            sSDPNotifySocket.post(sSDPNotifyRequest, str, 0);
            if (DLNAOptionUtils.isEnableSinkDlnaUdpBroadcast(this.castContext)) {
                sSDPNotifySocket.postWithBroadcast(sSDPNotifyRequest, str, 0);
            }
        }
        String notifyDeviceTypeNT = getNotifyDeviceTypeNT();
        String notifyDeviceTypeUSN = getNotifyDeviceTypeUSN();
        sSDPNotifyRequest.setNT(notifyDeviceTypeNT);
        sSDPNotifyRequest.setUSN(notifyDeviceTypeUSN);
        if (DLNAOptionUtils.isEnableDlnaSinkCustomizedService(this.castContext)) {
            sSDPNotifyRequest.setPrivateService(4);
        }
        sSDPNotifySocket.post(sSDPNotifyRequest, str, 0);
        if (DLNAOptionUtils.isEnableSinkDlnaUdpBroadcast(this.castContext)) {
            sSDPNotifySocket.postWithBroadcast(sSDPNotifyRequest, str, 0);
        }
        ServiceList serviceList = getServiceList();
        int size = serviceList.size();
        for (int i = 0; i < size; i++) {
            serviceList.getService(i).byebye(str);
        }
        DeviceList deviceList = getDeviceList();
        int size2 = deviceList.size();
        for (int i2 = 0; i2 < size2; i2++) {
            deviceList.getDevice(i2).byebye(str);
        }
    }

    public void deviceSearchResponse(SSDPPacket sSDPPacket) throws InterruptedException {
        int i;
        String st = sSDPPacket.getST();
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("deviceSearchResponse, ssdpPacket:");
        sb.append(sSDPPacket.getRemoteInetAddress());
        sb.append(" ssdpST ");
        sb.append(st);
        castLogger.i("cybergarageDevice", StringBuilderCache.release(sb));
        if (st == null) {
            return;
        }
        boolean zIsRootDevice = isRootDevice();
        String udn = getUDN();
        if (zIsRootDevice) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(udn);
            sb2.append("::upnp:rootdevice");
            udn = StringBuilderCache.release(sb2);
        }
        if (ST.isAllDevice(st)) {
            String notifyDeviceNT = getNotifyDeviceNT();
            if (zIsRootDevice) {
                i = 3;
            } else {
                i = 2;
            }
            int i2 = 0;
            do {
                postSearchResponse(sSDPPacket, notifyDeviceNT, udn);
                i2++;
            } while (i2 < i);
        } else if (ST.isRootDevice(st)) {
            if (zIsRootDevice) {
                postSearchResponse(sSDPPacket, "upnp:rootdevice", udn);
            }
        } else if (ST.isUUIDDevice(st)) {
            String udn2 = getUDN();
            if (st.equals(udn2)) {
                postSearchResponse(sSDPPacket, udn2, udn);
            }
        } else if (ST.isURNDevice(st)) {
            String deviceType = getDeviceType();
            if (st.equals(deviceType)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(getUDN());
                sb3.append("::");
                sb3.append(deviceType);
                postSearchResponse(sSDPPacket, deviceType, StringBuilderCache.release(sb3));
            }
        }
        ServiceList serviceList = getServiceList();
        int size = serviceList.size();
        for (int i3 = 0; i3 < size; i3++) {
            serviceList.getService(i3).serviceSearchResponse(sSDPPacket);
        }
        DeviceList deviceList = getDeviceList();
        int size2 = deviceList.size();
        for (int i4 = 0; i4 < size2; i4++) {
            deviceList.getDevice(i4).deviceSearchResponse(sSDPPacket);
        }
    }

    public boolean loadDescription(InputStream inputStream) throws InvalidDescriptionException {
        try {
            Node node = UPnP.getXMLParser(this.castContext).parse(inputStream);
            this.rootNode = node;
            if (node != null) {
                Node node2 = node.getNode("device");
                this.deviceNode = node2;
                if (node2 != null) {
                    if (!initializeLoadedDescription()) {
                        return false;
                    }
                    setDescriptionFile(null);
                    return true;
                }
                throw new InvalidDescriptionException("Couldn't find a root device node");
            }
            throw new InvalidDescriptionException("Couldn't find a root node");
        } catch (ParserException e) {
            throw new InvalidDescriptionException(e);
        }
    }

    private void upnpBadSubscriptionRecieved(SubscriptionRequest subscriptionRequest, int i) {
        SubscriptionResponse subscriptionResponse = new SubscriptionResponse(this.castContext);
        subscriptionResponse.setErrorResponse(i);
        subscriptionRequest.post(subscriptionResponse);
    }

    private void deviceControlRequestRecieved(ControlRequest controlRequest, Service service) throws JSONException {
        if (controlRequest.isQueryControl()) {
            deviceQueryControlRecieved(new QueryRequest(this.castContext, controlRequest), service);
        } else {
            deviceActionControlRecieved(new ActionRequest(this.castContext, controlRequest), service);
        }
    }

    public void setActionListener(ActionListener actionListener, boolean z) {
        setActionListener(actionListener);
        if (z) {
            DeviceList deviceList = getDeviceList();
            int size = deviceList.size();
            for (int i = 0; i < size; i++) {
                deviceList.getDevice(i).setActionListener(actionListener, true);
            }
        }
    }

    public void setQueryListener(QueryListener queryListener, boolean z) {
        setQueryListener(queryListener);
        if (z) {
            DeviceList deviceList = getDeviceList();
            int size = deviceList.size();
            for (int i = 0; i < size; i++) {
                deviceList.getDevice(i).setQueryListener(queryListener, true);
            }
        }
    }

    private void deviceEventRenewSubscriptionRecieved(Service service, SubscriptionRequest subscriptionRequest) {
        String sid = subscriptionRequest.getSID();
        Subscriber subscriber = service.getSubscriber(sid);
        if (subscriber == null) {
            upnpBadSubscriptionRecieved(subscriptionRequest, 412);
            return;
        }
        long timeout = subscriptionRequest.getTimeout();
        subscriber.setTimeOut(timeout);
        subscriber.renew();
        SubscriptionResponse subscriptionResponse = new SubscriptionResponse(this.castContext);
        subscriptionResponse.setStatusCode(CameraPositionSearchWaitTime.DEFAULT);
        subscriptionResponse.setSID(sid);
        subscriptionResponse.setTimeout(timeout);
        subscriptionRequest.post(subscriptionResponse);
        if (Debug.isOn()) {
            subscriptionResponse.print();
        }
    }

    private void deviceEventUnsubscriptionRecieved(Service service, SubscriptionRequest subscriptionRequest) {
        Subscriber subscriber = service.getSubscriber(subscriptionRequest.getSID());
        if (subscriber == null) {
            upnpBadSubscriptionRecieved(subscriptionRequest, 412);
            return;
        }
        service.removeSubscriber(subscriber);
        SubscriptionResponse subscriptionResponse = new SubscriptionResponse(this.castContext);
        subscriptionResponse.setStatusCode(CameraPositionSearchWaitTime.DEFAULT);
        subscriptionRequest.post(subscriptionResponse);
    }

    private void deviceQueryControlRecieved(QueryRequest queryRequest, Service service) {
        if (Debug.isOn()) {
            queryRequest.print();
        }
        String varName = queryRequest.getVarName();
        if (!service.hasStateVariable(varName)) {
            invalidActionControlRecieved(queryRequest);
        } else if (!getStateVariable(varName).performQueryListener(queryRequest)) {
            invalidActionControlRecieved(queryRequest);
        }
    }

    public String retryGetAbsoluteURL(String str, String str2) {
        if (str != null && str.length() > 0) {
            try {
                return new URL(str).toString();
            } catch (Exception e) {
                e.printStackTrace();
                if (!TextUtils.isEmpty(str2)) {
                    try {
                        return new URL(HTTP.getAbsoluteURL(str2, str)).toString();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        return str;
                    }
                }
                return str;
            }
        }
        return "";
    }

    private void deviceActionControlRecieved(ActionRequest actionRequest, Service service) throws JSONException {
        if (Debug.isOn()) {
            actionRequest.print();
        }
        if (Utils.shouldTrackAction(actionRequest.getActionName())) {
            ContextManager.getMonitor(null).receiveAction(actionRequest.getActionName(), actionRequest.getHeader(), actionRequest.getContentString());
        }
        Action action = service.getAction(actionRequest.getActionName());
        if (action == null) {
            invalidActionControlRecieved(actionRequest);
            return;
        }
        try {
            action.getArgumentList().setReqArgs(actionRequest.getArgumentList());
            if (!action.performActionListener(actionRequest)) {
                invalidActionControlRecieved(actionRequest);
            }
        } catch (IllegalArgumentException unused) {
            invalidArgumentsControlRecieved(actionRequest);
        }
    }

    private void deviceEventNewSubscriptionRecieved(Service service, SubscriptionRequest subscriptionRequest) {
        String callback = subscriptionRequest.getCallback();
        try {
            new URL(callback);
            long timeout = subscriptionRequest.getTimeout();
            String strCreateSID = Subscription.createSID();
            Subscriber subscriber = new Subscriber();
            subscriber.setDeliveryURL(callback);
            subscriber.setTimeOut(timeout);
            subscriber.setSID(strCreateSID);
            service.addSubscriber(subscriber);
            SubscriptionResponse subscriptionResponse = new SubscriptionResponse(this.castContext);
            subscriptionResponse.setStatusCode(CameraPositionSearchWaitTime.DEFAULT);
            subscriptionResponse.setSID(strCreateSID);
            subscriptionResponse.setTimeout(timeout);
            subscriptionRequest.post(subscriptionResponse);
            service.notifyAllStateVariables();
        } catch (Exception unused) {
            upnpBadSubscriptionRecieved(subscriptionRequest, 412);
        }
    }

    public StateVariable getStateVariable(String str, String str2) {
        StateVariable stateVariable;
        if (str == null && str2 == null) {
            return null;
        }
        ServiceList serviceList = getServiceList();
        int size = serviceList.size();
        for (int i = 0; i < size; i++) {
            Service service = serviceList.getService(i);
            if ((str == null || service.getServiceType().equals(str)) && (stateVariable = service.getStateVariable(str2)) != null) {
                return stateVariable;
            }
        }
        DeviceList deviceList = getDeviceList();
        int size2 = deviceList.size();
        for (int i2 = 0; i2 < size2; i2++) {
            StateVariable stateVariable2 = deviceList.getDevice(i2).getStateVariable(str, str2);
            if (stateVariable2 != null) {
                return stateVariable2;
            }
        }
        return null;
    }

    public Device(Node node, Node node2) {
        this.mutex = new Mutex();
        this.iconBytesMap = new HashMap<>();
        this.userData = null;
        this.rootNode = node;
        this.deviceNode = node2;
        if (node != null) {
            this.applicationUrl = node.getApplicationUrl();
        }
        setUUID(UPnP.createUUID());
        setWirelessMode(false);
        this.mLogger = ContextManager.getLogger(this.castContext);
    }

    public boolean postSearchResponse(SSDPPacket sSDPPacket, String str, String str2) throws InterruptedException {
        String locationURL = getRootDevice().getLocationURL(sSDPPacket.getLocalAddress());
        SSDPSearchResponse sSDPSearchResponse = new SSDPSearchResponse(this.castContext);
        sSDPSearchResponse.setLeaseTime(getLeaseTime());
        sSDPSearchResponse.setDate(cal);
        sSDPSearchResponse.setST(str);
        sSDPSearchResponse.setUSN(str2);
        sSDPSearchResponse.setLocation(locationURL);
        sSDPSearchResponse.setBootId(getBootId());
        if (DLNAOptionUtils.isEnableDlnaSinkCustomizedService(this.castContext)) {
            sSDPSearchResponse.setPrivateService(4);
        }
        TimerUtil.waitTime(10);
        String remoteAddress = sSDPPacket.getRemoteAddress();
        int remotePort = sSDPPacket.getRemotePort();
        SSDPSearchResponseSocket sSDPSearchResponseSocket = new SSDPSearchResponseSocket(this.castContext);
        sSDPSearchResponseSocket.open();
        int sSDPAnnounceCount = getSSDPAnnounceCount();
        for (int i = 0; i < sSDPAnnounceCount; i++) {
            sSDPSearchResponseSocket.post(remoteAddress, remotePort, sSDPSearchResponse);
        }
        return true;
    }

    public String getAbsoluteURL(String str, String str2, String str3) {
        if (str != null && str.length() > 0) {
            try {
                return new URL(str).toString();
            } catch (Exception e) {
                e.printStackTrace();
                if ((str2 == null || str2.length() <= 0) && str3 != null && str3.length() > 0) {
                    try {
                        if (str3.endsWith("/") && str.startsWith("/")) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(str3);
                            sb.append(str.substring(1));
                            return new URL(StringBuilderCache.release(sb)).toString();
                        }
                        URL url = new URL(str3);
                        int length = str3.length();
                        String path = url.getPath();
                        path.toString();
                        String strSubstring = str3.substring(0, length - path.length());
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(strSubstring);
                        sb2.append(str);
                        return new URL(StringBuilderCache.release(sb2)).toString();
                    } catch (Exception unused) {
                        try {
                            return new URL(HTTP.getAbsoluteURL(str3, str)).toString();
                        } catch (Exception unused2) {
                            Device rootDevice = getRootDevice();
                            if (rootDevice != null) {
                                String location = rootDevice.getLocation();
                                str2 = HTTP.getRequestHostURL(HTTP.getHost(location), HTTP.getPort(location));
                            }
                            return str2 == null ? str : str;
                        }
                    }
                }
                if (str2 == null && str2.length() > 0) {
                    try {
                        if (str2.endsWith("/") && str.startsWith("/")) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(str2);
                            sb3.append(str.substring(1));
                            return new URL(StringBuilderCache.release(sb3)).toString();
                        }
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(str2);
                        sb4.append(str);
                        return new URL(StringBuilderCache.release(sb4)).toString();
                    } catch (Exception unused3) {
                        try {
                            return new URL(HTTP.getAbsoluteURL(str2, str)).toString();
                        } catch (Exception unused4) {
                            return str;
                        }
                    }
                }
            }
        }
        return "";
    }

    public Device(Node node, Node node2, String str) {
        this.mutex = new Mutex();
        this.iconBytesMap = new HashMap<>();
        this.userData = null;
        this.rootNode = node;
        this.deviceNode = node2;
        this.applicationUrl = str;
        setUUID(UPnP.createUUID());
        setWirelessMode(false);
        this.mLogger = ContextManager.getLogger(this.castContext);
    }
}
