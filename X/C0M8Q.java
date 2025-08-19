package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.SaveMediaEntrance;

/* renamed from: X.0M8Q, reason: invalid class name */
/* loaded from: classes6.dex */
public /* synthetic */ class C0M8Q {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SaveMediaEntrance.Status.values().length];
        try {
            iArr[SaveMediaEntrance.Status.Loading.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.mediaselectpage.cho1.SaveMediaEntrance$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SaveMediaEntrance.Status.Success.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.bu.mediaselectpage.cho1.SaveMediaEntrance$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SaveMediaEntrance.Status.Failed.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.i.bu.mediaselectpage.cho1.SaveMediaEntrance$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
