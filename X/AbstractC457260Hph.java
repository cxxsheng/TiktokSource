package X;

import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0Hph, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC457260Hph implements C0IBO {
    public abstract String LIZJ();

    @Override // X.C0IBO
    public final Map<String, String> LJI() {
        String strLIZJ = LIZJ();
        HashMap map = new HashMap();
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        map.put("x-tt-dt", strLIZJ);
        return map;
    }
}
