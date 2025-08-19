package com.bytedance.android.ec.core.imagex.transform;

import X.C317460CPt;
import X.C326430CkA;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ImageUrlTransformRulesConfig implements Serializable {
    public static final C317460CPt Companion = new Object() { // from class: X.0CPt
    };
    public static final long serialVersionUID = 1;

    @Expose(deserialize = false, serialize = false)
    public String name;

    @SerializedName("rules")
    public ImageUrlTransformRules rules;

    @SerializedName("rules_version")
    public String rulesVersion;

    public final String getName() {
        return this.name;
    }

    public final ImageUrlTransformRules getRules() {
        return this.rules;
    }

    public final String getRulesVersion() {
        return this.rulesVersion;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setRules(ImageUrlTransformRules imageUrlTransformRules) {
        this.rules = imageUrlTransformRules;
    }

    public final void setRulesVersion(String str) {
        this.rulesVersion = str;
    }

    public final String transform(String origin, C326430CkA c326430CkA) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        ImageUrlTransformRules imageUrlTransformRules = this.rules;
        if (imageUrlTransformRules != null) {
            return imageUrlTransformRules.transform(origin, c326430CkA);
        }
        return null;
    }
}
