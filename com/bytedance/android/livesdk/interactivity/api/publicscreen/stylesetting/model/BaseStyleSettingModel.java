package com.bytedance.android.livesdk.interactivity.api.publicscreen.stylesetting.model;

import X.AbstractC1592930rRg;
import X.C289860BHp;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public abstract class BaseStyleSettingModel<T extends AbstractC1592930rRg> {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 211));

    public abstract T LIZ();

    public abstract String LIZJ();

    public abstract T LIZLLL(int i);

    public T LIZIZ() {
        Object objLIZ = ((C289860BHp) this.LIZ.getValue()).LIZ();
        Intrinsics.checkNotNullExpressionValue(objLIZ, "getValue(...)");
        return (T) LIZLLL(((Number) objLIZ).intValue());
    }
}
