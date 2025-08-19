package X;

import com.ss.android.ugc.aweme.filter.FilterBean;
import java.util.List;

/* renamed from: X.0lZY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1367170lZY {
    public static int LIZ(C1367070lZO c1367070lZO, int i) {
        if (c1367070lZO == null) {
            return 0;
        }
        List<T> list = c1367070lZO.f3277m;
        int i2 = 0;
        for (int i3 = 0; i3 < list.size(); i3++) {
            if (i3 >= i) {
                return i2;
            }
            if (((FilterBean) list.get(i3)).getName().equals("LINE")) {
                i2++;
            }
        }
        return i2;
    }
}
