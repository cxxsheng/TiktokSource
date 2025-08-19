package com.bytedance.android.live.broadcast.link.effect;

import X.C1435400nLb;
import X.C638680Oud;
import X.InterfaceC659480Pn5;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;

/* loaded from: classes8.dex */
public final class DigitAvatarEffectHelper implements InterfaceC659480Pn5 {
    public static final Lazy<DigitAvatarEffectHelper> LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS312S0000000_15.get$arr$(6));
    public final Lazy LIZ;

    public DigitAvatarEffectHelper() {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(7));
        this.LIZ = lazy;
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DIGIT_AVATAR).LJIIIIZZ((C638680Oud) lazy.getValue());
    }
}
