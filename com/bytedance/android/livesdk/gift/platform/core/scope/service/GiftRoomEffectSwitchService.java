package com.bytedance.android.livesdk.gift.platform.core.scope.service;

import X.C07VH;
import X.C1649330sue;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS341S0000000_43;

/* loaded from: classes39.dex */
public final class GiftRoomEffectSwitchService implements C07VH {
    public Boolean b;
    public Boolean d;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS341S0000000_43.get$arr$(76));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS341S0000000_43.get$arr$(77));

    @Override // X.C07VH
    public final void onStart() {
    }

    public final boolean LIZ() {
        Boolean bool = this.d;
        if (bool != null) {
            return bool.booleanValue();
        }
        this.d = Boolean.valueOf(((Boolean) this.c.getValue()).booleanValue());
        return ((Boolean) this.c.getValue()).booleanValue();
    }

    public final boolean LIZIZ() {
        Boolean bool = this.b;
        if (bool != null) {
            return bool.booleanValue();
        }
        this.b = Boolean.valueOf(((Boolean) this.a.getValue()).booleanValue());
        return ((Boolean) this.a.getValue()).booleanValue();
    }

    @Override // X.C07VH
    public final void onStop() {
        boolean zBooleanValue;
        boolean zBooleanValue2;
        Boolean bool = this.b;
        if (bool != null && (zBooleanValue2 = bool.booleanValue()) != ((Boolean) this.a.getValue()).booleanValue()) {
            C1649330sue.LJJLIIIJILLIZJL.setValue(null, C1649330sue.LIZ[60], Boolean.valueOf(zBooleanValue2));
        }
        Boolean bool2 = this.d;
        if (bool2 != null && (zBooleanValue = bool2.booleanValue()) != ((Boolean) this.c.getValue()).booleanValue()) {
            C1649330sue.LJJLIIIJJIZ.setValue(null, C1649330sue.LIZ[62], Boolean.valueOf(zBooleanValue));
        }
    }
}
