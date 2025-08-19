package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T1y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C744430T1y {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C744430T1y)) {
            return false;
        }
        C744430T1y c744430T1y = (C744430T1y) obj;
        return Intrinsics.areEqual(this.LIZ, c744430T1y.LIZ) && this.LIZIZ == c744430T1y.LIZIZ && this.LIZJ == c744430T1y.LIZJ && this.LIZLLL == c744430T1y.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextMemoryData(menType=");
        sb.append(this.LIZ);
        sb.append(", memMode=");
        sb.append(this.LIZIZ);
        sb.append(", memColor=");
        sb.append(this.LIZJ);
        sb.append(", memAlign=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C744430T1y(String str, int i, int i2, int i3) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
    }
}
