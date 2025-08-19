package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.card.playable.live.LiveAppointmentFullSpanCardHolder;
import com.ss.android.ugc.aweme.ml.video.channel.service.monitor.PageMonitor;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.ugc.aweme.ChanFeedLiveStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uFQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1700650uFQ extends C09CB implements InterfaceC1700700uFV {
    public final Fragment d;

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float getInvisiblePercentThrottle() {
        return 0.49f;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float getVisiblePercentThrottle() {
        return 0.51f;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final int layoutId() {
        return R.layout.__res_0x7f0d25e3;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final boolean isMeetCondition(C2Model c2Model) {
        return c2Model instanceof C945420abJ;
    }

    public C1700650uFQ(Fragment fragment, C2272741Dqn focusScroller) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(focusScroller, "focusScroller");
        this.d = fragment;
    }

    @Override // X.InterfaceC1700700uFV
    public final C2ItemViewHolder LIZ(View itemView, AbsCard card) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(card, "card");
        return new LiveAppointmentFullSpanCardHolder(itemView, card, getDispatcher());
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final void onBindData(C2Model c2Model, C2ItemViewHolder c2ItemViewHolder) {
        AbstractViewOnClickListenerC945310ab8 abstractViewOnClickListenerC945310ab8;
        C945420abJ c945420abJLIZ = C942340aWL.LIZ(c2Model);
        if (c945420abJLIZ != null && (c2ItemViewHolder instanceof LiveAppointmentFullSpanCardHolder) && (abstractViewOnClickListenerC945310ab8 = (AbstractViewOnClickListenerC945310ab8) c2ItemViewHolder) != null) {
            abstractViewOnClickListenerC945310ab8.j2(c945420abJLIZ);
        }
        PageMonitor.LIZIZ(c2Model);
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener
    public final void onCardDisplay(CardContextState contextState, C2ItemViewHolder c2ItemViewHolder) {
        C945420abJ c945420abJ;
        Aweme aweme;
        C0M4N dispatcher;
        String str;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        super.onCardDisplay(contextState, c2ItemViewHolder);
        C2Model mCurrentData = null;
        if (c2ItemViewHolder != null) {
            mCurrentData = c2ItemViewHolder.getMCurrentData();
        }
        if ((mCurrentData instanceof C945420abJ) && (c945420abJ = (C945420abJ) mCurrentData) != null && (aweme = c945420abJ.a) != null && (dispatcher = getDispatcher()) != null) {
            int adapterPosition = c2ItemViewHolder.getAdapterPosition();
            ChanFeedLiveStruct chanFeedLiveStruct = aweme.chanFeedLive;
            if (chanFeedLiveStruct == null || (str = chanFeedLiveStruct.title) == null) {
                str = "";
            }
            dispatcher.Ej0(new C2203451B5o(aweme, "homepage_mediumvideo", adapterPosition, str, contextState.LIZIZ, this.d), false);
        }
        C1BUW.LIZIZ.LIZLLL("homepage_mediumvideo");
    }
}
