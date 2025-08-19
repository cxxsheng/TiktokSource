package com.bytedance.android.livesdk.interactivity.api.settings.config;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;

/* loaded from: classes27.dex */
public final class PSHighlightCommonConfig {
    public static final Lazy<PSHighlightCommonConfig> LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(309));

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("default_show_duration_ms")
    public long LIZIZ = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;

    @SerializedName("enable_msg_operate")
    public boolean LIZJ = true;

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }
}
