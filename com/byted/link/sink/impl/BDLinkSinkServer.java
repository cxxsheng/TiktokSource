package com.byted.link.sink.impl;

import android.content.Context;
import com.byted.cast.common.Constants;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.Logger;
import com.byted.cast.common.NetworkUtil;
import com.byted.cast.common.TeaEventTrack;
import com.byted.cast.common.sink.IServerListener;
import com.byted.cast.common.sink.ServerInfo;
import com.byted.cast.linkcommon.cybergarage.http.HTTPRequest;
import com.byted.cast.linkcommon.cybergarage.http.HTTPRequestListener;
import com.byted.cast.linkcommon.cybergarage.http.HTTPServer;
import com.byted.cast.linkcommon.cybergarage.http.HTTPServerList;
import com.byted.cast.linkcommon.cybergarage.http.HTTPServerType;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import org.json.JSONException;

/* loaded from: classes43.dex */
public class BDLinkSinkServer implements HTTPRequestListener {
    public ContextManager.CastContext castContext;
    public Context context;
    public HTTPRequestListener httpRequestListener;
    public IServerListener serverListener;
    public TeaEventTrack teaEventTrack;
    public final int[] defaultPortArray = Constants.BDLINK_DEFAULT_PORT_ARRAY;
    public int httpPort = 3530;
    public final HTTPServerList httpServerList = new HTTPServerList(null, null, this.httpPort, HTTPServerType.BDLINK_SINK);
    public boolean enableBdlinkSinkLinkLocalIPv6 = false;

    public int getHTTPPort() {
        return this.httpPort;
    }

    public String getServerIPv6() {
        return this.httpServerList.getFirstIPv6Address();
    }

    public String getServerIp() {
        return this.httpServerList.getFirstIPv4Address();
    }

    public void stopServer() {
        Logger.i("BDLinkSinkServer", "stop HTTP Server");
        this.httpServerList.stop();
        this.httpServerList.close();
        this.httpServerList.clear();
    }

    private void setHTTPPort(int i) {
        this.httpPort = i;
    }

    public void setContext(Context context) {
        this.context = context;
    }

    public void setRequestListener(HTTPRequestListener hTTPRequestListener) {
        this.httpRequestListener = hTTPRequestListener;
    }

    public void setServerListener(IServerListener iServerListener) {
        this.serverListener = iServerListener;
    }

    @Override // com.byted.cast.linkcommon.cybergarage.http.HTTPRequestListener
    public void httpRequestRecieved(HTTPRequest hTTPRequest) {
        HTTPRequestListener hTTPRequestListener = this.httpRequestListener;
        if (hTTPRequestListener != null) {
            hTTPRequestListener.httpRequestRecieved(hTTPRequest);
        }
    }

    private void notifyStartServerSuccess(ServerInfo serverInfo) {
        IServerListener iServerListener = this.serverListener;
        if (iServerListener == null) {
            return;
        }
        iServerListener.onStart(2, serverInfo);
    }

