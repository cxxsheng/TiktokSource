package X;

import com.bytedance.common.utility.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;

/* renamed from: X.0gOc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1168190gOc {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(SearchResultParam searchResultParam, boolean z) {
        if (z) {
            return "ecommerce_subtab_switch";
        }
        if (searchResultParam == null) {
            return null;
        }
        String enterMethod = searchResultParam.getEnterMethod();
        if (enterMethod != null && enterMethod.length() != 0) {
            if (searchResultParam == null) {
                return null;
            }
            return searchResultParam.getEnterMethod();
        }
        if (searchResultParam == null) {
            return null;
        }
        return searchResultParam.getSearchFrom();
    }

    public static String LIZIZ(ECSearchParam eCSearchParam, boolean z) {
        boolean z2;
        String searchFrom;
        SearchResultParam searchResultParam;
        SearchResultParam searchResultParam2;
        String enterMethod;
        SearchResultParam searchResultParam3;
        SearchResultParam searchResultParam4;
        SearchResultParam searchResultParam5;
        String enterMethod2;
        if (z) {
            return "switch_tab";
        }
        if (eCSearchParam != null && (searchResultParam5 = eCSearchParam.getSearchResultParam()) != null && (enterMethod2 = searchResultParam5.getEnterMethod()) != null && enterMethod2.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getSearchSource return enterMethod = ");
            if (eCSearchParam != null && (searchResultParam4 = eCSearchParam.getSearchResultParam()) != null) {
                enterMethod = searchResultParam4.getEnterMethod();
            } else {
                enterMethod = null;
            }
            sb.append(enterMethod);
            Logger.d("ParamDebug", StringBuilderCache.release(sb));
            if (eCSearchParam == null || (searchResultParam3 = eCSearchParam.getSearchResultParam()) == null) {
                return null;
            }
            return searchResultParam3.getEnterMethod();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getSearchSource return searchFrom = ");
        if (eCSearchParam != null && (searchResultParam2 = eCSearchParam.getSearchResultParam()) != null) {
            searchFrom = searchResultParam2.getSearchFrom();
        } else {
            searchFrom = null;
        }
        sb2.append(searchFrom);
        Logger.d("ParamDebug", StringBuilderCache.release(sb2));
        if (eCSearchParam == null || (searchResultParam = eCSearchParam.getSearchResultParam()) == null) {
            return null;
        }
        return searchResultParam.getSearchFrom();
    }
}
