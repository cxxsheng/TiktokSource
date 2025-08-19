package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZkA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C912470ZkA {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C912470ZkA)) {
            return false;
        }
        C912470ZkA c912470ZkA = (C912470ZkA) obj;
        return Intrinsics.areEqual(this.LIZ, c912470ZkA.LIZ) && Intrinsics.areEqual(this.LIZIZ, c912470ZkA.LIZIZ) && this.LIZJ == c912470ZkA.LIZJ && Intrinsics.areEqual(this.LIZLLL, c912470ZkA.LIZLLL) && Intrinsics.areEqual(this.LJ, c912470ZkA.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31;
        String str = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PitayaModelInfo(name=");
        sb.append(this.LIZ);
        sb.append(", version=");
        sb.append(this.LIZIZ);
        sb.append(", engineType=");
        sb.append(this.LIZJ);
        sb.append(", modelGroup=");
        sb.append(this.LIZLLL);
        sb.append(", originModelPath=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C912470ZkA(String name, String version, int i, String str, String str2) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(version, "version");
        this.LIZ = name;
        this.LIZIZ = version;
        this.LIZJ = i;
        this.LIZLLL = str;
        this.LJ = str2;
    }
}
