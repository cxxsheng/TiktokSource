package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.profile.dot.DotAction;

/* renamed from: X.0XTM, reason: invalid class name */
/* loaded from: classes14.dex */
public /* synthetic */ class C0XTM {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DotAction.values().length];
        try {
            iArr[DotAction.Hide.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.com3.ba.ProfileMoreComponent$initDotHandler$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DotAction.Show.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.si.com3.ba.ProfileMoreComponent$initDotHandler$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
