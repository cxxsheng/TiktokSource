package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.keywords.RecommendKeywordUIManager;

/* renamed from: X.0GXS, reason: invalid class name */
/* loaded from: classes2.dex */
public /* synthetic */ class C0GXS {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RecommendKeywordUIManager.LineStatus.values().length];
        try {
            iArr[RecommendKeywordUIManager.LineStatus.Single.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.fus.keywords.RecommendKeywordUIManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
