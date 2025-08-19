package com.byted.cast.linkcommon.cybergarage.cast;

import android.os.Build;
import com.GlobalProxyLancet;
import com.byted.cast.linkcommon.cybergarage.http.HTTPHeader;
import com.byted.cast.linkcommon.cybergarage.upnp.device.MAN;
import com.byted.cast.linkcommon.cybergarage.upnp.device.NTS;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Method;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.charset.Charset;

/* loaded from: classes43.dex */
public class CastSSDPPacket {
    public static final String TAG = "CastSSDPPacket";
    public static final boolean isAndroid6;
    public static Method newStringFromBytesProxyByteCast;
    public DatagramPacket dgmPacket;
    public byte[] packetBytes;
    public int remotePort;
    public long timeStamp;
    public String localAddr = "";
    public String remoteAddr = "";

    public static String com_byted_cast_linkcommon_cybergarage_cast_CastSSDPPacket_1366914684_java_net_InetAddress_getHostAddress(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(1366914684);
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

    public DatagramPacket getDatagramPacket() {
        return this.dgmPacket;
    }

    public String getLocalAddress() {
        return this.localAddr;
    }

    public long getTimeStamp() {
        return this.timeStamp;
    }

    public String getDeviceId() {
        return HTTPHeader.getValue(getData(), "DEVICEID");
    }

    public String getHost() {
        return HTTPHeader.getValue(getData(), "HOST");
    }

    public String getIp() {
        return HTTPHeader.getValue(getData(), "IP");
    }

    public String getMyName() {
        return HTTPHeader.getValue(getData(), "MYNAME");
    }

    public String getNTS() {
        return HTTPHeader.getValue(getData(), "NTS");
    }

    public String getPort() {
        return HTTPHeader.getValue(getData(), "PORT");
    }

    public String getProtocol() {
        return HTTPHeader.getValue(getData(), "PROTOCOL");
    }

    public String getProtocolVersion() {
        return HTTPHeader.getValue(getData(), "PROTOCOLVERSION");
    }

    public InetAddress getRemoteInetAddress() {
        return getDatagramPacket().getAddress();
    }

    public String getSearchTarget() {
        return HTTPHeader.getValue(getData(), "SEARCHTARGET");
    }

    public String getServer() {
        return HTTPHeader.getValue(getData(), "SERVER");
    }

    public String getService() {
        return HTTPHeader.getValue(getData(), "SERVICE");
    }

    public String getSinkVersion() {
        return HTTPHeader.getValue(getData(), "SINKVERSION");
    }

    public String getSourceVersion() {
        return HTTPHeader.getValue(getData(), "SOURCEVERSION");
    }

    public boolean isAlive() {
        return NTS.isAlive(getNTS());
    }

    public boolean isByeBye() {
        return NTS.isByeBye(getNTS());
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

    static {
        boolean z;
        if (Build.VERSION.SDK_INT == 23) {
            z = true;
        } else {
            z = false;
        }
        isAndroid6 = z;
        if (z) {
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("java.lang.StringFactory");
                Class<?> cls = Integer.TYPE;
                Method declaredMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("newStringFromBytes", byte[].class, cls, cls, Charset.class);
                newStringFromBytesProxyByteCast = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (Throwable unused) {
            }
        }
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
        byte[] bytes = newString(datagramPacket.getData(), 0, datagramPacket.getLength()).getBytes();
        this.packetBytes = bytes;
        return bytes;
    }

    public String getRemoteAddress() {
        if (getDatagramPacket().getAddress() == null) {
            return this.remoteAddr;
        }
        this.remoteAddr = com_byted_cast_linkcommon_cybergarage_cast_CastSSDPPacket_1366914684_java_net_InetAddress_getHostAddress(getDatagramPacket().getAddress());
        return com_byted_cast_linkcommon_cybergarage_cast_CastSSDPPacket_1366914684_java_net_InetAddress_getHostAddress(getDatagramPacket().getAddress());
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

    public CastSSDPPacket(byte[] bArr, int i) {
        this.dgmPacket = new DatagramPacket(bArr, i);
    }

    public static String newString(byte[] bArr, int i, int i2) {
        if (isAndroid6) {
            return newString(bArr, i, i2, Charset.defaultCharset());
        }
        return new String(bArr, i, i2);
    }

    public static String newString(byte[] bArr, int i, int i2, Charset charset) {
        Method method;
        if (isAndroid6 && (method = newStringFromBytesProxyByteCast) != null) {
            try {
                return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[]{bArr, Integer.valueOf(i), Integer.valueOf(i2), charset});
            } catch (Throwable unused) {
            }
        }
        return new String(bArr, i, i2, charset);
    }
}
