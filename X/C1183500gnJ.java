package X;

import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.discover.commodity.helper.IMonitorDependency;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SurpriseInsertCouponConfig;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0gnJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1183500gnJ extends RecyclerView.OnScrollListener {
    public IMonitorDependency e;
    public SurpriseInsertCouponConfig j;
    public final String a = "search_result_end_scroll";
    public final String b = "search_result_anchor_card_show";
    public final String c = "log_pb";
    public final int d = 20;
    public final String f = "idle";
    public final String g = "down";
    public final String h = "up";
    public String i = "idle";

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        String str;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            IMonitorDependency iMonitorDependency = this.e;
            if (iMonitorDependency != null && iMonitorDependency.isFragmentTypeForRealTime()) {
                int firstVisibleItemPosition = iMonitorDependency.getFirstVisibleItemPosition();
                if (firstVisibleItemPosition % 2 == 0 && iMonitorDependency.isDouble()) {
                    str = "right";
                } else {
                    str = "left";
                }
                String currentFormat = "double";
                if (!"double".equals(iMonitorDependency.getCurrentFormat()) || !iMonitorDependency.isDouble()) {
                    if (StringsKt__StringsKt.contains$default((CharSequence) iMonitorDependency.getCurrentFormat(), (CharSequence) "single", false, 2, (Object) null) && !iMonitorDependency.isDouble()) {
                        currentFormat = iMonitorDependency.getCurrentFormat();
                    } else {
                        currentFormat = "single_column";
                    }
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("search_id", iMonitorDependency.getSearchId());
                eventMapBuilderNewBuilder.appendParam("search_keyword", iMonitorDependency.getSearchKeyword());
                eventMapBuilderNewBuilder.appendParam("impr_id", iMonitorDependency.getImprId());
                eventMapBuilderNewBuilder.appendParam("enter_from", iMonitorDependency.getEnterFrom());
                eventMapBuilderNewBuilder.appendParam("log_pb", iMonitorDependency.getLogPb());
                eventMapBuilderNewBuilder.appendParam("first_show_card_index", firstVisibleItemPosition);
                eventMapBuilderNewBuilder.appendParam("first_show_card_position_horizontal", str);
                eventMapBuilderNewBuilder.appendParam("show_format", currentFormat);
                eventMapBuilderNewBuilder.appendParam("scroll_direction", this.i);
                TrackerAttributionWrapper.mobClickHelperOnEventV3(this.a, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.discover.commodity.helper.SearchGridCommodityRecyclerViewMonitor", "com.ss.android.ugc.aweme.discover.commodity.helper.SearchGridCommodityRecyclerViewMonitor", "onScrollStop", "(Landroidx/recyclerview/widget/RecyclerView;)V", "0");
            }
            this.i = this.f;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        String str;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (i2 > 0) {
            str = this.g;
        } else if (i2 < 0) {
            str = this.h;
        } else {
            str = this.f;
        }
        this.i = str;
    }

    public final void LLJJIJIL(int i, RecyclerView.ViewHolder holder, SearchAggregateCommodity item) {
        int iIntValue;
        String str;
        AbsSearchViewHolder absSearchViewHolder;
        Integer exploreGoodsCount;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        SurpriseInsertCouponConfig surpriseInsertCouponConfig = this.j;
        if (surpriseInsertCouponConfig != null && (exploreGoodsCount = surpriseInsertCouponConfig.getExploreGoodsCount()) != null) {
            iIntValue = exploreGoodsCount.intValue();
        } else {
            iIntValue = this.d;
        }
        if (i == iIntValue) {
            if ((holder instanceof AbsSearchViewHolder) && (absSearchViewHolder = (AbsSearchViewHolder) holder) != null) {
                if (absSearchViewHolder.LJJJIL().LJIIZILJ != -1) {
                    i = absSearchViewHolder.LJJJIL().LJIIZILJ;
                }
                str = absSearchViewHolder.LJJJIL().LJJIIZI;
            } else {
                str = "";
            }
            IMonitorDependency iMonitorDependency = this.e;
            if (iMonitorDependency != null) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam(this.c, iMonitorDependency.getLogPb());
                eventMapBuilderNewBuilder.appendParam("impr_id", iMonitorDependency.getImprId());
                eventMapBuilderNewBuilder.appendParam("search_id", iMonitorDependency.getSearchId());
                eventMapBuilderNewBuilder.appendParam("search_result_id", String.valueOf(item.getDocId()));
                eventMapBuilderNewBuilder.appendParam("search_keyword", iMonitorDependency.getSearchKeyword());
                eventMapBuilderNewBuilder.appendParam("rank", i);
                eventMapBuilderNewBuilder.appendParam("enter_from", iMonitorDependency.getEnterFrom());
                eventMapBuilderNewBuilder.appendParam("scroll_direction", this.i);
                eventMapBuilderNewBuilder.appendParam("token_type", str);
                TrackerAttributionWrapper.mobClickHelperOnEventV3(this.b, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.discover.commodity.helper.SearchGridCommodityRecyclerViewMonitor", "com.ss.android.ugc.aweme.discover.commodity.helper.SearchGridCommodityRecyclerViewMonitor", "onBind", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;ILcom/ss/android/ugc/aweme/discover/model/SearchAggregateCommodity;)V", "0");
            }
        }
    }
}
