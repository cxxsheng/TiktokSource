package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: X.0YR4, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YR4 {
    public static final Set<String> LIZ = new LinkedHashSet();

    public static void LIZ(SearchEnterParam searchEnterParam) {
        if (searchEnterParam == null) {
            return;
        }
        if (TextUtils.equals(searchEnterParam.getSearchStyle(), "commodity_center")) {
            String enterSearchFrom = searchEnterParam.getEnterSearchFrom();
            if (enterSearchFrom != null) {
                LIZ.add(enterSearchFrom);
                return;
            }
            return;
        }
        String enterSearchFrom2 = searchEnterParam.getEnterSearchFrom();
        if (enterSearchFrom2 == null) {
            return;
        }
        LIZ.remove(enterSearchFrom2);
    }
}
