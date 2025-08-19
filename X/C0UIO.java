package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.profile.cardentry.CardReportEvent;

/* renamed from: X.0UIO, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UIO {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CardReportEvent.values().length];
        try {
            iArr[CardReportEvent.SHOW.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pr.ExploreStoresEntryService$initCardEntry$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
