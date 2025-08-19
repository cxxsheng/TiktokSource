package com.bytedance.android.live.core.tetris.componentx.layout;

import X.C1617906Fa;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class LayerType {
    public static final C1617906Fa LIZJ = new LayerType() { // from class: X.06Fa
    };
    public final String LIZ;
    public final int LIZIZ;

    public final String getDescription() {
        return this.LIZ;
    }

    public final String toString() {
        return this.LIZ;
    }

    public LayerType(String description, int i) {
        Intrinsics.checkNotNullParameter(description, "description");
        this.LIZ = description;
        this.LIZIZ = i;
    }
}
