package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.EmptySpannable;

/* renamed from: X.0ZC0, reason: invalid class name */
/* loaded from: classes15.dex */
public /* synthetic */ class C0ZC0 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[EmptySpannable.EmptyType.values().length];
        try {
            iArr[EmptySpannable.EmptyType.MIX.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.EmptySpannable$Factory$createRecentSettingAction$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
