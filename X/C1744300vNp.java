package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;

@SettingsKey("im_text_max_length_android")
/* renamed from: X.0vNp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1744300vNp {

    @Group(isDefault = true, value = "默认关闭")
    public static final C1744310vNq LIZ;
    public static final int LIZIZ;
    public static final int LIZJ;
    public static final int LIZLLL;
    public static final boolean LJ;
    public static final boolean LJFF;
    public static final boolean LJI;

    static {
        C1744310vNq c1744310vNq = new C1744310vNq(LivePhotoEditExperiments.DEFAULT, 1024, 16000, true, true, false);
        LIZ = c1744310vNq;
        try {
            C1744310vNq c1744310vNq2 = (C1744310vNq) SettingsManager.getInstance().getValueSafely("im_text_max_length_android", C1744310vNq.class, c1744310vNq);
            if (c1744310vNq2 != null) {
                c1744310vNq = c1744310vNq2;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.ex.ImMaxMsgTextLengthTo16KOpt", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            c1744310vNq = LIZ;
        }
        LIZIZ = c1744310vNq.LJFF();
        LIZJ = c1744310vNq.LIZ();
        LIZLLL = c1744310vNq.LIZJ();
        LJ = c1744310vNq.LJ();
        LJFF = c1744310vNq.LIZLLL();
        LJI = c1744310vNq.LIZIZ();
    }
}
