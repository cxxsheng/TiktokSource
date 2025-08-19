package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b1E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961490b1E {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C961490b1E)) {
            return false;
        }
        C961490b1E c961490b1E = (C961490b1E) obj;
        return Intrinsics.areEqual(this.LIZ, c961490b1E.LIZ) && Intrinsics.areEqual(this.LIZIZ, c961490b1E.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PageExtraDefinition(fqName=");
        sb.append(this.LIZ);
        sb.append(", pbDefinition=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C961490b1E(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
