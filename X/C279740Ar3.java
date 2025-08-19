package X;

import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ar3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C279740Ar3 {
    public static final String LIZIZ(boolean z) {
        return z ? ProfileManager.VERSION : "0";
    }

    public static final boolean LIZ(Object obj, Object... args) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        Intrinsics.checkNotNullParameter(args, "args");
        for (Object obj2 : args) {
            if (Intrinsics.areEqual(obj2, obj)) {
                return true;
            }
        }
        return false;
    }
}
