package X;

import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.commodity.aladdin.AladdinInfo;
import com.ss.android.ugc.aweme.discover.model.commodity.aladdin.AladdinLogData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0YNi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C877390YNi extends C0YL5 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C877390YNi(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    public final SearchResultClickMobEvent LIZLLL(String str) {
        SearchResultClickMobEvent searchResultClickMobEvent = new SearchResultClickMobEvent(LJJJIL());
        LIZJ(searchResultClickMobEvent, LJJJIL());
        searchResultClickMobEvent.LJJI("aladdin_button_type", "click_banner");
        searchResultClickMobEvent.LJJI("search_url", str);
        Intrinsics.checkNotNull(searchResultClickMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent");
        return searchResultClickMobEvent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0YL5
    public final void LIZIZ(SearchAggregateCommodity searchAggregateCommodity, int i) {
        AladdinLogData aladdinLogData;
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        String str = "";
        objectRef.element = "";
        AladdinInfo aladdinInfo = searchAggregateCommodity.getAladdinInfo();
        if (aladdinInfo != null && (aladdinLogData = aladdinInfo.getAladdinLogData()) != null) {
            String docId = aladdinLogData.getDocId();
            T t2 = docId;
            if (docId == null) {
                t2 = "";
            }
            objectRef.element = t2;
            String alaSrc = aladdinLogData.getAlaSrc();
            if (alaSrc != null) {
                str = alaSrc;
            }
        }
        ItemMobParam itemMobParamLJJJIL = LJJJIL();
        String enterFrom = C1178790gfi.LJFF(this.a.getContext());
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        itemMobParamLJJJIL.LJII = enterFrom;
        LJJJIL().LJIL = new Function1<Aweme, String>() { // from class: com.ss.android.ugc.aweme.discover.commodity.holder.banner.BannerMobDelegate$bindItemMobParam$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ String invoke(Aweme aweme) {
                return objectRef.element;
            }
        };
        LJJJIL().LJJIIZI = str;
    }

    public final void LIZJ(BaseSearchResultMobEvent baseSearchResultMobEvent, ItemMobParam itemMobParam) {
        String subTokenType;
        AladdinInfo aladdinInfo;
        AladdinLogData aladdinLogData;
        SearchAggregateCommodity searchAggregateCommodity = this.b;
        if (searchAggregateCommodity == null || (aladdinInfo = searchAggregateCommodity.getAladdinInfo()) == null || (aladdinLogData = aladdinInfo.getAladdinLogData()) == null || (subTokenType = aladdinLogData.getSubTokenType()) == null) {
            subTokenType = "";
        }
        baseSearchResultMobEvent.LJJLIIIJL(itemMobParam.LJIILLIIL);
        baseSearchResultMobEvent.LJJLIIIJ(itemMobParam.LJIILJJIL);
        baseSearchResultMobEvent.LJJLL(itemMobParam.LJIIL);
        baseSearchResultMobEvent.LJLI(itemMobParam.LJIL.invoke(null));
        baseSearchResultMobEvent.LJJIJIIJI(itemMobParam.LJII);
        baseSearchResultMobEvent.LJJZ(itemMobParam.LJFF);
        baseSearchResultMobEvent.LJZ(itemMobParam.LJJIIZI);
        baseSearchResultMobEvent.LJLLI(ProfileManager.VERSION);
        baseSearchResultMobEvent.LJJLIIJ(Integer.valueOf(this.c));
        baseSearchResultMobEvent.LJJI("sub_token_type", subTokenType);
        Intrinsics.checkNotNull(baseSearchResultMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent");
    }
}
