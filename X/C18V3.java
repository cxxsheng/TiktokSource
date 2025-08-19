package X;

import com.bytedance.ies.ugc.aweme.commercialize.splash.core.SplashStateMachine;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18V3, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18V3 {
    public static SplashStateMachine.SplashState LIZ(Class outClazz) {
        Intrinsics.checkNotNullParameter(outClazz, "outClazz");
        if (Intrinsics.areEqual(outClazz, C18VL.class)) {
            return SplashStateMachine.SplashState.IDLE;
        }
        if (Intrinsics.areEqual(outClazz, C18VH.class)) {
            return SplashStateMachine.SplashState.PICK;
        }
        if (Intrinsics.areEqual(outClazz, InterfaceC21336618Vd.class)) {
            return SplashStateMachine.SplashState.PREPARE;
        }
        if (Intrinsics.areEqual(outClazz, C18VD.class)) {
            return SplashStateMachine.SplashState.INSERT;
        }
        if (Intrinsics.areEqual(outClazz, C18VK.class)) {
            return SplashStateMachine.SplashState.SHOW;
        }
        if (Intrinsics.areEqual(outClazz, InterfaceC21336718Ve.class)) {
            return SplashStateMachine.SplashState.TRANSIT;
        }
        if (Intrinsics.areEqual(outClazz, C18VO.class)) {
            return SplashStateMachine.SplashState.END;
        }
        return SplashStateMachine.SplashState.IDLE;
    }
}
