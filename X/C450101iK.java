package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("hp_render_optimize")
/* renamed from: X.01iK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C450101iK {

    @Group(isDefault = true, value = "线上对照")
    public static final C450201iL LIZ = new C450201iL(0, 1, 1800L);
    public static C450201iL LIZIZ;

    public static C450201iL LIZ() {
        C450201iL c450201iL = LIZIZ;
        if (c450201iL != null) {
            return c450201iL;
        }
        C450201iL c450201iL2 = (C450201iL) SettingsManager.getInstance().getValueSafely("hp_render_optimize", C450201iL.class, LIZ);
        LIZIZ = c450201iL2;
        return c450201iL2;
    }
}
