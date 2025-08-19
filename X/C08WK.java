package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;

/* renamed from: X.08WK, reason: invalid class name */
/* loaded from: classes45.dex */
public /* synthetic */ class C08WK {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FeedFontMode.values().length];
        try {
            iArr[FeedFontMode.SCALE_100.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mix1.re.de.viewpresenter.CompilationDetailHeaderPresenter$setTextForMixDesc$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FeedFontMode.SCALE_115.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.mix1.re.de.viewpresenter.CompilationDetailHeaderPresenter$setTextForMixDesc$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FeedFontMode.SCALE_130.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.mix1.re.de.viewpresenter.CompilationDetailHeaderPresenter$setTextForMixDesc$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
