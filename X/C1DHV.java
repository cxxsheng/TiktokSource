package X;

import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.ss.ugc.live.sdk.msg.data.HeartbeatPacket;

/* renamed from: X.1DHV, reason: invalid class name */
/* loaded from: classes44.dex */
public interface C1DHV extends C1DGR, OnMessageListener {
    boolean needPluginMessageEnqueue();

    int pluginMessageIntType();

    String pluginMessageMethod();

    void processHeartbeatPacket(HeartbeatPacket.Builder builder);
}
