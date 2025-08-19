package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketOpenResponse;
import com.ss.android.ugc.aweme.fund.redpacket.videoredpacket.api.VideoRedPacketApi;
import com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketOpenViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AYR, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AYR extends RedPacketOpenViewModel {
    @Override // com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketOpenViewModel
    public final C1AYO pl1(int i, int i2) {
        C2185421AYf c2185421AYf;
        VideoItemParams videoItemParams;
        String str;
        String authorUid;
        String aid;
        String enterFrom;
        C1AYO c1ayoPl1 = super.pl1(i, i2);
        C2185381AYb c2185381AYb = this.e;
        if ((c2185381AYb instanceof C2185421AYf) && (c2185421AYf = (C2185421AYf) c2185381AYb) != null && (videoItemParams = c2185421AYf.LJIIIIZZ) != null) {
            Aweme aweme = videoItemParams.getAweme();
            String str2 = "";
            if (aweme == null || (str = aweme.favourRpNo) == null) {
                str = "";
            }
            c1ayoPl1.LJJI = str;
            Aweme aweme2 = videoItemParams.getAweme();
            if (aweme2 == null || (authorUid = aweme2.getAuthorUid()) == null) {
                authorUid = "";
            }
            c1ayoPl1.LJJIFFI = authorUid;
            Aweme aweme3 = videoItemParams.getAweme();
            if (aweme3 == null || (aid = aweme3.getAid()) == null) {
                aid = "";
            }
            c1ayoPl1.LJJII = aid;
            FeedParam feedParamLJJ = videoItemParams.LJJ();
            if (feedParamLJJ != null && (enterFrom = feedParamLJJ.getEnterFrom()) != null) {
                str2 = enterFrom;
            }
            c1ayoPl1.LJJIII = str2;
            c1ayoPl1.LJIIIIZZ = c1ayoPl1.LJIIIIZZ;
            c1ayoPl1.LIZLLL = "selfvideo_page";
        }
        return c1ayoPl1;
    }

    @Override // com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketOpenViewModel
    public final void xl1(C1AYD request, Function1<? super RedPacketOpenResponse, Unit> onSuccess, Function1<? super Throwable, Unit> onError) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        VideoRedPacketApi.Companion companion = VideoRedPacketApi.LIZ;
        String str = request.LIZ;
        C2185381AYb c2185381AYb = this.e;
        Intrinsics.checkNotNull(c2185381AYb, "null cannot be cast to non-null type com.ss.android.ugc.aweme.fund.redpacket.videoredpacket.model.VideoRedPacketOpenParams");
        int i = ((C2185421AYf) c2185381AYb).LJII;
        companion.getClass();
        VideoRedPacketApi.Companion.LJ(i, str, onSuccess, onError);
    }
}
