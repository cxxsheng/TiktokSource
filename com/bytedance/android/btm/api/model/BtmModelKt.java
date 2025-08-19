package com.bytedance.android.btm.api.model;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes26.dex */
public final class BtmModelKt {
    public static final BtmModel BtmModel(Function1<? super BtmModel, Unit> function1) {
        BtmModel btmModel = new BtmModel();
        function1.invoke(btmModel);
        return btmModel;
    }
}
