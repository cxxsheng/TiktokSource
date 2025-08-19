package X;

import android.app.Activity;
import com.bytedance.locallife.cube.api.config.CubeConfig;
import com.bytedance.locallife.cube.api.config.CubeInitConfig;
import com.bytedance.locallife.cube.api.config.LynxInitConfig;
import com.bytedance.locallife.cube.api.config.LynxLoadConfig;
import com.lynx.jsbridge.LynxModule;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS410S0000000_50;
import kotlin.jvm.internal.ALambdaS33S2000000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zpT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1915200zpT {
    public static CubeConfig LIZ(Activity activity, String str, Map lynxModuleMap) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lynxModuleMap, "lynxModuleMap");
        CubeConfig cubeConfig = new CubeConfig(activity, "cube_poi_detail", new CubeInitConfig(null, null), new LynxInitConfig(null, null, null, null, false, false, null, false, false, null, false, false, C1539820q41.LIZIZ(), 1073741824, 0, 0, null, true, LynxInitConfig.DEFAULT_THREAD_STRATEGY.id(), false, new LinkedHashMap(), false, true), new LynxLoadConfig(false, false, null, null, null, false, false));
        C1915410zpo.LIZ(cubeConfig, new ALambdaS33S2000000_37("poi_detail_ng", str, 7));
        C1915410zpo.LIZIZ(cubeConfig, new ALambdaS921S0100000_37(lynxModuleMap, (Map<String, Pair<Class<? extends LynxModule>, Object>>) 275));
        C1915410zpo.LIZJ(cubeConfig, AFLambdaS410S0000000_50.get$arr$(49));
        return cubeConfig;
    }
}
