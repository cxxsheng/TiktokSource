package com.bytedance.android.ec.model;

import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class BuyButtonParamsKt {
    public static final SingleClickParam getSingleButtonParam(ClickButtonParam clickButtonParam, int i) {
        Intrinsics.checkNotNullParameter(clickButtonParam, "<this>");
        SingleClickParam singleClickParam = (SingleClickParam) CollectionsKt___CollectionsKt.getOrNull(clickButtonParam.getSingleClickParams(), i);
        if (singleClickParam == null) {
            return new SingleClickParam(true, false, false, 0L, null, null, ButtonType.NORMAL, null, false, null);
        }
        return singleClickParam;
    }
}
