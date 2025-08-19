package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PreviewLayoutType;

/* renamed from: X.18MM, reason: invalid class name */
/* loaded from: classes40.dex */
public /* synthetic */ class C18MM {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[C2PreviewLayoutType.values().length];
        try {
            iArr[C2PreviewLayoutType.HORIZONTAL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.com3.MFPreviewObserveComponent$observePreviewState$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[C2PreviewLayoutType.VERTICAL.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.com3.MFPreviewObserveComponent$observePreviewState$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[C2PreviewLayoutType.WINDOW.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.f.com3.MFPreviewObserveComponent$observePreviewState$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
