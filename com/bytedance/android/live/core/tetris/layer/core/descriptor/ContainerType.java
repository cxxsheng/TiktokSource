package com.bytedance.android.live.core.tetris.layer.core.descriptor;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class ContainerType extends ElementType {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContainerType(String description, String tag) {
        super(description, tag);
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(tag, "tag");
    }
}
