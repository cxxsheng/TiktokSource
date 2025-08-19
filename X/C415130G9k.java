package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G9k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C415130G9k {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C415130G9k)) {
            return false;
        }
        C415130G9k c415130G9k = (C415130G9k) obj;
        return Intrinsics.areEqual(this.LIZ, c415130G9k.LIZ) && this.LIZIZ == c415130G9k.LIZIZ && this.LIZJ == c415130G9k.LIZJ && Intrinsics.areEqual(this.LIZLLL, c415130G9k.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        String str2 = this.LIZLLL;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TaskError(domain=");
        sb.append(this.LIZ);
        sb.append(", code=");
        sb.append(this.LIZIZ);
        sb.append(", subCode=");
        sb.append(this.LIZJ);
        sb.append(", summary=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C415130G9k(String str, int i, int i2, String str2) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = str2;
    }
}
