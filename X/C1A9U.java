package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.homepage.edit.PinTopDismissReason;

/* renamed from: X.1A9U, reason: invalid class name */
/* loaded from: classes42.dex */
public /* synthetic */ class C1A9U {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PinTopDismissReason.values().length];
        try {
            iArr[PinTopDismissReason.CONFIRM.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.bub.pop1.pin14.HomePagePinTopPopViewTask$tryShowPinTopComponent$1$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
