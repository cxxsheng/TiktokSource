package com.bytedance.android.live.messagewindow.framework.schedule;

import X.AbstractC1625090sHY;
import X.C07YC;
import X.C07YS;
import X.C07YY;
import X.C1623960sFj;
import X.C1625710sIY;
import X.C1625820sIj;
import X.C1627510sLS;
import X.InterfaceC1623900sFd;
import X.InterfaceC1625070sHW;
import X.InterfaceC1625280sHr;
import X.InterfaceC1625470sIA;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.messagewindow.framework.schedule.action.card.CardAction;
import com.bytedance.android.live.room.api.messagewindow.container.MsgWindowPosition;
import com.bytedance.android.live.room.api.messagewindow.monitor.CardAlogParamsBuilder;
import com.bytedance.android.live.room.api.messagewindow.schedule.ScheduleParams;
import com.bytedance.android.live.room.api.messagewindow.service.IMiddlewareMsgWindowService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.disposables.Disposable;
import java.util.LinkedList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS255S0300000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes27.dex */
public final class CardActionScheduler extends C1627510sLS implements InterfaceC1625470sIA {
    public final InterfaceC1625280sHr b;
    public final LinkedList<CardAction> c;
    public CardAction d;
    public final C1625710sIY e;

    public final synchronized void al1() {
        CardAction cardActionPoll = this.c.poll();
        this.d = cardActionPoll;
        if (cardActionPoll != null) {
            cardActionPoll.LIZ(2);
            try {
                try {
                    cardActionPoll.run();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.mes3.fra1.sch4.car33", "donexact", "java/lang/Exception", ProfileManager.VERSION);
                    InterfaceC1623900sFd interfaceC1623900sFdMonitor = this.b.monitor();
                    if (interfaceC1623900sFdMonitor != null) {
                        CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
                        cardAlogParamsBuilder.LIZJ("CardActionScheduler doNextAction error");
                        cardAlogParamsBuilder.LIZ(cardActionPoll, "cardAction");
                        cardAlogParamsBuilder.LIZ(cardActionPoll.a, "cmd");
                        cardAlogParamsBuilder.LIZ = e;
                        interfaceC1623900sFdMonitor.LIZ(cardAlogParamsBuilder.LIZIZ());
                    }
                }
                al1();
            } catch (Throwable th) {
                al1();
                throw th;
            }
        }
    }

    public CardActionScheduler(InterfaceC1625280sHr cardContext) {
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        this.b = cardContext;
        this.c = new LinkedList<>();
        this.e = new C1625710sIY(this);
    }

    @Override // X.InterfaceC1625470sIA
    public final synchronized <T extends ScheduleParams<? extends InterfaceC1625070sHW>> void Pb1(Function1<? super T, Unit> paramsInit) {
        MsgWindowPosition position;
        Disposable disposableWK0;
        Intrinsics.checkNotNullParameter(paramsInit, "paramsInit");
        if (!C07YC.LIZ()) {
            InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
            if (interfaceC1623900sFdLIZ != null) {
                CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
                cardAlogParamsBuilder.LIZJ("卡片管控框架开关未开启，无法处理！");
                interfaceC1623900sFdLIZ.LIZ(cardAlogParamsBuilder.LIZIZ());
            }
            return;
        }
        TypeIntrinsics.beforeCheckcastToFunctionOfArity(paramsInit, 1);
        C1625820sIj c1625820sIj = new C1625820sIj();
        paramsInit.invoke(c1625820sIj);
        if (((AbstractC1625090sHY) c1625820sIj.LIZJ) == null) {
            InterfaceC1623900sFd interfaceC1623900sFdMonitor = this.b.monitor();
            if (interfaceC1623900sFdMonitor != null) {
                CardAlogParamsBuilder cardAlogParamsBuilder2 = new CardAlogParamsBuilder();
                cardAlogParamsBuilder2.LIZJ("can't not execute card action because the card is null");
                cardAlogParamsBuilder2.LIZ(c1625820sIj.LIZ, "cmd");
                cardAlogParamsBuilder2.LIZ = new IllegalStateException("card is null");
                interfaceC1623900sFdMonitor.LIZ(cardAlogParamsBuilder2.LIZIZ());
            }
            C07YY c07yyLIZIZ = C1623960sFj.LIZIZ("card_action_scheduler_fail_by_null_card");
            c07yyLIZIZ.LIZLLL = "the card is null";
            InterfaceC1623900sFd interfaceC1623900sFdLIZ2 = C1623960sFj.LIZ();
            if (interfaceC1623900sFdLIZ2 != null) {
                interfaceC1623900sFdLIZ2.LIZIZ(new C07YS(c07yyLIZIZ));
            }
            return;
        }
        CardAction cardActionLIZ = this.e.LIZ(c1625820sIj);
        IMiddlewareMsgWindowService iMiddlewareMsgWindowService = (IMiddlewareMsgWindowService) ServiceManager.getService(IMiddlewareMsgWindowService.class);
        if (iMiddlewareMsgWindowService != null && iMiddlewareMsgWindowService.getCardContainerOptConfig()) {
            AbstractC1625090sHY abstractC1625090sHY = (AbstractC1625090sHY) c1625820sIj.LIZJ;
            if (abstractC1625090sHY != null && (position = abstractC1625090sHY.getPosition()) != null && (disposableWK0 = this.b.wK0(position, new ALambdaS255S0300000_32(this, c1625820sIj, cardActionLIZ, 5))) != null) {
                RxUtilKt.LIZIZ(disposableWK0, this.b.pr0());
            }
        } else {
            Zk1(c1625820sIj, cardActionLIZ);
        }
    }

    public final synchronized void Zk1(C1625820sIj c1625820sIj, CardAction cardAction) {
        InterfaceC1623900sFd interfaceC1623900sFdMonitor = this.b.monitor();
        if (interfaceC1623900sFdMonitor != null) {
            CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
            cardAlogParamsBuilder.LIZJ("CardActionScheduler doAction start");
            cardAlogParamsBuilder.LIZ(cardAction, "cardAction");
            cardAlogParamsBuilder.LIZ(cardAction.a, "cmd");
            cardAlogParamsBuilder.LIZ(cardAction.a, "enqueue mode");
            interfaceC1623900sFdMonitor.LIZ(cardAlogParamsBuilder.LIZIZ());
        }
        ScheduleParams.Enqueue enqueue = c1625820sIj.LIZIZ;
        if (enqueue == ScheduleParams.Enqueue.Immediately) {
            cardAction.LIZ(2);
            cardAction.run();
        } else {
            if (enqueue == ScheduleParams.Enqueue.Head) {
                this.c.offerFirst(cardAction);
            } else {
                this.c.offer(cardAction);
            }
            if (this.d == null) {
                al1();
            }
        }
    }
}
