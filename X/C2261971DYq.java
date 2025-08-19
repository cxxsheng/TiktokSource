package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.recorder.ProfileLabelRecorder;

/* renamed from: X.1DYq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public /* synthetic */ class C2261971DYq {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ProfileLabelRecorder.DISMISS_REASON.values().length];
        try {
            iArr[ProfileLabelRecorder.DISMISS_REASON.SHOW.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab2.pos.rec1.PostTabItemVisibleObserver$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ProfileLabelRecorder.DISMISS_REASON.CLICK.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.tab2.pos.rec1.PostTabItemVisibleObserver$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
