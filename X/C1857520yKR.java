package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("im_fts_optimize_v2_setting")
/* renamed from: X.0yKR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1857520yKR {

    @Group(isDefault = true)
    public static final C1857530yKS LIZ;
    public static final String LIZIZ;
    public static final String LIZJ;
    public static final String LIZLLL;

    static {
        C1857530yKS c1857530yKS = new C1857530yKS("功能", "更多功能", "搜索功能");
        LIZ = c1857530yKS;
        try {
            C1857530yKS c1857530yKS2 = (C1857530yKS) SettingsManager.getInstance().getValueSafely("im_fts_optimize_v2_setting", C1857530yKS.class, c1857530yKS);
            if (c1857530yKS2 != null) {
                c1857530yKS = c1857530yKS2;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ab.IMFTSOptimizeV2Setting", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            c1857530yKS = LIZ;
        }
        String strLIZIZ = c1857530yKS.LIZIZ();
        if (strLIZIZ == null) {
            strLIZIZ = "功能";
        }
        LIZIZ = strLIZIZ;
        String strLIZ = c1857530yKS.LIZ();
        if (strLIZ == null) {
            strLIZ = "更多功能";
        }
        LIZJ = strLIZ;
        String strLIZJ = c1857530yKS.LIZJ();
        if (strLIZJ == null) {
            strLIZJ = "搜索功能";
        }
        LIZLLL = strLIZJ;
    }
}
