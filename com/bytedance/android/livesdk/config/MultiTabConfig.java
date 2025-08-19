package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;

/* loaded from: classes34.dex */
public final class MultiTabConfig {
    public static final Lazy<MultiTabConfig> LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(277));
    public static final Lazy<Float> LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(273));
    public static final Lazy<Boolean> LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(275));
    public static final Lazy<Boolean> LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(274));
    public static final Lazy<Boolean> LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(278));
    public static final Lazy<Boolean> LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(272));
    public static final Lazy<Boolean> LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(276));

    @SerializedName("annie_cache_min_score")
    public float LJ;

    @SerializedName("pre_load_enable")
    public boolean LIZ = true;

    @SerializedName("pre_load_min_score")
    public float LIZIZ = 6.0f;

    @SerializedName("pre_load_max_score")
    public float LIZJ = 100.0f;

    @SerializedName("annie_cache_enable")
    public boolean LIZLLL = true;

    @SerializedName("annie_cache_max_score")
    public float LJFF = 100.0f;
}
