package com.bytedance.android.live.core.feature;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes16.dex */
public final class VqscoreEffect {

    @SerializedName("sharpen")
    public final VqscoreEffectItem sharpen;

    @SerializedName("sr")
    public final List<VqscoreEffectItem> sr;

    public final VqscoreEffectItem getSharpen() {
        return this.sharpen;
    }

    public final List<VqscoreEffectItem> getSr() {
        return this.sr;
    }
}
