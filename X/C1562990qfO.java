package X;

import android.app.Application;
import com.bytedance.lynx.hybrid.HybridEnvironment;
import com.lynx.tasm.LynxEnv;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qfO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1562990qfO {
    public static boolean LIZ;

    public static Application LIZ() {
        HybridEnvironment.LJI.getClass();
        return C1562830qf8.LIZ().LIZ();
    }

    static {
        LynxEnv lynxEnvInst = LynxEnv.inst();
        Intrinsics.checkExpressionValueIsNotNull(lynxEnvInst, "LynxEnv.inst()");
        Intrinsics.checkExpressionValueIsNotNull(lynxEnvInst.getLynxVersion(), "LynxEnv.inst().lynxVersion");
    }
}
