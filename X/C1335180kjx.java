package X;

import com.ss.android.ugc.aweme.trends.pagedata.TrendsDetailActivityPageData;
import java.util.Map;

/* renamed from: X.0kjx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1335180kjx {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(TrendsDetailActivityPageData trendsDetailActivityPageData) {
        Map<String, String> mobParam;
        String str;
        if (trendsDetailActivityPageData == null || (mobParam = trendsDetailActivityPageData.getMobParam()) == null || (str = mobParam.get("shoot_way")) == null || str.length() == 0) {
            return null;
        }
        return str;
    }
}
