package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.closefriends.moment.longpresspanel.SocialStatus;

/* renamed from: X.0UIq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public /* synthetic */ class C774250UIq {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SocialStatus.values().length];
        try {
            iArr[SocialStatus.PREPARE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.mom.longpresspanel.ImVerLargeView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SocialStatus.SEND_MSG.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.clo.mom.longpresspanel.ImVerLargeView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
