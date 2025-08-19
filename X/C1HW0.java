package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HW0, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HW0 {
    public String LIZ;
    public String LIZIZ;
    public long LIZJ;
    public long LIZLLL;

    public C1HW0() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1HW0)) {
            return false;
        }
        C1HW0 c1hw0 = (C1HW0) obj;
        return Intrinsics.areEqual(this.LIZ, c1hw0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1hw0.LIZIZ) && this.LIZJ == c1hw0.LIZJ && this.LIZLLL == c1hw0.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        long j = this.LIZJ;
        int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZLLL;
        return i + ((int) (j2 ^ (j2 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Image(\n            mime=");
        sb.append((Object) this.LIZ);
        sb.append(", semantic=");
        sb.append((Object) this.LIZIZ);
        sb.append(", offset=");
        sb.append(this.LIZJ);
        sb.append(", size=");
        sb.append(this.LIZLLL);
        sb.append("\n            )");
        return StringBuilderCache.release(sb);
    }

    public C1HW0(int i) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = 0L;
        this.LIZLLL = 0L;
    }
}
