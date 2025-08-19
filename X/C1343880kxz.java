package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.music.uipack.DoubleBallLoadingDialog;

/* renamed from: X.0kxz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public /* synthetic */ class C1343880kxz {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DoubleBallLoadingDialog.CancelType.values().length];
        try {
            iArr[DoubleBallLoadingDialog.CancelType.GONE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.uip.DoubleBallLoadingDialog$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DoubleBallLoadingDialog.CancelType.VISIBLE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.mu.uip.DoubleBallLoadingDialog$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DoubleBallLoadingDialog.CancelType.VISIBLE_AFTER_5S.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.mu.uip.DoubleBallLoadingDialog$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
