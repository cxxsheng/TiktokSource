package com.byted.cast.linkcommon.cybergarage.upnp.ssdp;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.byted.cast.common.Utils;
import com.byted.cast.linkcommon.cybergarage.http.HTTPHeader;
import com.byted.cast.linkcommon.cybergarage.upnp.device.MAN;
import com.byted.cast.linkcommon.cybergarage.upnp.device.NT;
import com.byted.cast.linkcommon.cybergarage.upnp.device.NTS;
import com.byted.cast.linkcommon.cybergarage.upnp.device.ST;
import com.byted.cast.linkcommon.cybergarage.upnp.device.USN;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.xiaomi.mipush.sdk.Constants;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.InetSocketAddress;

/* loaded from: classes43.dex */
public class SSDPPacket implements Parcelable {
    public static final Parcelable.Creator<SSDPPacket> CREATOR = new Parcelable.Creator<SSDPPacket>() { // from class: com.byted.cast.linkcommon.cybergarage.upnp.ssdp.SSDPPacket.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SSDPPacket[] newArray(int i) {
            return new SSDPPacket[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SSDPPacket createFromParcel(Parcel parcel) {
            return new SSDPPacket(parcel);
        }
    };
    public DatagramPacket dgmPacket;
    public String localAddr;
    public byte[] packetBytes;
    public String remoteAddr;
    public int remotePort;
    public long timeStamp;

    public static String com_byted_cast_linkcommon_cybergarage_upnp_ssdp_SSDPPacket_672615218_java_net_InetAddress_getHostAddress(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(672615218);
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

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DatagramPacket getDatagramPacket() {
        return this.dgmPacket;
    }

    public String getLocalAddress() {
        return this.localAddr;
    }

    public long getTimeStamp() {
        return this.timeStamp;
    }

    public String getBdleServiceId() {
        return HTTPHeader.getValue(getData(), "SERVICEID");
    }

    public String getCacheControl() {
        return HTTPHeader.getValue(getData(), "CACHE-CONTROL");
    }

    public String getCustomizedService() {
        return HTTPHeader.getValue(getData(), "PRIVATESERVICE");
    }

    public String getHost() {
        return HTTPHeader.getValue(getData(), "HOST");
    }

    public int getLeCustomizedPort() {
        return HTTPHeader.getIntegerValue(getData(), "BDLEPORT");
    }

    public int getLeaseTime() {
        return SSDP.getLeaseTime(getCacheControl());
    }

    public String getLocation() {
        return HTTPHeader.getValue(getData(), "LOCATION");
    }

    public int getMX() {
        return HTTPHeader.getIntegerValue(getData(), "MX");
    }

    public String getNT() {
        return HTTPHeader.getValue(getData(), "NT");
    }

    public String getNTS() {
        return HTTPHeader.getValue(getData(), "NTS");
    }

    public InetAddress getRemoteInetAddress() {
        return getDatagramPacket().getAddress();
    }

    public String getST() {
        return HTTPHeader.getValue(getData(), "ST");
    }

    public String getServer() {
        return HTTPHeader.getValue(getData(), "SERVER");
    }

    public String getUSN() {
        return HTTPHeader.getValue(getData(), "USN");
    }

    public boolean isAlive() {
        return NTS.isAlive(getNTS());
    }

    public boolean isByeBye() {
        return NTS.isByeBye(getNTS());
    }

    public boolean isDIALDevice() {
        return ST.isDIALDevice(getST());
    }

    public boolean isDiscover() {
        return MAN.isDiscover(getMAN());
    }

    public String toString() {
        return new String(getData());
    }

    public String getMAN() {
        byte[] data = getData();
        if (data != null && data.length != 0) {
            return HTTPHeader.getValue(getData(), "MAN");
        }
        return "";
    }

    public int getRemotePort() {
        if (getDatagramPacket().getPort() == 0) {
            return this.remotePort;
        }
        int port = getDatagramPacket().getPort();
        this.remotePort = port;
        return port;
    }

    public boolean hasAvTransportService() {
        if (ST.hasAvtransportService(getST()) || ST.hasAvtransportService(getUSN())) {
            return true;
        }
        return false;
    }

    public boolean isBdLeDevice() {
        String server = getServer();
        if (TextUtils.isEmpty(server)) {
            return false;
        }
        return server.contains("BDLE+DLNA");
    }

    public boolean isMediaRenderDevice() {
        if (ST.isMediaRenderDevice(getST()) || ST.isMediaRenderDevice(getUSN())) {
            return true;
        }
        return false;
    }

    public boolean isRootDevice() {
        if (NT.isRootDevice(getNT()) || ST.isRootDevice(getST())) {
            return true;
        }
        return USN.isRootDevice(getUSN());
    }

    public byte[] getData() {
        byte[] bArr = this.packetBytes;
        if (bArr != null) {
            return bArr;
        }
        DatagramPacket datagramPacket = getDatagramPacket();
        if (datagramPacket == null) {
            return this.packetBytes;
        }
        byte[] bytes = Utils.newString(datagramPacket.getData(), 0, datagramPacket.getLength()).getBytes();
        this.packetBytes = bytes;
        return bytes;
    }

    public String getRemoteAddress() {
        if (getDatagramPacket().getAddress() == null) {
            return this.remoteAddr;
        }
        this.remoteAddr = com_byted_cast_linkcommon_cybergarage_upnp_ssdp_SSDPPacket_672615218_java_net_InetAddress_getHostAddress(getDatagramPacket().getAddress());
        return com_byted_cast_linkcommon_cybergarage_upnp_ssdp_SSDPPacket_672615218_java_net_InetAddress_getHostAddress(getDatagramPacket().getAddress());
    }

    public InetAddress getHostInetAddress() {
        String strSubstring;
        String host = getHost();
        int iLastIndexOf = host.lastIndexOf(Constants.COLON_SEPARATOR);
        if (iLastIndexOf >= 0) {
            strSubstring = host.substring(0, iLastIndexOf);
            if (strSubstring.charAt(0) == '[') {
                strSubstring = strSubstring.substring(1, strSubstring.length());
            }
            if (strSubstring.charAt(strSubstring.length() - 1) == ']') {
                strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
            }
        } else {
            strSubstring = "127.0.0.1";
        }
        return new InetSocketAddress(strSubstring, 0).getAddress();
    }

    public void setLocalAddress(String str) {
        this.localAddr = str;
    }

    public void setRemotePort(int i) {
        this.remotePort = i;
    }

    public void setTimeStamp(long j) {
        this.timeStamp = j;
    }

    public void readFromParcel(Parcel parcel) {
        this.remoteAddr = parcel.readString();
        this.localAddr = parcel.readString();
        this.timeStamp = parcel.readLong();
        this.remotePort = parcel.readInt();
        this.packetBytes = parcel.createByteArray();
    }

    public SSDPPacket(Parcel parcel) {
        this.localAddr = "";
        this.remoteAddr = "";
        this.remoteAddr = parcel.readString();
        this.localAddr = parcel.readString();
        this.timeStamp = parcel.readLong();
        this.remotePort = parcel.readInt();
        this.packetBytes = parcel.createByteArray();
    }

    public SSDPPacket(byte[] bArr, int i) {
        this.localAddr = "";
        this.remoteAddr = "";
        this.dgmPacket = new DatagramPacket(bArr, i);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.remoteAddr);
        parcel.writeString(this.localAddr);
        parcel.writeLong(this.timeStamp);
        parcel.writeInt(this.remotePort);
        parcel.writeByteArray(this.packetBytes);
    }
}
