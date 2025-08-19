package X;

import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0glo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1182570glo {
    public C1182510gli LIZ;
    public final Map<String, Map<String, C1182510gli>> LIZIZ = new LinkedHashMap();

    public final C1182510gli LIZ(SearchResultParam searchParam) {
        Intrinsics.checkNotNullParameter(searchParam, "searchParam");
        if (C1182600glr.LIZ(searchParam)) {
            Map map = (Map) ((LinkedHashMap) this.LIZIZ).get(C1182600glr.LIZIZ(searchParam));
            if (map != null) {
                String keyword = searchParam.getKeyword();
                if (keyword == null) {
                    keyword = "";
                }
                C1182510gli c1182510gli = (C1182510gli) map.get(keyword);
                if (c1182510gli != null) {
                    return c1182510gli;
                }
            }
        }
        C1182510gli c1182510gli2 = this.LIZ;
        if (c1182510gli2 != null) {
            String keyword2 = c1182510gli2.LIZ.getKeyword();
            Intrinsics.checkNotNullExpressionValue(keyword2, "getKeyword(...)");
            if (Intrinsics.areEqual(keyword2, searchParam.getKeyword())) {
                return c1182510gli2;
            }
            return null;
        }
        return null;
    }

    public final void LIZIZ(SearchResultParam searchParam) {
        Intrinsics.checkNotNullParameter(searchParam, "searchParam");
        if (C1182600glr.LIZ(searchParam)) {
            Map map = (Map) ((LinkedHashMap) this.LIZIZ).get(C1182600glr.LIZIZ(searchParam));
            if (map != null) {
                String keyword = searchParam.getKeyword();
                if (keyword == null) {
                    keyword = "";
                }
                if (map.remove(keyword) != null) {
                    return;
                }
            }
        }
        C1182510gli c1182510gli = this.LIZ;
        if (c1182510gli != null) {
            String keyword2 = c1182510gli.LIZ.getKeyword();
            Intrinsics.checkNotNullExpressionValue(keyword2, "getKeyword(...)");
            if (Intrinsics.areEqual(keyword2, searchParam.getKeyword())) {
                this.LIZ = null;
            }
        }
    }
}
