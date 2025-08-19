package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce_challenge_impl.duet.ChallengeTaskDuetSelectEvent;

/* renamed from: X.04Dc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public /* synthetic */ class C1103304Dc {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ChallengeTaskDuetSelectEvent.Producer.values().length];
        try {
            iArr[ChallengeTaskDuetSelectEvent.Producer.ICON_LIST.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com15.due.CommerceChallengeTaskDuetView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
