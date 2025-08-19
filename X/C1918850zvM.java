package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("ug_tile_guide_config")
/* renamed from: X.0zvM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1918850zvM {

    @Group
    public static final C1918710zv8 LIZ = new C1918710zv8(0);
    public static C1918710zv8 LIZIZ;

    public static C1918710zv8 LIZ() {
        C1918710zv8 c1918710zv8;
        if (LIZIZ == null) {
            try {
                SettingsManager settingsManager = SettingsManager.getInstance();
                c1918710zv8 = LIZ;
                C1918710zv8 c1918710zv82 = (C1918710zv8) settingsManager.getValueSafely("ug_tile_guide_config", C1918710zv8.class, c1918710zv8);
                if (c1918710zv82 != null) {
                    c1918710zv8 = c1918710zv82;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.til.TileGuideConfigSettings", "getTileConfig", "java/lang/Exception", ProfileManager.VERSION);
                c1918710zv8 = LIZ;
            }
            LIZIZ = c1918710zv8;
        }
        return LIZIZ;
    }
}
