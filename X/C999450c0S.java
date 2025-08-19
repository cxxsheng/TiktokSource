package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.diamond.FeedStyleSwitchAnimParams;

/* renamed from: X.0c0S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final /* synthetic */ class C999450c0S {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FeedStyleSwitchAnimParams.Action.values().length];
        try {
            iArr[FeedStyleSwitchAnimParams.Action.SHOW_MASK.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.sky.dia.TriggerFeedStyleSwitchAnimEventKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FeedStyleSwitchAnimParams.Action.SHOW_DIALOG.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.bi.fu.sky.dia.TriggerFeedStyleSwitchAnimEventKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FeedStyleSwitchAnimParams.Action.HIDE_DIALOG.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.bi.fu.sky.dia.TriggerFeedStyleSwitchAnimEventKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FeedStyleSwitchAnimParams.Action.HIDE_MASK.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.bi.fu.sky.dia.TriggerFeedStyleSwitchAnimEventKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FeedStyleSwitchAnimParams.Action.ANIM_END.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.bi.fu.sky.dia.TriggerFeedStyleSwitchAnimEventKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
