package X;

import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gmi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1183130gmi {
    public C1183120gmh LIZ;
    public final Map<String, Map<String, C1183120gmh>> LIZIZ = new LinkedHashMap();

    public final C1183120gmh LIZ(SearchResultParam searchParam) {
        Intrinsics.checkNotNullParameter(searchParam, "searchParam");
        if (C1183140gmj.LIZ(searchParam)) {
            Map map = (Map) ((LinkedHashMap) this.LIZIZ).get(C1183140gmj.LIZIZ(searchParam));
            if (map != null) {
                String keyword = searchParam.getKeyword();
                if (keyword == null) {
                    keyword = "";
                }
                C1183120gmh c1183120gmh = (C1183120gmh) map.get(keyword);
                if (c1183120gmh != null) {
                    return c1183120gmh;
                }
            }
        }
        C1183120gmh c1183120gmh2 = this.LIZ;
        if (c1183120gmh2 != null) {
            String keyword2 = c1183120gmh2.LIZ.getKeyword();
            Intrinsics.checkNotNullExpressionValue(keyword2, "getKeyword(...)");
            if (Intrinsics.areEqual(keyword2, searchParam.getKeyword())) {
                return c1183120gmh2;
            }
            return null;
        }
        return null;
    }

    public final void LIZIZ(SearchResultParam searchParam) {
        Intrinsics.checkNotNullParameter(searchParam, "searchParam");
        if (C1183140gmj.LIZ(searchParam)) {
            Map map = (Map) ((LinkedHashMap) this.LIZIZ).get(C1183140gmj.LIZIZ(searchParam));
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
        C1183120gmh c1183120gmh = this.LIZ;
        if (c1183120gmh != null) {
            String keyword2 = c1183120gmh.LIZ.getKeyword();
            Intrinsics.checkNotNullExpressionValue(keyword2, "getKeyword(...)");
            if (Intrinsics.areEqual(keyword2, searchParam.getKeyword())) {
                this.LIZ = null;
            }
        }
    }
}
