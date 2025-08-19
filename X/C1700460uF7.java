package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelStaticCardModel;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2ClickListener;
import com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uF7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1700460uF7 extends C1700430uF4 {
    public final Fragment e;
    public IC2ClickListener f;

    @Override // X.C1700430uF4, com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final int layoutId() {
        return R.layout.__res_0x7f0d25d0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1700460uF7(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.e = fragment;
    }

    @Override // X.C1700430uF4, X.InterfaceC1700700uFV
    public final C2ItemViewHolder LIZ(View itemView, AbsCard card) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(card, "card");
        return new C1687710tuY(itemView, this.e, getDispatcher(), card);
    }

    @Override // X.AbstractC1700400uF1, com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
    public final void onHolderCreated(View itemView, C2ItemViewHolder holder) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onHolderCreated(itemView, holder);
        AnonymousClass0976.LJFF(8, itemView);
        this.f = holder.e;
        holder.e = new IC2ClickListener() { // from class: X.0uF8
            @Override // com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2ClickListener
            public final void onClick(C2Model c2Model, C2ItemViewHolder holder2) {
                Intrinsics.checkNotNullParameter(holder2, "holder");
                IC2ClickListener iC2ClickListener = this.a.f;
                if (iC2ClickListener != null) {
                    iC2ClickListener.onClick(c2Model, holder2);
                }
            }

            @Override // com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2ClickListener
            public final boolean onLongClick(C2Model c2Model, C2ItemViewHolder holder2) {
                IC2ClickListener iC2ClickListener;
                MLChannelStaticCardModel mLChannelStaticCardModel;
                Aweme aweme;
                ChanFeedVideoStruct chanFeedVideoStruct;
                Intrinsics.checkNotNullParameter(holder2, "holder");
                String str = null;
                if ((c2Model instanceof MLChannelStaticCardModel) && (mLChannelStaticCardModel = (MLChannelStaticCardModel) c2Model) != null && (aweme = mLChannelStaticCardModel.a) != null && (chanFeedVideoStruct = aweme.chanFeedVideo) != null) {
                    str = chanFeedVideoStruct.type;
                }
                if (Intrinsics.areEqual(str, "mediumvideo_history_watch_page") || (iC2ClickListener = this.a.f) == null) {
                    return false;
                }
                return iC2ClickListener.onLongClick(c2Model, holder2);
            }
        };
    }

    @Override // X.C1700430uF4, X.AbstractC1700400uF1, com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener
    public final void onCardDisplay(CardContextState contextState, C2ItemViewHolder c2ItemViewHolder) {
        MLChannelStaticCardModel mLChannelStaticCardModel;
        Aweme aweme;
        C0M4N dispatcher;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        C2Model mCurrentData = null;
        if (c2ItemViewHolder != null) {
            mCurrentData = c2ItemViewHolder.getMCurrentData();
        }
        if ((mCurrentData instanceof MLChannelStaticCardModel) && (mLChannelStaticCardModel = (MLChannelStaticCardModel) mCurrentData) != null && (aweme = mLChannelStaticCardModel.a) != null && (dispatcher = getDispatcher()) != null) {
            dispatcher.Ej0(new C2203451B5o(aweme, C2384211IEu.LIZIZ.LJIILLIIL(), c2ItemViewHolder.getAdapterPosition(), null, contextState.LIZIZ, this.e), false);
        }
    }
}
