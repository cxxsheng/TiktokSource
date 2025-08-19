package X;

import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C6Z, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C6Z {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(String str) {
        HashMap map = new HashMap();
        map.put("event_name", str);
        map.put("opened", C0C58.LJIIL().LIZIZ);
        map.put("link_mic_id", C0C58.LJIIL().LJFF);
        map.put("state", C0C7H.LJIIJ().LIZIZ);
        map.put("mode", Integer.valueOf(C0C7H.LJIIJ().LJI));
        LiveTraceLogger.inst().LJIIJJI("ttlive_interact", map);
    }

    @JvmStatic
    public static final void LIZIZ(String event, String str) {
        Intrinsics.checkNotNullParameter(event, "event");
        HashMap map = new HashMap();
        map.put("event_name", event);
        map.put(MiPushMessage.KEY_EXTRA, str);
        map.put("opened", C0C58.LJIIL().LIZIZ);
        map.put("link_mic_id", C0C58.LJIIL().LJFF);
        map.put("state", C0C7H.LJIIJ().LIZIZ);
        LiveTraceLogger.inst().LJIIJJI("ttlive_interact", map);
    }
}
