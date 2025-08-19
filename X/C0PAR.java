package X;

import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamSycnInfoConfig;
import com.ss.bytertc.engine.type.NetworkQualityStats;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PAR, reason: invalid class name */
/* loaded from: classes8.dex */
public final /* synthetic */ class C0PAR {
    public static void LIZ(String from, String message) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(message, "message");
    }

    public static void LIZIZ(String rtcRoomId, String interactId) {
        Intrinsics.checkNotNullParameter(rtcRoomId, "rtcRoomId");
        Intrinsics.checkNotNullParameter(interactId, "interactId");
    }

    public static void LIZJ(String rtcRoomId, String interactId) {
        Intrinsics.checkNotNullParameter(rtcRoomId, "rtcRoomId");
        Intrinsics.checkNotNullParameter(interactId, "interactId");
    }

    public static void LIZLLL(NetworkQualityStats localQuality, NetworkQualityStats[] remoteQualities) {
        Intrinsics.checkNotNullParameter(localQuality, "localQuality");
        Intrinsics.checkNotNullParameter(remoteQualities, "remoteQualities");
    }

    public static void LJ(RemoteStreamKey key, StreamSycnInfoConfig.SyncInfoStreamType type, ByteBuffer data) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(data, "data");
    }
}
