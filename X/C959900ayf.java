package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ayf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959900ayf {
    public final Integer LIZ;
    public final String LIZIZ;

    public C959900ayf() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C959900ayf)) {
            return false;
        }
        C959900ayf c959900ayf = (C959900ayf) obj;
        return Intrinsics.areEqual(this.LIZ, c959900ayf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c959900ayf.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TickleSetting(allowTickleMe=");
        sb.append(this.LIZ);
        sb.append(", content=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C959900ayf(int i) {
        this(1, "");
    }

    public C959900ayf(Integer num, String str) {
        this.LIZ = num;
        this.LIZIZ = str;
    }
}
