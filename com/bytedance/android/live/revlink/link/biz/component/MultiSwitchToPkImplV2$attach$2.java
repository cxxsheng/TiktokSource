package com.bytedance.android.live.revlink.link.biz.component;

import X.AbstractC20975316vs;
import X.AbstractC284170AyC;
import com.bytedance.android.live.revlink.link.core.UILayoutServerIndex;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class MultiSwitchToPkImplV2$attach$2 extends FunctionReferenceImpl implements Function1<AbstractC20975316vs, Unit> {
    public MultiSwitchToPkImplV2$attach$2(Object obj) {
        super(1, obj, MultiSwitchToPkImplV2.class, "onUILayoutChange", "onUILayoutChange(Lcom/bytedance/android/live/revlink/link/core/UILayout;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AbstractC20975316vs abstractC20975316vs) {
        invoke2(abstractC20975316vs);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(AbstractC20975316vs abstractC20975316vs) {
        AbstractC284170AyC abstractC284170AyC;
        MultiSwitchToPkImplV2 multiSwitchToPkImplV2 = (MultiSwitchToPkImplV2) this.receiver;
        multiSwitchToPkImplV2.getClass();
        if (abstractC20975316vs != null && (abstractC284170AyC = abstractC20975316vs.LIZ) != null && abstractC284170AyC.LIZIZ == UILayoutServerIndex.Normal.ordinal()) {
            return;
        }
        multiSwitchToPkImplV2.LIZ(7, false);
    }
}
