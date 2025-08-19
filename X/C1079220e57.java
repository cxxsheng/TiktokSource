package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.LongPressPanelClickEvent;

/* renamed from: X.0e57, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public /* synthetic */ class C1079220e57 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LongPressPanelClickEvent.values().length];
        try {
            iArr[LongPressPanelClickEvent.CLICK_IM_SHARE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.PublishIMShareComponent$openIMLongPressDialog$builder$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LongPressPanelClickEvent.DISMISS_DIALOG.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sha.PublishIMShareComponent$openIMLongPressDialog$builder$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LongPressPanelClickEvent.CLICK_PUBLISH_PRIVATE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sha.PublishIMShareComponent$openIMLongPressDialog$builder$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LongPressPanelClickEvent.ON_DIALOG_SHOW.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.sha.PublishIMShareComponent$openIMLongPressDialog$builder$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LongPressPanelClickEvent.CLICK_LOADING_STATUS.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.sha.PublishIMShareComponent$openIMLongPressDialog$builder$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
