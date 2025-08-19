package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lottie.model.content.MergePaths;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1HdQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public /* synthetic */ class C2366371HdQ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MergePaths.MergePathsMode.values().length];
        LIZ = iArr;
        try {
            iArr[MergePaths.MergePathsMode.Merge.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.lot.ani1.con4.MergePathsContent$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[MergePaths.MergePathsMode.Add.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.lot.ani1.con4.MergePathsContent$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[MergePaths.MergePathsMode.Subtract.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.lot.ani1.con4.MergePathsContent$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[MergePaths.MergePathsMode.Intersect.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.lot.ani1.con4.MergePathsContent$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[MergePaths.MergePathsMode.ExcludeIntersections.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.lot.ani1.con4.MergePathsContent$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
