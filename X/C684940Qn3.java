package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.record.Ratio;

/* renamed from: X.0Qn3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final /* synthetic */ class C684940Qn3 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[Ratio.values().length];
        try {
            iArr[Ratio.RATIO_3_TO_4.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new68.NewMomentUtilKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Ratio.RATIO_1_TO_1.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.new68.NewMomentUtilKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
