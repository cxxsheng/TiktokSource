package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.impl.CommonSubscribeManager;

/* renamed from: X.0FA1, reason: invalid class name */
/* loaded from: classes54.dex */
public /* synthetic */ class C0FA1 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CommonSubscribeManager.ServiceEnableReason.values().length];
        try {
            iArr[CommonSubscribeManager.ServiceEnableReason.MISS_EXP.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.com60.im.paneltask.CommonSubscribePanelTaskManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CommonSubscribeManager.ServiceEnableReason.TEEN_MODE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ho.com60.im.paneltask.CommonSubscribePanelTaskManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CommonSubscribeManager.ServiceEnableReason.GUEST_MODE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ho.com60.im.paneltask.CommonSubscribePanelTaskManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CommonSubscribeManager.ServiceEnableReason.NOT_LOGIN.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.ho.com60.im.paneltask.CommonSubscribePanelTaskManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
