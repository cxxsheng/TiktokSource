package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.previewvideo.module.VideoScaleAnimState;

/* renamed from: X.08GZ, reason: invalid class name */
/* loaded from: classes45.dex */
public /* synthetic */ class C08GZ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[VideoScaleAnimState.values().length];
        try {
            iArr[VideoScaleAnimState.INITIAL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.ui.pre33.mod.VideoWidgetsAnimModule$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VideoScaleAnimState.RUNNING.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com6.pro1.ant.ui.pre33.mod.VideoWidgetsAnimModule$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VideoScaleAnimState.COMPLETED.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com6.pro1.ant.ui.pre33.mod.VideoWidgetsAnimModule$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
