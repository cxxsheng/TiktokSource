package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.jvm.internal.Intrinsics;

@ABKey("shader_opt")
/* renamed from: X.0jC5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1275740jC5 {

    @Group(isDefault = true, value = "default")
    public static final C1275770jC8 LIZ = new C1275770jC8();
    public static C1275770jC8 LIZIZ;

    public static C1275770jC8 LIZ() {
        C1275770jC8 c1275770jC8 = LIZIZ;
        if (c1275770jC8 != null) {
            Intrinsics.checkNotNull(c1275770jC8, "null cannot be cast to non-null type com.ss.android.ugc.aweme.opt.rt.ShaderOptConfig");
            return c1275770jC8;
        }
        return LIZ;
    }

    public static boolean LIZIZ() {
        if (LIZ().LIZJ() && LIZ().LIZLLL()) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ() {
        if (LIZ().LIZJ() && LIZ().LJ()) {
            return true;
        }
        return false;
    }
}
