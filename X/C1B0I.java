package X;

import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.1B0I, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B0I {
    public ArrayList<String> LIZ;
    public ArrayList<String> LIZIZ;
    public ArrayList<String> LIZJ;

    public static boolean LIZ(String str, ArrayList arrayList) {
        if (arrayList == null) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (((String) it.next()).equals(str)) {
                return true;
            }
        }
        return false;
    }
}
