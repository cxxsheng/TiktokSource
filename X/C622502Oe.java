package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Oe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C622502Oe {
    public static final boolean LIZ(Class<?> cls) throws IllegalAccessException, IllegalArgumentException {
        Object obj;
        Intrinsics.checkNotNullParameter(cls, "<this>");
        if (!cls.isPrimitive()) {
            try {
                obj = cls.getField("TYPE").get(null);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.lang.Class<*>");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.vid105", "ispri9pac", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (!((Class) obj).isPrimitive()) {
                if (!Intrinsics.areEqual(cls, String.class)) {
                    return false;
                }
            }
        }
        return true;
    }
}
