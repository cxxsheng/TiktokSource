package com.bytedance.android.livesdk.gift.platform.business.effect;

import X.C21245417yL;
import X.C2339031GaQ;
import X.C2354571GzU;
import X.InterfaceC21407218jL;
import X.InterfaceC2338711GZu;
import android.content.Context;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class CommonPlayerControllerManager implements InterfaceC2338711GZu {
    public static final Lazy<CommonPlayerControllerManager> LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS349S0000000_51.get$arr$(18));
    public C2354571GzU LIZ;

    @Override // X.InterfaceC2338711GZu
    public final InterfaceC21407218jL LIZ(Context context) {
        C2354571GzU c2354571GzU = this.LIZ;
        if (c2354571GzU != null) {
            return c2354571GzU;
        }
        C2339031GaQ c2339031GaQ = new C2339031GaQ();
        c2339031GaQ.LIZ = context;
        c2339031GaQ.LIZJ = 1;
        C2354571GzU c2354571GzU2 = new C2354571GzU(c2339031GaQ, new C21245417yL(context));
        this.LIZ = c2354571GzU2;
        Intrinsics.checkNotNull(c2354571GzU2);
        return c2354571GzU2;
    }
}
