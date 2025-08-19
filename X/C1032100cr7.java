package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cr7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1032100cr7 {
    public final C1033440ctH LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1032100cr7)) {
            return false;
        }
        C1032100cr7 c1032100cr7 = (C1032100cr7) obj;
        return Intrinsics.areEqual(this.LIZ, c1032100cr7.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1032100cr7.LIZIZ);
    }

    public final int hashCode() {
        C1033440ctH c1033440ctH = this.LIZ;
        int iHashCode = (c1033440ctH == null ? 0 : c1033440ctH.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CFSelectData(user=");
        sb.append(this.LIZ);
        sb.append(", showingFragment=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1032100cr7(C1033440ctH c1033440ctH, String str) {
        this.LIZ = c1033440ctH;
        this.LIZIZ = str;
    }
}
