package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08HV, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08HV {
    public static final int LIZ(Object obj) {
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
            CatcherTrace.reportThrowable(e, "c.b.lo.l.vir.KtExtKt", "safeGetInt", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }

    public static final long LIZIZ(Object obj) {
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
            CatcherTrace.reportThrowable(e, "c.b.lo.l.vir.KtExtKt", "safeGetLong", "java/lang/Exception", ProfileManager.VERSION);
            return 0L;
        }
    }
}
