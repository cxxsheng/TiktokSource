package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("skylight_elements_dynamic_config_title_and_capsule")
/* renamed from: X.142J, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C142J {
    public static final String LIZ;
    public static final int LIZIZ;
    public static final String LIZJ;
    public static final int LIZLLL;
    public static final String LJ;
    public static final int LJFF;

    static {
        new C142J();
        C142K c142k = new C142K("有更新 ($)", "共 $ 人", "$ 个更新", 99, 99, 99);
        C142K c142k2 = (C142K) SettingsManager.getInstance().getValueSafely("skylight_elements_dynamic_config_title_and_capsule", C142K.class, c142k);
        if (c142k2 != null) {
            c142k = c142k2;
        }
        LIZ = c142k.LJFF();
        LIZIZ = c142k.LJI();
        LIZJ = c142k.LIZLLL();
        LIZLLL = c142k.LJ();
        LJ = c142k.LIZ();
        LJFF = c142k.LIZIZ();
    }
}
