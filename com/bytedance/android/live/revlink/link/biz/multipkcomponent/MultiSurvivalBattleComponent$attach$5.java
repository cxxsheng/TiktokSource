package com.bytedance.android.live.revlink.link.biz.multipkcomponent;

import X.AbstractC20930516oe;
import X.C20900316jm;
import X.C20911616lb;
import X.C20959516tK;
import X.C21223317um;
import X.InterfaceC20911916le;
import X.InterfaceC20983416xB;
import Y.AObjectS2S0010000_43;
import com.bytedance.android.live.revlink.impl.pk.service.ToolBarPic;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class MultiSurvivalBattleComponent$attach$5 extends FunctionReferenceImpl implements Function1<AbstractC20930516oe, Unit> {
    public MultiSurvivalBattleComponent$attach$5(Object obj) {
        super(1, obj, MultiSurvivalBattleComponent.class, "onPkStateChange", "onPkStateChange(Lcom/bytedance/android/live/revlink/impl/mergepk/pkbase/statemachine/PkBaseStateMachine$State;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AbstractC20930516oe abstractC20930516oe) {
        invoke2(abstractC20930516oe);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(AbstractC20930516oe abstractC20930516oe) {
        boolean z;
        MultiSurvivalBattleComponent multiSurvivalBattleComponent = (MultiSurvivalBattleComponent) this.receiver;
        multiSurvivalBattleComponent.getClass();
        if (abstractC20930516oe != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update pkstate");
            sb.append(abstractC20930516oe);
            sb.append(" updateToolbarIcon isMultiVotePk = ");
            sb.append(multiSurvivalBattleComponent.c.LLLF());
            C21223317um.LIZJ(4, "PkMultiDataContext", StringBuilderCache.release(sb), null);
            multiSurvivalBattleComponent.a.LLJJIJIL().tE(abstractC20930516oe.LIZ());
            if (multiSurvivalBattleComponent.a.LLLLLL() && (abstractC20930516oe instanceof C20959516tK)) {
                C20911616lb c20911616lb = multiSurvivalBattleComponent.f;
                InterfaceC20911916le interfaceC20911916le = multiSurvivalBattleComponent.h;
                if (interfaceC20911916le != null && interfaceC20911916le.LIZ(multiSurvivalBattleComponent.a.LLZLL())) {
                    z = true;
                } else {
                    z = false;
                }
                boolean z2 = !z;
                if (!c20911616lb.LIZLLL) {
                    c20911616lb.LIZLLL = true;
                    c20911616lb.LIZJ.LIZIZ(new AObjectS2S0010000_43(z2, 19), true);
                }
            }
            if (!abstractC20930516oe.LIZIZ() && !multiSurvivalBattleComponent.c.LLLF()) {
                InterfaceC20983416xB interfaceC20983416xBLJL = C20900316jm.LJL(multiSurvivalBattleComponent);
                if (interfaceC20983416xBLJL != null) {
                    interfaceC20983416xBLJL.B3(ToolBarPic.PK_CLOSE_BROADCAST);
                    return;
                }
                return;
            }
            InterfaceC20983416xB interfaceC20983416xBLJL2 = C20900316jm.LJL(multiSurvivalBattleComponent);
            if (interfaceC20983416xBLJL2 == null) {
                return;
            }
            interfaceC20983416xBLJL2.onMultiAnchorStateChange(2);
        }
    }
}
