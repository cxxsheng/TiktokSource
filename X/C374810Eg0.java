package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.hangout.desktopguide.base.BaseHangoutWidgetBridge;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Eg0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public /* synthetic */ class C374810Eg0 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[BaseHangoutWidgetBridge.ForbidType.values().length];
        try {
            iArr[BaseHangoutWidgetBridge.ForbidType.TEEN_MODE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.han.des.summary.HangoutWidget42Bridge$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BaseHangoutWidgetBridge.ForbidType.GUEST_MODE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.han.des.summary.HangoutWidget42Bridge$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
