package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XIl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C850640XIl {
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C850640XIl)) {
            return false;
        }
        C850640XIl c850640XIl = (C850640XIl) obj;
        return this.LIZ == c850640XIl.LIZ && this.LIZIZ == c850640XIl.LIZIZ && Intrinsics.areEqual(this.LIZJ, c850640XIl.LIZJ);
    }

    public final int hashCode() {
        return (((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start=");
        sb.append(this.LIZ);
        sb.append(",end=");
        sb.append(this.LIZIZ);
        sb.append(",value=");
        sb.append(this.LIZJ);
        return StringBuilderCache.release(sb);
    }

    public C850640XIl(int i, int i2, String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = value;
    }
}
