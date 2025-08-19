package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.homepage.multitabs.utils.MultiTabChangeEvent;

/* renamed from: X.1BKM, reason: invalid class name */
/* loaded from: classes42.dex */
public /* synthetic */ class C1BKM {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MultiTabChangeEvent.Reason.values().length];
        try {
            iArr[MultiTabChangeEvent.Reason.HOT_SWITCH.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.tab.bu.RecommendHomeTab$topTabChangeListener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MultiTabChangeEvent.Reason.USER_LOGIN.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ho.tab.bu.RecommendHomeTab$topTabChangeListener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
