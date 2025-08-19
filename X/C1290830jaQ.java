package X;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.0jaQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1290830jaQ {
    public static final Object LIZJ = new Object();
    public static final Object LIZLLL = new Object();
    public final ArrayList<Object> LIZ = new ArrayList<>();
    public int LIZIZ;

    public final boolean LIZ() {
        if (this.LIZIZ < this.LIZ.size()) {
            return true;
        }
        return false;
    }

    public final Object LIZIZ() {
        ArrayList<Object> arrayList = this.LIZ;
        int i = this.LIZIZ;
        this.LIZIZ = i + 1;
        return arrayList.get(i);
    }

    public final void LIZJ() {
        Iterator<Object> it = this.LIZ.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (next != LIZJ && next != LIZLLL) {
                next.toString();
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        Iterator<Object> it = this.LIZ.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            if (next == LIZJ) {
                for (int i2 = i; i2 > 0; i2--) {
                    sb.append(" ");
                }
                sb.append(">\n");
                i++;
            } else if (next == LIZLLL) {
                i--;
                for (int i3 = i; i3 > 0; i3--) {
                    sb.append(" ");
                }
                sb.append("<\n");
            } else {
                for (int i4 = i; i4 > 0; i4--) {
                    sb.append(" ");
                }
                sb.append(((Field) next).getName());
                sb.append("\n");
            }
        }
        return sb.toString();
    }
}
