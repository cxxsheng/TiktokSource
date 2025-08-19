package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.ml.video.channel.card.holder.AbsDoubleColumnHolder;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.CardUIOpt2;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelStaticCardModel;
import com.ss.android.ugc.aweme.ml.video.channel.service.monitor.PageMonitor;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard;
import com.ss.android.ugc.aweme.o.c2feed.core.diff.C2FeedPayloads;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uF1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public abstract class AbstractC1700400uF1 extends AbsCard implements InterfaceC1700700uFV {
    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public float getInvisiblePercentThrottle() {
        return 0.49f;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public float getVisiblePercentThrottle() {
        return 0.51f;
    }

    public AbstractC1700400uF1(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    public static MLChannelStaticCardModel LIZLLL(C2Model c2Model) {
        if (c2Model instanceof MLChannelStaticCardModel) {
            return (MLChannelStaticCardModel) c2Model;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardDisplay(CardContextState contextState, C09HB cardCallback) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(cardCallback, "cardCallback");
        super.onCardDisplay(contextState, cardCallback);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener
    public void onCardDisplay(CardContextState contextState, C2ItemViewHolder c2ItemViewHolder) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2ClickListener
    public final void onClick(C2Model c2Model, C2ItemViewHolder holder) {
        AbsDoubleColumnHolder absDoubleColumnHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if ((holder instanceof AbsDoubleColumnHolder) && (absDoubleColumnHolder = (AbsDoubleColumnHolder) holder) != null) {
            absDoubleColumnHolder.onClick(c2Model, holder);
        }
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2ClickListener
    public final boolean onLongClick(C2Model c2Model, C2ItemViewHolder holder) {
        AbsDoubleColumnHolder absDoubleColumnHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if ((holder instanceof AbsDoubleColumnHolder) && (absDoubleColumnHolder = (AbsDoubleColumnHolder) holder) != null) {
            return absDoubleColumnHolder.onLongClick(c2Model, holder);
        }
        return super.onLongClick(c2Model, holder);
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public void onBindData(C2Model c2Model, C2ItemViewHolder c2ItemViewHolder) {
        AbsDoubleColumnHolder absDoubleColumnHolder;
        MLChannelStaticCardModel mLChannelStaticCardModelLIZLLL;
        if ((c2ItemViewHolder instanceof AbsDoubleColumnHolder) && (absDoubleColumnHolder = (AbsDoubleColumnHolder) c2ItemViewHolder) != null && c2Model != null && (mLChannelStaticCardModelLIZLLL = LIZLLL(c2Model)) != null) {
            View itemView = absDoubleColumnHolder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            absDoubleColumnHolder.o2(mLChannelStaticCardModelLIZLLL, itemView, null, absDoubleColumnHolder.getAdapterPosition());
        }
        PageMonitor.LIZIZ(c2Model);
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
    public void onHolderCreated(View itemView, C2ItemViewHolder holder) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.e = this;
        if (holder instanceof AbsDoubleColumnHolder) {
            if (CardUIOpt2.LIZ()) {
                AnonymousClass0976.LJFF(4, itemView);
            } else {
                AnonymousClass0976.LJFF(8, itemView);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final void onBindData(C2Model c2Model, C2ItemViewHolder c2ItemViewHolder, C2FeedPayloads payloads) {
        AbsDoubleColumnHolder absDoubleColumnHolder;
        MLChannelStaticCardModel mLChannelStaticCardModelLIZLLL;
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if ((c2ItemViewHolder instanceof AbsDoubleColumnHolder) && (absDoubleColumnHolder = (AbsDoubleColumnHolder) c2ItemViewHolder) != null && c2Model != null && (mLChannelStaticCardModelLIZLLL = LIZLLL(c2Model)) != null) {
            View itemView = absDoubleColumnHolder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            absDoubleColumnHolder.o2(mLChannelStaticCardModelLIZLLL, itemView, payloads, absDoubleColumnHolder.getAdapterPosition());
        }
    }
}
