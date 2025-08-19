package com.bytedance.android.live.effect.sticker.presenter;

import X.C965640b7v;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;

/* loaded from: classes17.dex */
public final class BeautyModeInfo {

    @SerializedName("minimum_host_version")
    public int LIZJ;

    @SerializedName("maximum_host_version")
    public int LIZLLL;

    @SerializedName("mode_key")
    public String LIZ = "";

    @SerializedName("mode_name")
    public String LIZIZ = "";

    @SerializedName("mode_config")
    public final List<C965640b7v> LJ = new ArrayList();
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 7));

    public final List<C965640b7v> LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }
}
