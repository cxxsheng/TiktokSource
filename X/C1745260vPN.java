package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentPageStage;

/* renamed from: X.0vPN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public /* synthetic */ class C1745260vPN {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MomentPageStage.values().length];
        try {
            iArr[MomentPageStage.SHOOT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.cre29.BottomIMPictureSwitchBarView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
