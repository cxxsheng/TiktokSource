package com.bytedance.android.ec.core.address;

import com.google.gson.annotations.SerializedName;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;

/* loaded from: classes53.dex */
public final class AddressSDKLightLocateAB {
    public static final Lazy<AddressSDKLightLocateAB> LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(138));

    @SerializedName("delay_fetch_millis")
    public final int LIZ;

    @SerializedName("delay_sdk_init_millis")
    public final int LIZIZ;

    @SerializedName("report_cold_start_flag")
    public final boolean LIZJ;

    @SerializedName("enable_light_location")
    public final boolean LIZLLL;

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZLLL;
    }

    public final boolean LIZLLL() {
        return this.LIZJ;
    }

    public AddressSDKLightLocateAB() {
        this(0, 1000, true, true);
    }

    public AddressSDKLightLocateAB(int i, int i2, boolean z, boolean z2) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = z;
        this.LIZLLL = z2;
    }
}
