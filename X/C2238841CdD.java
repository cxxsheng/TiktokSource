package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.live.msgcenter.MsgCenter;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CdD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2238841CdD {
    public static final void LIZ(C20300514Oq c20300514Oq) {
        Intrinsics.checkNotNullParameter(c20300514Oq, "<this>");
        MsgCenter.a.LJFF(new C2236861Ca1("life_live_unit_section", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("section", c20300514Oq)), null, 4));
    }

    public static final int LIZIZ(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        try {
            if (obj instanceof Integer) {
                return ((Number) obj).intValue();
            }
            if (obj instanceof Double) {
                return (int) ((Number) obj).doubleValue();
            }
            if (obj instanceof String) {
                return Integer.parseInt((String) obj);
            }
            return 0;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.vir.KtExtKt", "safeGetInt", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }

    public static final long LIZJ(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        try {
            if (obj instanceof Long) {
                return ((Number) obj).longValue();
            }
            if (obj instanceof Double) {
                return (long) ((Number) obj).doubleValue();
            }
            if (obj instanceof String) {
                return Long.parseLong((String) obj);
            }
            if (obj instanceof Integer) {
                return ((Number) obj).intValue();
            }
            return 0L;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.vir.KtExtKt", "safeGetLong", "java/lang/Exception", ProfileManager.VERSION);
            return 0L;
        }
    }
}
