package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.container.common.feedstyle.NearbyFeedStyleAnimEvent;

/* renamed from: X.0bmG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public /* synthetic */ class C990650bmG {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[NearbyFeedStyleAnimEvent.AnimStyle.values().length];
        try {
            iArr[NearbyFeedStyleAnimEvent.AnimStyle.DIALOG.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.vie1.NearbyFullFeedStyleVM$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NearbyFeedStyleAnimEvent.AnimStyle.NORMAL.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.bi.fu.vie1.NearbyFullFeedStyleVM$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NearbyFeedStyleAnimEvent.AnimStyle.RED_DOT.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.bi.fu.vie1.NearbyFullFeedStyleVM$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
