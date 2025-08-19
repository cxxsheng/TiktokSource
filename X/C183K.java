package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* renamed from: X.183K, reason: invalid class name */
/* loaded from: classes39.dex */
public abstract class C183K<K, V> {
    public final Object[] a;
    public int b;

    public final int size() {
        return this.a.length / 2;
    }

    public final boolean isEmpty() {
        if (this.a.length == 0) {
            return true;
        }
        return false;
    }

    public final Map<K, V> asMap() {
        List listAsList = Arrays.asList(this.a);
        if (listAsList.isEmpty()) {
            return Collections.emptyMap();
        }
        return new C183G(listAsList);
    }

    public final int hashCode() {
        int i = this.b;
        if (i == 0) {
            int iHashCode = Arrays.hashCode(this.a) ^ 1000003;
            this.b = iHashCode;
            return iHashCode;
        }
        return i;
    }

    public final String toString() {
        String string;
        StringBuilder sb = new StringBuilder("{");
        int i = 0;
        while (true) {
            Object[] objArr = this.a;
            if (i >= objArr.length) {
                break;
            }
            Object obj = objArr[i + 1];
            if (obj instanceof String) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append('\"');
                sb2.append((String) obj);
                sb2.append('\"');
                string = StringBuilderCache.release(sb2);
            } else {
                string = obj.toString();
            }
            sb.append(this.a[i]);
            sb.append("=");
            sb.append(string);
            sb.append(", ");
            i += 2;
        }
        if (sb.length() > 1) {
            sb.setLength(sb.length() - 2);
        }
        sb.append("}");
        return sb.toString();
    }

    public C183K(Object[] objArr) {
        this.a = objArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C183K)) {
            return false;
        }
        return Arrays.equals(this.a, ((C183K) obj).a);
    }

    public final void forEach(C187I<? super K, ? super V> c187i) {
        int i = 0;
        while (true) {
            Object[] objArr = this.a;
            if (i < objArr.length) {
                c187i.accept(objArr[i], objArr[i + 1]);
                i += 2;
            } else {
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(java.lang.Object[] r5, int r6, int r7, java.lang.Object[] r8, java.util.Comparator<?> r9) {
        /*
            int r1 = r7 - r6
            r0 = 2
            if (r1 > r0) goto L6
            return
        L6:
            int r0 = r7 + r6
            int r0 = r0 / 4
            int r4 = r0 * 2
            LIZ(r8, r6, r4, r5, r9)
            LIZ(r8, r4, r7, r5, r9)
            r3 = r6
            r2 = r4
        L14:
            if (r6 >= r7) goto L4d
            int r0 = r4 + (-1)
            if (r3 >= r0) goto L3e
            int r0 = r7 + (-1)
            if (r2 >= r0) goto L24
            r1 = r5[r3]
            r0 = r5[r2]
            if (r1 != 0) goto L35
        L24:
            r0 = r5[r3]
            r8[r6] = r0
            int r1 = r6 + 1
            int r0 = r3 + 1
            r0 = r5[r0]
            r8[r1] = r0
            int r3 = r3 + 2
        L32:
            int r6 = r6 + 2
            goto L14
        L35:
            if (r0 == 0) goto L3e
            int r0 = r9.compare(r1, r0)
            if (r0 > 0) goto L3e
            goto L24
        L3e:
            r0 = r5[r2]
            r8[r6] = r0
            int r1 = r6 + 1
            int r0 = r2 + 1
            r0 = r5[r0]
            r8[r1] = r0
            int r2 = r2 + 2
            goto L32
        L4d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C183K.LIZ(java.lang.Object[], int, int, java.lang.Object[], java.util.Comparator):void");
    }
}
