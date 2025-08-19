package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QStateViewModel;
import com.ss.android.ugc.aweme.ml.video.channel.card.holder.PlayableVideoCardHolder;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.CompilationDistributionStyleExperiment;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelPlayableCardModel;
import com.ss.android.ugc.aweme.ml.video.channel.service.monitor.PageMonitor;
import com.ss.android.ugc.aweme.ml.video.channel.utils.CardUIUtilsKt;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard;
import com.ss.android.ugc.aweme.o.c2feed.core.diff.C2FeedPayloads;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uFC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public class C1700510uFC extends AbstractC1700670uFS {
    public final Fragment d;
    public final InterfaceC1686590tsk e;

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
    public final String getEventName() {
        return "homepage_mediumvideo_card_monitor";
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
    public final String getMobCardName() {
        return "PlayableFullSpanCard";
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final Map<String, String> onCardPerfMobExtraProvide(C2Model c2Model) {
        MLChannelPlayableCardModel mLChannelPlayableCardModel;
        Aweme aweme;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!(c2Model instanceof MLChannelPlayableCardModel) || (mLChannelPlayableCardModel = (MLChannelPlayableCardModel) c2Model) == null || (aweme = mLChannelPlayableCardModel.a) == null) {
            return null;
        }
        C1701850uHM.LIZ(aweme, linkedHashMap);
        return linkedHashMap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1700510uFC(Fragment fragment, C2272741Dqn focusScroller) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(focusScroller, "focusScroller");
        this.d = fragment;
        this.e = focusScroller;
    }

    @Override // X.InterfaceC1700700uFV
    public C2ItemViewHolder LIZ(View itemView, AbsCard card) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(card, "card");
        C21331418Td.LIZIZ("PlayableFullSpanCard getCustomizedHolder");
        return new PlayableVideoCardHolder(itemView, card, this.d, getDispatcher(), this.e);
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
    public void onHolderCreated(View itemView, C2ItemViewHolder holder) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onHolderCreated(itemView, holder);
        holder.e = this;
        C21331418Td.LIZIZ("PlayableFullSpanCard onHolderCreated");
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public void onBindData(C2Model c2Model, C2ItemViewHolder c2ItemViewHolder) {
        QStateViewModel qStateViewModel;
        int adapterPosition;
        PlayableVideoCardHolder playableVideoCardHolder;
        MLChannelPlayableCardModel mLChannelPlayableCardModelLIZ = C1686450tsW.LIZ(c2Model);
        if (mLChannelPlayableCardModelLIZ != null && (c2ItemViewHolder instanceof PlayableVideoCardHolder) && (playableVideoCardHolder = (PlayableVideoCardHolder) c2ItemViewHolder) != null) {
            playableVideoCardHolder.j2(mLChannelPlayableCardModelLIZ);
        }
        PageMonitor.LIZIZ(c2Model);
        C0M4N dispatcher = getDispatcher();
        if ((dispatcher instanceof C1B52) && (qStateViewModel = (QStateViewModel) dispatcher) != null) {
            C1702030uHe c1702030uHe = C1702030uHe.LIZ;
            if (c2ItemViewHolder != null) {
                adapterPosition = c2ItemViewHolder.getAdapterPosition();
            } else {
                adapterPosition = -1;
            }
            c1702030uHe.LIZ(c2Model, adapterPosition, ((C1701930uHU) qStateViewModel.al1()).LIZJ);
        }
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener
    public void onCardDisplay(CardContextState contextState, C2ItemViewHolder c2ItemViewHolder) {
        C2Model mCurrentData;
        MLChannelPlayableCardModel mLChannelPlayableCardModel;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        super.onCardDisplay(contextState, c2ItemViewHolder);
        String strLJIIIZ = null;
        if (c2ItemViewHolder != null) {
            mCurrentData = c2ItemViewHolder.getMCurrentData();
        } else {
            mCurrentData = null;
        }
        if ((mCurrentData instanceof MLChannelPlayableCardModel) && (mLChannelPlayableCardModel = (MLChannelPlayableCardModel) mCurrentData) != null && (aweme = mLChannelPlayableCardModel.a) != null) {
            LVideoBriefStruct lVideoBriefStruct = aweme.lvideoBrief;
            if (lVideoBriefStruct != null) {
                AlbumInfoStruct albumInfoStruct = lVideoBriefStruct.albumInfo;
                if (albumInfoStruct != null) {
                    strLJIIIZ = albumInfoStruct.title;
                }
            } else if (C1699130uCy.LJ(aweme) && CompilationDistributionStyleExperiment.LIZ()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("合集·");
                MixStruct mixInfo = aweme.getMixInfo();
                if (mixInfo != null) {
                    strLJIIIZ = mixInfo.mixName;
                }
                sb.append(strLJIIIZ);
                strLJIIIZ = StringBuilderCache.release(sb);
            } else {
                strLJIIIZ = CardUIUtilsKt.LJIIIZ(aweme);
                if (strLJIIIZ == null) {
                    strLJIIIZ = "";
                }
            }
            C0M4N dispatcher = getDispatcher();
            if (dispatcher != null) {
                dispatcher.Ej0(new C2203451B5o(aweme, "homepage_mediumvideo", c2ItemViewHolder.getAdapterPosition(), strLJIIIZ, contextState.LIZIZ, this.d), false);
            }
        }
        C1BUW.LIZIZ.LIZLLL("homepage_mediumvideo");
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public void onBindData(C2Model c2Model, C2ItemViewHolder c2ItemViewHolder, C2FeedPayloads payloads) {
        MLChannelPlayableCardModel mLChannelPlayableCardModel;
        PlayableVideoCardHolder playableVideoCardHolder;
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if ((c2Model instanceof MLChannelPlayableCardModel) && (mLChannelPlayableCardModel = (MLChannelPlayableCardModel) c2Model) != null && (c2ItemViewHolder instanceof PlayableVideoCardHolder) && (playableVideoCardHolder = (PlayableVideoCardHolder) c2ItemViewHolder) != null) {
            playableVideoCardHolder.k2(mLChannelPlayableCardModel, payloads);
        }
    }
}
