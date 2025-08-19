package com.bytedance.android.livesdk.interactivity.api.settings.config;

import com.google.gson.annotations.SerializedName;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;

/* loaded from: classes27.dex */
public final class PSHighlightCommentTopicConfig {
    public static final Lazy<PSHighlightCommentTopicConfig> LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(308));

    @SerializedName("enable_audience")
    public boolean LIZ;

    @SerializedName("enable_anchor")
    public boolean LIZIZ;

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }
}
