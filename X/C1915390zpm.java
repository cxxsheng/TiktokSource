package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.cube.Cube;
import com.bytedance.locallife.cube.api.config.CubeConfig;
import com.bytedance.locallife.cube.api.config.CubeInitConfig;
import com.bytedance.locallife.cube.api.config.LynxInitConfig;
import com.bytedance.locallife.cube.api.config.LynxLoadConfig;
import com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zpm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1915390zpm {
    public static final IPoiLynxKitDelegate LIZ(BaseDitoView baseDitoView) {
        Object objCreateFailure;
        CubeConfig cubeConfig;
        Intrinsics.checkNotNullParameter(baseDitoView, "<this>");
        Object obj = null;
        try {
            Context context = baseDitoView.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            Activity activity = (Activity) context;
            if (Intrinsics.areEqual("cube_new_poi_detail", "cube_new_poi_detail")) {
                cubeConfig = C1915400zpn.LIZ(activity, null, 12);
                C1915410zpo.LIZIZ(cubeConfig, AFLambdaS395S0000000_37.get$arr$(39));
            } else if (Intrinsics.areEqual("cube_new_poi_detail", "cube_poi_detail")) {
                cubeConfig = C1915400zpn.LIZ(activity, "poi_detail", 8);
                C1915410zpo.LIZIZ(cubeConfig, AFLambdaS395S0000000_37.get$arr$(40));
            } else {
                Intrinsics.checkNotNullParameter(activity, "activity");
                cubeConfig = new CubeConfig(activity, "cube_new_poi_detail", new CubeInitConfig(null, null), new LynxInitConfig(null, null, null, null, false, false, null, false, false, null, false, false, C1539820q41.LIZIZ(), 1073741824, 0, 0, null, true, LynxInitConfig.DEFAULT_THREAD_STRATEGY.id(), false, new LinkedHashMap(), false, true), new LynxLoadConfig(false, false, null, null, null, false, false));
            }
            objCreateFailure = Cube.LIZLLL(cubeConfig, null, System.currentTimeMillis());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.p.dit.uti.dit26", "gdel2", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (IPoiLynxKitDelegate) obj;
    }
}
