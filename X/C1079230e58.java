package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.LongPressPanelClickEvent;

/* renamed from: X.0e58, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public /* synthetic */ class C1079230e58 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LongPressPanelClickEvent.values().length];
        try {
            iArr[LongPressPanelClickEvent.CLICK_IM_SHARE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.i.InfiniIMShareComponent$openIMLongPressDialog$onEventCallback$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LongPressPanelClickEvent.CLICK_SAVE_LOCAL.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.i.InfiniIMShareComponent$openIMLongPressDialog$onEventCallback$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LongPressPanelClickEvent.CLICK_SAVE_LOCAL_AFTER_PUBLISH.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.t.inf.i.InfiniIMShareComponent$openIMLongPressDialog$onEventCallback$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LongPressPanelClickEvent.CLICK_SAVE_DRAFT.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.t.inf.i.InfiniIMShareComponent$openIMLongPressDialog$onEventCallback$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LongPressPanelClickEvent.DISMISS_DIALOG.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.t.inf.i.InfiniIMShareComponent$openIMLongPressDialog$onEventCallback$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LongPressPanelClickEvent.CLICK_PUBLISH_PRIVATE.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.t.inf.i.InfiniIMShareComponent$openIMLongPressDialog$onEventCallback$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LongPressPanelClickEvent.ON_DIALOG_SHOW.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.t.inf.i.InfiniIMShareComponent$openIMLongPressDialog$onEventCallback$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LongPressPanelClickEvent.CLICK_LOADING_STATUS.ordinal()] = 8;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.s.a.u.aw.t.inf.i.InfiniIMShareComponent$openIMLongPressDialog$onEventCallback$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
