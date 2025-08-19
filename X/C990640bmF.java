package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.SwitchFeedStyleEvent;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.container.common.feedstyle.NearbyFeedStyleAnimEvent;

/* renamed from: X.0bmF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public /* synthetic */ class C990640bmF {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[NearbyFeedStyleAnimEvent.AnimStyle.values().length];
        try {
            iArr[NearbyFeedStyleAnimEvent.AnimStyle.DIALOG.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.con.im.NearbyC2FeedStyleVM$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NearbyFeedStyleAnimEvent.AnimStyle.NORMAL.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.lo.aw.groupon.con.im.NearbyC2FeedStyleVM$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[SwitchFeedStyleEvent.ClickArea.values().length];
        try {
            iArr2[SwitchFeedStyleEvent.ClickArea.SWITCH.ordinal()] = 1;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.lo.aw.groupon.con.im.NearbyC2FeedStyleVM$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[SwitchFeedStyleEvent.ClickArea.DIALOG_ANIM.ordinal()] = 2;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.lo.aw.groupon.con.im.NearbyC2FeedStyleVM$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[SwitchFeedStyleEvent.ClickArea.NORMAL_ANIM.ordinal()] = 3;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.lo.aw.groupon.con.im.NearbyC2FeedStyleVM$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
    }
}
