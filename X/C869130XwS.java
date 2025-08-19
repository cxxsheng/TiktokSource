package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.CardLifeCycle;
import com.ss.android.ugc.aweme.base.card.SearchLifeVideoVH;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixItemInteractListener;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.util.SearchMixFeedMobHelper;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS197S1100000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0XwS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C869130XwS extends SearchCommonCard<SearchMixFeed> {
    public final SearchCardParams A;
    public final Lazy B;
    public final Lazy C;
    public final ViewGroup z;

    @Override // com.ss.ugc.android.cachalot.api.IContainerGetter
    public final Object getContainer() {
        return LJLJJL();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard
    public final View LJJLIIJ() {
        View itemView = LJLJJL().itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return itemView;
    }

    public final SearchLifeVideoVH LJLJJL() {
        return (SearchLifeVideoVH) this.B.getValue();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard, com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onDetachedFromWindow() {
        QArchLiveData<CardLifeCycle.CARD_LIFE_STATE> qArchLiveData;
        super.onDetachedFromWindow();
        CardLifeCycle cardLifeCycle = (CardLifeCycle) C09CR.LIZ(LJLJJL().d, CardLifeCycle.class);
        if (cardLifeCycle != null && (qArchLiveData = cardLifeCycle.a) != null) {
            qArchLiveData.setValue(CardLifeCycle.CARD_LIFE_STATE.CARD_DETACH);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard, X.AbstractC887460Ykv, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onViewRecycled() throws JSONException {
        super.onViewRecycled();
        SearchLifeVideoVH searchLifeVideoVHLJLJJL = LJLJJL();
        searchLifeVideoVHLJLJJL.d.unbind(searchLifeVideoVHLJLJJL.e.getClass());
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard, com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, X.AbstractC893690Yuy, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onAttachedToWindow() {
        QArchLiveData<CardLifeCycle.CARD_LIFE_STATE> qArchLiveData;
        super.onAttachedToWindow();
        SearchLifeVideoVH searchLifeVideoVHLJLJJL = LJLJJL();
        CardLifeCycle cardLifeCycle = (CardLifeCycle) C09CR.LIZ(searchLifeVideoVHLJLJJL.d, CardLifeCycle.class);
        if (cardLifeCycle != null && (qArchLiveData = cardLifeCycle.a) != null) {
            qArchLiveData.setValue(CardLifeCycle.CARD_LIFE_STATE.CARD_ATTACH);
        }
        C868440XvL c868440XvLLIZ = C860570Xie.LIZ(searchLifeVideoVHLJLJJL.d);
        if (c868440XvLLIZ != null) {
            c868440XvLLIZ.Zk1();
        }
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onBindData(Object obj, JSONObject jSONObject) {
        SearchResultParam searchResultParamLJJ;
        InterfaceC897950Z4k interfaceC897950Z4k;
        SearchMixFeed searchMixFeed = (SearchMixFeed) obj;
        if (searchMixFeed != null) {
            SearchCardParams searchCardParams = this.A;
            searchCardParams.v = this.k;
            ActivityResultCaller activityResultCaller = LJJLJ().LIZIZ;
            if ((activityResultCaller instanceof InterfaceC897950Z4k) && (interfaceC897950Z4k = (InterfaceC897950Z4k) activityResultCaller) != null) {
                searchResultParamLJJ = interfaceC897950Z4k.LJJ();
            } else {
                searchResultParamLJJ = null;
            }
            searchCardParams.f = searchResultParamLJJ;
            SearchCardParams searchCardParams2 = this.A;
            ItemMobParam itemMobParamLIZ = C0YIB.LIZ(searchMixFeed, getBindPosition(), 16, LJJLJ(), null);
            this.q = itemMobParamLIZ;
            itemMobParamLIZ.LJII = "search_result_lifeservice_video";
            itemMobParamLIZ.LIZLLL = "life_service_video";
            itemMobParamLIZ.LJ = "life_service_video";
            itemMobParamLIZ.LIZIZ = 5;
            ItemMobParam itemMobParam = this.q;
            Intrinsics.checkNotNull(itemMobParam, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.mob.ItemMobParam");
            searchCardParams2.LJII(itemMobParam);
            SearchLifeVideoVH searchLifeVideoVHLJLJJL = LJLJJL();
            ItemMobParam itemMobParamLIZJ = this.A.LIZJ();
            Intrinsics.checkNotNull(itemMobParamLIZJ);
            searchLifeVideoVHLJLJJL.LJJII(itemMobParamLIZJ);
            int iHashCode = LJJLJ().LIZJ.hashCode();
            int bindPosition = getBindPosition();
            ItemMobParam itemMobParam2 = this.q;
            Intrinsics.checkNotNull(itemMobParam2);
            SearchMixFeedMobHelper.LIZIZ(iHashCode, bindPosition, itemMobParam2);
            C1184410gom.LIZIZ(LJJLIIJ(), LJJJIL());
            SearchLifeVideoVH searchLifeVideoVHLJLJJL2 = LJLJJL();
            int bindPosition2 = getBindPosition();
            searchLifeVideoVHLJLJJL2.getClass();
            System.currentTimeMillis();
            C868440XvL c868440XvLLIZ = C860570Xie.LIZ(searchLifeVideoVHLJLJJL2.d);
            if (c868440XvLLIZ != null) {
                ((HashSet) c868440XvLLIZ.c).clear();
            }
            searchLifeVideoVHLJLJJL2.a.f8618t.LIZ.clear();
            searchLifeVideoVHLJLJJL2.a.n = searchMixFeed.getCommentList();
            searchLifeVideoVHLJLJJL2.a.o = searchMixFeed.getLikeList();
            searchLifeVideoVHLJLJJL2.a.LJI(searchMixFeed.getAweme());
            searchLifeVideoVHLJLJJL2.a.p = bindPosition2;
            searchLifeVideoVHLJLJJL2.d.bind(searchLifeVideoVHLJLJJL2.e.getClass(), searchLifeVideoVHLJLJJL2.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C869130XwS(CachalotContext context, ViewGroup parent, String str) {
        super(parent, context);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(context, "context");
        this.z = parent;
        SearchCardParams searchCardParams = new SearchCardParams(new InterfaceC862100Xl7() { // from class: X.0XrP
            @Override // X.InterfaceC862100Xl7
            public final C874120YAt LIZ() {
                return this.LIZ.LJJLL();
            }

            @Override // X.InterfaceC862100Xl7
            public final InterfaceC872300Y3t LJIJI() {
                return this.LIZ.i;
            }

            @Override // X.InterfaceC862100Xl7
            public final InterfaceC871420Y0j LJIJJ() {
                return this.LIZ.LJJZ();
            }

            @Override // X.InterfaceC862100Xl7
            public final MixItemInteractListener LJIJJLI() {
                return this.LIZ.l;
            }

            @Override // X.InterfaceC862100Xl7
            public final C0ZHL LJIL() {
                return this.LIZ.LJJLJ();
            }

            @Override // X.InterfaceC862100Xl7
            public final int getDisplayPosition() {
                return this.LIZ.getBindPosition();
            }

            @Override // X.InterfaceC862100Xl7
            public final a0 getScrollStateManager() {
                return this.LIZ.j;
            }

            @Override // X.InterfaceC862100Xl7
            public final C1074360dxH LJIJ() {
                return (C1074360dxH) this.LIZ.C.getValue();
            }

            @Override // X.InterfaceC862100Xl7
            public final Fragment fragment() {
                return this.LIZ.LJJLJ().LIZIZ;
            }

            @Override // X.InterfaceC862100Xl7
            public final AbstractC1023460cdB<?, ?> LJIIZILJ() {
                Object obj;
                Object next;
                AbstractC1023460cdB<?, ?> abstractC1023460cdBLJIIZILJ;
                Iterator<T> it = this.LIZ.LJJLJ().LIZLLL.LIZIZ().iterator();
                while (true) {
                    obj = null;
                    if (it.hasNext()) {
                        next = it.next();
                        if (next instanceof InterfaceC862090Xl6) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                if (next instanceof InterfaceC862090Xl6) {
                    obj = next;
                }
                InterfaceC862090Xl6 interfaceC862090Xl6 = (InterfaceC862090Xl6) obj;
                if (interfaceC862090Xl6 == null || (abstractC1023460cdBLJIIZILJ = interfaceC862090Xl6.LJIIZILJ()) == null) {
                    return new C411620FyH();
                }
                return abstractC1023460cdBLJIIZILJ;
            }
        });
        searchCardParams.c = 9;
        searchCardParams.d = "search_result_lifeservice_video";
        searchCardParams.e = true;
        this.A = searchCardParams;
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS197S1100000_21(str, this, 12));
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 726));
    }
}
