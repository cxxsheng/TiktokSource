package com.bytedance.android.live.revlink.link.biz.component;

import X.AbstractC20930516oe;
import X.C20900316jm;
import X.InterfaceC20912116lg;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class MultiSwitchToPkImplV2$attach$3 extends FunctionReferenceImpl implements Function1<AbstractC20930516oe, Unit> {
    public MultiSwitchToPkImplV2$attach$3(Object obj) {
        super(1, obj, MultiSwitchToPkImplV2.class, "onPKStateChange", "onPKStateChange(Lcom/bytedance/android/live/revlink/impl/mergepk/pkbase/statemachine/PkBaseStateMachine$State;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AbstractC20930516oe abstractC20930516oe) {
        invoke2(abstractC20930516oe);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(AbstractC20930516oe abstractC20930516oe) {
        MultiSwitchToPkImplV2 multiSwitchToPkImplV2 = (MultiSwitchToPkImplV2) this.receiver;
        multiSwitchToPkImplV2.getClass();
        InterfaceC20912116lg interfaceC20912116lgLJJL = C20900316jm.LJJL(multiSwitchToPkImplV2);
        if (interfaceC20912116lgLJJL != null && interfaceC20912116lgLJJL.OQ0() && ((CopyOnWriteArrayList) C20900316jm.LJJIIZ(multiSwitchToPkImplV2).LJ).size() <= 2) {
            multiSwitchToPkImplV2.LIZ(1, true);
        }
    }
}
