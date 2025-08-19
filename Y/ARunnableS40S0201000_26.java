package Y;

import X.C1165090gJc;
import X.C1165300gJx;
import X.C1165310gJy;
import X.C1166260gLV;
import X.C1175010gZc;
import X.C1176270gbe;
import X.C1IUN;
import X.C8398039t;
import X.InterfaceC1992507kW;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.dmt.ui.widget.DmtTextLoadingLayout;
import com.ss.android.ugc.aweme.discover.commodity.helper.VideoInfoExtraHelper;
import com.ss.android.ugc.aweme.discover.model.SearchSugEntity;
import com.ss.android.ugc.aweme.discover.model.suggest.GoodsType;
import com.ss.android.ugc.aweme.discover.model.suggest.SugExtraInfo;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.search.common.ECSearchResultFragment;
import com.ss.android.ugc.aweme.search.common.result.ECSearchResultListPresenter;
import com.ss.android.ugc.aweme.search.mob.SearchGuideRobotShowMobEvent;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsShowMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;

/* loaded from: classes20.dex */
public class ARunnableS40S0201000_26 implements Runnable {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS40S0201000_26 aRunnableS40S0201000_26) {
        ((C1165090gJc) aRunnableS40S0201000_26.l0).p2(aRunnableS40S0201000_26.i2, (SearchSugEntity) aRunnableS40S0201000_26.l1);
    }

    public static final void run$1(ARunnableS40S0201000_26 aRunnableS40S0201000_26) {
        ECSearchResultListPresenter eCSearchResultListPresenter;
        DmtTextLoadingLayout dmtTextLoadingLayout;
        C1175010gZc c1175010gZc = (C1175010gZc) aRunnableS40S0201000_26.l0;
        int i = aRunnableS40S0201000_26.i2;
        Fragment fragment = (Fragment) aRunnableS40S0201000_26.l1;
        c1175010gZc.AV(i, true);
        if ((fragment instanceof ECSearchResultFragment) && (eCSearchResultListPresenter = ((ECSearchResultFragment) fragment).z) != null && (dmtTextLoadingLayout = eCSearchResultListPresenter.f) != null) {
            dmtTextLoadingLayout.setVisibility(8);
        }
    }

    public static final void run$2(ARunnableS40S0201000_26 aRunnableS40S0201000_26) {
        String id;
        String specialType;
        String tagText;
        C1165300gJx c1165300gJx = (C1165300gJx) aRunnableS40S0201000_26.l0;
        int i = aRunnableS40S0201000_26.i2;
        SearchSugEntity searchSugEntity = (SearchSugEntity) aRunnableS40S0201000_26.l1;
        c1165300gJx.getClass();
        if (!searchSugEntity.LJIIIIZZ()) {
            searchSugEntity.LJIIL(true);
            if (C1165310gJy.LJIIIIZZ(searchSugEntity)) {
                SearchGuideRobotShowMobEvent searchGuideRobotShowMobEvent = new SearchGuideRobotShowMobEvent();
                searchGuideRobotShowMobEvent.LJJI("words_source", "sug");
                searchGuideRobotShowMobEvent.LJJI("words_content", searchSugEntity.LIZ());
                searchGuideRobotShowMobEvent.LJJI("words_position", String.valueOf(Integer.valueOf(i)));
                searchGuideRobotShowMobEvent.LJJIJIIJI(c1165300gJx.h.getEnterSearchFrom());
                searchGuideRobotShowMobEvent.LJJJLL(c1165300gJx.h.getEnterFromSecond());
                searchGuideRobotShowMobEvent.LJJLIIIJL(C1165310gJy.LIZIZ(searchSugEntity.LIZIZ()));
                searchGuideRobotShowMobEvent.LJJLIIIJ(C1165310gJy.LIZ(searchSugEntity.LIZIZ()));
                searchGuideRobotShowMobEvent.LJJIIJ("a1128.b37436.c627258.d704348");
                searchGuideRobotShowMobEvent.post();
                return;
            }
            Word wordLJI = searchSugEntity.LJI();
            if (wordLJI != null) {
                id = wordLJI.getId();
            } else {
                id = "";
            }
            SugExtraInfo sugExtraInfoLJ = searchSugEntity.LJ();
            String previousPage = null;
            if (sugExtraInfoLJ != null) {
                specialType = sugExtraInfoLJ.getSpecialType();
            } else {
                specialType = null;
            }
            SugExtraInfo sugExtraInfoLJ2 = searchSugEntity.LJ();
            if (sugExtraInfoLJ2 != null) {
                tagText = sugExtraInfoLJ2.getTagText();
            } else {
                tagText = null;
            }
            String str = C1176270gbe.LJIJ;
            TrendingWordsShowMobEvent trendingWordsShowMobEvent = new TrendingWordsShowMobEvent();
            trendingWordsShowMobEvent.LJJIJIL(id);
            trendingWordsShowMobEvent.LLIIL("sug");
            trendingWordsShowMobEvent.LLIIIZ(searchSugEntity.LIZ());
            trendingWordsShowMobEvent.LLIIJLIL(Integer.valueOf(i));
            trendingWordsShowMobEvent.LLF(GoodsType.LIZIZ(searchSugEntity));
            trendingWordsShowMobEvent.LJJL(searchSugEntity.LIZJ());
            trendingWordsShowMobEvent.LLFZ(specialType);
            trendingWordsShowMobEvent.LLIIIL(tagText);
            trendingWordsShowMobEvent.LJLLLLLL(id);
            trendingWordsShowMobEvent.LJJLIIIJLLLLLLLZ(c1165300gJx.h.getPoiId());
            trendingWordsShowMobEvent.LJJLJLI(C1165310gJy.LIZJ(searchSugEntity));
            trendingWordsShowMobEvent.LJJLIL(C1165310gJy.LIZLLL(searchSugEntity));
            trendingWordsShowMobEvent.LJJLJ(C1165310gJy.LJ(searchSugEntity));
            trendingWordsShowMobEvent.LJLJL(VideoInfoExtraHelper.LIZ(c1165300gJx.h));
            trendingWordsShowMobEvent.LLD(3);
            trendingWordsShowMobEvent.LJLLL(str);
            SearchEnterParam searchEnterParam = c1165300gJx.h;
            if (searchEnterParam != null) {
                previousPage = searchEnterParam.getPreviousPage();
            }
            trendingWordsShowMobEvent.LJJJ(previousPage);
            trendingWordsShowMobEvent.appendExtraParams(searchSugEntity.LIZIZ());
            TrendingWordsShowMobEvent trendingWordsShowMobEvent2 = trendingWordsShowMobEvent;
            trendingWordsShowMobEvent2.LLIIIJ("0");
            C1IUN c1iun = C1IUN.LIZJ;
            trendingWordsShowMobEvent2.LJLLI(c1iun.LLLLZI().getGoldTypeMobParam("search"));
            trendingWordsShowMobEvent2.LJLJLLL();
            trendingWordsShowMobEvent2.LLIFFJFJJ(C1165310gJy.LJI(searchSugEntity, c1165300gJx.h));
            trendingWordsShowMobEvent2.LJLZ(C1165310gJy.LJFF(searchSugEntity));
            trendingWordsShowMobEvent2.LLII(C1165310gJy.LJII(searchSugEntity));
            String searchSessionId = c1iun.getSearchSessionId();
            C8398039t c8398039t = InterfaceC1992507kW.LIZ;
            trendingWordsShowMobEvent2.LJ("search_session_id", searchSessionId, c8398039t);
            trendingWordsShowMobEvent2.LJ("session_id", C1166260gLV.LIZ(), c8398039t);
            trendingWordsShowMobEvent2.post();
        }
    }

    public ARunnableS40S0201000_26(int i, Object obj, Object obj2, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i2 = i;
        this.l1 = obj2;
    }
}
