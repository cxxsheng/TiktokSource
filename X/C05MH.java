package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.widget.pageguide.PreviewLiveTabGuideScene;

/* renamed from: X.05MH, reason: invalid class name */
/* loaded from: classes23.dex */
public /* synthetic */ class C05MH {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PreviewLiveTabGuideScene.values().length];
        try {
            iArr[PreviewLiveTabGuideScene.DIALOG_WITH_TEXT_STYLE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.livetabrecom.ComplexPreviewTabLiveGuideWidget$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PreviewLiveTabGuideScene.DIALOG_WITH_ICON_STYLE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.w.livetabrecom.ComplexPreviewTabLiveGuideWidget$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
