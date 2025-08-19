package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.album.preview.DisplayStatus;

/* renamed from: X.0QVG, reason: invalid class name */
/* loaded from: classes9.dex */
public /* synthetic */ class C0QVG {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DisplayStatus.values().length];
        try {
            iArr[DisplayStatus.FILE_DELETED.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.pre2.AsyncPreviewVideoScene$onActivityCreated$1$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DisplayStatus.DISABLE_4K.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.al.pre2.AsyncPreviewVideoScene$onActivityCreated$1$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DisplayStatus.DISABLE_8K.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.al.pre2.AsyncPreviewVideoScene$onActivityCreated$1$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
