package X;

import com.bytedance.android.gamecp.base.gamedetail.AudienceReverseBtnConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1212, reason: invalid class name */
/* loaded from: classes35.dex */
public /* synthetic */ class AnonymousClass1212 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AudienceReverseBtnConfig.State.values().length];
        try {
            iArr[AudienceReverseBtnConfig.State.IMMEDIATE_RESERVE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.ba.gam2.AudienceReverseBtnConfig$BtnUIStyleCorner8V3$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AudienceReverseBtnConfig.State.IMMEDIATE_RESERVE_HAS_PACKAGE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.g.ba.gam2.AudienceReverseBtnConfig$BtnUIStyleCorner8V3$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AudienceReverseBtnConfig.State.RESERVE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.g.ba.gam2.AudienceReverseBtnConfig$BtnUIStyleCorner8V3$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AudienceReverseBtnConfig.State.CANCEL_RESERVE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.g.ba.gam2.AudienceReverseBtnConfig$BtnUIStyleCorner8V3$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
