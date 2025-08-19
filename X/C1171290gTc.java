package X;

import com.bytedance.common.utility.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.commodity.helper.CommodityHasMoreTabHelper;
import com.ss.android.ugc.aweme.search.common.ECSearchResultFragment;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gTc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1171290gTc {
    public static final C2052007u7 LIZ;
    public static final C1182800gmB LIZIZ;

    static {
        C2052007u7 c2052007u7 = new C2052007u7(0);
        LIZ = c2052007u7;
        LIZIZ = new C1182800gmB(c2052007u7);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZIZ(X.C1182800gmB r3, java.lang.String r4) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r2 = "tabType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            java.lang.String r0 = "tab_label_name"
            r1.put(r0, r4)
            int r0 = r4.hashCode()
            switch(r0) {
                case -401894300: goto L27;
                case 3529462: goto L30;
                case 98539350: goto L3b;
                case 1515551823: goto L44;
                case 1875479094: goto L4d;
                default: goto L1b;
            }
        L1b:
            r0 = -1
        L1c:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.put(r2, r0)
            r3.LIZLLL(r1)
            return
        L27:
            java.lang.String r0 = "ecom_on_sale"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L55
            goto L1b
        L30:
            java.lang.String r0 = "shop"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L1b
            r0 = 8
            goto L1c
        L3b:
            java.lang.String r0 = "goods"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L55
            goto L1b
        L44:
            java.lang.String r0 = "ecom_live"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L55
            goto L1b
        L4d:
            java.lang.String r0 = "ecom_content"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L1b
        L55:
            r0 = 20
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1171290gTc.LIZIZ(X.0gmB, java.lang.String):void");
    }

    public static final void LIZ(C1182800gmB c1182800gmB, ECSearchParam eCSearchParam, ECSearchResultFragment eCSearchResultFragment) {
        String searchFrom;
        String enterMethod;
        String searchStyle;
        Intrinsics.checkNotNullParameter(c1182800gmB, "<this>");
        if (eCSearchParam != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String keyword = eCSearchParam.getKeyword();
            String str = "";
            if (keyword == null) {
                keyword = "";
            }
            linkedHashMap.put("keyword", keyword);
            boolean z = true;
            if (eCSearchResultFragment != null && eCSearchResultFragment.KV()) {
                searchFrom = "switch_tab";
            } else {
                SearchResultParam searchResultParam = eCSearchParam.getSearchResultParam();
                String searchFrom2 = null;
                if (searchResultParam != null && (enterMethod = searchResultParam.getEnterMethod()) != null && enterMethod.length() != 0) {
                    z = false;
                }
                if (!z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getSearchFrom return enterMethod = ");
                    SearchResultParam searchResultParam2 = eCSearchParam.getSearchResultParam();
                    if (searchResultParam2 != null) {
                        searchFrom2 = searchResultParam2.getEnterMethod();
                    }
                    sb.append(searchFrom2);
                    Logger.d("ParamDebug", StringBuilderCache.release(sb));
                    SearchResultParam searchResultParam3 = eCSearchParam.getSearchResultParam();
                    if (searchResultParam3 != null) {
                        searchFrom = searchResultParam3.getEnterMethod();
                        if (searchFrom == null) {
                        }
                    }
                    searchFrom = "";
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("getSearchFrom return searchFrom = ");
                    SearchResultParam searchResultParam4 = eCSearchParam.getSearchResultParam();
                    if (searchResultParam4 != null) {
                        searchFrom2 = searchResultParam4.getSearchFrom();
                    }
                    sb2.append(searchFrom2);
                    Logger.d("ParamDebug", StringBuilderCache.release(sb2));
                    SearchResultParam searchResultParam5 = eCSearchParam.getSearchResultParam();
                    if (searchResultParam5 != null) {
                        searchFrom = searchResultParam5.getSearchFrom();
                        if (searchFrom == null) {
                        }
                    }
                    searchFrom = "";
                }
            }
            linkedHashMap.put("search_from", searchFrom);
            String enterFrom = eCSearchParam.getEnterFrom();
            if (enterFrom == null) {
                enterFrom = "";
            }
            linkedHashMap.put("search_enter_from", enterFrom);
            String enterFromSecond = eCSearchParam.getEnterFromSecond();
            if (enterFromSecond == null) {
                enterFromSecond = "";
            }
            linkedHashMap.put("enter_from_second", enterFromSecond);
            linkedHashMap.put("saas_page_type", Integer.valueOf(eCSearchParam.getPageType()));
            SearchEnterParam searchEnterParam = eCSearchParam.getSearchEnterParam();
            if (searchEnterParam != null && (searchStyle = searchEnterParam.getSearchStyle()) != null) {
                str = searchStyle;
            }
            linkedHashMap.put("search_style", str);
            linkedHashMap.put("is_show_shop_tab", Integer.valueOf(CommodityHasMoreTabHelper.saasHasMoreTabs(eCSearchParam.getSearchEnterParam()) ? 1 : 0));
            c1182800gmB.LIZLLL(linkedHashMap);
        }
    }
}
