package com.bytedance.android.ec.hybrid.list;

import com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes52.dex */
public final /* synthetic */ class ECHybridListEngine$loadSession$2 extends FunctionReferenceImpl implements Function2<Integer, Integer, Unit> {
    public ECHybridListEngine$loadSession$2(Object obj) {
        super(2, obj, ECHybridRecyclerView.class, "dataAppendCallBack", "dataAppendCallBack(II)V", 0);
    }

    public final void invoke(int i, int i2) {
        ((ECHybridRecyclerView) this.receiver).P0 = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2) {
        invoke(num.intValue(), num2.intValue());
        return Unit.INSTANCE;
    }
}
