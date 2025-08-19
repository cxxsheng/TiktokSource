package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.recommenduser.util.RecUserTrigger;

/* renamed from: X.13x3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public /* synthetic */ class C20218213x3 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RecUserTrigger.values().length];
        try {
            iArr[RecUserTrigger.EMPTY_UNREAD_DATA.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fo.pre.new14.RecUserDataUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RecUserTrigger.EMPTY_HISTORY_DATA.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fo.pre.new14.RecUserDataUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
