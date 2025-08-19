package X;

import com.ss.android.ugc.aweme.search.common.ECSearchHelper;
import com.ss.android.ugc.aweme.search.common.ECSearchResultFragment;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.repo.ECSearchRequestParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gkI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1181630gkI {
    public static final float LIZ;

    static {
        float fFloatValue;
        ECSearchHelper.LIZ.getClass();
        Float fValueOf = Float.valueOf(ECSearchHelper.LIZIZ());
        if (fValueOf.floatValue() <= 0.0f && (fValueOf = C555301zI.LIZ()) == null) {
            fFloatValue = -1.0f;
        } else {
            fFloatValue = fValueOf.floatValue();
        }
        LIZ = fFloatValue;
    }

    public static void LIZIZ(ECSearchRequestParam requestParam, ECSearchParam eCSearchParam, ECSearchResultFragment eCSearchResultFragment) {
        int needCorrect;
        String keyword;
        String strLJI;
        InterfaceC1181990gks interfaceC1181990gksIV;
        Intrinsics.checkNotNullParameter(requestParam, "requestParam");
        if (eCSearchParam != null) {
            requestParam.enterFrom = eCSearchParam.getEnterFrom();
            requestParam.extra = eCSearchParam.getExtra();
            SearchResultParam searchResultParam = eCSearchParam.getSearchResultParam();
            boolean z = true;
            if (searchResultParam != null) {
                needCorrect = searchResultParam.getNeedCorrect();
            } else {
                needCorrect = 1;
            }
            requestParam.correctType = needCorrect;
            SearchResultParam searchResultParam2 = eCSearchParam.getSearchResultParam();
            String clientEngineExtra = null;
            if (searchResultParam2 != null) {
                keyword = searchResultParam2.getKeyword();
            } else {
                keyword = null;
            }
            requestParam.keyword = String.valueOf(keyword);
            requestParam.enterFromSecond = eCSearchParam.getEnterFromSecond();
            requestParam.searchChannel = eCSearchParam.getSearchChannel();
            if (eCSearchResultFragment == null || !eCSearchResultFragment.KV()) {
                z = false;
            }
            requestParam.searchSource = C1168190gOc.LIZIZ(eCSearchParam, z);
            if (eCSearchResultFragment != null && (interfaceC1181990gksIV = eCSearchResultFragment.IV()) != null) {
                strLJI = interfaceC1181990gksIV.LJI();
            } else {
                strLJI = null;
            }
            requestParam.ecomTheme = strLJI;
            requestParam.commonSearchParams = eCSearchParam.getCommonSearchInfo();
            requestParam.ecomSceneId = eCSearchParam.getEcomSceneId();
            requestParam.secAuthorId = eCSearchParam.getSecAuthorId();
            requestParam.fromGroupId = eCSearchParam.getGroupId();
            SearchResultParam searchResultParam3 = eCSearchParam.getSearchResultParam();
            if (searchResultParam3 != null) {
                clientEngineExtra = searchResultParam3.getClientEngineExtra();
            }
            requestParam.clientEngineExtra = clientEngineExtra;
            requestParam.entranceTab = eCSearchParam.getEntranceTab();
            requestParam.setEcomMarketAddress(eCSearchParam.getEcomMarketAddress());
            requestParam.pageType = eCSearchParam.getPageType();
            if (eCSearchParam.getPageType() == 0) {
                requestParam.floatPendant = (int) (eCSearchParam.getFloatScreen() * 100);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0444  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map LIZ(com.ss.android.ugc.aweme.search.common.repo.ECSearchRequestParam r15, int r16, java.lang.String r17, java.lang.String r18, boolean r19, boolean r20, int r21) {
        /*
            Method dump skipped, instructions count: 1672
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1181630gkI.LIZ(com.ss.android.ugc.aweme.search.common.repo.ECSearchRequestParam, int, java.lang.String, java.lang.String, boolean, boolean, int):java.util.Map");
    }
}
