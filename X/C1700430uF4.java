package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.card.holder.NormalVideoCardHolder;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.CompilationDistributionStyleExperiment;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelStaticCardModel;
import com.ss.android.ugc.aweme.ml.video.channel.utils.CardUIUtilsKt;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uF4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public class C1700430uF4 extends AbstractC1700400uF1 {
    public final Fragment d;

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
    public final String getEventName() {
        return "homepage_mediumvideo_card_monitor";
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
    public final String getMobCardName() {
        return "DoubleColumnCardForNormalVideo";
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public int layoutId() {
        return R.layout.__res_0x7f0d25cf;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1700430uF4(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.d = fragment;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final Map<String, String> onCardPerfMobExtraProvide(C2Model c2Model) {
        Aweme aweme;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        MLChannelStaticCardModel mLChannelStaticCardModelLIZLLL = AbstractC1700400uF1.LIZLLL(c2Model);
        if (mLChannelStaticCardModelLIZLLL != null && (aweme = mLChannelStaticCardModelLIZLLL.a) != null) {
            C1701850uHM.LIZ(aweme, linkedHashMap);
        }
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public boolean isMeetCondition(C2Model c2Model) {
        Aweme aweme;
        MLChannelStaticCardModel mLChannelStaticCardModelLIZLLL;
        MLChannelStaticCardModel mLChannelStaticCardModelLIZLLL2 = AbstractC1700400uF1.LIZLLL(c2Model);
        if (mLChannelStaticCardModelLIZLLL2 == null || (aweme = mLChannelStaticCardModelLIZLLL2.a) == null || aweme.lvideoBrief != null || ((C1699130uCy.LJ(aweme) && CompilationDistributionStyleExperiment.LIZ()) || ((mLChannelStaticCardModelLIZLLL = AbstractC1700400uF1.LIZLLL(c2Model)) != null && mLChannelStaticCardModelLIZLLL.f))) {
            return false;
        }
        return true;
    }

    public C2ItemViewHolder LIZ(View itemView, AbsCard card) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(card, "card");
        return new NormalVideoCardHolder(itemView, this.d, getDispatcher(), card);
    }

    @Override // X.AbstractC1700400uF1, com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener
    public void onCardDisplay(CardContextState contextState, C2ItemViewHolder c2ItemViewHolder) {
        MLChannelStaticCardModel mLChannelStaticCardModel;
        Aweme aweme;
        C0M4N dispatcher;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        super.onCardDisplay(contextState, c2ItemViewHolder);
        C2Model mCurrentData = null;
        if (c2ItemViewHolder != null) {
            mCurrentData = c2ItemViewHolder.getMCurrentData();
        }
        if ((mCurrentData instanceof MLChannelStaticCardModel) && (mLChannelStaticCardModel = (MLChannelStaticCardModel) mCurrentData) != null && (aweme = mLChannelStaticCardModel.a) != null && (dispatcher = getDispatcher()) != null) {
            dispatcher.Ej0(new C2203451B5o(aweme, "homepage_mediumvideo", c2ItemViewHolder.getAdapterPosition(), CardUIUtilsKt.LJIIIZ(aweme), contextState.LIZIZ, this.d), false);
        }
    }
}
