package com.alibaba.gaiax.template;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class GXLinearColorGradient extends LinearGradient {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GXLinearColorGradient(float f, float f2, float f3, float f4, int[] colors, float[] fArr, Shader.TileMode tile) {
        super(f, f2, f3, f4, colors, fArr, tile);
        Intrinsics.checkNotNullParameter(colors, "colors");
        Intrinsics.checkNotNullParameter(tile, "tile");
    }
}
