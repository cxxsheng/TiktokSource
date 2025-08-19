package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.model.SearchCardTypeId;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.search.model.card.ISearchData;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Ylf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C887920Ylf {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(BusinessDataItem businessDataItem, String str) {
        Object data;
        ISearchData iSearchData;
        if (businessDataItem != null) {
            data = businessDataItem.getData();
        } else {
            data = null;
        }
        if (!(data instanceof ISearchData) || (iSearchData = (ISearchData) data) == null) {
            return null;
        }
        return LIZ(iSearchData, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r15v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v1, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r15v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v3, types: [java.lang.Integer] */
    public static String LIZ(ISearchData searchData, String str) {
        SearchCardTypeId cardTypeId;
        String strRemoveSuffix;
        String queryParameter;
        boolean z;
        C0YXZ c0yxz;
        SearchDynamicPatch searchDynamicPatch;
        Intrinsics.checkNotNullParameter(searchData, "searchData");
        try {
            cardTypeId = searchData.getCardTypeId();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.car14", "ge", "java/lang/Exception", ProfileManager.VERSION);
            C1181120gjT.LIZJ("CardBindData", "CardNameGenerator#generate error", e);
        }
        if (cardTypeId == null) {
            return null;
        }
        String schemaCompat = searchData.getSchemaCompat(true);
        Integer numLIZJ = cardTypeId.LIZJ();
        String strLIZ = cardTypeId.LIZ();
        String strLIZIZ = cardTypeId.LIZIZ();
        try {
            if (searchData instanceof C0YXZ) {
                c0yxz = (C0YXZ) searchData;
            } else {
                c0yxz = null;
            }
            if (c0yxz != null && (searchDynamicPatch = c0yxz.getSearchDynamicPatch()) != null) {
                str = Integer.valueOf(searchDynamicPatch.getOriginType());
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.d.ui.fee1.car14", "ge", "java/lang/Exception", ProfileManager.VERSION);
            str = -1;
        }
        if (numLIZJ != null) {
            StringBuilder sb = new StringBuilder(numLIZJ.toString());
            sb.append("|" + str);
            if (schemaCompat == null) {
                strRemoveSuffix = null;
                queryParameter = null;
            } else {
                Uri uri = Uri.parse(schemaCompat);
                queryParameter = uri.getQueryParameter("channel");
                String queryParameter2 = uri.getQueryParameter("bundle");
                if (queryParameter2 != null) {
                    strRemoveSuffix = StringsKt__StringsKt.removeSuffix(queryParameter2, (CharSequence) "/template.js");
                } else {
                    strRemoveSuffix = null;
                }
            }
            String[] strArr = {strLIZIZ, strLIZ, queryParameter, strRemoveSuffix};
            for (int i = 0; i < 4; i++) {
                String str2 = strArr[i];
                if (str2 != null && str2.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    sb.append('|' + str2);
                }
            }
            return sb.toString();
        }
        return null;
    }
}
