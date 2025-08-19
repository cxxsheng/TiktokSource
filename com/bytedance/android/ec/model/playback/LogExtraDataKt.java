package com.bytedance.android.ec.model.playback;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class LogExtraDataKt {
    public static final boolean isFromProductDetail(LogExtraData logExtraData) {
        Intrinsics.checkNotNullParameter(logExtraData, "<this>");
        return Intrinsics.areEqual(logExtraData.getSourcePage(), "product_detail");
    }
}
