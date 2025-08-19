package com.bytedance.android.live.revlink.link.biz.multipkcomponent;

import X.AbstractC20930516oe;
import X.C20900316jm;
import X.C20909916lK;
import X.C20959516tK;
import X.C21223317um;
import X.InterfaceC20983416xB;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.revlink.impl.pk.service.ToolBarPic;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class MultiBreakThroughComponent$attach$5 extends FunctionReferenceImpl implements Function1<AbstractC20930516oe, Unit> {
    public MultiBreakThroughComponent$attach$5(Object obj) {
        super(1, obj, MultiBreakThroughComponent.class, "onPkStateChange", "onPkStateChange(Lcom/bytedance/android/live/revlink/impl/mergepk/pkbase/statemachine/PkBaseStateMachine$State;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AbstractC20930516oe abstractC20930516oe) {
        invoke2(abstractC20930516oe);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(AbstractC20930516oe abstractC20930516oe) {
        MultiBreakThroughComponent multiBreakThroughComponent = (MultiBreakThroughComponent) this.receiver;
        multiBreakThroughComponent.getClass();
        if (abstractC20930516oe != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update pkstate");
            sb.append(abstractC20930516oe);
            sb.append(" updateToolbarIcon isMultiVotePk = ");
            sb.append(multiBreakThroughComponent.c.LLLF());
            C21223317um.LIZJ(4, "PkMultiDataContext", StringBuilderCache.release(sb), null);
            multiBreakThroughComponent.a.LLJJIJIL().tE(abstractC20930516oe.LIZ());
            if (multiBreakThroughComponent.a.LLLLLL() && (abstractC20930516oe instanceof C20959516tK)) {
                C20909916lK c20909916lK = multiBreakThroughComponent.h;
                c20909916lK.LIZJ.LIZIZ(new AObjectS332S0100000_43(c20909916lK, 543), multiBreakThroughComponent.a.LLLLLL());
            }
            if (!abstractC20930516oe.LIZIZ()) {
                InterfaceC20983416xB interfaceC20983416xBLJL = C20900316jm.LJL(multiBreakThroughComponent);
                if (interfaceC20983416xBLJL != null) {
                    interfaceC20983416xBLJL.B3(ToolBarPic.PK_CLOSE_BROADCAST);
                    return;
                }
                return;
            }
            InterfaceC20983416xB interfaceC20983416xBLJL2 = C20900316jm.LJL(multiBreakThroughComponent);
            if (interfaceC20983416xBLJL2 == null) {
                return;
            }
            interfaceC20983416xBLJL2.onMultiAnchorStateChange(2);
        }
    }
}
