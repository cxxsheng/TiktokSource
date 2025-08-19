package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelCardAutoPlay;
import com.ss.android.ugc.aweme.ml.video.channel.card.guide.CardClickGuideTask;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.PageLayoutSetting;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelStaticCardModel;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.1B4L, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B4L {
    public static final void LIZ(List<C2Model> list) {
        MLChannelStaticCardModel mLChannelStaticCardModel;
        int iIntValue;
        int iIntValue2;
        boolean z;
        Aweme aweme;
        UrlModel urlModel;
        ChanFeedVideoStruct chanFeedVideoStruct;
        UrlModel urlModel2;
        Integer height;
        UrlModel urlModel3;
        Integer width;
        boolean z2 = false;
        if (PageLayoutSetting.LJFF() || PageLayoutSetting.LIZIZ() || PageLayoutSetting.LIZJ()) {
            Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) list);
            if ((objFirstOrNull instanceof MLChannelStaticCardModel) && (mLChannelStaticCardModel = (MLChannelStaticCardModel) objFirstOrNull) != null && mLChannelStaticCardModel.a != null) {
                if (CardClickGuideTask.b.LJII()) {
                    mLChannelStaticCardModel.e = true;
                    C1355200lGF.LIZIZ(mLChannelStaticCardModel.a, true);
                    return;
                }
                if (!((Boolean) MLChannelCardAutoPlay.LIZ.getValue()).booleanValue()) {
                    return;
                }
                Aweme aweme2 = mLChannelStaticCardModel.a;
                ChanFeedVideoStruct chanFeedVideoStruct2 = aweme2.chanFeedVideo;
                if (chanFeedVideoStruct2 != null && chanFeedVideoStruct2.guideForbidden) {
                    return;
                }
                if (aweme2.getAwemeType() != 0 && mLChannelStaticCardModel.a.getAwemeType() != 4) {
                    return;
                }
                mLChannelStaticCardModel.f = true;
                C1BCM.LJIJJLI(mLChannelStaticCardModel.a, true);
                ChanFeedVideoStruct chanFeedVideoStruct3 = mLChannelStaticCardModel.a.chanFeedVideo;
                if (chanFeedVideoStruct3 != null && (urlModel3 = chanFeedVideoStruct3.smallCardUrl) != null && (width = urlModel3.getWidth()) != null) {
                    iIntValue = width.intValue();
                } else {
                    iIntValue = 0;
                }
                ChanFeedVideoStruct chanFeedVideoStruct4 = mLChannelStaticCardModel.a.chanFeedVideo;
                if (chanFeedVideoStruct4 != null && (urlModel2 = chanFeedVideoStruct4.smallCardUrl) != null && (height = urlModel2.getHeight()) != null) {
                    iIntValue2 = height.intValue();
                } else {
                    iIntValue2 = 0;
                }
                if (iIntValue < iIntValue2) {
                    z = true;
                } else {
                    z = false;
                }
                Integer num = mLChannelStaticCardModel.a.horizontalType;
                if (num != null && num.intValue() == 1) {
                    z2 = true;
                }
                if (!z || !z2 || (urlModel = (aweme = mLChannelStaticCardModel.a).mediumAiCoverSmall) == null || (chanFeedVideoStruct = aweme.chanFeedVideo) == null) {
                    return;
                }
                chanFeedVideoStruct.smallCardUrl = urlModel;
            }
        }
    }
}
