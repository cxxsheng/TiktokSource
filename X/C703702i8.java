package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.openplatform_ofg_api.jsbridge.entity.InvokeStatus;

/* renamed from: X.02i8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public /* synthetic */ class C703702i8 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[InvokeStatus.values().length];
        try {
            iArr[InvokeStatus.CAN_NOT_INVOKE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ope5.j.jsb1.GlobalXBridgeAuthenticator$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InvokeStatus.CAN_NOT_INVOKE_BUT_DO_NOT_INTERCEPT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ope5.j.jsb1.GlobalXBridgeAuthenticator$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
