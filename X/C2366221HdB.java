package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lottie.model.content.PolystarShape;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1HdB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public /* synthetic */ class C2366221HdB {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PolystarShape.Type.values().length];
        LIZ = iArr;
        try {
            iArr[PolystarShape.Type.Star.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.lot.ani1.con4.PolystarContent$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[PolystarShape.Type.Polygon.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.lot.ani1.con4.PolystarContent$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
