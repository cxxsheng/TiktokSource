package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcMediaEnum;

/* renamed from: X.0GRA, reason: invalid class name */
/* loaded from: classes2.dex */
public /* synthetic */ class C0GRA {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AigcMediaEnum.values().length];
        try {
            iArr[AigcMediaEnum.Image.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.fus.AIGCUgcFusionToolsPopoverComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AigcMediaEnum.Video.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ser1.aic.fus.AIGCUgcFusionToolsPopoverComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AigcMediaEnum.LivePhoto.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ser1.aic.fus.AIGCUgcFusionToolsPopoverComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
