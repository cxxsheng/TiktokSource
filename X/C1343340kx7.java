package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kx7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1343340kx7 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1343340kx7)) {
            return false;
        }
        C1343340kx7 c1343340kx7 = (C1343340kx7) obj;
        return Intrinsics.areEqual(this.LIZ, c1343340kx7.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1343340kx7.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1343340kx7.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WelfareMobData(type=");
        sb.append(this.LIZ);
        sb.append(", materialId=");
        sb.append(this.LIZIZ);
        sb.append(", groupId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1343340kx7(String type, String materialId, String str) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(materialId, "materialId");
        this.LIZ = type;
        this.LIZIZ = materialId;
        this.LIZJ = str;
    }
}
