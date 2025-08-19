package X;

import com.ss.android.ugc.aweme.search.filter.FilterOption;

/* renamed from: X.0Z5D, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z5D {
    public static final boolean LIZ(FilterOption filterOption) {
        if (filterOption == null) {
            return false;
        }
        if (!filterOption.viewedRangeSelect() && !filterOption.unViewedRangeSelect()) {
            return false;
        }
        return true;
    }
}
