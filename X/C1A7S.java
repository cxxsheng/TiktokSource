package X;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: X.1A7S, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A7S {
    public final String[] LIZ;

    public final C1A7O LIZJ() {
        C1A7O c1a7o = new C1A7O();
        Collections.addAll(c1a7o.LIZ, this.LIZ);
        return c1a7o;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int length = this.LIZ.length / 2;
        for (int i = 0; i < length; i++) {
            sb.append(LIZIZ(i));
            sb.append(": ");
            sb.append(LIZLLL(i));
            sb.append("\n");
        }
        return sb.toString();
    }

    public final String LIZIZ(int i) {
        int i2 = i * 2;
        if (i2 >= 0) {
            String[] strArr = this.LIZ;
            if (i2 < strArr.length) {
                return strArr[i2];
            }
            return null;
        }
        return null;
    }

    public final String LIZLLL(int i) {
        int i2 = (i * 2) + 1;
        if (i2 >= 0) {
            String[] strArr = this.LIZ;
            if (i2 < strArr.length) {
                return strArr[i2];
            }
            return null;
        }
        return null;
    }

    public C1A7S(C1A7O c1a7o) {
        ArrayList arrayList = (ArrayList) c1a7o.LIZ;
        this.LIZ = (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public final String LIZ(String str) {
        String[] strArr = this.LIZ;
        int length = strArr.length;
        do {
            length -= 2;
            if (length < 0) {
                return null;
            }
        } while (!str.equalsIgnoreCase(strArr[length]));
        return strArr[length + 1];
    }

    public final List<String> LJ(String str) {
        int length = this.LIZ.length / 2;
        ArrayList arrayList = null;
        for (int i = 0; i < length; i++) {
            if (str.equalsIgnoreCase(LIZIZ(i))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(LIZLLL(i));
            }
        }
        if (arrayList != null) {
            return Collections.unmodifiableList(arrayList);
        }
        return Collections.emptyList();
    }
}
