package X;

import com.bytedance.android.shopping.commentv3.data.FetchFrom;

/* renamed from: X.15RS, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15RS {
    public static FetchFrom LIZ(int i) {
        FetchFrom fetchFrom = FetchFrom.SKU_SWITCH;
        if (i != fetchFrom.getFrom()) {
            FetchFrom fetchFrom2 = FetchFrom.TAB_CLICK;
            if (i != fetchFrom2.getFrom()) {
                FetchFrom fetchFrom3 = FetchFrom.LOAD_MORE;
                if (i != fetchFrom3.getFrom()) {
                    FetchFrom fetchFrom4 = FetchFrom.RE_SORT;
                    if (i != fetchFrom4.getFrom()) {
                        FetchFrom fetchFrom5 = FetchFrom.INIT;
                        if (i != fetchFrom5.getFrom()) {
                            FetchFrom fetchFrom6 = FetchFrom.FETCH_ALL;
                            if (i != fetchFrom6.getFrom()) {
                                FetchFrom fetchFrom7 = FetchFrom.REMOVE_NPS;
                                if (i != fetchFrom7.getFrom()) {
                                    return FetchFrom.OTHER;
                                }
                                return fetchFrom7;
                            }
                            return fetchFrom6;
                        }
                        return fetchFrom5;
                    }
                    return fetchFrom4;
                }
                return fetchFrom3;
            }
            return fetchFrom2;
        }
        return fetchFrom;
    }
}
