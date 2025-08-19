package com.bytedance.android.anniex.model;

import com.bytedance.android.anniex.model.AnnieXLynxModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class AnnieXLynxModelKt {
    public static final AnnieXLynxModel.ComparableByteArray toComparableByteArray(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        return new AnnieXLynxModel.ComparableByteArray(bArr);
    }
}
