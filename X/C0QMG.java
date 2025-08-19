package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode;

/* renamed from: X.0QMG, reason: invalid class name */
/* loaded from: classes9.dex */
public /* synthetic */ class C0QMG {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LivePhotoMode.values().length];
        try {
            iArr[LivePhotoMode.LIVE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.pre2.PreviewLivePhotoScene$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LivePhotoMode.STATIC.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.al.pre2.PreviewLivePhotoScene$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
