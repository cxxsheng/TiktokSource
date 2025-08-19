package X;

import com.ss.android.ugc.aweme.search.common.SearchEventParamsExtra;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0gTM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1171130gTM {
    public static SearchEventParamsExtra LIZ(SearchEventParamsExtra searchEventParamsExtra, SearchEventParamsExtra searchEventParamsExtra2) {
        if (searchEventParamsExtra2 == null) {
            return searchEventParamsExtra;
        }
        if (searchEventParamsExtra == null) {
            searchEventParamsExtra = new SearchEventParamsExtra();
        }
        Map<String, Object> oneTimeParams = searchEventParamsExtra2.getOneTimeParams();
        if (oneTimeParams != null) {
            Map<String, Object> oneTimeParams2 = searchEventParamsExtra.getOneTimeParams();
            if (oneTimeParams2 == null) {
                oneTimeParams2 = new LinkedHashMap<>();
            }
            oneTimeParams2.putAll(oneTimeParams);
            searchEventParamsExtra.setOneTimeParams(oneTimeParams2);
        }
        Map<String, Object> permanentParams = searchEventParamsExtra2.getPermanentParams();
        if (permanentParams != null) {
            Map<String, Object> permanentParams2 = searchEventParamsExtra.getPermanentParams();
            if (permanentParams2 == null) {
                permanentParams2 = new LinkedHashMap<>();
            }
            permanentParams2.putAll(permanentParams);
            searchEventParamsExtra.setPermanentParams(permanentParams2);
        }
        return searchEventParamsExtra;
    }
}
