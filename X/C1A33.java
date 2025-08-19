package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1A33, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A33 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1A33)) {
            return false;
        }
        C1A33 c1a33 = (C1A33) obj;
        return Intrinsics.areEqual(this.LIZ, c1a33.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1a33.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1a33.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1a33.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ContainerDirectoryItem(semantic=");
        sb.append(this.LIZ);
        sb.append(", mimeType=");
        sb.append(this.LIZIZ);
        sb.append(", length=");
        sb.append((Object) this.LIZJ);
        sb.append(", padding=");
        sb.append((Object) this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1A33(String semantic, String mimeType, String str, String str2) {
        Intrinsics.checkNotNullParameter(semantic, "semantic");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        this.LIZ = semantic;
        this.LIZIZ = mimeType;
        this.LIZJ = str;
        this.LIZLLL = str2;
    }
}
