package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.visual_speech.constant.VisualSpeechPanelLifecycle;

/* renamed from: X.19VP, reason: invalid class name */
/* loaded from: classes40.dex */
public /* synthetic */ class C19VP {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[VisualSpeechPanelLifecycle.values().length];
        try {
            iArr[VisualSpeechPanelLifecycle.SHOW.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.vis3.q.gen.VisualSpeechContainerPresenter$onSyncBind$2$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
