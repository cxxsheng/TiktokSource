package com.bytedance.android.livesdk.gift.grouplive.component.model;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class ContainerPosition {

    @SerializedName("layout")
    public Layout layout;

    @SerializedName("height")
    public int standardHeight;

    @SerializedName("width")
    public int standardWidth;

    @SerializedName("name")
    public String name = "";

    @SerializedName("use")
    public String use = "default";

    public final Layout getLayout() {
        return this.layout;
    }

    public final String getName() {
        return this.name;
    }

    public final int getStandardHeight() {
        return this.standardHeight;
    }

    public final int getStandardWidth() {
        return this.standardWidth;
    }

    public final String getUse() {
        return this.use;
    }

    public final void setLayout(Layout layout) {
        this.layout = layout;
    }

    public final void setStandardHeight(int i) {
        this.standardHeight = i;
    }

    public final void setStandardWidth(int i) {
        this.standardWidth = i;
    }

    public final void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final void setUse(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.use = str;
    }
}
