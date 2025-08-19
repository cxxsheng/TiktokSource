package com.bytedance.android.livesdk.gift.configmodel;

import com.google.gson.annotations.SerializedName;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;

/* loaded from: classes27.dex */
public final class GiftPanelOptConfig {

    @SerializedName("enable")
    public boolean LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(118));

    @SerializedName("max_disk_cache")
    public int LIZJ = 20;

    @SerializedName("prop_opt_enable")
    public boolean LIZLLL;

    @SerializedName("delay_load_icon")
    public long LJ;

    public final boolean LIZ() {
        return this.LIZ;
    }
}
