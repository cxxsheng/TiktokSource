package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.FetchGenericTemplateScene;

/* renamed from: X.0UAH, reason: invalid class name */
/* loaded from: classes11.dex */
public /* synthetic */ class C0UAH {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FetchGenericTemplateScene.values().length];
        try {
            iArr[FetchGenericTemplateScene.Default.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.ef.sli9.re.bu.GenericTemplateRecommendComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FetchGenericTemplateScene.AIRecommendResultTimeout.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.ef.sli9.re.bu.GenericTemplateRecommendComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FetchGenericTemplateScene.UploadReuseTarotFeature.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.t.inf.ef.sli9.re.bu.GenericTemplateRecommendComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FetchGenericTemplateScene.ShootReuseSafeFrame.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.t.inf.ef.sli9.re.bu.GenericTemplateRecommendComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
