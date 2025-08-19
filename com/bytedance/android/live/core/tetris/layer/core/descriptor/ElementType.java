package com.bytedance.android.live.core.tetris.layer.core.descriptor;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class ElementType {
    public static final ElementType LIZJ = new ElementType("unknown", "unknown");
    public static final ElementType LIZLLL = new ElementType("parent", "parent");
    public static final ElementType LJ = new ElementType("unset", "unset");
    public final String LIZ;
    public final String LIZIZ;

    public final String getTag() {
        return this.LIZIZ;
    }

    public final String toString() {
        return this.LIZ;
    }

    public ElementType(String description, String tag) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ = description;
        this.LIZIZ = tag;
    }
}
