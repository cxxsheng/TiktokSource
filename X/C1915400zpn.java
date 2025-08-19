package X;

import android.app.Activity;
import com.bytedance.locallife.cube.api.config.CubeConfig;
import com.bytedance.locallife.cube.api.config.CubeInitConfig;
import com.bytedance.locallife.cube.api.config.LynxInitConfig;
import com.bytedance.locallife.cube.api.config.LynxLoadConfig;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;
import kotlin.jvm.internal.AFLambdaS410S0000000_50;
import kotlin.jvm.internal.ALambdaS33S2000000_37;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zpn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1915400zpn {
    public static final /* synthetic */ int LIZ = 0;

    public static CubeConfig LIZ(Activity activity, String str, int i) {
        String enterFrom = str;
        if ((i & 4) != 0) {
            enterFrom = "poi_detail";
        }
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        CubeConfig cubeConfig = new CubeConfig(activity, "cube_new_poi_detail", new CubeInitConfig(null, null), new LynxInitConfig(null, null, null, null, false, false, null, false, false, null, false, false, C1539820q41.LIZIZ(), 1073741824, 0, 0, null, true, LynxInitConfig.DEFAULT_THREAD_STRATEGY.id(), false, new LinkedHashMap(), false, true), new LynxLoadConfig(false, false, null, null, null, false, false));
        C1915410zpo.LIZ(cubeConfig, new ALambdaS33S2000000_37(enterFrom, null, 6));
        C1915410zpo.LIZIZ(cubeConfig, AFLambdaS395S0000000_37.get$arr$(38));
        C1915410zpo.LIZJ(cubeConfig, AFLambdaS410S0000000_50.get$arr$(48));
        return cubeConfig;
    }
}
