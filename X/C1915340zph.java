package X;

import android.app.Activity;
import com.bytedance.commerce.base.util.ScreenUtil;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeConfig;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeInitConfig;
import com.bytedance.ies.ugc.aweme.cube.api.config.LynxInitConfig;
import com.bytedance.ies.ugc.aweme.cube.api.config.LynxLoadConfig;
import com.lynx.jsbridge.LynxModule;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS410S0000000_50;
import kotlin.jvm.internal.ALambdaS33S2000000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zph, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1915340zph {
    public static CubeConfig LIZ(Activity activity, String str, Map lynxModuleMap) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lynxModuleMap, "lynxModuleMap");
        CubeConfig cubeConfig = new CubeConfig(activity, "cube_poi_detail", new CubeInitConfig(null, null), new LynxInitConfig(null, null, false, false, null, false, false, null, false, false, ScreenUtil.INSTANCE.getScreenWidth(), 1073741824, 0, 0, null, true, LynxInitConfig.DEFAULT_THREAD_STRATEGY.id(), false, new LinkedHashMap(), false, true), new LynxLoadConfig(false, false, null, null, null, false, false));
        C1918060zu5.LIZ(cubeConfig, new ALambdaS33S2000000_37("poi_detail_ng", str, 9));
        C1918060zu5.LIZIZ(cubeConfig, new ALambdaS921S0100000_37(lynxModuleMap, (Map<String, Pair<Class<? extends LynxModule>, Object>>) 442));
        C1918060zu5.LIZJ(cubeConfig, AFLambdaS410S0000000_50.get$arr$(79));
        return cubeConfig;
    }
}
