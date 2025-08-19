package X;

import com.bytedance.locallife.biz.experiment.GoodsDetailLynxImageExperiment;
import com.bytedance.locallife.cube.api.config.CubeConfig;
import com.bytedance.locallife.cube.api.config.LynxLoadConfig;
import com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zpa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1915270zpa {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String lynxUrl, IPoiLynxKitDelegate delegate) {
        LynxLoadConfig lynxLoadConfig;
        LynxLoadConfig lynxLoadConfig2;
        boolean z;
        Intrinsics.checkNotNullParameter(lynxUrl, "lynxUrl");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        C1915220zpV.LIZLLL.getClass();
        Boolean boolLIZLLL = C1915220zpV.LIZLLL(lynxUrl);
        boolean z2 = false;
        if (boolLIZLLL == null) {
            if (GoodsDetailLynxImageExperiment.LIZ() != 1 && GoodsDetailLynxImageExperiment.LIZ() != 3) {
                z = false;
            } else {
                z = true;
            }
            boolLIZLLL = Boolean.valueOf(z);
        }
        CubeConfig cubeConfig = delegate.getCubeContext().LJIJI;
        if (cubeConfig != null && (lynxLoadConfig2 = cubeConfig.getLynxLoadConfig()) != null) {
            lynxLoadConfig2.setEnablePreFetchImage(boolLIZLLL.booleanValue());
        }
        CubeConfig cubeConfig2 = delegate.getCubeContext().LJIJI;
        if (cubeConfig2 != null && (lynxLoadConfig = cubeConfig2.getLynxLoadConfig()) != null) {
            if (GoodsDetailLynxImageExperiment.LIZ() == 2 || GoodsDetailLynxImageExperiment.LIZ() == 3) {
                z2 = true;
            }
            lynxLoadConfig.setEnableAsyncRequestImage(z2);
        }
    }
}
