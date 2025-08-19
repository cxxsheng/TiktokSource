package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@ABKey("search_interaction_comment_style")
/* renamed from: X.01fi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C433901fi {
    public static Integer LIZ;

    @JvmStatic
    public static final int LIZ() {
        if (LIZ == null) {
            LIZ = Integer.valueOf(ABManager.getInstance().getIntValue(true, "search_interaction_comment_style", 31744, 0));
        }
        Integer num = LIZ;
        Intrinsics.checkNotNull(num, "null cannot be cast to non-null type kotlin.Int");
        return num.intValue();
    }

    @JvmStatic
    public static final boolean LIZIZ(String str) {
        if (Intrinsics.areEqual(str, "general_search")) {
            if (LIZ() == 2 || LIZ() == 3) {
                return true;
            }
            return false;
        }
        return false;
    }
}
