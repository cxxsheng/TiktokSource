package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.profile.dot.DotEvent;

/* renamed from: X.0XUu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public /* synthetic */ class C853850XUu {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DotEvent.values().length];
        try {
            iArr[DotEvent.NODE_INIT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.credential.com3.MPFAccountCredentialProfileDotComponent$dotEventListener$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
