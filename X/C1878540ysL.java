package X;

import android.app.Application;
import com.bytedance.ies.abmock.ABManager;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilderSupplier;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ysL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1878540ysL {
    public static final C1878540ysL LIZ = new C1878540ysL();
    public static final PipelineDraweeControllerBuilderSupplier LIZIZ;

    public final PipelineDraweeControllerBuilderSupplier LIZ() {
        PipelineDraweeControllerBuilderSupplier pipelineDraweeControllerBuilderSupplier = LIZIZ;
        if (pipelineDraweeControllerBuilderSupplier == null) {
            PipelineDraweeControllerBuilderSupplier draweeControllerBuilderSupplier = Fresco.getDraweeControllerBuilderSupplier();
            Intrinsics.checkNotNullExpressionValue(draweeControllerBuilderSupplier, "getDraweeControllerBuilderSupplier(...)");
            return draweeControllerBuilderSupplier;
        }
        return pipelineDraweeControllerBuilderSupplier;
    }

    static {
        PipelineDraweeControllerBuilderSupplier pipelineDraweeControllerBuilderSupplier;
        if (ABManager.getInstance().getIntValue(true, "tempo2_fresco_controller_listener_opt", 31744, 0) == 1) {
            Application applicationLIZ = C1870230yew.LIZ.LIZ();
            C1878550ysM c1878550ysM = new C1878550ysM();
            c1878550ysM.LIZ(new C1883770z0m());
            pipelineDraweeControllerBuilderSupplier = new PipelineDraweeControllerBuilderSupplier(applicationLIZ, new C1878560ysN(c1878550ysM));
        } else {
            pipelineDraweeControllerBuilderSupplier = null;
        }
        LIZIZ = pipelineDraweeControllerBuilderSupplier;
    }
}
