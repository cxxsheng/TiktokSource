package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;

/* loaded from: classes27.dex */
public final class InteractCustomDiskConfig {
    public static final Lazy<Boolean> LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(77));

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("max_disk_cache")
    public int LIZIZ = 20;

    public final boolean LIZ() {
        return this.LIZ;
    }
}
