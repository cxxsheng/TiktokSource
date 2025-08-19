package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

@ABKey("expand_dislike_scene_in_panel")
/* renamed from: X.0eQS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1092450eQS {
    public static final C1092610eQi LIZ;

    static {
        C1092610eQi c1092610eQi = new C1092610eQi();
        C1092610eQi c1092610eQi2 = (C1092610eQi) ABManager.getInstance().getValueSafely(true, "expand_dislike_scene_in_panel", 31744, C1092610eQi.class, c1092610eQi);
        if (c1092610eQi2 != null) {
            c1092610eQi = c1092610eQi2;
        }
        LIZ = c1092610eQi;
    }

    public static boolean LIZ(String enterFrom) {
        String[] strArrLIZ;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        C1092610eQi c1092610eQi = LIZ;
        if (!c1092610eQi.LIZIZ() || (strArrLIZ = c1092610eQi.LIZ()) == null || !ArraysKt___ArraysKt.contains(strArrLIZ, enterFrom)) {
            return false;
        }
        return true;
    }
}
