package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.searcharticle.detail.view.ArticleNestedLinearLayout;

/* renamed from: X.0hv7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public /* synthetic */ class C1226780hv7 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ArticleNestedLinearLayout.NestedViewHelper.NestedViewType.values().length];
        try {
            iArr[ArticleNestedLinearLayout.NestedViewHelper.NestedViewType.TOP.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.searcharticle.de.v.ArticleNestedLinearLayout$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ArticleNestedLinearLayout.NestedViewHelper.NestedViewType.MID.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.searcharticle.de.v.ArticleNestedLinearLayout$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ArticleNestedLinearLayout.NestedViewHelper.NestedViewType.BOTTOM.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.searcharticle.de.v.ArticleNestedLinearLayout$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
