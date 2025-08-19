package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.commercialize.model.AdEventData;
import com.ss.android.ugc.aweme.commercialize.utils.SearchAdDataUtils;
import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchMultiColumnOptV1;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixMultiColumnExperiment;
import com.ss.android.ugc.aweme.search.adapter.phone.SearchMultiColumnUtils;
import com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xu6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C867670Xu6 extends C867570Xtw {
    public final View d;

    public final String LJ() {
        String tokenType;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.a);
        if (awemeRawAdLIZIZ != null) {
            AdEventData adEventData = awemeRawAdLIZIZ.getAdEventData();
            if (adEventData != null) {
                tokenType = adEventData.getTokenType();
            } else {
                tokenType = null;
            }
            if (tokenType != null && tokenType.length() > 0) {
                return tokenType;
            }
            if (awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.getAdStyleType() == 11) {
                return "video_ad_303";
            }
            return "video_ad_qianchuan";
        }
        return "video_ad_qianchuan";
    }

    public final Map<String, Object> LIZJ() {
        String str;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.a);
        String str2 = "";
        if (awemeRawAdLIZIZ == null) {
            str = "";
        } else {
            String logExtra = awemeRawAdLIZIZ.getLogExtra();
            if (logExtra == null) {
                logExtra = "";
            }
            String creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr();
            if (creativeIdStr != null) {
                str2 = creativeIdStr;
            }
            str = str2;
            str2 = logExtra;
        }
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("search_id", LJJJIL().LJIIL), TuplesKt.to("search_result_id", LJJJIL().LJIL.invoke(this.a)), TuplesKt.to("search_enter_from_merge", "general_search"), TuplesKt.to("log_extra", str2), TuplesKt.to("value", str), TuplesKt.to("is_ad", "true"), TuplesKt.to("column_type", "dual"));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C867670Xu6(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.d = itemView;
    }

    public final SearchResultClickMobEvent LIZLLL(String buttonType) {
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        SearchResultClickMobEvent searchResultClickMobEvent = new SearchResultClickMobEvent(null);
        LIZIZ(searchResultClickMobEvent);
        SearchAdDataUtils.INSTANCE.appendAdParam(searchResultClickMobEvent, this.a);
        searchResultClickMobEvent.LJJI("button_type", buttonType);
        return searchResultClickMobEvent;
    }

    public final void LIZIZ(BaseSearchResultMobEvent<?> baseSearchResultMobEvent) {
        int iIntValue;
        String str;
        NextLiveData<C883510YeY> nextLiveDataFl1;
        C883510YeY value;
        int iLIZJ;
        Integer generalSearchMultiColumnCount;
        baseSearchResultMobEvent.LJJLIIIJL(LJJJIL().LJIILLIIL);
        baseSearchResultMobEvent.LJJLIIIJ(LJJJIL().LJIILJJIL);
        baseSearchResultMobEvent.LJJLL(LJJJIL().LJIIL);
        baseSearchResultMobEvent.LJLI(LJJJIL().LJIL.invoke(this.a));
        baseSearchResultMobEvent.LJJZ(LJJJIL().LJFF);
        baseSearchResultMobEvent.LJJLIIJ(this.b);
        baseSearchResultMobEvent.LJJIJIIJI(LJJJIL().LJII);
        baseSearchResultMobEvent.LJLLI("0");
        baseSearchResultMobEvent.LJZ(LJ());
        baseSearchResultMobEvent.LJLZ("ad");
        baseSearchResultMobEvent.LJJIIZI(LJJJIL().LJJJLL);
        Context context = this.d.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        SearchEnterParam searchEnterParam = C1168140gOX.LJIJI((FragmentActivity) context).a;
        if (searchEnterParam != null && (generalSearchMultiColumnCount = searchEnterParam.getGeneralSearchMultiColumnCount()) != null) {
            iIntValue = generalSearchMultiColumnCount.intValue();
        } else if (MixMultiColumnExperiment.LIZIZ) {
            iIntValue = 2;
        } else {
            iIntValue = 1;
        }
        int i = new C883510YeY(null, iIntValue, false, false, 24).LIZ;
        String str2 = "single_column";
        if (i == 1) {
            str = "single_column";
        } else {
            str = "double_column";
        }
        baseSearchResultMobEvent.LJJI("origin_format", str);
        Intrinsics.checkNotNull(baseSearchResultMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent");
        if (SearchMultiColumnOptV1.LIZ()) {
            iLIZJ = SearchMultiColumnUtils.LIZJ(this.d.getContext(), LJJJIL().LJIIJ);
        } else {
            Lazy<Keva> lazy = MultiColumnViewModel.f9482m;
            MultiColumnViewModel multiColumnViewModelLIZIZ = C886210Yiu.LIZIZ(this.d.getContext());
            if (multiColumnViewModelLIZIZ != null && (nextLiveDataFl1 = multiColumnViewModelLIZIZ.fl1()) != null && (value = nextLiveDataFl1.getValue()) != null) {
                iLIZJ = value.LIZ;
            }
            str2 = "double_column";
            baseSearchResultMobEvent.LJJI("show_format", str2);
            Intrinsics.checkNotNull(baseSearchResultMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent");
        }
        if (iLIZJ != 1) {
            str2 = "double_column";
        }
        baseSearchResultMobEvent.LJJI("show_format", str2);
        Intrinsics.checkNotNull(baseSearchResultMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent");
    }
}
