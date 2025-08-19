package X;

import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0gSN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1170520gSN {
    public static final Map<Integer, WeakReference<VideoItemParams>> LIZ = new LinkedHashMap();

    public static int LIZ(SearchEnterParam searchEnterParam) {
        int pageType;
        if (searchEnterParam != null) {
            pageType = searchEnterParam.getPageType();
        } else {
            pageType = 1;
        }
        if (C1170560gSR.LIZJ(searchEnterParam)) {
            return 1;
        }
        return pageType;
    }
}
