package com.byted.cast.linkcommon.cybergarage.http;

import com.byted.cast.common.CastLogger;
import com.byted.cast.common.CastMonitor;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.ErrorCode;
import com.byted.cast.common.Logger;
import com.byted.cast.common.TeaEventTrack;
import com.byted.cast.common.Utils;
import com.byted.cast.linkcommon.cybergarage.net.HostInterface;
import com.byted.cast.linkcommon.cybergarage.upnp.Device;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Vector;
import org.json.JSONException;

/* loaded from: classes43.dex */
public class HTTPServerList extends Vector {
    public InetAddress[] binds;
    public boolean enableBdlinkSinkLinkLocalIPv6;
    public final HTTPServerType httpServerType;
    public ContextManager.CastContext mCastContext;
    public CastLogger mLogger;
    public CastMonitor mMonitor;
    public TeaEventTrack mTeaEventTrack;
    public int port;

    public static String com_byted_cast_linkcommon_cybergarage_http_HTTPServerList_1011310383_java_net_InetAddress_getHostAddress(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(1011310383);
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

    public static String com_byted_cast_linkcommon_cybergarage_http_HTTPServerList_616747700_java_net_InetAddress_getHostAddress(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(616747700);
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

    public static String com_byted_cast_linkcommon_cybergarage_http_HTTPServerList_803731160_java_net_InetAddress_getHostAddress(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(803731160);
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

    public static String com_byted_cast_linkcommon_cybergarage_http_HTTPServerList_804970850_java_net_InetAddress_getHostAddress(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(804970850);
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

    public void close() {
        int size = size();
        for (int i = 0; i < size; i++) {
            HTTPServer hTTPServer = getHTTPServer(i);
            if (hTTPServer != null) {
                hTTPServer.close();
            }
        }
    }

    public String getFirstIPv6Address() {
        int size = size();
        for (int i = 0; i < size; i++) {
            HTTPServer hTTPServer = getHTTPServer(i);
            if (hTTPServer != null) {
                InetAddress bindInetAddress = hTTPServer.getBindInetAddress();
                if (bindInetAddress instanceof Inet6Address) {
                    return bindInetAddress.toString();
                }
            }
        }
        return null;
    }

    public void start() {
        int size = size();
        for (int i = 0; i < size; i++) {
            HTTPServer hTTPServer = getHTTPServer(i);
            if (hTTPServer != null) {
                hTTPServer.start();
            }
        }
    }

    public void stop() {
        int size = size();
        for (int i = 0; i < size; i++) {
            HTTPServer hTTPServer = getHTTPServer(i);
            if (hTTPServer != null) {
                hTTPServer.stop();
            }
        }
    }

    public String getFirstIPv4Address() {
        int size = size();
        for (int i = 0; i < size; i++) {
            try {
                HTTPServer hTTPServer = getHTTPServer(i);
                if (hTTPServer != null && Utils.IPV4_PATTERN.matcher(hTTPServer.getBindAddress()).matches()) {
                    return hTTPServer.getBindAddress();
                }
            } catch (Exception e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("e msg is");
                sb.append(e.getMessage());
                Logger.d("BDDLNA.HTTPServerList", StringBuilderCache.release(sb));
                return null;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int openBDLink() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 335
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byted.cast.linkcommon.cybergarage.http.HTTPServerList.openBDLink():int");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int openUseRandomPort() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byted.cast.linkcommon.cybergarage.http.HTTPServerList.openUseRandomPort():int");
    }

    public int open() throws JSONException {
        String[] strArr;
        String strRelease;
        InetAddress[] inetAddressArr = this.binds;
        if (inetAddressArr != null) {
            strArr = new String[inetAddressArr.length];
            for (int i = 0; i < inetAddressArr.length; i++) {
                strArr[i] = com_byted_cast_linkcommon_cybergarage_http_HTTPServerList_803731160_java_net_InetAddress_getHostAddress(inetAddressArr[i]);
            }
        } else {
            ArrayList<String> hostAddresses = HostInterface.getHostAddresses();
            int size = hostAddresses.size();
            if (size < 1) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.httpServerType);
                sb.append(" Http server list nHostAddrs < 1");
                trackStartServerInfo(StringBuilderCache.release(sb));
            }
            strArr = new String[size];
            for (int i2 = 0; i2 < size; i2++) {
                strArr[i2] = hostAddresses.get(i2);
            }
        }
        int i3 = 0;
        for (int i4 = 0; i4 < strArr.length; i4++) {
            HTTPServer hTTPServer = new HTTPServer(this.mCastContext, this.httpServerType);
            String str = strArr[i4];
            if (str != null) {
                if (!hTTPServer.open(str, this.port)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(this.httpServerType);
                    sb2.append(" Http server bindAddresses open failure i:");
                    sb2.append(i4);
                    sb2.append(",add:");
                    sb2.append(str);
                    sb2.append(",port:");
                    sb2.append(this.port);
                    strRelease = StringBuilderCache.release(sb2);
                } else {
                    add(hTTPServer);
                    i3++;
                }
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(this.httpServerType);
                sb3.append(" Http server bindAddresses null i:");
                sb3.append(i4);
                strRelease = StringBuilderCache.release(sb3);
            }
            trackStartServerInfo(strRelease);
        }
        if (i3 == 0) {
            trackStartServerInfo(this.httpServerType + " Http server list open failure. binds:" + Arrays.toString(inetAddressArr) + ",port:" + this.port);
            if (HTTPServerType.DLNA_SOURCE == this.httpServerType) {
                this.mLogger.d("BDDLNA.HTTPServerList", "_DLNA_SEARCH Http server list open failure. binds:" + inetAddressArr + ",port:" + this.port);
                trackDlnaBrowseError(null, 22900008, "BDDLNA Http server list open failure.", "");
            }
        }
        this.mLogger.d("BDDLNA.HTTPServerList", "open server number = " + i3);
        return i3;
    }

    public HTTPServer getHTTPServer(int i) {
        try {
            return (HTTPServer) get(i);
        } catch (ArrayIndexOutOfBoundsException unused) {
            return null;
        }
    }

    public boolean open(int i) {
        this.port = i;
        if (open() != 0) {
            return true;
        }
        return false;
    }

    public boolean openBDLink(int i) {
        this.port = i;
        if (openBDLink() != 0) {
            return true;
        }
        return false;
    }

    public void addRequestListener(HTTPRequestListener hTTPRequestListener) {
        int size = size();
        for (int i = 0; i < size; i++) {
            HTTPServer hTTPServer = getHTTPServer(i);
            if (hTTPServer != null) {
                hTTPServer.addRequestListener(hTTPRequestListener);
            }
        }
    }

    private void trackStartServerInfo(String str) throws JSONException {
        this.mLogger.d("BDDLNA.HTTPServerList", str);
        HTTPServerType hTTPServerType = HTTPServerType.DLNA_SINK;
        HTTPServerType hTTPServerType2 = this.httpServerType;
        if (hTTPServerType == hTTPServerType2) {
            this.mMonitor.sendSinkEvent("BDDLNA_Start_Server_Info", str);
        } else if (HTTPServerType.BDLINK_SINK == hTTPServerType2) {
            this.mMonitor.sendSinkEvent("BDLink_Start_Server_Info", str);
        } else {
            if (HTTPServerType.BDLINK_SOURCE != hTTPServerType2) {
                return;
            }
            this.mMonitor.sendSourceEvent("BDLink_Start_Server_Info", str);
        }
    }

    public void updateCastContext(ContextManager.CastContext castContext) {
        this.mCastContext = castContext;
        this.mLogger = ContextManager.getLogger(castContext);
        this.mMonitor = ContextManager.getMonitor(castContext);
        this.mTeaEventTrack = ContextManager.getTeaEventTrack(castContext);
        this.enableBdlinkSinkLinkLocalIPv6 = ContextManager.getConfigManager(castContext).getInitConfig().isEnableBdlinkSinkLinkLocalIPv6();
    }

    public int open(boolean z) throws JSONException, IOException {
        String[] strArr;
        InetAddress[] inetAddressArr = this.binds;
        if (inetAddressArr != null) {
            strArr = new String[inetAddressArr.length];
            for (int i = 0; i < inetAddressArr.length; i++) {
                strArr[i] = com_byted_cast_linkcommon_cybergarage_http_HTTPServerList_804970850_java_net_InetAddress_getHostAddress(inetAddressArr[i]);
            }
        } else {
            ArrayList<String> hostAddresses = HostInterface.getHostAddresses();
            int size = hostAddresses.size();
            if (size < 1) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.httpServerType);
                sb.append(" Http server list nHostAddrs < 1");
                trackStartServerInfo(StringBuilderCache.release(sb));
                if (z && HTTPServerType.DLNA_SINK.equals(this.httpServerType)) {
                    trackSinkServerStartFailed(ErrorCode.ERROR_CODE_DLNA_SERVER_START_BINDS_NULL, ErrorCode.ERROR_MSG_DLNA_SERVER_START_BINDS_NULL, "");
                }
            }
            strArr = new String[size];
            for (int i2 = 0; i2 < size; i2++) {
                strArr[i2] = hostAddresses.get(i2);
            }
        }
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        for (int i4 = 0; i4 < strArr.length; i4++) {
            HTTPServer hTTPServer = new HTTPServer(this.mCastContext, this.httpServerType);
            String str = strArr[i4];
            if (str == null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.httpServerType);
                sb2.append(" Http server bindAddresses null i:");
                sb2.append(i4);
                trackStartServerInfo(StringBuilderCache.release(sb2));
            } else {
                HashMap<String, String> mapOpenServer = hTTPServer.openServer(str, this.port);
                if (Boolean.parseBoolean(mapOpenServer.get("result"))) {
                    add(hTTPServer);
                    i3++;
                } else {
                    arrayList.add(mapOpenServer.get("err_exception"));
                }
            }
        }
        if (i3 == 0) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(this.httpServerType);
            sb3.append(" Http server list open failure. binds:");
            sb3.append(Arrays.toString(inetAddressArr));
            sb3.append(",port:");
            sb3.append(this.port);
            trackStartServerInfo(StringBuilderCache.release(sb3));
            if (z && HTTPServerType.DLNA_SINK.equals(this.httpServerType) && strArr.length > 0) {
                trackSinkServerStartFailed(ErrorCode.ERROR_CODE_DLNA_SERVER_START_BIND_EXCEPTION, ErrorCode.ERROR_MSG_DLNA_SERVER_START_BIND_EXCEPTION, arrayList.toString());
            }
        }
        this.mLogger.d("BDDLNA.HTTPServerList", "open server number = " + i3);
        return i3;
    }

    public HTTPServerList(ContextManager.CastContext castContext, HTTPServerType hTTPServerType) {
        this.port = 4004;
        this.httpServerType = hTTPServerType;
        updateCastContext(castContext);
    }

    public boolean open(int i, boolean z) {
        this.port = i;
        if (open(z) != 0) {
            return true;
        }
        return false;
    }

    private void trackSinkServerStartFailed(int i, String str, String str2) throws JSONException {
        HashMap map = new HashMap();
        map.put("cast_protocol", "BDDLNA".toLowerCase(Locale.ROOT));
        map.put("state", "failure");
        map.put("err_msg", str);
        map.put("err_code", String.valueOf(i));
        map.put("err_exception", str2);
        TeaEventTrack.getInstance().trackSinkEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_START_SERVER, map);
    }

    public HTTPServerList(ContextManager.CastContext castContext, InetAddress[] inetAddressArr, int i, HTTPServerType hTTPServerType) {
        this.binds = inetAddressArr;
        this.port = i;
        this.httpServerType = hTTPServerType;
        updateCastContext(castContext);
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

    private void trackBDLinkStartServerResult(int i, int i2, int i3, int i4, int i5, int i6, String str, int i7) throws JSONException {
        Object obj;
        Object obj2;
        HashMap map = new HashMap();
        map.put("ip_count", String.valueOf(i));
        map.put("ipv4_count", String.valueOf(i2));
        map.put("ipv6_count", String.valueOf(i3));
        map.put("success_count", String.valueOf(i4));
        map.put("ipv4_success_count", String.valueOf(i5));
        map.put("ipv6_success_count", String.valueOf(i6));
        String str2 = "success";
        if (i4 > 0) {
            obj = "success";
        } else {
            obj = "failure";
        }
        map.put("result", obj);
        map.put("is_enable_link_local_ipv6", String.valueOf(this.enableBdlinkSinkLinkLocalIPv6));
        if (i5 > 0) {
            obj2 = "success";
        } else {
            obj2 = "failure";
        }
        map.put("ipv4_result", obj2);
        if (i6 <= 0) {
            str2 = "failure";
        }
        map.put("ipv6_result", str2);
        map.put("port", String.valueOf(i7));
        HashMap map2 = new HashMap();
        map2.put("address", str);
        this.mMonitor.sendSinkEvent("bdlink_start_server_result", map, map2);
        TeaEventTrack teaEventTrack = this.mTeaEventTrack;
        if (teaEventTrack != null) {
            teaEventTrack.trackSinkEvent("bytecastsdk_indicator_bdlink_start_server_result", map, map2);
        }
    }
}
