package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lottie.model.layer.Layer;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1HdP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public /* synthetic */ class C2366361HdP {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[Layer.MatteType.values().length];
        LIZ = iArr;
        try {
            iArr[Layer.MatteType.Add.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.lot.mo.lay1.CompositionLayer$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[Layer.MatteType.Invert.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.lot.mo.lay1.CompositionLayer$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
