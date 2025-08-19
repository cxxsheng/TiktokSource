package X;

import com.bytedance.ies.ugc.aweme.cube.api.config.CubeConfig;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zu5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1918060zu5 {
    public static final void LIZ(CubeConfig cubeConfig, Function1 config) {
        Intrinsics.checkNotNullParameter(cubeConfig, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        config.invoke(cubeConfig.getCubeInitConfig());
    }

    public static final void LIZIZ(CubeConfig cubeConfig, Function1 config) {
        Intrinsics.checkNotNullParameter(cubeConfig, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        config.invoke(cubeConfig.getLynxInitConfig());
    }

    public static final void LIZJ(CubeConfig cubeConfig, Function1 config) {
        Intrinsics.checkNotNullParameter(cubeConfig, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        config.invoke(cubeConfig.getLynxLoadConfig());
    }
}