    public boolean startServer(String str) throws JSONException {
        Logger.i("BDLinkSinkServer", "start HTTP Server");
        if (NetworkUtil.getCurrentNetworkType(this.context) == NetworkUtil.NetworkType.NONE) {
            Logger.w("BDLinkSinkServer", "BDLink start server failure, cause network NONE");
            ContextManager.getMonitor(null).sendSinkEvent("BDLink_Start_Server_Info", "BDLink start server failure, cause network NONE");
            trackStartServerFailureEvent("BDLink start server failure, cause network NONE", 1, 0);
            notifyStartServerFailure(23000001, "BDLink start server error due to network not available");
            return false;
        }
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        if (this.httpServerList.size() > 0) {
            for (int i = 0; i < this.httpServerList.size(); i++) {
                HTTPServer hTTPServer = this.httpServerList.getHTTPServer(i);
                if (hTTPServer != null && hTTPServer.isOpened()) {
                    ServerInfo serverInfo = new ServerInfo();
                    serverInfo.deviceName = str;
                    serverInfo.serverPort = getHTTPPort();
                    notifyStartServerSuccess(serverInfo);
                    return true;
                }
            }
        }
        for (int i2 : this.defaultPortArray) {
            setHTTPPort(i2);
            if (this.httpServerList.openBDLink(i2)) {
                this.httpServerList.addRequestListener(this);
                this.httpServerList.start();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Start server success, server port:");
                sb.append(getHTTPPort());
                trackStartServerSuccessEvent(StringBuilderCache.release(sb), getHTTPPort(), lValueOf);
                ServerInfo serverInfo2 = new ServerInfo();
                serverInfo2.deviceName = str;
                serverInfo2.serverPort = getHTTPPort();
                notifyStartServerSuccess(serverInfo2);
                return true;
            }
        }
        int iOpenUseRandomPort = this.httpServerList.openUseRandomPort();
        if (iOpenUseRandomPort > 0) {
            setHTTPPort(iOpenUseRandomPort);
            this.httpServerList.addRequestListener(this);
            this.httpServerList.start();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Start server success, server port:");
            sb2.append(getHTTPPort());
            trackStartServerSuccessEvent(StringBuilderCache.release(sb2), getHTTPPort(), lValueOf);
            ServerInfo serverInfo3 = new ServerInfo();
            serverInfo3.deviceName = str;
            serverInfo3.serverPort = getHTTPPort();
            notifyStartServerSuccess(serverInfo3);
            return true;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("start server failure, port:");
        sb3.append(iOpenUseRandomPort);
        trackStartServerFailureEvent(StringBuilderCache.release(sb3), 2, iOpenUseRandomPort);
        notifyStartServerFailure(23000002, "BDLink start server error due to no available port");
        return false;
    }

    private void notifyStartServerFailure(int i, String str) {
        IServerListener iServerListener = this.serverListener;
        if (iServerListener == null) {
            return;
        }
        iServerListener.onError(2, i, str);
    }

    public void init(Context context, ContextManager.CastContext castContext) {
        this.context = context;
        this.castContext = castContext;
        this.teaEventTrack = ContextManager.getTeaEventTrack(castContext);
        this.enableBdlinkSinkLinkLocalIPv6 = ContextManager.getConfigManager(castContext).getInitConfig().isEnableBdlinkSinkLinkLocalIPv6();
        this.httpServerList.updateCastContext(castContext);
    }

    private void trackStartServerFailureEvent(String str, int i, int i2) throws JSONException {
        Logger.w("BDLinkSinkServer", str);
        HashMap map = new HashMap();
        map.put(MiPushMessage.KEY_CONTENT, str);
        map.put("error_code", String.valueOf(i));
        map.put("port", String.valueOf(i2));
        map.put("is_enable_link_local_ipv6", String.valueOf(this.enableBdlinkSinkLinkLocalIPv6));
        ContextManager.getMonitor(null).sendSinkEvent("BDLink_Start_Server_Failure", map);
        trackStartServerForTea("failure", String.valueOf(i), i2, null);
    }

    private void trackStartServerSuccessEvent(String str, int i, Long l) throws JSONException {
        Logger.i("BDLinkSinkServer", str);
        HashMap map = new HashMap();
        map.put(MiPushMessage.KEY_CONTENT, str);
        map.put("port", String.valueOf(i));
        map.put("is_enable_link_local_ipv6", String.valueOf(this.enableBdlinkSinkLinkLocalIPv6));
        ContextManager.getMonitor(null).sendSinkEvent("BDLink_Start_Server_Success", map);
        trackStartServerForTea("success", "0", i, l);
    }

    private void trackStartServerForTea(String str, String str2, int i, Long l) throws JSONException {
        HashMap map = new HashMap();
        map.put("state", str);
        map.put("port", String.valueOf(i));
        map.put("err_code", str2);
        map.put("is_enable_link_local_ipv6", String.valueOf(this.enableBdlinkSinkLinkLocalIPv6));
        map.put("cast_protocol", "BDLink");
        if (l != null) {
            map.put("cast_duration", String.valueOf(System.currentTimeMillis() - l.longValue()));
        }
        TeaEventTrack teaEventTrack = this.teaEventTrack;
        if (teaEventTrack != null) {
            teaEventTrack.trackSinkEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_START_SERVER, map);
        }
    }
}
