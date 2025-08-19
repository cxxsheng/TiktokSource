package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jiU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1295830jiU<DATA> {
    public final int LIZ;
    public final int LIZIZ;
    public final DATA LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1295830jiU)) {
            return false;
        }
        C1295830jiU c1295830jiU = (C1295830jiU) obj;
        return this.LIZ == c1295830jiU.LIZ && this.LIZIZ == c1295830jiU.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1295830jiU.LIZJ);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        DATA data = this.LIZJ;
        return i + (data == null ? 0 : data.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoFrameData(width=");
        sb.append(this.LIZ);
        sb.append(", height=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1295830jiU(int i, int i2, DATA data) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = data;
    }
}
