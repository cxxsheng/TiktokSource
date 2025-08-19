package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PreviewLayoutType;

/* renamed from: X.18ML, reason: invalid class name */
/* loaded from: classes40.dex */
public /* synthetic */ class C18ML {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[C2PreviewLayoutType.values().length];
        try {
            iArr[C2PreviewLayoutType.HORIZONTAL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2r.new8.com3.bu.PreviewObserverComponent$observePreviewState$1$1$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[C2PreviewLayoutType.VERTICAL.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.c2r.new8.com3.bu.PreviewObserverComponent$observePreviewState$1$1$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[C2PreviewLayoutType.WINDOW.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.c2r.new8.com3.bu.PreviewObserverComponent$observePreviewState$1$1$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
