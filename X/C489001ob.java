package X;

import java.util.Iterator;
import java.util.Map;
import kotlin.text.Regex;

/* renamed from: X.01ob, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C489001ob {
    public static final boolean LIZ(String str, Map map) {
        if (map != null && str.length() != 0) {
            Regex regex = new Regex(str);
            Iterator it = map.keySet().iterator();
            while (it.hasNext()) {
                if (regex.matches((String) it.next())) {
                    return true;
                }
            }
        }
        return false;
    }
}
