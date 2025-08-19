package com.bytedance.android.live.revlink.link.biz.component;

import X.C20898216jR;
import X.InterfaceC20932116ou;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class MultiInteractIconComponent$attach$clickHandler$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public MultiInteractIconComponent$attach$clickHandler$1(Object obj) {
        super(0, obj, MultiInteractIconComponent.class, "handleInteractIconClick", "handleInteractIconClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        MultiInteractIconComponent multiInteractIconComponent = (MultiInteractIconComponent) this.receiver;
        if (C20898216jR.LIZ(multiInteractIconComponent.a)) {
            InterfaceC20932116ou interfaceC20932116ouLJLLLLLL = multiInteractIconComponent.getContext().LJLLLLLL();
            if (interfaceC20932116ouLJLLLLLL != null) {
                interfaceC20932116ouLJLLLLLL.finishInteract(null);
                return;
            }
            return;
        }
        multiInteractIconComponent.LIZ();
    }
}
