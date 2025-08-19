package X;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.playet.SearchPlayletRecommendModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YsL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C892060YsL implements InterfaceC872170Y3g {
    public final CachalotContext LIZ;
    public final DynamicCardContext LIZIZ;
    public final DynamicCardData LIZJ;
    public final C892150YsU LIZLLL;
    public long LJ;
    public long LJFF;

    @Override // X.InterfaceC872170Y3g
    public final void onRenderFirstFrame(String str) {
    }

    @Override // X.InterfaceC872170Y3g
    public final void onPlaying() {
        this.LJ = System.currentTimeMillis();
    }

    @Override // X.InterfaceC872170Y3g
    public final void onPlayPause() {
        if (this.LJ > 0) {
            this.LJFF += System.currentTimeMillis() - this.LJ;
            this.LJ = -1L;
        }
    }

    public final SearchPlayletRecommendModule LIZLLL() {
        C874120YAt c874120YAt;
        Object next;
        C0ZHL c0zhl = (C0ZHL) this.LIZ.LIZLLL(C0ZHL.class);
        Object obj = null;
        if (c0zhl == null || (c874120YAt = c0zhl.LIZLLL) == null) {
            return null;
        }
        Iterator<T> it = c874120YAt.LIZIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof SearchPlayletRecommendModule) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof SearchPlayletRecommendModule) {
            obj = next;
        }
        return (SearchPlayletRecommendModule) obj;
    }

    @Override // X.InterfaceC872170Y3g
    public final void LIZ(String str) {
        this.LJ = System.currentTimeMillis();
    }

    @Override // X.InterfaceC872170Y3g
    public final void LIZJ(String str) {
        if (this.LJ > 0) {
            this.LJFF += System.currentTimeMillis() - this.LJ;
            this.LJ = -1L;
        }
    }

    @Override // X.InterfaceC872170Y3g
    public final void LIZIZ(String str) {
        Object next;
        Video video;
        int duration;
        SearchPlayletRecommendModule searchPlayletRecommendModuleLIZLLL = LIZLLL();
        if (searchPlayletRecommendModuleLIZLLL != null && searchPlayletRecommendModuleLIZLLL.d) {
            return;
        }
        long jCurrentTimeMillis = (System.currentTimeMillis() - this.LJ) + this.LJFF;
        if (this.LIZLLL.LIZLLL() > 0 && jCurrentTimeMillis >= this.LIZLLL.LIZLLL()) {
            LJ(str);
            return;
        }
        List<Aweme> awemeList = this.LIZJ.getAwemeList();
        Intrinsics.checkNotNullExpressionValue(awemeList, "getAwemeList(...)");
        Iterator<T> it = awemeList.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((Aweme) next).getAid(), str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Aweme aweme = (Aweme) next;
        if (aweme != null && (video = aweme.getVideo()) != null && (duration = video.getDuration()) > 0 && this.LIZLLL.LJ() > 0 && jCurrentTimeMillis >= this.LIZLLL.LJ() * duration) {
            LJ(str);
        }
    }

    public final void LJ(String str) {
        Object next;
        SearchPlayletRecommendModule searchPlayletRecommendModuleLIZLLL;
        SearchPlayletRecommendModule searchPlayletRecommendModuleLIZLLL2 = LIZLLL();
        if (searchPlayletRecommendModuleLIZLLL2 != null && searchPlayletRecommendModuleLIZLLL2.d) {
            return;
        }
        C0YD0 c0yd0LIZ = this.LIZIZ.l.LIZ();
        String playletCid = null;
        if ((c0yd0LIZ instanceof C0YD0) && c0yd0LIZ != null) {
            List<Aweme> awemeList = c0yd0LIZ.LIZ.getAwemeList();
            Intrinsics.checkNotNullExpressionValue(awemeList, "getAwemeList(...)");
            Iterator<T> it = awemeList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((Aweme) next).getAid(), str)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            Aweme aweme = (Aweme) next;
            if (aweme != null && (searchPlayletRecommendModuleLIZLLL = LIZLLL()) != null) {
                SearchExtraStruct searchExtraStruct = aweme.getSearchExtraStruct();
                if (searchExtraStruct != null) {
                    playletCid = searchExtraStruct.getPlayletCid();
                }
                searchPlayletRecommendModuleLIZLLL.K0(playletCid, this.LIZIZ);
            }
        }
    }

    public C892060YsL(CachalotContext context, DynamicCardContext cardContext, DynamicCardData dynamicData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        Intrinsics.checkNotNullParameter(dynamicData, "dynamicData");
        this.LIZ = context;
        this.LIZIZ = cardContext;
        this.LIZJ = dynamicData;
        List<String> list = C892120YsR.LIZ;
        this.LIZLLL = C892120YsR.LIZIZ;
    }
}
