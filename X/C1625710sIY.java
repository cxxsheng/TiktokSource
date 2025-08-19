package X;

import com.bytedance.android.live.messagewindow.framework.schedule.CardActionScheduler;
import com.bytedance.android.live.messagewindow.framework.schedule.action.card.CardAction;
import com.bytedance.android.live.messagewindow.framework.schedule.action.card.CardDismissAction;
import com.bytedance.android.live.messagewindow.framework.schedule.action.card.CardHideAction;
import com.bytedance.android.live.messagewindow.framework.schedule.action.card.CardShowAction;
import com.bytedance.android.live.messagewindow.framework.schedule.action.card.CardWaitAction;
import com.bytedance.android.live.room.api.messagewindow.monitor.CardAlogParamsBuilder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sIY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1625710sIY {
    public final /* synthetic */ CardActionScheduler LIZ;

    public C1625710sIY(CardActionScheduler cardActionScheduler) {
        this.LIZ = cardActionScheduler;
    }

    public final CardAction LIZ(final C1625820sIj params) {
        Intrinsics.checkNotNullParameter(params, "params");
        AbstractC1625090sHY abstractC1625090sHY = (AbstractC1625090sHY) params.LIZJ;
        if (abstractC1625090sHY == null) {
            CardActionScheduler cardActionScheduler = this.LIZ;
            IllegalStateException illegalStateException = new IllegalStateException("the ScheduleParams's msgWindow is null");
            InterfaceC1623900sFd interfaceC1623900sFdMonitor = cardActionScheduler.b.monitor();
            if (interfaceC1623900sFdMonitor != null) {
                CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
                cardAlogParamsBuilder.LIZJ("create card action fail, the card is null");
                cardAlogParamsBuilder.LIZ(params.LIZ, "cmd");
                cardAlogParamsBuilder.LIZ = illegalStateException;
                interfaceC1623900sFdMonitor.LIZ(cardAlogParamsBuilder.LIZIZ());
                throw illegalStateException;
            }
            throw illegalStateException;
        }
        abstractC1625090sHY.l = params.LIZLLL;
        AbstractC1625780sIf abstractC1625780sIf = params.LIZ;
        if (abstractC1625780sIf instanceof C1625900sIr) {
            return new CardShowAction(C1625810sIi.LIZ(this.LIZ.b, abstractC1625090sHY));
        }
        if (abstractC1625780sIf instanceof C1625920sIt) {
            final C1625800sIh c1625800sIhLIZ = C1625810sIi.LIZ(this.LIZ.b, abstractC1625090sHY);
            return new CardAction(c1625800sIhLIZ) { // from class: X.0sIg
                public CallbackRunnable _d_p;
                public final C1625800sIh e;

                @Override // java.lang.Runnable
                public final void run() {
                    C1625800sIh c1625800sIh = this.e;
                    c1625800sIh.getClass();
                    c1625800sIh.LIZJ = this;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(C1625920sIt.LIZIZ);
                    Intrinsics.checkNotNullParameter(c1625800sIhLIZ, "session");
                    this.e = c1625800sIhLIZ;
                }
            };
        }
        if (abstractC1625780sIf instanceof C1625890sIq) {
            return new CardHideAction(C1625810sIi.LIZ(this.LIZ.b, abstractC1625090sHY), params);
        }
        if (abstractC1625780sIf instanceof C1625970sIy) {
            return new CardDismissAction(C1625810sIi.LIZ(this.LIZ.b, abstractC1625090sHY), params);
        }
        if (abstractC1625780sIf instanceof C1625910sIs) {
            return new CardWaitAction(C1625810sIi.LIZ(this.LIZ.b, abstractC1625090sHY), params.LJFF);
        }
        return new CardAction(params) { // from class: X.0sId
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LIZ(3);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(params.LIZ);
                Intrinsics.checkNotNullParameter(params, "params");
            }
        };
    }
}
