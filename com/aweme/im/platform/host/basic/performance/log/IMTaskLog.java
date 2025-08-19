package com.aweme.im.platform.host.basic.performance.log;

import com.im.platform.PlatformAbility;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS399S0000000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMTaskLog {
    public static boolean LIZ;
    public static Function1<? super String, Unit> LIZIZ;

    static {
        PlatformAbility.LIZIZ.getLogger().LIZJ();
        LIZ = false;
        LIZIZ = AFLambdaS399S0000000_41.get$arr$(0);
    }

    @JvmStatic
    public static final void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (LIZ) {
            LIZIZ.invoke(msg);
        }
    }
}
