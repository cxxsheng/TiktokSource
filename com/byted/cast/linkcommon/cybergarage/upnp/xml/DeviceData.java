package com.byted.cast.linkcommon.cybergarage.upnp.xml;

import com.byted.cast.common.ContextManager;
import com.byted.cast.linkcommon.cybergarage.http.HTTPServerList;
import com.byted.cast.linkcommon.cybergarage.http.HTTPServerType;
import com.byted.cast.linkcommon.cybergarage.upnp.device.Advertiser;
import com.byted.cast.linkcommon.cybergarage.upnp.ssdp.SSDP;
import com.byted.cast.linkcommon.cybergarage.upnp.ssdp.SSDPPacket;
import com.byted.cast.linkcommon.cybergarage.upnp.ssdp.SSDPSearchSocketList;
import com.byted.cast.linkcommon.cybergarage.util.ListenerList;
import java.io.File;
import java.net.InetAddress;

/* loaded from: classes43.dex */
public class DeviceData extends NodeData {
    public ContextManager.CastContext castContext;
    public File descriptionFile;
    public String descriptionURI;
    public InetAddress[] httpBinds;
    public HTTPServerList httpServerList;
    public String location = "";
    public int leaseTime = 1800;
    public int httpPort = 4004;
    public ListenerList controlActionListenerList = new ListenerList();
    public SSDPSearchSocketList ssdpSearchSocketList = null;
    public String ssdpMulticastIPv4 = "239.255.255.250";
    public String ssdpMulticastIPv6 = SSDP.getIPv6Address();
    public int ssdpPort = 1900;
    public InetAddress[] ssdpBinds = null;
    public SSDPPacket ssdpPacket = null;
    public Advertiser advertiser = null;

    public Advertiser getAdvertiser() {
        return this.advertiser;
    }

    public ListenerList getControlActionListenerList() {
        return this.controlActionListenerList;
    }

    public File getDescriptionFile() {
        return this.descriptionFile;
    }

    public String getDescriptionURI() {
        return this.descriptionURI;
    }

    public InetAddress[] getHTTPBindAddress() {
        return this.httpBinds;
    }

    public int getHTTPPort() {
        return this.httpPort;
    }

    public int getLeaseTime() {
        return this.leaseTime;
    }

    public String getLocation() {
        return this.location;
    }

    public String getMulticastIPv4Address() {
        return this.ssdpMulticastIPv4;
    }

    public String getMulticastIPv6Address() {
        return this.ssdpMulticastIPv6;
    }

    public InetAddress[] getSSDPBindAddress() {
        return this.ssdpBinds;
    }

    public SSDPPacket getSSDPPacket() {
        return this.ssdpPacket;
    }

    public int getSSDPPort() {
        return this.ssdpPort;
    }

    public HTTPServerList getHTTPServerList() {
        if (this.httpServerList == null) {
            this.httpServerList = new HTTPServerList(this.castContext, this.httpBinds, this.httpPort, HTTPServerType.DLNA_SINK);
        }
        return this.httpServerList;
    }

    public SSDPSearchSocketList getSSDPSearchSocketList() {
        if (this.ssdpSearchSocketList == null) {
            this.ssdpSearchSocketList = new SSDPSearchSocketList(this.castContext, this.ssdpBinds, this.ssdpPort, this.ssdpMulticastIPv4, this.ssdpMulticastIPv6);
        }
        return this.ssdpSearchSocketList;
    }

    public void setAdvertiser(Advertiser advertiser) {
        this.advertiser = advertiser;
    }

    public void setDescriptionFile(File file) {
        this.descriptionFile = file;
    }

    public void setDescriptionURI(String str) {
        this.descriptionURI = str;
    }

    public void setHTTPBindAddress(InetAddress[] inetAddressArr) {
        this.httpBinds = inetAddressArr;
    }

    public void setHTTPPort(int i) {
        this.httpPort = i;
    }

    public void setLeaseTime(int i) {
        this.leaseTime = i;
    }

    public void setLocation(String str) {
        this.location = str;
    }

    public void setMulticastIPv4Address(String str) {
        this.ssdpMulticastIPv4 = str;
    }

    public void setMulticastIPv6Address(String str) {
        this.ssdpMulticastIPv6 = str;
    }

    public void setSSDPBindAddress(InetAddress[] inetAddressArr) {
        this.ssdpBinds = inetAddressArr;
    }

    public void setSSDPPacket(SSDPPacket sSDPPacket) {
        this.ssdpPacket = sSDPPacket;
    }

    public void setSSDPPort(int i) {
        this.ssdpPort = i;
    }

    public DeviceData(ContextManager.CastContext castContext) {
        this.castContext = castContext;
    }
}
