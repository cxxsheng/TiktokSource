package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.text.StringsKt__StringsKt;

@SettingsKey("familiar_recommend_postscript_guide_config")
/* renamed from: X.0bAU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C967230bAU {

    @Group(isDefault = true, value = "默认配置")
    public static final C967240bAV LIZ = new C967240bAV();

    public static String LIZ() {
        String strLIZIZ = LIZIZ().LIZIZ();
        if (strLIZIZ != null && (!StringsKt__StringsKt.isBlank(strLIZIZ))) {
            return strLIZIZ;
        }
        return "留下你的想法";
    }

    public static final C967240bAV LIZIZ() {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C967240bAV c967240bAV = LIZ;
            C967240bAV c967240bAV2 = (C967240bAV) settingsManager.getValueSafely("familiar_recommend_postscript_guide_config", C967240bAV.class, c967240bAV);
            if (c967240bAV2 != null) {
                return c967240bAV2;
            }
            return c967240bAV;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.rec2.postscript.FRPostscriptGuideConfigSettings", "gva", "java/lang/Exception", ProfileManager.VERSION);
            return LIZ;
        }
    }
}
