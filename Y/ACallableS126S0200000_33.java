package Y;

import X.C0YR2;
import X.C1671410tUG;
import X.C1673250tXE;
import X.C2401111IsM;
import X.C776330UQq;
import X.InterfaceC1992507kW;
import com.bytedance.android.ug.Log;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.player.PlayerMobPresenter;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesDetailParams;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commercialize.ab.AdQuickSlideExpII;
import com.ss.android.ugc.aweme.commercialize.pitaya.service.AdModelServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.metrics.VideoPlayEvent;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS941S0100000_4;

/* loaded from: classes28.dex */
public class ACallableS126S0200000_33 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS126S0200000_33 aCallableS126S0200000_33) {
        PlayerMobPresenter playerMobPresenter = (PlayerMobPresenter) aCallableS126S0200000_33.l0;
        SlidesDetailParams slidesDetailParams = (SlidesDetailParams) aCallableS126S0200000_33.l1;
        playerMobPresenter.getClass();
        VideoPlayEvent videoPlayEvent = new VideoPlayEvent();
        String eventType = slidesDetailParams.getEventType();
        if (eventType == null) {
            eventType = "";
        }
        videoPlayEvent.LIZJ = eventType;
        videoPlayEvent.LJJLJ = slidesDetailParams.getEnterMethod();
        videoPlayEvent.LJJJJJL(slidesDetailParams.getPageType(), playerMobPresenter.LJJJI());
        videoPlayEvent.LJJLIIIJJIZ = slidesDetailParams.getPreviousPage();
        videoPlayEvent.LJJIJL = playerMobPresenter.p;
        videoPlayEvent.LJ("is_fullscreen", "0", InterfaceC1992507kW.LIZ);
        videoPlayEvent.appendExtraParams(C0YR2.LIZLLL(playerMobPresenter.LJJJI(), "video_play", slidesDetailParams.getEventType()));
        videoPlayEvent.LJFF("search_params", slidesDetailParams.getSearchParams());
        C2401111IsM.LIZIZ.LJIJJLI().LIZIZ(playerMobPresenter.LJJJI(), slidesDetailParams.getEventType(), "video_play", new ALambdaS941S0100000_4(videoPlayEvent, 9));
        String strLJFF = C1671410tUG.LJFF(playerMobPresenter.LJJJI());
        if (strLJFF != null && StringExtKt.isNotNullOrEmpty(strLJFF)) {
            videoPlayEvent.LIZLLL("search_query_all", strLJFF);
        }
        String strLJI = C1671410tUG.LJI(playerMobPresenter.LJJJI());
        if (strLJI != null && StringExtKt.isNotNullOrEmpty(strLJI)) {
            videoPlayEvent.LIZLLL("sim_score", strLJI);
        }
        String strLJ = C1671410tUG.LJ(playerMobPresenter.LJJJI());
        if (strLJ != null && StringExtKt.isNotNullOrEmpty(strLJ)) {
            videoPlayEvent.LIZLLL("keyphrase_recall_type", strLJ);
        }
        String strLIZ = C1671410tUG.LIZ(playerMobPresenter.LJJJI());
        if (strLIZ != null && StringExtKt.isNotNullOrEmpty(strLIZ)) {
            videoPlayEvent.LIZLLL("content_understand_info", strLIZ);
        }
        videoPlayEvent.LJIJJ(playerMobPresenter.LJJIL(), "push");
        videoPlayEvent.post();
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS126S0200000_33 aCallableS126S0200000_33) {
        int currentPosition = ((IFeedDataContext) aCallableS126S0200000_33.l0).getCurrentPosition();
        List<Aweme> listV3 = ((IFeedDataContext) aCallableS126S0200000_33.l0).v3();
        int iLIZJ = ((C776330UQq) AdQuickSlideExpII.LIZIZ.getValue()).LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("current pos: ");
        sb.append(currentPosition);
        sb.append(", preCnt: ");
        sb.append(iLIZJ);
        sb.append(", list size: ");
        sb.append(listV3.size());
        Log.d("BaseAdFeedComponent", StringBuilderCache.release(sb));
        int i = currentPosition + iLIZJ;
        ((C1673250tXE) aCallableS126S0200000_33.l1).getClass();
        if (C1673250tXE.LJJLIIIJL(i, listV3)) {
            AdModelServiceImpl adModelServiceImpl = AdModelServiceImpl.LIZ;
            AdModelServiceImpl.LIZJ(listV3.get(i).getAid(), null);
        }
        if (currentPosition == 0) {
            for (int i2 = 1; i2 < iLIZJ; i2++) {
                ((C1673250tXE) aCallableS126S0200000_33.l1).getClass();
                if (C1673250tXE.LJJLIIIJL(i2, listV3)) {
                    AdModelServiceImpl adModelServiceImpl2 = AdModelServiceImpl.LIZ;
                    AdModelServiceImpl.LIZJ(listV3.get(i2).getAid(), null);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public ACallableS126S0200000_33(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
