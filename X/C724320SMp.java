package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SMp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C724320SMp {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C724320SMp)) {
            return false;
        }
        C724320SMp c724320SMp = (C724320SMp) obj;
        return Intrinsics.areEqual(this.LIZ, c724320SMp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c724320SMp.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c724320SMp.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ResourceCategory(categoryName=");
        sb.append(this.LIZ);
        sb.append(", categoryKey=");
        sb.append(this.LIZIZ);
        sb.append(", categoryIcon=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C724320SMp() {
        this(null, null, null);
    }

    public C724320SMp(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
