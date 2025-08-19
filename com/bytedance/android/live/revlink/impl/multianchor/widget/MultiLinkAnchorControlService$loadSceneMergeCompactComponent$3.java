package com.bytedance.android.live.revlink.impl.multianchor.widget;

import X.C20986016xb;
import X.InterfaceC20986116xc;
import com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkReserveBattleDataContext;
import com.bytedance.android.livesdk.link.model.IBattleReserveReserveSettleMessage;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final /* synthetic */ class MultiLinkAnchorControlService$loadSceneMergeCompactComponent$3 extends FunctionReferenceImpl implements Function2<IBattleReserveReserveSettleMessage, PkReserveBattleDataContext, Unit> {
    public MultiLinkAnchorControlService$loadSceneMergeCompactComponent$3(Object obj) {
        super(2, obj, C20986016xb.class, "showReserveDialog", "showReserveDialog(Lcom/bytedance/android/livesdk/link/model/IBattleReserveReserveSettleMessage;Lcom/bytedance/android/live/revlink/impl/pk/vm/linkout/PkReserveBattleDataContext;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(IBattleReserveReserveSettleMessage iBattleReserveReserveSettleMessage, PkReserveBattleDataContext pkReserveBattleDataContext) {
        invoke2(iBattleReserveReserveSettleMessage, pkReserveBattleDataContext);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(IBattleReserveReserveSettleMessage p0, PkReserveBattleDataContext pkReserveBattleDataContext) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        C20986016xb c20986016xb = (C20986016xb) this.receiver;
        c20986016xb.getClass();
        InterfaceC20986116xc interfaceC20986116xc = c20986016xb.a;
        if (interfaceC20986116xc != null) {
            interfaceC20986116xc.LIZJ(p0, pkReserveBattleDataContext);
        }
    }
}
