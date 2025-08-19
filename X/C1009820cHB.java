package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cHB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1009820cHB {
    public final boolean LIZ;
    public final int LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1009820cHB)) {
            return false;
        }
        C1009820cHB c1009820cHB = (C1009820cHB) obj;
        return this.LIZ == c1009820cHB.LIZ && this.LIZIZ == c1009820cHB.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1009820cHB.LIZJ);
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DataChangeStruct(isLoadMore=");
        sb.append(this.LIZ);
        sb.append(", dataSize=");
        sb.append(this.LIZIZ);
        sb.append(", bizData=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1009820cHB(boolean z, int i, String str) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = str;
    }
}
