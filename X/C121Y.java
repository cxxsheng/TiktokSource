package X;

import com.bytedance.android.gamecp.base.gamedetail.AudienceReverseUnsupportBtnConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.121Y, reason: invalid class name */
/* loaded from: classes35.dex */
public /* synthetic */ class C121Y {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AudienceReverseUnsupportBtnConfig.Location.values().length];
        try {
            iArr[AudienceReverseUnsupportBtnConfig.Location.CARD.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.ba.gam2.AudienceReverseUnsupportBtnConfig$BtnUIStyleV3$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AudienceReverseUnsupportBtnConfig.Location.AUDIENCE_DETAIL_TITLE_BAR.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.g.ba.gam2.AudienceReverseUnsupportBtnConfig$BtnUIStyleV3$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AudienceReverseUnsupportBtnConfig.Location.AUDIENCE_DETAIL_BTN.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.g.ba.gam2.AudienceReverseUnsupportBtnConfig$BtnUIStyleV3$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AudienceReverseUnsupportBtnConfig.Location.ANCHOR_DETAIL.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.g.ba.gam2.AudienceReverseUnsupportBtnConfig$BtnUIStyleV3$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
