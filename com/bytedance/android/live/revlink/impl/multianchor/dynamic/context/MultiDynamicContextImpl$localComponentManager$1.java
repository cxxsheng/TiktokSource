package com.bytedance.android.live.revlink.impl.multianchor.dynamic.context;

import X.InterfaceC1616790s4A;
import X.InterfaceC20971916vK;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public final /* synthetic */ class MultiDynamicContextImpl$localComponentManager$1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public MultiDynamicContextImpl$localComponentManager$1(Object obj) {
        super(1, obj, MultiDynamicContextImpl.class, "notifyDynamicConfigRefresh", "notifyDynamicConfigRefresh(I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        InterfaceC1616790s4A<Integer> interfaceC1616790s4ABt0;
        InterfaceC20971916vK interfaceC20971916vK = ((MultiDynamicContextImpl) this.receiver).f;
        if (interfaceC20971916vK != null && (interfaceC1616790s4ABt0 = interfaceC20971916vK.Bt0()) != null) {
            interfaceC1616790s4ABt0.LIZ(Integer.valueOf(i));
        }
    }
}
