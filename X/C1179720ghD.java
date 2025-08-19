package X;

import com.ss.android.ugc.aweme.search.filter.FilterOption;
import com.ss.android.ugc.aweme.search.filter.SearchFilterDurationTime;
import com.ss.android.ugc.aweme.search.filter.SearchPublishTime;
import com.ss.android.ugc.aweme.search.filter.SearchSortType;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ghD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1179720ghD {
    @JvmStatic
    public static final FilterOption LIZ(FilterOption filterOption) {
        if (filterOption == null) {
            return new FilterOption(SearchSortType.SORT_GENERAL.getValue(), SearchPublishTime.LIMIT_NO.getValue(), SearchFilterDurationTime.LIMIT_NO.getValue());
        }
        return filterOption;
    }

    @JvmStatic
    public static final int LIZIZ(FilterOption filterOption) {
        if (filterOption == null) {
            return 0;
        }
        if (Intrinsics.areEqual(filterOption.getOption("sort_type"), SearchSortType.SORT_GENERAL.getValue()) && Intrinsics.areEqual(filterOption.getOption("publish_time"), SearchPublishTime.LIMIT_NO.getValue()) && Intrinsics.areEqual(filterOption.getOption("filter_duration", ""), SearchFilterDurationTime.LIMIT_NO.getValue())) {
            return 0;
        }
        return 1;
    }
}
