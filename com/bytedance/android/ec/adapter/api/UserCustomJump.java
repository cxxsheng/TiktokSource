package com.bytedance.android.ec.adapter.api;

import X.C594910NEw;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;

/* loaded from: classes7.dex */
public final class UserCustomJump {
    public boolean LIZ;
    public Function0<Unit> LIZIZ;
    public boolean LIZJ;
    public Function0<Boolean> LIZLLL;
    public Function0<Boolean> LJ;

    public UserCustomJump() {
        this(false, null, 63);
    }

    public final Function0<Unit> getAction() {
        return this.LIZIZ;
    }

    public final boolean getEnable() {
        return this.LIZ;
    }

    public UserCustomJump(boolean z, C594910NEw c594910NEw, int i) {
        AFLambdaS311S0000000_14 aFLambdaS311S0000000_14;
        z = (i & 1) != 0 ? false : z;
        c594910NEw = (i & 2) != 0 ? null : c594910NEw;
        if ((i & 32) != 0) {
            aFLambdaS311S0000000_14 = AFLambdaS311S0000000_14.get$arr$(2);
        } else {
            aFLambdaS311S0000000_14 = null;
        }
        this.LIZ = z;
        this.LIZIZ = c594910NEw;
        this.LIZJ = false;
        this.LIZLLL = null;
        this.LJ = aFLambdaS311S0000000_14;
    }
}
