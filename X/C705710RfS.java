package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.camerakit.camera.bytebench.PreviewRatioFactor;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0RfS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public /* synthetic */ class C705710RfS {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PreviewRatioFactor.values().length];
        try {
            iArr[PreviewRatioFactor.RATIO_9_16.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.cre.cam5.cam1.by.PreviewRatioFactor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PreviewRatioFactor.RATIO_1_1.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.cre.cam5.cam1.by.PreviewRatioFactor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PreviewRatioFactor.RATIO_3_4.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.cre.cam5.cam1.by.PreviewRatioFactor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
