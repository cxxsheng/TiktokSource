package Y;

import X.C0ZDI;
import X.C1162890gG4;
import X.C1163810gHY;
import X.C1164640gIt;
import X.C1165070gJa;
import X.C1165090gJc;
import X.C1165260gJt;
import X.C1166860gMT;
import X.C1IUN;
import X.C835720Wjf;
import X.C8398039t;
import X.InterfaceC1992507kW;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.ss.android.ugc.aweme.discover.commodity.helper.VideoInfoExtraHelper;
import com.ss.android.ugc.aweme.discover.model.SearchSugEntity;
import com.ss.android.ugc.aweme.discover.model.suggest.GoodsType;
import com.ss.android.ugc.aweme.discover.model.suggest.SugExtraInfo;
import com.ss.android.ugc.aweme.discover.model.suggest.SugGoodsKt;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsClickMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class ACallableS0S4202000_26 implements Callable {
    public final int $t;
    public int i6;
    public int i7;
    public Object l4;
    public Object l5;
    public String s0;
    public String s1;
    public String s2;
    public String s3;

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

    public static final Object call$1(ACallableS0S4202000_26 aCallableS0S4202000_26) {
        String id;
        String specialType;
        String experQueryTag;
        String tagText;
        FragmentActivity fragmentActivity;
        String previousPage;
        Word wordLJI = ((SearchSugEntity) aCallableS0S4202000_26.l4).LJI();
        if (wordLJI != null) {
            id = wordLJI.getId();
        } else {
            id = "";
        }
        C1165090gJc c1165090gJc = (C1165090gJc) aCallableS0S4202000_26.l5;
        SearchSugEntity searchSugEntity = (SearchSugEntity) aCallableS0S4202000_26.l4;
        c1165090gJc.getClass();
        SugExtraInfo sugExtraInfoLJ = searchSugEntity.LJ();
        if (sugExtraInfoLJ != null) {
            specialType = sugExtraInfoLJ.getSpecialType();
        } else {
            specialType = null;
        }
        C835720Wjf.LIZ.getClass();
        String str = "marketing_tag";
        if (C835720Wjf.LIZJ(specialType)) {
            specialType = "marketing_tag";
        }
        C1165090gJc c1165090gJc2 = (C1165090gJc) aCallableS0S4202000_26.l5;
        SearchSugEntity searchSugEntity2 = (SearchSugEntity) aCallableS0S4202000_26.l4;
        c1165090gJc2.getClass();
        SugExtraInfo sugExtraInfoLJ2 = searchSugEntity2.LJ();
        if (sugExtraInfoLJ2 != null) {
            experQueryTag = sugExtraInfoLJ2.getExperQueryTag();
        } else {
            experQueryTag = null;
        }
        if (!"sub_icon_exp".equals(experQueryTag) && !"sub_text_exp".equals(experQueryTag) && !"sub_goods_exp".equals(experQueryTag)) {
            str = null;
        }
        C1165090gJc c1165090gJc3 = (C1165090gJc) aCallableS0S4202000_26.l5;
        SearchSugEntity searchSugEntity3 = (SearchSugEntity) aCallableS0S4202000_26.l4;
        c1165090gJc3.getClass();
        SugExtraInfo sugExtraInfoLJ3 = searchSugEntity3.LJ();
        if (sugExtraInfoLJ3 != null) {
            tagText = sugExtraInfoLJ3.getTagText();
        } else {
            tagText = null;
        }
        TrendingWordsClickMobEvent trendingWordsClickMobEvent = new TrendingWordsClickMobEvent();
        trendingWordsClickMobEvent.LJJIJIL(id);
        trendingWordsClickMobEvent.LLIIIILZ(aCallableS0S4202000_26.s0);
        trendingWordsClickMobEvent.LLIIL("sug");
        trendingWordsClickMobEvent.LLIIIZ(((SearchSugEntity) aCallableS0S4202000_26.l4).LIZ());
        trendingWordsClickMobEvent.LLIIJLIL(Integer.valueOf(aCallableS0S4202000_26.i6));
        trendingWordsClickMobEvent.LLFZ(specialType);
        trendingWordsClickMobEvent.LLI(str);
        trendingWordsClickMobEvent.LLIIIL(tagText);
        SearchSugEntity entity = (SearchSugEntity) aCallableS0S4202000_26.l4;
        Intrinsics.checkNotNullParameter(entity, "entity");
        trendingWordsClickMobEvent.LLF(SugGoodsKt.LIZLLL(entity));
        trendingWordsClickMobEvent.LL(GoodsType.LIZ((SearchSugEntity) aCallableS0S4202000_26.l4));
        trendingWordsClickMobEvent.LJLLLLLL(id);
        trendingWordsClickMobEvent.LJJLIIIJLLLLLLLZ(((C1165090gJc) aCallableS0S4202000_26.l5).k.getPoiId());
        trendingWordsClickMobEvent.LJJL(((SearchSugEntity) aCallableS0S4202000_26.l4).LIZJ());
        trendingWordsClickMobEvent.appendExtraParams(((SearchSugEntity) aCallableS0S4202000_26.l4).LIZIZ());
        TrendingWordsClickMobEvent trendingWordsClickMobEvent2 = trendingWordsClickMobEvent;
        trendingWordsClickMobEvent2.LJJLJLI(C1165260gJt.LIZ((SearchSugEntity) aCallableS0S4202000_26.l4));
        trendingWordsClickMobEvent2.LJJLIL(C1165260gJt.LIZIZ((SearchSugEntity) aCallableS0S4202000_26.l4));
        trendingWordsClickMobEvent2.LJJLJ(C1165260gJt.LIZJ((SearchSugEntity) aCallableS0S4202000_26.l4));
        trendingWordsClickMobEvent2.LJLJL(VideoInfoExtraHelper.LIZ(((C1165090gJc) aCallableS0S4202000_26.l5).k));
        trendingWordsClickMobEvent2.LLD(Integer.valueOf(aCallableS0S4202000_26.i7));
        trendingWordsClickMobEvent2.LJLLL(aCallableS0S4202000_26.s1);
        Context context = ((C1165090gJc) aCallableS0S4202000_26.l5).itemView.getContext();
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        trendingWordsClickMobEvent2.LJLLJ(C1164640gIt.LIZ(fragmentActivity));
        SearchEnterParam searchEnterParam = ((C1165090gJc) aCallableS0S4202000_26.l5).k;
        if (searchEnterParam == null) {
            previousPage = null;
        } else {
            previousPage = searchEnterParam.getPreviousPage();
        }
        trendingWordsClickMobEvent2.LJJJ(previousPage);
        trendingWordsClickMobEvent2.LLIFFJFJJ(C1165260gJt.LJ((SearchSugEntity) aCallableS0S4202000_26.l4, ((C1165090gJc) aCallableS0S4202000_26.l5).k));
        trendingWordsClickMobEvent2.LJLZ(C1165260gJt.LIZLLL((SearchSugEntity) aCallableS0S4202000_26.l4));
        trendingWordsClickMobEvent2.LLII(C1165260gJt.LJFF((SearchSugEntity) aCallableS0S4202000_26.l4));
        trendingWordsClickMobEvent2.LLIIIJ(((C1165090gJc) aCallableS0S4202000_26.l5).q);
        C1IUN c1iun = C1IUN.LIZJ;
        trendingWordsClickMobEvent2.LJLLI(c1iun.LLLLZI().getGoldTypeMobParam("search"));
        trendingWordsClickMobEvent2.LLIIII(c1iun.LLLLZI().getGoldTaskTypeParam());
        trendingWordsClickMobEvent2.LJLJLLL();
        trendingWordsClickMobEvent2.LJ("search_session_id", aCallableS0S4202000_26.s2, InterfaceC1992507kW.LIZ);
        trendingWordsClickMobEvent2.LIZLLL("session_id", aCallableS0S4202000_26.s3);
        C1165090gJc c1165090gJc4 = (C1165090gJc) aCallableS0S4202000_26.l5;
        C1165070gJa c1165070gJa = c1165090gJc4.i;
        if (c1165070gJa != null) {
            c1165070gJa.Yk1(trendingWordsClickMobEvent, c1165090gJc4.g);
        }
        SugExtraInfo sugExtraInfoLJ4 = ((SearchSugEntity) aCallableS0S4202000_26.l4).LJ();
        if (sugExtraInfoLJ4 != null && sugExtraInfoLJ4.getTrackerExtra() != null) {
            trendingWordsClickMobEvent.appendExtraParams(sugExtraInfoLJ4.getTrackerExtra());
        }
        Map<String, C0ZDI> map = C1163810gHY.LIZ;
        C1162890gG4.LIZ(((C1165090gJc) aCallableS0S4202000_26.l5).j, trendingWordsClickMobEvent);
        trendingWordsClickMobEvent.post();
        return null;
    }

    public static final Object call$0(ACallableS0S4202000_26 aCallableS0S4202000_26) {
        String id;
        String specialType;
        String experQueryTag;
        String tagText;
        String poiId;
        FragmentActivity fragmentActivity;
        String previousPage;
        String jSONString;
        ArrayList<String> ecomInterveneQuerySpreadIds;
        Word wordLJI = ((SearchSugEntity) aCallableS0S4202000_26.l4).LJI();
        if (wordLJI != null) {
            id = wordLJI.getId();
        } else {
            id = "";
        }
        C1166860gMT c1166860gMT = (C1166860gMT) aCallableS0S4202000_26.l5;
        SearchSugEntity searchSugEntity = (SearchSugEntity) aCallableS0S4202000_26.l4;
        c1166860gMT.getClass();
        SugExtraInfo sugExtraInfoLJ = searchSugEntity.LJ();
        if (sugExtraInfoLJ != null) {
            specialType = sugExtraInfoLJ.getSpecialType();
        } else {
            specialType = null;
        }
        C835720Wjf.LIZ.getClass();
        String str = "marketing_tag";
        if (C835720Wjf.LIZJ(specialType)) {
            specialType = "marketing_tag";
        }
        C1166860gMT c1166860gMT2 = (C1166860gMT) aCallableS0S4202000_26.l5;
        SearchSugEntity searchSugEntity2 = (SearchSugEntity) aCallableS0S4202000_26.l4;
        c1166860gMT2.getClass();
        SugExtraInfo sugExtraInfoLJ2 = searchSugEntity2.LJ();
        if (sugExtraInfoLJ2 != null) {
            experQueryTag = sugExtraInfoLJ2.getExperQueryTag();
        } else {
            experQueryTag = null;
        }
        if (!Intrinsics.areEqual("sub_icon_exp", experQueryTag) && !Intrinsics.areEqual("sub_text_exp", experQueryTag) && !Intrinsics.areEqual("sub_goods_exp", experQueryTag)) {
            str = null;
        }
        C1166860gMT c1166860gMT3 = (C1166860gMT) aCallableS0S4202000_26.l5;
        SearchSugEntity searchSugEntity3 = (SearchSugEntity) aCallableS0S4202000_26.l4;
        c1166860gMT3.getClass();
        SugExtraInfo sugExtraInfoLJ3 = searchSugEntity3.LJ();
        if (sugExtraInfoLJ3 != null) {
            tagText = sugExtraInfoLJ3.getTagText();
        } else {
            tagText = null;
        }
        TrendingWordsClickMobEvent trendingWordsClickMobEvent = new TrendingWordsClickMobEvent();
        trendingWordsClickMobEvent.LJJIJIL(id);
        trendingWordsClickMobEvent.LLIIIILZ(aCallableS0S4202000_26.s0);
        trendingWordsClickMobEvent.LLIIL("sug");
        trendingWordsClickMobEvent.LLIIIZ(((SearchSugEntity) aCallableS0S4202000_26.l4).LIZ());
        trendingWordsClickMobEvent.LLIIJLIL(Integer.valueOf(aCallableS0S4202000_26.i6));
        trendingWordsClickMobEvent.LLFZ(specialType);
        trendingWordsClickMobEvent.LLI(str);
        trendingWordsClickMobEvent.LLIIIL(tagText);
        SearchSugEntity entity = (SearchSugEntity) aCallableS0S4202000_26.l4;
        Intrinsics.checkNotNullParameter(entity, "entity");
        trendingWordsClickMobEvent.LLF(SugGoodsKt.LIZLLL(entity));
        trendingWordsClickMobEvent.LL(GoodsType.LIZ((SearchSugEntity) aCallableS0S4202000_26.l4));
        trendingWordsClickMobEvent.LJLLLLLL(id);
        SearchEnterParam searchEnterParam = ((C1166860gMT) aCallableS0S4202000_26.l5).f;
        if (searchEnterParam != null) {
            poiId = searchEnterParam.getPoiId();
        } else {
            poiId = null;
        }
        trendingWordsClickMobEvent.LJJLIIIJLLLLLLLZ(poiId);
        trendingWordsClickMobEvent.LJJL(((SearchSugEntity) aCallableS0S4202000_26.l4).LIZJ());
        trendingWordsClickMobEvent.appendExtraParams(((SearchSugEntity) aCallableS0S4202000_26.l4).LIZIZ());
        TrendingWordsClickMobEvent trendingWordsClickMobEvent2 = trendingWordsClickMobEvent;
        trendingWordsClickMobEvent2.LJJLJLI(C1165260gJt.LIZ((SearchSugEntity) aCallableS0S4202000_26.l4));
        trendingWordsClickMobEvent2.LJJLIL(C1165260gJt.LIZIZ((SearchSugEntity) aCallableS0S4202000_26.l4));
        trendingWordsClickMobEvent2.LJJLJ(C1165260gJt.LIZJ((SearchSugEntity) aCallableS0S4202000_26.l4));
        trendingWordsClickMobEvent2.LJLJL(VideoInfoExtraHelper.LIZ(((C1166860gMT) aCallableS0S4202000_26.l5).f));
        trendingWordsClickMobEvent2.LLD(Integer.valueOf(aCallableS0S4202000_26.i7));
        trendingWordsClickMobEvent2.LJLLL(aCallableS0S4202000_26.s1);
        Context context = ((C1166860gMT) aCallableS0S4202000_26.l5).itemView.getContext();
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        trendingWordsClickMobEvent2.LJLLJ(C1164640gIt.LIZ(fragmentActivity));
        SearchEnterParam searchEnterParam2 = ((C1166860gMT) aCallableS0S4202000_26.l5).f;
        if (searchEnterParam2 == null) {
            previousPage = null;
        } else {
            previousPage = searchEnterParam2.getPreviousPage();
        }
        trendingWordsClickMobEvent2.LJJJ(previousPage);
        trendingWordsClickMobEvent2.LLIFFJFJJ(C1165260gJt.LJ((SearchSugEntity) aCallableS0S4202000_26.l4, ((C1166860gMT) aCallableS0S4202000_26.l5).f));
        trendingWordsClickMobEvent2.LJLZ(C1165260gJt.LIZLLL((SearchSugEntity) aCallableS0S4202000_26.l4));
        trendingWordsClickMobEvent2.LLII(C1165260gJt.LJFF((SearchSugEntity) aCallableS0S4202000_26.l4));
        C1IUN c1iun = C1IUN.LIZJ;
        trendingWordsClickMobEvent2.LJLLI(c1iun.LLLLZI().getGoldTypeMobParam("search"));
        trendingWordsClickMobEvent2.LLIIII(c1iun.LLLLZI().getGoldTaskTypeParam());
        trendingWordsClickMobEvent2.LJLJLLL();
        String str2 = aCallableS0S4202000_26.s2;
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        trendingWordsClickMobEvent2.LJ("search_session_id", str2, c8398039t);
        trendingWordsClickMobEvent2.LJ("session_id", aCallableS0S4202000_26.s3, c8398039t);
        trendingWordsClickMobEvent2.LJ("ecom_lynx_type", ((C1166860gMT) aCallableS0S4202000_26.l5).j2((SearchSugEntity) aCallableS0S4202000_26.l4), c8398039t);
        SugExtraInfo sugExtraInfoLJ4 = ((SearchSugEntity) aCallableS0S4202000_26.l4).LJ();
        if (sugExtraInfoLJ4 != null && (ecomInterveneQuerySpreadIds = sugExtraInfoLJ4.getEcomInterveneQuerySpreadIds()) != null) {
            jSONString = ECHybridGsonUtilKt.toJSONString(ecomInterveneQuerySpreadIds);
        } else {
            jSONString = null;
        }
        trendingWordsClickMobEvent2.LIZLLL("ecom_intervene_query_spread_ids", jSONString);
        C1166860gMT c1166860gMT4 = (C1166860gMT) aCallableS0S4202000_26.l5;
        C1165070gJa c1165070gJa = c1166860gMT4.d;
        if (c1165070gJa != null) {
            c1165070gJa.Yk1(trendingWordsClickMobEvent, c1166860gMT4.c);
        }
        SugExtraInfo sugExtraInfoLJ5 = ((SearchSugEntity) aCallableS0S4202000_26.l4).LJ();
        if (sugExtraInfoLJ5 != null && sugExtraInfoLJ5.getTrackerExtra() != null) {
            trendingWordsClickMobEvent.appendExtraParams(sugExtraInfoLJ5.getTrackerExtra());
        }
        Map<String, C0ZDI> map = C1163810gHY.LIZ;
        C1162890gG4.LIZ(((C1166860gMT) aCallableS0S4202000_26.l5).e, trendingWordsClickMobEvent);
        trendingWordsClickMobEvent.post();
        return null;
    }

    public ACallableS0S4202000_26(Object obj, Object obj2, String str, int i, int i2, String str2, String str3, String str4, int i3) {
        this.$t = i3;
        this.l5 = obj;
        this.l4 = obj2;
        this.s0 = str;
        this.i6 = i;
        this.i7 = i2;
        this.s1 = str2;
        this.s2 = str3;
        this.s3 = str4;
    }
}
