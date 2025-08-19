package X;

import com.bytedance.android.gamecp.base.gamedetail.AudienceReverseBtnConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.121D, reason: invalid class name */
/* loaded from: classes35.dex */
public /* synthetic */ class C121D {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AudienceReverseBtnConfig.State.values().length];
        try {
            iArr[AudienceReverseBtnConfig.State.CANCEL_RESERVE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.ba.gam2.AudienceReverseBtnConfig$BtnUIStyleCorner8V4$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
