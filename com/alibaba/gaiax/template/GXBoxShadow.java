package com.alibaba.gaiax.template;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class GXBoxShadow {
    public final GXSize blurOffset;
    public final GXColor color;
    public final GXSize spreadOffset;
    public final GXSize xOffset;
    public final GXSize yOffset;

    public final GXSize getBlurOffset() {
        return this.blurOffset;
    }

    public final GXColor getColor() {
        return this.color;
    }

    public final GXSize getSpreadOffset() {
        return this.spreadOffset;
    }

    public final GXSize getXOffset() {
        return this.xOffset;
    }

    public final GXSize getYOffset() {
        return this.yOffset;
    }

    public GXBoxShadow(GXSize xOffset, GXSize yOffset, GXSize blurOffset, GXSize spreadOffset, GXColor color) {
        Intrinsics.checkNotNullParameter(xOffset, "xOffset");
        Intrinsics.checkNotNullParameter(yOffset, "yOffset");
        Intrinsics.checkNotNullParameter(blurOffset, "blurOffset");
        Intrinsics.checkNotNullParameter(spreadOffset, "spreadOffset");
        Intrinsics.checkNotNullParameter(color, "color");
        this.xOffset = xOffset;
        this.yOffset = yOffset;
        this.blurOffset = blurOffset;
        this.spreadOffset = spreadOffset;
        this.color = color;
    }
}
