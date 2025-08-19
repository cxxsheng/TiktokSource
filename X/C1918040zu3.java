package X;

import android.app.Activity;
import com.bytedance.commerce.base.util.ScreenUtil;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeConfig;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeInitConfig;
import com.bytedance.ies.ugc.aweme.cube.api.config.LynxInitConfig;
import com.bytedance.ies.ugc.aweme.cube.api.config.LynxLoadConfig;
import com.bytedance.ies.ugc.aweme.cube.experiments.CubeSettings;
import java.util.LinkedHashMap;
import kotlin.Deprecated;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;
import kotlin.jvm.internal.AFLambdaS410S0000000_50;
import kotlin.jvm.internal.ALambdaS33S2000000_37;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "由业务方各种自行定义及维护")
/* renamed from: X.0zu3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1918040zu3 {
    public static final /* synthetic */ int LIZ = 0;

    static {
        CubeSettings.LIZIZ().getCodeCacheIDForCityFeed();
    }

    public static CubeConfig LIZJ(Activity activity, String scene) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(scene, "scene");
        CubeConfig cubeConfigLIZ = LIZ(activity, scene);
        C1918060zu5.LIZ(cubeConfigLIZ, new ALambdaS33S2000000_37("poi_rate", null, 3));
        C1918060zu5.LIZIZ(cubeConfigLIZ, AFLambdaS395S0000000_37.get$arr$(22));
        C1918060zu5.LIZJ(cubeConfigLIZ, AFLambdaS410S0000000_50.get$arr$(44));
        return cubeConfigLIZ;
    }

    public static CubeConfig LIZ(Activity activity, String scene) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(scene, "scene");
        return new CubeConfig(activity, scene, new CubeInitConfig(null, null), new LynxInitConfig(null, null, false, false, null, false, false, null, false, false, ScreenUtil.INSTANCE.getScreenWidth(), 1073741824, 0, 0, null, true, LynxInitConfig.DEFAULT_THREAD_STRATEGY.id(), false, new LinkedHashMap(), false, true), new LynxLoadConfig(false, false, null, null, null, false, false));
    }

    public static CubeConfig LIZIZ(Activity activity, String scene, String enterFrom, int i) {
        if ((i & 4) != 0) {
            enterFrom = "poi_detail_ng";
        }
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        CubeConfig cubeConfigLIZ = LIZ(activity, scene);
        C1918060zu5.LIZ(cubeConfigLIZ, new ALambdaS33S2000000_37(enterFrom, null, 2));
        C1918060zu5.LIZIZ(cubeConfigLIZ, AFLambdaS395S0000000_37.get$arr$(21));
        C1918060zu5.LIZJ(cubeConfigLIZ, AFLambdaS410S0000000_50.get$arr$(43));
        return cubeConfigLIZ;
    }
}
