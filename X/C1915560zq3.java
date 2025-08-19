package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeConfig;
import com.bytedance.ies.ugc.aweme.cube.api.config.LynxLoadConfig;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.poi.experiment.GoodsDetailLynxImageExperiment;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zq3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1915560zq3 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String lynxUrl, IPoiLynxKitDelegate delegate) {
        Boolean boolValueOf;
        LynxLoadConfig lynxLoadConfig;
        LynxLoadConfig lynxLoadConfig2;
        boolean z;
        Intrinsics.checkNotNullParameter(lynxUrl, "lynxUrl");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Lazy lazy = GoodsDetailLynxImageExperiment.LIZ;
        try {
            String queryParameter = Uri.parse(lynxUrl).getQueryParameter("enable_prefetch_image");
            if (queryParameter != null) {
                boolValueOf = C439930H6u.LIZ(queryParameter);
            } else {
                boolValueOf = null;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.ex.goo54", "enafur", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                boolValueOf = Boolean.FALSE;
            } else {
                throw new KotlinNothingValueException();
            }
        }
        boolean z2 = false;
        if (boolValueOf == null) {
            if (GoodsDetailLynxImageExperiment.LIZ() != 1 && GoodsDetailLynxImageExperiment.LIZ() != 3) {
                z = false;
            } else {
                z = true;
            }
            boolValueOf = Boolean.valueOf(z);
        }
        CubeConfig cubeConfig = delegate.getCubeContext().LJIJI;
        if (cubeConfig != null && (lynxLoadConfig2 = cubeConfig.getLynxLoadConfig()) != null) {
            lynxLoadConfig2.setEnablePreFetchImage(boolValueOf.booleanValue());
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
