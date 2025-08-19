package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.radar.IRadarTransmitter;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.13XD, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13XD {
    public static final C13XD LIZ = new C13XD();

    public final void onEvent(String eventName, JSONObject extra) {
        IRadarTransmitter iRadarTransmitterLJIIIIZZ;
        IRadarTransmitter iRadarTransmitterLJIIIIZZ2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(extra, "extra");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SIM-RADAR-");
        sb.append(eventName);
        StringBuilderCache.release(sb);
        if (!PlayerSettingCenter.isSimRadarLogWithLogcat() && (iRadarTransmitterLJIIIIZZ = C20059413Tx.LJIIIIZZ()) != null && iRadarTransmitterLJIIIIZZ.remoteTransmitEnabled() && (iRadarTransmitterLJIIIIZZ2 = C20059413Tx.LJIIIIZZ()) != null) {
            iRadarTransmitterLJIIIIZZ2.transmitEvent(eventName, extra);
        }
    }
}
