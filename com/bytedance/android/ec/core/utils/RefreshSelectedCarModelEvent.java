package com.bytedance.android.ec.core.utils;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class RefreshSelectedCarModelEvent {
    public final CarModelSelectInfo LIZ;

    public final CarModelSelectInfo getCarModelInfo() {
        return this.LIZ;
    }

    public RefreshSelectedCarModelEvent(CarModelSelectInfo carModelInfo) {
        Intrinsics.checkNotNullParameter(carModelInfo, "carModelInfo");
        this.LIZ = carModelInfo;
    }
}
