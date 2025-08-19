package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("live_init_anr_entrance_fix_v2")
/* renamed from: X.01Qa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C372501Qa {

    @Group(isDefault = true, value = "默认配置")
    public static final C14OM LIZ;
    public static final C14OM LIZIZ;

    static {
        C14OM c14om = new C14OM();
        LIZ = c14om;
        C14OM c14om2 = (C14OM) C385001Uv.LJ("ab_repo_cold_boot").LJII("live_init_anr_entrance_fix_v2", "com/ss/android/ugc/aweme/ab/LiveAnrEntranceFixOptV2", C14OM.class, c14om, "ExpGroup1");
        if (c14om2 != null) {
            c14om = c14om2;
        }
        LIZIZ = c14om;
    }
}
