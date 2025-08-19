package com.bytedance.android.ec.core.eztf;

import X.C337080D3f;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class EZTFRouterConfig implements Serializable {
    public static final C337080D3f Companion = new Object() { // from class: X.0D3f
    };
    public static final long serialVersionUID = 1;

    @SerializedName("js")
    public final Boolean js;

    public final Boolean getJs() {
        return this.js;
    }

    public EZTFRouterConfig() {
        this(null);
    }

    public final boolean enableJs() {
        return Intrinsics.areEqual(this.js, Boolean.TRUE);
    }

    public EZTFRouterConfig(Boolean bool) {
        this.js = bool;
    }
}
