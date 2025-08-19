package X;

import com.bytedance.android.gamecp.base.gamedetail.AudienceReserveSmallBtnConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1210, reason: invalid class name */
/* loaded from: classes35.dex */
public /* synthetic */ class AnonymousClass1210 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AudienceReserveSmallBtnConfig.State.values().length];
        try {
            iArr[AudienceReserveSmallBtnConfig.State.RESERVE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.ba.gam2.AudienceReserveSmallBtnConfig$BtnUIStyleV2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AudienceReserveSmallBtnConfig.State.CANCEL_RESERVE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.g.ba.gam2.AudienceReserveSmallBtnConfig$BtnUIStyleV2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
