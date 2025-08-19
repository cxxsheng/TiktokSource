package Y;

import X.C0YET;
import X.C1176270gbe;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.discover.mob.ISearchContext;
import com.ss.android.ugc.aweme.discover.model.GuideSearchWord;
import com.ss.android.ugc.aweme.discover.model.GuideSearchWordsExtra;
import com.ss.android.ugc.aweme.discover.widget.GuideSearchHeadView;
import com.ss.android.ugc.aweme.search.mob.TrendingShowMaskedMobEvent;
import com.ss.android.ugc.aweme.search.mob.TrendingShowMobEvent;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsShowMaskedMobEvent;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsShowMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class ACallableS20S0301000_26 implements Callable {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS20S0301000_26 aCallableS20S0301000_26) {
        String groupId;
        String type;
        String str;
        C0YET c0yet = ISearchContext.LIZ;
        String searchLabel = ((GuideSearchHeadView) aCallableS20S0301000_26.l0).getSearchLabel();
        c0yet.getClass();
        C0YET.LIZIZ(searchLabel);
        String strLIZLLL = C1176270gbe.LIZLLL();
        TrendingWordsClickMobEvent trendingWordsClickMobEvent = new TrendingWordsClickMobEvent();
        trendingWordsClickMobEvent.LJJIIJ("a1128.b9768.c861936.d0");
        SearchEnterParam searchEnterParam = ((GuideSearchHeadView) aCallableS20S0301000_26.l0).getSearchEnterParam();
        String type2 = null;
        if (searchEnterParam != null) {
            groupId = searchEnterParam.getGroupId();
        } else {
            groupId = null;
        }
        trendingWordsClickMobEvent.LJJIJIIJIL(groupId);
        trendingWordsClickMobEvent.LJJIJIL(((GuideSearchWord) aCallableS20S0301000_26.l1).getId());
        trendingWordsClickMobEvent.LJLLLLLL(((GuideSearchWord) aCallableS20S0301000_26.l1).getQueryId());
        GuideSearchHeadView guideSearchHeadView = (GuideSearchHeadView) aCallableS20S0301000_26.l0;
        GuideSearchWordsExtra guideSearchWordsExtra = (GuideSearchWordsExtra) aCallableS20S0301000_26.l2;
        if (guideSearchWordsExtra != null) {
            type = guideSearchWordsExtra.getType();
        } else {
            type = null;
        }
        guideSearchHeadView.getClass();
        if (Intrinsics.areEqual(type, ProfileManager.VERSION)) {
            str = "guide_search_feedbar_multi";
        } else {
            str = "guide_search";
        }
        trendingWordsClickMobEvent.LLIIL(str);
        GuideSearchHeadView guideSearchHeadView2 = (GuideSearchHeadView) aCallableS20S0301000_26.l0;
        GuideSearchWordsExtra guideSearchWordsExtra2 = (GuideSearchWordsExtra) aCallableS20S0301000_26.l2;
        if (guideSearchWordsExtra2 != null) {
            type2 = guideSearchWordsExtra2.getType();
        }
        trendingWordsClickMobEvent.LJZL(guideSearchHeadView2.LJII(type2));
        trendingWordsClickMobEvent.LLIIJLIL(Integer.valueOf(aCallableS20S0301000_26.i3));
        trendingWordsClickMobEvent.LLIIIZ(((GuideSearchWord) aCallableS20S0301000_26.l1).getWord());
        trendingWordsClickMobEvent.LJLLLL(((GuideSearchHeadView) aCallableS20S0301000_26.l0).getOriginalKeyword());
        trendingWordsClickMobEvent.LJJLL(strLIZLLL);
        trendingWordsClickMobEvent.LJJLIIIJ(strLIZLLL);
        trendingWordsClickMobEvent.LJJI("search_subtab_name", ((GuideSearchHeadView) aCallableS20S0301000_26.l0).getSearchLabel());
        Intrinsics.checkNotNull(trendingWordsClickMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
        trendingWordsClickMobEvent.LJLJLJ();
        trendingWordsClickMobEvent.post();
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS20S0301000_26 aCallableS20S0301000_26) {
        TrendingWordsMobEvent trendingWordsShowMobEvent;
        String groupId;
        String type;
        String str;
        String maskType;
        String imprExtra;
        String type2 = null;
        if (((GuideSearchHeadView) aCallableS20S0301000_26.l0).n) {
            trendingWordsShowMobEvent = new TrendingWordsShowMaskedMobEvent();
            GuideSearchWordsExtra guideSearchWordsExtra = (GuideSearchWordsExtra) aCallableS20S0301000_26.l1;
            if (guideSearchWordsExtra != null) {
                maskType = guideSearchWordsExtra.getMaskType();
            } else {
                maskType = null;
            }
            trendingWordsShowMobEvent.LJJI("mask_type", maskType);
            GuideSearchWordsExtra guideSearchWordsExtra2 = (GuideSearchWordsExtra) aCallableS20S0301000_26.l1;
            if (guideSearchWordsExtra2 != null) {
                imprExtra = guideSearchWordsExtra2.getImprExtra();
            } else {
                imprExtra = null;
            }
            trendingWordsShowMobEvent.LJJI("impr_extra", imprExtra);
        } else {
            trendingWordsShowMobEvent = new TrendingWordsShowMobEvent();
        }
        C0YET c0yet = ISearchContext.LIZ;
        String searchLabel = ((GuideSearchHeadView) aCallableS20S0301000_26.l0).getSearchLabel();
        c0yet.getClass();
        C0YET.LIZIZ(searchLabel);
        String strLIZLLL = C1176270gbe.LIZLLL();
        trendingWordsShowMobEvent.LJJIIJ("a1128.b9768.c861936.d0");
        SearchEnterParam searchEnterParam = ((GuideSearchHeadView) aCallableS20S0301000_26.l0).getSearchEnterParam();
        if (searchEnterParam != null) {
            groupId = searchEnterParam.getGroupId();
        } else {
            groupId = null;
        }
        trendingWordsShowMobEvent.LJJIJIIJIL(groupId);
        trendingWordsShowMobEvent.LJJLIIJ(-1);
        trendingWordsShowMobEvent.LJJIJIL(((GuideSearchWord) aCallableS20S0301000_26.l2).getId());
        trendingWordsShowMobEvent.LJLLLLLL(((GuideSearchWord) aCallableS20S0301000_26.l2).getQueryId());
        GuideSearchHeadView guideSearchHeadView = (GuideSearchHeadView) aCallableS20S0301000_26.l0;
        GuideSearchWordsExtra guideSearchWordsExtra3 = (GuideSearchWordsExtra) aCallableS20S0301000_26.l1;
        if (guideSearchWordsExtra3 != null) {
            type = guideSearchWordsExtra3.getType();
        } else {
            type = null;
        }
        guideSearchHeadView.getClass();
        if (Intrinsics.areEqual(type, ProfileManager.VERSION)) {
            str = "guide_search_feedbar_multi";
        } else {
            str = "guide_search";
        }
        trendingWordsShowMobEvent.LLIIL(str);
        GuideSearchHeadView guideSearchHeadView2 = (GuideSearchHeadView) aCallableS20S0301000_26.l0;
        GuideSearchWordsExtra guideSearchWordsExtra4 = (GuideSearchWordsExtra) aCallableS20S0301000_26.l1;
        if (guideSearchWordsExtra4 != null) {
            type2 = guideSearchWordsExtra4.getType();
        }
        trendingWordsShowMobEvent.LJZL(guideSearchHeadView2.LJII(type2));
        trendingWordsShowMobEvent.LLIIJLIL(Integer.valueOf(aCallableS20S0301000_26.i3));
        trendingWordsShowMobEvent.LLIIIZ(((GuideSearchWord) aCallableS20S0301000_26.l2).getWord());
        trendingWordsShowMobEvent.LJLLLL(((GuideSearchHeadView) aCallableS20S0301000_26.l0).getOriginalKeyword());
        trendingWordsShowMobEvent.LJJLL(strLIZLLL);
        trendingWordsShowMobEvent.LJJLIIIJ(strLIZLLL);
        trendingWordsShowMobEvent.LJJI("search_subtab_name", ((GuideSearchHeadView) aCallableS20S0301000_26.l0).getSearchLabel());
        Intrinsics.checkNotNull(trendingWordsShowMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
        trendingWordsShowMobEvent.LJLJLJ();
        trendingWordsShowMobEvent.post();
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS20S0301000_26 aCallableS20S0301000_26) {
        TrendingWordsMobEvent trendingShowMobEvent;
        String groupId;
        String type;
        String str;
        String type2;
        String searchLabel;
        String maskType;
        String imprExtra;
        String queryId = null;
        if (((GuideSearchHeadView) aCallableS20S0301000_26.l0).n) {
            trendingShowMobEvent = new TrendingShowMaskedMobEvent();
            GuideSearchWordsExtra guideSearchWordsExtra = (GuideSearchWordsExtra) aCallableS20S0301000_26.l1;
            if (guideSearchWordsExtra != null) {
                maskType = guideSearchWordsExtra.getMaskType();
            } else {
                maskType = null;
            }
            trendingShowMobEvent.LJJI("mask_type", maskType);
            GuideSearchWordsExtra guideSearchWordsExtra2 = (GuideSearchWordsExtra) aCallableS20S0301000_26.l1;
            if (guideSearchWordsExtra2 != null) {
                imprExtra = guideSearchWordsExtra2.getImprExtra();
            } else {
                imprExtra = null;
            }
            trendingShowMobEvent.LJJI("impr_extra", imprExtra);
            trendingShowMobEvent.LJZ(((GuideSearchHeadView) aCallableS20S0301000_26.l0).getOriginalKeyword());
        } else {
            trendingShowMobEvent = new TrendingShowMobEvent();
        }
        C0YET c0yet = ISearchContext.LIZ;
        String searchLabel2 = ((GuideSearchHeadView) aCallableS20S0301000_26.l0).getSearchLabel();
        c0yet.getClass();
        C0YET.LIZIZ(searchLabel2);
        String strLIZLLL = C1176270gbe.LIZLLL();
        trendingShowMobEvent.LJJIIJ("a1128.b9768.c861936.d0");
        trendingShowMobEvent.LJJLIIJ(-1);
        SearchEnterParam searchEnterParam = ((GuideSearchHeadView) aCallableS20S0301000_26.l0).getSearchEnterParam();
        if (searchEnterParam != null) {
            groupId = searchEnterParam.getGroupId();
        } else {
            groupId = null;
        }
        trendingShowMobEvent.LJJIJIIJIL(groupId);
        GuideSearchHeadView guideSearchHeadView = (GuideSearchHeadView) aCallableS20S0301000_26.l0;
        GuideSearchWordsExtra guideSearchWordsExtra3 = (GuideSearchWordsExtra) aCallableS20S0301000_26.l1;
        if (guideSearchWordsExtra3 != null) {
            type = guideSearchWordsExtra3.getType();
        } else {
            type = null;
        }
        guideSearchHeadView.getClass();
        if (Intrinsics.areEqual(type, ProfileManager.VERSION)) {
            str = "guide_search_feedbar_multi";
        } else {
            str = "guide_search";
        }
        trendingShowMobEvent.LLIIL(str);
        GuideSearchHeadView guideSearchHeadView2 = (GuideSearchHeadView) aCallableS20S0301000_26.l0;
        GuideSearchWordsExtra guideSearchWordsExtra4 = (GuideSearchWordsExtra) aCallableS20S0301000_26.l1;
        if (guideSearchWordsExtra4 != null) {
            type2 = guideSearchWordsExtra4.getType();
        } else {
            type2 = null;
        }
        trendingShowMobEvent.LJZL(guideSearchHeadView2.LJII(type2));
        int size = aCallableS20S0301000_26.i3;
        if (size < 0) {
            size = ((List) aCallableS20S0301000_26.l2).size();
        }
        trendingShowMobEvent.LLIIJI(Integer.valueOf(size));
        GuideSearchWord guideSearchWord = (GuideSearchWord) CollectionsKt___CollectionsKt.firstOrNull((List) aCallableS20S0301000_26.l2);
        if (guideSearchWord != null) {
            queryId = guideSearchWord.getQueryId();
        }
        trendingShowMobEvent.LJLLLLLL(queryId);
        trendingShowMobEvent.LJLLLL(((GuideSearchHeadView) aCallableS20S0301000_26.l0).getOriginalKeyword());
        trendingShowMobEvent.LJJLL(strLIZLLL);
        trendingShowMobEvent.LJJLIIIJ(strLIZLLL);
        trendingShowMobEvent.LJJI("search_subtab_name", ((GuideSearchHeadView) aCallableS20S0301000_26.l0).getSearchLabel());
        Intrinsics.checkNotNull(trendingShowMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
        if (Intrinsics.areEqual(((GuideSearchHeadView) aCallableS20S0301000_26.l0).getSearchLabel(), "general_search")) {
            searchLabel = "general";
        } else {
            searchLabel = ((GuideSearchHeadView) aCallableS20S0301000_26.l0).getSearchLabel();
        }
        trendingShowMobEvent.LJZI(searchLabel);
        trendingShowMobEvent.LJLJLJ();
        trendingShowMobEvent.post();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACallableS20S0301000_26(GuideSearchHeadView guideSearchHeadView, GuideSearchHeadView guideSearchHeadView2, GuideSearchWordsExtra guideSearchWordsExtra, int i, List<GuideSearchWord> list) {
        this.$t = list;
        this.l0 = guideSearchHeadView;
        this.l1 = guideSearchHeadView2;
        this.i3 = guideSearchWordsExtra;
        this.l2 = i;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ACallableS20S0301000_26(int r2, com.ss.android.ugc.aweme.discover.model.GuideSearchWord r3, com.ss.android.ugc.aweme.discover.model.GuideSearchWordsExtra r4, com.ss.android.ugc.aweme.discover.widget.GuideSearchHeadView r5, int r6) {
        /*
            r1 = this;
            r1.$t = r6
            if (r6 == 0) goto L11
            r0 = r1
            r0.l0 = r5
            r0.l1 = r4
            r0.l2 = r3
            r0.i3 = r2
        Ld:
            r0.<init>()
            return
        L11:
            r0 = r1
            r0.l0 = r5
            r0.l1 = r3
            r0.l2 = r4
            r0.i3 = r2
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS20S0301000_26.<init>(int, com.ss.android.ugc.aweme.discover.model.GuideSearchWord, com.ss.android.ugc.aweme.discover.model.GuideSearchWordsExtra, com.ss.android.ugc.aweme.discover.widget.GuideSearchHeadView, int):void");
    }
}
