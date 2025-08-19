package com.bytedance.android.live.messagewindow.framework.schedule.action.card;

import X.AbstractC1625690sIW;
import X.C07YS;
import X.C07YY;
import X.C0PBC;
import X.C1623960sFj;
import X.C1625510sIE;
import X.C1625700sIX;
import X.C1625800sIh;
import X.C1625820sIj;
import X.C1625870sIo;
import X.C1625890sIq;
import X.InterfaceC1623900sFd;
import Y.AConsumerS119S0100000_32;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.messagewindow.framework.process.card.HideCardPs;
import com.bytedance.android.live.messagewindow.framework.process.card.NotifyCardShowPs;
import com.bytedance.android.live.messagewindow.framework.process.card.TransitionAnimPs;
import com.bytedance.android.live.messagewindow.framework.schedule.action.card.CardHideAction;
import com.bytedance.android.live.room.api.messagewindow.monitor.CardAlogParamsBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class CardHideAction extends CardAction {
    public CallbackRunnable _d_p;
    public final C1625800sIh e;
    public final C1625820sIj f;

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("—————— 卡片 ");
            sb.append(this.e.LIZIZ.b);
            sb.append(" 处理隐藏流程 ——————");
            cardAlogParamsBuilder.LIZJ(StringBuilderCache.release(sb));
            interfaceC1623900sFdLIZ.LIZ(cardAlogParamsBuilder.LIZIZ());
        }
        C1625800sIh c1625800sIh = this.e;
        c1625800sIh.getClass();
        c1625800sIh.LIZJ = this;
        List<AbstractC1625690sIW> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new TransitionAnimPs(false), new HideCardPs());
        if (this.f.LJ) {
            listMutableListOf.add(new NotifyCardShowPs());
        }
        listMutableListOf.add(new C1625510sIE());
        listMutableListOf.add(new C1625700sIX());
        for (AbstractC1625690sIW abstractC1625690sIW : listMutableListOf) {
            RxUtilKt.LIZIZ(C0PBC.LIZJ(abstractC1625690sIW.LIZJ).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(this, abstractC1625690sIW, 18), 38)), this.d);
        }
        Single.create(new SingleOnSubscribe() { // from class: X.0sIa
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<Unit> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                InterfaceC1623900sFd interfaceC1623900sFdLIZ2 = C1623960sFj.LIZ();
                CardHideAction cardHideAction = this.LIZ;
                if (interfaceC1623900sFdLIZ2 != null) {
                    C1624220sG9 c1624220sG9 = new C1624220sG9("livesdk_msg_card_request_hide");
                    c1624220sG9.LIZIZ(cardHideAction.e.LIZIZ.b, "card_id");
                    interfaceC1623900sFdLIZ2.LJ(c1624220sG9.LIZ());
                }
            }
        }).subscribeOn(Schedulers.io()).subscribe();
        C07YY c07yyLIZIZ = C1623960sFj.LIZIZ("card_hide_action_start");
        c07yyLIZIZ.LIZ(this.e.LIZIZ.b);
        InterfaceC1623900sFd interfaceC1623900sFdLIZ2 = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ2 != null) {
            interfaceC1623900sFdLIZ2.LIZIZ(new C07YS(c07yyLIZIZ));
        }
        new C1625870sIo(this.e, listMutableListOf).LIZ(this.e);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardHideAction(C1625800sIh session, C1625820sIj params) {
        super(C1625890sIq.LIZIZ);
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(params, "params");
        this.e = session;
        this.f = params;
    }
}
