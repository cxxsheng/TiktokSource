package X;

import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.0gHw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1164050gHw {
    public static final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"search_order_center", "search_product_detail"});

    public static boolean LIZ(SearchEnterParam searchEnterParam) {
        String enterSearchFrom;
        if (searchEnterParam == null || (enterSearchFrom = searchEnterParam.getEnterSearchFrom()) == null) {
            return false;
        }
        if (!LIZ.contains(enterSearchFrom) && !LIZJ(enterSearchFrom)) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ(SearchEnterParam searchEnterParam) {
        String enterSearchFrom;
        if (searchEnterParam == null || (enterSearchFrom = searchEnterParam.getEnterSearchFrom()) == null) {
            return false;
        }
        if (!LIZ.contains(enterSearchFrom) && !LIZJ(enterSearchFrom)) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ(String str) {
        C319710CYk c319710CYk = C1164060gHx.LIZJ;
        Set<String> setLIZIZ = c319710CYk.LIZIZ();
        if (setLIZIZ == null) {
            setLIZIZ = C1164060gHx.LIZ;
        }
        if (setLIZIZ == null || setLIZIZ.isEmpty()) {
            return false;
        }
        Set<String> setLIZIZ2 = c319710CYk.LIZIZ();
        if (setLIZIZ2 == null) {
            setLIZIZ2 = C1164060gHx.LIZ;
        }
        return setLIZIZ2.contains(str);
    }
}
