package X;

import com.bytedance.android.live.messagewindow.framework.process.card.CardPsId;
import com.bytedance.android.live.messagewindow.framework.schedule.action.card.CardAction;
import com.bytedance.android.live.messagewindow.framework.schedule.action.card.CardDismissAction;
import com.bytedance.android.live.room.api.messagewindow.monitor.CardAlogParamsBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sIX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1625700sIX extends AbstractC1625690sIW {
    public final CardPsId LJ = CardPsId.MarkEnd;

    @Override // X.AbstractC1625690sIW
    public final CardPsId LIZIZ() {
        return this.LJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1625690sIW
    public final void LIZLLL(InterfaceC1625850sIm<C1625800sIh> chain) {
        AbstractC1625780sIf abstractC1625780sIf;
        Intrinsics.checkNotNullParameter(chain, "chain");
        C1625800sIh c1625800sIh = (C1625800sIh) ((C1625860sIn) chain).LIZ;
        InterfaceC1623900sFd interfaceC1623900sFdMonitor = c1625800sIh.LIZ.monitor();
        if (interfaceC1623900sFdMonitor != null) {
            CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("—————— 卡片 ");
            sb.append(c1625800sIh.LIZIZ.b);
            sb.append(' ');
            CardAction cardAction = c1625800sIh.LIZJ;
            if (cardAction != null) {
                abstractC1625780sIf = cardAction.a;
            } else {
                abstractC1625780sIf = null;
            }
            sb.append(abstractC1625780sIf);
            sb.append(" 流程处理完毕——————");
            cardAlogParamsBuilder.LIZJ(StringBuilderCache.release(sb));
            interfaceC1623900sFdMonitor.LIZ(cardAlogParamsBuilder.LIZIZ());
        }
        C07YY c07yyLIZIZ = C1623960sFj.LIZIZ("mark_end_ps_action_end");
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            interfaceC1623900sFdLIZ.LIZIZ(new C07YS(c07yyLIZIZ));
        }
        if ((c1625800sIh.LIZJ instanceof CardDismissAction) && interfaceC1623900sFdMonitor != null) {
            C1624220sG9 c1624220sG9 = new C1624220sG9("livesdk_msg_card_dismiss_success");
            c1624220sG9.LIZIZ(c1625800sIh.LIZIZ.b, "card_id");
            interfaceC1623900sFdMonitor.LJ(c1624220sG9.LIZ());
        }
        CardAction cardAction2 = c1625800sIh.LIZJ;
        if (cardAction2 != null) {
            cardAction2.LIZ(3);
        }
    }
}
