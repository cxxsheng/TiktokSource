package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;

/* renamed from: X.0FIX, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FIX {
    public static final C0FIX LIZIZ = new C0FIX(0);
    public static final C0FIX LIZJ = new C0FIX(1);
    public static final C0FIX LIZLLL = new C0FIX(2);
    public final int LIZ;

    public final int hashCode() {
        return this.LIZ;
    }

    public final String toString() {
        if (this.LIZ == 0) {
            return "TextDecoration.None";
        }
        ArrayList arrayList = new ArrayList();
        if ((this.LIZ & 1) != 0) {
            arrayList.add("Underline");
        }
        if ((this.LIZ & 2) != 0) {
            arrayList.add("LineThrough");
        }
        if (arrayList.size() == 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TextDecoration.");
            sb.append((String) arrayList.get(0));
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("TextDecoration[");
        sb2.append(C393340FNp.LIZ(arrayList, ", ", null, 62));
        sb2.append(']');
        return StringBuilderCache.release(sb2);
    }

    public C0FIX(int i) {
        this.LIZ = i;
    }

    public final boolean LIZ(C0FIX c0fix) {
        int i = this.LIZ;
        if ((c0fix.LIZ | i) == i) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof C0FIX) && this.LIZ == ((C0FIX) obj).LIZ) {
            return true;
        }
        return false;
    }
}
