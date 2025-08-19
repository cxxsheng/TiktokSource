package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.DiffAction;

/* renamed from: X.0UI5, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UI5 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DiffAction.values().length];
        try {
            iArr[DiffAction.ADD.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.com8.DmHelperLegacy$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DiffAction.REMOVE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.com8.DmHelperLegacy$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
