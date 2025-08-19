package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.01SV, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01SV {
    public static Object LIZ(int i, Object obj) {
        if (i == Integer.MAX_VALUE) {
            return obj;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            ArrayList arrayList = new ArrayList(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(LIZ(i, it.next()));
            }
            return arrayList;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.length() >= i) {
                return str.substring(0, i);
            }
            return obj;
        }
        return obj;
    }
}
