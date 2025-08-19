package X;

import com.bytedance.android.live.broadcast.model.GameDisplayRatio;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0neu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public /* synthetic */ class C1447370neu {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[GameDisplayRatio.values().length];
        try {
            iArr[GameDisplayRatio.RATIO_ORIGINAL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.w.GameDisplayRatioWidget$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GameDisplayRatio.RATIO_16_9.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.bro.w.GameDisplayRatioWidget$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GameDisplayRatio.RATIO_4_3.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.l.bro.w.GameDisplayRatioWidget$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
