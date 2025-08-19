package com.byted.cast.common.sink;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;

/* loaded from: classes43.dex */
public class ServerInfo {
    public String aliasName;
    public int cloudPreemptModel;
    public String deviceName;
    public int displayMode;
    public int forceResetMirrorPlayer;
    public int language;
    public int localPreemptModel;
    public int maxFps;
    public String networkName;
    public int playerType;
    public int remotePort;
    public String resolution;
    public int serverPort;
    public int serviceStatus;
    public boolean showFps;
    public int surfaceType;
    public int remotePortMirror = -1;
    public int remotePortBDLINK = -1;
    public String protocols = "";
    public String portInfo = "";
    public long netDelay = -1;
    public String rtmpUrl = "";
    public String flvUrl = "";
    public String httpUrl = "";
    public String httpPlayUrl = "";

    public ServerInfo() {
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ServiceInfo{serviceStatus='");
        sb.append(this.serviceStatus);
        sb.append('\'');
        sb.append(", deviceName='");
        sb.append(this.deviceName);
        sb.append('\'');
        sb.append(", aliasName=");
        sb.append(this.aliasName);
        sb.append(", networkName=");
        sb.append(this.networkName);
        sb.append(", remotePort='");
        sb.append(this.remotePort);
        sb.append('\'');
        sb.append(", remotePortMirror='");
        sb.append(this.remotePortMirror);
        sb.append('\'');
        sb.append(", remotePortBDLINK='");
        sb.append(this.remotePortBDLINK);
        sb.append('\'');
        sb.append(", protocols=");
        sb.append(this.protocols);
        sb.append(", serverPort=");
        sb.append(this.serverPort);
        sb.append(", resolution=");
        sb.append(this.resolution);
        sb.append(", portInfo='");
        sb.append(this.portInfo);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void appendPortInfo(Map<String, CallbackServerInfo> map) {
        for (Map.Entry<String, CallbackServerInfo> entry : map.entrySet()) {
            if (entry.getKey().equals("ByteLink")) {
                this.protocols = this.protocols.concat("ByteLink,");
                this.remotePortMirror = entry.getValue().serverInfo.serverPort;
            }
            if (entry.getKey().equals("BDLink")) {
                this.protocols = this.protocols.concat("BDLink,");
                this.remotePortBDLINK = entry.getValue().serverInfo.serverPort;
            }
        }
    }

    public ServerInfo(String str, String str2, int i) {
        this.deviceName = str;
        this.aliasName = str2;
        this.serverPort = i;
    }
}
