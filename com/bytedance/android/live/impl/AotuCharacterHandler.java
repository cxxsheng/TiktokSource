package com.bytedance.android.live.impl;

import X.C923720a2J;
import X.InterfaceC912780Zkf;
import com.bytedance.android.live.impl.AotuCharacterHandler;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class AotuCharacterHandler {
    public static volatile boolean LIZ;
    public static volatile List<String> LIZIZ;
    public static volatile Function1<? super String, Unit> LIZJ = AFLambdaS380S0000000_22.get$arr$(35);
    public static volatile C923720a2J LIZLLL = new InterfaceC912780Zkf() { // from class: X.0a2J
        @Override // X.InterfaceC912780Zkf
        public final void LIZJ(Object obj, String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            List<String> list = AotuCharacterHandler.LIZIZ;
            if (list != null && list.contains(name)) {
                AotuCharacterHandler.LIZJ.invoke(name);
            }
        }
    };
}
