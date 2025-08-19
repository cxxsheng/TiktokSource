package X;

import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.settings.newdesgin.SearchNewDesignEraAB;

/* renamed from: X.0gHX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1163800gHX {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(SearchEnterParam searchEnterParam) {
        String enterSearchFrom;
        SearchNewDesignEraAB searchNewDesignEraAB = SearchNewDesignEraAB.INSTANCE;
        if (searchNewDesignEraAB.enable()) {
            if (searchEnterParam != null) {
                enterSearchFrom = searchEnterParam.getEnterSearchFrom();
            } else {
                enterSearchFrom = null;
            }
            if (searchNewDesignEraAB.LIZ(enterSearchFrom) && C1168140gOX.LIZLLL(searchEnterParam)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
