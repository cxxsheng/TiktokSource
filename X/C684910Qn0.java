package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipBottomStatus;

/* renamed from: X.0Qn0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public /* synthetic */ class C684910Qn0 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SlipBottomStatus.values().length];
        try {
            iArr[SlipBottomStatus.EXPOSURE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.sli3.SlideSlipBottomStickerComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SlipBottomStatus.HORIZONTAL.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.st.sli3.SlideSlipBottomStickerComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SlipBottomStatus.GONE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.st.sli3.SlideSlipBottomStickerComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
