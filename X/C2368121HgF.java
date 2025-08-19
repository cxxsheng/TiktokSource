package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lottie.model.content.ShapeStroke;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1HgF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public /* synthetic */ class C2368121HgF {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[ShapeStroke.LineJoinType.values().length];
        LIZIZ = iArr;
        try {
            iArr[ShapeStroke.LineJoinType.Bevel.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.lot.mo.con4.ShapeStroke$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZIZ[ShapeStroke.LineJoinType.Miter.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.lot.mo.con4.ShapeStroke$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZIZ[ShapeStroke.LineJoinType.Round.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.lot.mo.con4.ShapeStroke$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        int[] iArr2 = new int[ShapeStroke.LineCapType.values().length];
        LIZ = iArr2;
        try {
            iArr2[ShapeStroke.LineCapType.Butt.ordinal()] = 1;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.lot.mo.con4.ShapeStroke$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[ShapeStroke.LineCapType.Round.ordinal()] = 2;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.lot.mo.con4.ShapeStroke$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[ShapeStroke.LineCapType.Unknown.ordinal()] = 3;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.lot.mo.con4.ShapeStroke$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
