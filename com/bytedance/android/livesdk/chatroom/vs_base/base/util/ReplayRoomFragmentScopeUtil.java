package com.bytedance.android.livesdk.chatroom.vs_base.base.util;

import X.AbstractC1711206gF;
import X.InterfaceC1711406gH;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.scope.ScopeManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ReplayRoomFragmentScopeUtil {
    public static ReplayFragmentScope LIZ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(239));

    public static InterfaceC1711406gH LIZIZ() {
        ReplayFragmentScope replayFragmentScope = LIZ;
        if (replayFragmentScope != null) {
            ScopeManager.LIZ.getClass();
            return (InterfaceC1711406gH) ScopeManager.LJFF(replayFragmentScope, InterfaceC1711406gH.class);
        }
        return null;
    }

    public static AbstractC1711206gF LIZ(Class clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        InterfaceC1711406gH interfaceC1711406gHLIZIZ = LIZIZ();
        if (interfaceC1711406gHLIZIZ == null) {
            ALogger.e("ReplayRoomFragmentScopeUtil", "fragment scope没enter");
            interfaceC1711406gHLIZIZ = (InterfaceC1711406gH) LIZIZ.getValue();
        }
        return interfaceC1711406gHLIZIZ.LJFF(clazz);
    }
}
