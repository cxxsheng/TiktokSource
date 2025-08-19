package com.bytedance.android.live.messagewindow.framework.schedule.action.card;

import X.AbstractC1625410sI4;
import X.AbstractC1625690sIW;
import X.AbstractC1625770sIe;
import X.C07YS;
import X.C07YY;
import X.C0PBC;
import X.C1623960sFj;
import X.C1624220sG9;
import X.C1625510sIE;
import X.C1625700sIX;
import X.C1625750sIc;
import X.C1625800sIh;
import X.C1625830sIk;
import X.C1625870sIo;
import X.C1625900sIr;
import X.InterfaceC1623900sFd;
import Y.AConsumerS119S0100000_32;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.messagewindow.framework.ability.CardAbilityPlatformImpl;
import com.bytedance.android.live.messagewindow.framework.process.card.AttachContainerPs;
import com.bytedance.android.live.messagewindow.framework.process.card.CardPsId;
import com.bytedance.android.live.messagewindow.framework.process.card.InterceptShowPs;
import com.bytedance.android.live.messagewindow.framework.process.card.PkPs;
import com.bytedance.android.live.messagewindow.framework.process.card.ShowDebouncePs;
import com.bytedance.android.live.messagewindow.framework.process.card.TransitionAnimPs;
import com.bytedance.android.live.messagewindow.framework.schedule.action.card.CardShowAction;
import com.bytedance.android.live.room.api.messagewindow.lifecycle.ICardLifecycle$State;
import com.bytedance.android.live.room.api.messagewindow.monitor.CardAlogParamsBuilder;
import com.bytedance.android.live.room.api.messagewindow.service.IMiddlewareMsgWindowService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public final class CardShowAction extends CardAction {
    public CallbackRunnable _d_p;
    public final C1625800sIh e;

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("—————— 卡片 ");
            sb.append(this.e.LIZIZ.b);
            sb.append(" 处理展示流程 ——————");
            cardAlogParamsBuilder.LIZJ(StringBuilderCache.release(sb));
            interfaceC1623900sFdLIZ.LIZ(cardAlogParamsBuilder.LIZIZ());
        }
        C1625800sIh c1625800sIh = this.e;
        c1625800sIh.getClass();
        c1625800sIh.LIZJ = this;
        List<AbstractC1625690sIW> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1625690sIW[]{new ShowDebouncePs(), new AbstractC1625690sIW() { // from class: X.0sHc
            public final CardPsId LJ = CardPsId.PrepareAbility;

            @Override // X.AbstractC1625690sIW
            public final CardPsId LIZIZ() {
                return this.LJ;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC1625690sIW
            public final void LIZLLL(InterfaceC1625850sIm<C1625800sIh> chain) {
                Intrinsics.checkNotNullParameter(chain, "chain");
                C1625800sIh c1625800sIh2 = (C1625800sIh) ((C1625860sIn) chain).LIZ;
                AbstractC1625090sHY abstractC1625090sHY = c1625800sIh2.LIZIZ;
                if (!abstractC1625090sHY.g) {
                    InterfaceC1625120sHb interfaceC1625120sHbCardAbilityImpl = ((IMiddlewareMsgWindowService) ServiceManager.LJIIJ(IMiddlewareMsgWindowService.class)).cardAbilityImpl(abstractC1625090sHY);
                    if (interfaceC1625120sHbCardAbilityImpl == null) {
                        interfaceC1625120sHbCardAbilityImpl = new CardAbilityPlatformImpl(abstractC1625090sHY);
                    }
                    interfaceC1625120sHbCardAbilityImpl.LJIILIIL(c1625800sIh2.LIZ.getRoomContext(), c1625800sIh2.LIZ.getDataCenter());
                    C1625100sHZ c1625100sHZ = abstractC1625090sHY.d;
                    c1625100sHZ.getClass();
                    if (c1625100sHZ.a == null) {
                        c1625100sHZ.a = interfaceC1625120sHbCardAbilityImpl;
                    }
                    InterfaceC1625120sHb interfaceC1625120sHb = c1625100sHZ.a;
                    if (interfaceC1625120sHb != null) {
                        interfaceC1625120sHb.LJIILIIL(interfaceC1625120sHbCardAbilityImpl.getRoomContext(), interfaceC1625120sHbCardAbilityImpl.getDataCenter());
                    }
                    abstractC1625090sHY.g = true;
                }
                ICardLifecycle$State iCardLifecycle$StateLJ = abstractC1625090sHY.LJ();
                ICardLifecycle$State iCardLifecycle$State = ICardLifecycle$State.Created;
                if (!iCardLifecycle$StateLJ.isAtLeast(iCardLifecycle$State)) {
                    abstractC1625090sHY.LJFF(iCardLifecycle$State);
                }
                LJ();
            }
        }, new InterceptShowPs(), new PkPs(), new AbstractC1625690sIW() { // from class: X.0sHq
            public final CardPsId LJ = CardPsId.CardStart;

            @Override // X.AbstractC1625690sIW
            public final CardPsId LIZIZ() {
                return this.LJ;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC1625690sIW
            public final void LIZLLL(InterfaceC1625850sIm<C1625800sIh> chain) {
                Intrinsics.checkNotNullParameter(chain, "chain");
                ((C1625800sIh) ((C1625860sIn) chain).LIZ).LIZIZ.LJFF(ICardLifecycle$State.Started);
                LJ();
            }
        }, new AttachContainerPs(), new TransitionAnimPs(true), new C1625510sIE(), new C1625700sIX()});
        final InterfaceC1623900sFd interfaceC1623900sFdMonitor = this.e.LIZ.monitor();
        for (final AbstractC1625690sIW abstractC1625690sIW : listListOf) {
            RxUtilKt.LIZIZ(C0PBC.LIZJ(abstractC1625690sIW.LIZJ).subscribe(new AConsumerS119S0100000_32((Function1) new Function1<AbstractC1625770sIe, Unit>() { // from class: com.bytedance.android.live.messagewindow.framework.schedule.action.card.CardShowAction$run$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(AbstractC1625770sIe abstractC1625770sIe) throws JSONException {
                    C1625750sIc c1625750sIcLIZ;
                    Map<String, String> map;
                    AbstractC1625770sIe abstractC1625770sIe2 = abstractC1625770sIe;
                    if (abstractC1625770sIe2.LIZ == 2) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("卡片 ");
                        sb2.append(this.this$0.e.LIZIZ.b);
                        sb2.append(" 展示失败，失败节点为: ");
                        sb2.append(abstractC1625690sIW.LIZIZ().name());
                        String strRelease = StringBuilderCache.release(sb2);
                        InterfaceC1623900sFd interfaceC1623900sFd = interfaceC1623900sFdMonitor;
                        if (interfaceC1623900sFd != null) {
                            CardAlogParamsBuilder cardAlogParamsBuilder2 = new CardAlogParamsBuilder();
                            cardAlogParamsBuilder2.LIZJ(strRelease);
                            interfaceC1623900sFd.LIZ(cardAlogParamsBuilder2.LIZIZ());
                        }
                        C07YY c07yyLIZIZ = C1623960sFj.LIZIZ("card_show_action_interrupt");
                        c07yyLIZIZ.LIZ(this.this$0.e.LIZIZ.b);
                        c07yyLIZIZ.LIZIZ(strRelease);
                        InterfaceC1623900sFd interfaceC1623900sFdLIZ2 = C1623960sFj.LIZ();
                        if (interfaceC1623900sFdLIZ2 != null) {
                            interfaceC1623900sFdLIZ2.LIZIZ(new C07YS(c07yyLIZIZ));
                        }
                        InterfaceC1623900sFd interfaceC1623900sFd2 = interfaceC1623900sFdMonitor;
                        CardShowAction cardShowAction = this.this$0;
                        AbstractC1625690sIW abstractC1625690sIW2 = abstractC1625690sIW;
                        if (interfaceC1623900sFd2 != null) {
                            C1624220sG9 c1624220sG9 = new C1624220sG9("livesdk_msg_card_show_fail");
                            c1624220sG9.LIZJ(TuplesKt.to("card_id", cardShowAction.e.LIZIZ.b), TuplesKt.to(MiPushCommandMessage.KEY_REASON, abstractC1625690sIW2.LIZIZ().name()));
                            if (!(abstractC1625770sIe2 instanceof C1625830sIk)) {
                                abstractC1625770sIe2 = null;
                            }
                            C1625830sIk c1625830sIk = (C1625830sIk) abstractC1625770sIe2;
                            if (c1625830sIk != null && (c1625750sIcLIZ = c1625830sIk.LIZ()) != null) {
                                if ((true ^ c1625750sIcLIZ.LIZIZ.isEmpty()) && (map = c1625750sIcLIZ.LIZIZ) != null) {
                                    JSONObject jSONObject = new JSONObject();
                                    for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                                        jSONObject.put((String) entry.getKey(), entry.getValue());
                                    }
                                    c1624220sG9.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), "extra_msg");
                                }
                                AbstractC1625410sI4 abstractC1625410sI4 = c1625750sIcLIZ.LIZJ;
                                if (abstractC1625410sI4 != null) {
                                    cardShowAction.e.LIZIZ.LJIIZILJ(abstractC1625410sI4);
                                }
                            }
                            interfaceC1623900sFd2.LJ(c1624220sG9.LIZ());
                        }
                        this.this$0.LIZ(3);
                    }
                    return Unit.INSTANCE;
                }
            }, 39)), this.d);
        }
        C07YY c07yyLIZIZ = C1623960sFj.LIZIZ("card_show_action_start");
        c07yyLIZIZ.LIZ(this.e.LIZIZ.b);
        InterfaceC1623900sFd interfaceC1623900sFdLIZ2 = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ2 != null) {
            interfaceC1623900sFdLIZ2.LIZIZ(new C07YS(c07yyLIZIZ));
        }
        Single.create(new SingleOnSubscribe() { // from class: X.0sIb
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<Unit> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                InterfaceC1623900sFd interfaceC1623900sFd = interfaceC1623900sFdMonitor;
                CardShowAction cardShowAction = this;
                if (interfaceC1623900sFd != null) {
                    C1624220sG9 c1624220sG9 = new C1624220sG9("livesdk_msg_card_request_show");
                    c1624220sG9.LIZIZ(cardShowAction.e.LIZIZ.b, "card_id");
                    interfaceC1623900sFd.LJ(c1624220sG9.LIZ());
                }
            }
        }).subscribeOn(Schedulers.io()).subscribe();
        new C1625870sIo(this.e, listListOf).LIZ(this.e);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardShowAction(C1625800sIh session) {
        super(C1625900sIr.LIZIZ);
        Intrinsics.checkNotNullParameter(session, "session");
        this.e = session;
    }
}
