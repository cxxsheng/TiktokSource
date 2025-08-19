package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.arsc.ArscCompressComposeExperiment;

@ABKey("arsc_compress_hook_ab_v3")
/* renamed from: X.19v6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21734919v6 {

    @Group(isDefault = true, value = "关闭所有优化")
    public static final C21735319vA LIZ = new C21735319vA();

    static {
        new C21735319vA();
    }

    public static C21735319vA LIZ() {
        if (((C21735219v9) ArscCompressComposeExperiment.LIZIZ.getValue()).LIZIZ) {
            return LIZ;
        }
        ABManager aBManager = ABManager.getInstance();
        C21735319vA c21735319vA = LIZ;
        C21735319vA c21735319vA2 = (C21735319vA) aBManager.getValueSafely(true, "arsc_compress_hook_ab_v3", 31744, C21735319vA.class, c21735319vA);
        if (c21735319vA2 != null) {
            return c21735319vA2;
        }
        return c21735319vA;
    }
}
