package X;

import com.bytedance.android.gamecp.base.gamedetail.AudienceReverseUnsupportBtnConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.121b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public /* synthetic */ class C197296121b {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AudienceReverseUnsupportBtnConfig.Location.values().length];
        try {
            iArr[AudienceReverseUnsupportBtnConfig.Location.AUDIENCE_DETAIL_TITLE_BAR.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.ba.gam2.AudienceReverseUnsupportBtnConfig$BtnUIStyleV2$5$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
