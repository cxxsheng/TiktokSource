package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;

/* loaded from: classes34.dex */
public final class LiveGestureConfig {
    public static final Lazy<LiveGestureConfig> LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(271));
    public static final Lazy<LiveGestureConfig> LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(270));

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("adjust_long_press_timeout")
    public int LIZIZ = 1000;

    @SerializedName("reset_long_press_timeout")
    public long LIZJ = 2000;

    public final void LIZLLL() {
        this.LIZ = true;
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final long LIZJ() {
        return this.LIZJ;
    }
}
