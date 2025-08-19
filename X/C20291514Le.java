package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.hangout.feed.api.CardRequestParam;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.14Le, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public /* synthetic */ class C20291514Le {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CardRequestParam.PullTrigger.values().length];
        try {
            iArr[CardRequestParam.PullTrigger.INIT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.han.ca.HangoutCardDataManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CardRequestParam.PullTrigger.REFRESH.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.han.ca.HangoutCardDataManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
