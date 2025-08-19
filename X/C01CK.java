package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("live_init_architecture_delayunit_thread")
/* renamed from: X.01CK, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01CK {

    @Group(isDefault = true, value = "线上默认")
    public static final C21254517zo LIZ;
    public static final C21254517zo LIZIZ;

    static {
        C21254517zo c21254517zo = new C21254517zo();
        LIZ = c21254517zo;
        C21254517zo c21254517zo2 = (C21254517zo) C385001Uv.LJ("ab_repo_cold_boot").LJII("live_init_architecture_delayunit_thread", "com/ss/android/ugc/aweme/feed/experiments/LiveInitArchitectureDelayUnitThread", C21254517zo.class, c21254517zo, "default");
        if (c21254517zo2 == null) {
            c21254517zo2 = new C21254517zo();
        }
        LIZIZ = c21254517zo2;
    }
}
