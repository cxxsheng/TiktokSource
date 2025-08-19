package X;

import android.graphics.Point;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QC5, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QC5 {
    public static final /* synthetic */ int LIZIZ = 0;
    public final C0QC3 LIZ;

    public final void LIZIZ() {
        Point pointLLIILZL;
        int i;
        try {
            C0QC3 c0qc3 = this.LIZ;
            c0qc3.LJIIZILJ = null;
            InterfaceC639670OwE interfaceC639670OwE = c0qc3.LIZ;
            if (interfaceC639670OwE != null && (i = (pointLLIILZL = interfaceC639670OwE.LLIILZL()).x) != 0) {
                Pair<Integer, Integer> pair = new Pair<>(Integer.valueOf(i), Integer.valueOf(pointLLIILZL.y));
                c0qc3.LJIIZILJ = pair;
                c0qc3.LJIJ = pair;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.pre2.pre44", "sto1olpre4res10", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.i("PreviewResolutionHelper", "storeOldPreviewResolution failed");
        }
    }

    public C0QC5(C0QC3 previewCameraSizeAndLocationController) {
        Intrinsics.checkNotNullParameter(previewCameraSizeAndLocationController, "previewCameraSizeAndLocationController");
        this.LIZ = previewCameraSizeAndLocationController;
    }

    public final void LIZ(boolean z) {
        if (z) {
            return;
        }
        try {
            C0QC3 c0qc3 = this.LIZ;
            Integer value = C0QC6.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            c0qc3.LIZIZ(value.intValue());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.pre2.pre44", "chapre4si", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.i("PreviewResolutionHelper", "changePreviewSize failed");
        }
    }
}
