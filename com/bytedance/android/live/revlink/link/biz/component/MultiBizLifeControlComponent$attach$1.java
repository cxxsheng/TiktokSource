package com.bytedance.android.live.revlink.link.biz.component;

import X.C0UVF;
import X.InterfaceC20872216fF;
import X.InterfaceC20941316qO;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class MultiBizLifeControlComponent$attach$1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public MultiBizLifeControlComponent$attach$1(Object obj) {
        super(1, obj, MultiBizLifeControlComponent.class, "onStopLive", "onStopLive(Ljava/lang/Integer;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke2(num);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Integer num) {
        int iLLILZ;
        InterfaceC20941316qO linkUserCenter;
        MultiBizLifeControlComponent multiBizLifeControlComponent = (MultiBizLifeControlComponent) this.receiver;
        multiBizLifeControlComponent.getClass();
        if (num != null) {
            num.intValue();
            InterfaceC20872216fF interfaceC20872216fFO0 = multiBizLifeControlComponent.getLinkInstanceService().O0();
            if (interfaceC20872216fFO0 != null && (linkUserCenter = interfaceC20872216fFO0.getLinkUserCenter()) != null) {
                iLLILZ = linkUserCenter.LLILZ();
            } else {
                iLLILZ = 0;
            }
            multiBizLifeControlComponent.f6135m = new C0UVF(iLLILZ, "room_close");
        }
    }
}
