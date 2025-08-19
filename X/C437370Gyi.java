package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gyi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C437370Gyi {
    public final String LIZ;
    public final long LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final Object LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C437370Gyi)) {
            return false;
        }
        C437370Gyi c437370Gyi = (C437370Gyi) obj;
        return Intrinsics.areEqual(this.LIZ, c437370Gyi.LIZ) && this.LIZIZ == c437370Gyi.LIZIZ && this.LIZJ == c437370Gyi.LIZJ && this.LIZLLL == c437370Gyi.LIZLLL && Intrinsics.areEqual(this.LJ, c437370Gyi.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str != null ? str.hashCode() : 0;
        long j = this.LIZIZ;
        int i = ((((((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        Object obj = this.LJ;
        return i + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(',');
        sb.append(this.LIZIZ);
        sb.append(',');
        sb.append(this.LIZLLL);
        sb.append('\n');
        sb.append(this.LJ);
        return StringBuilderCache.release(sb);
    }

    public C437370Gyi(int i, int i2, long j, String identifier, Object content) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(content, "content");
        this.LIZ = identifier;
        this.LIZIZ = j;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = content;
    }
}
