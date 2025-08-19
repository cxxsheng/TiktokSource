package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UTf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C777000UTf {
    public final int LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C777000UTf)) {
            return false;
        }
        C777000UTf c777000UTf = (C777000UTf) obj;
        return this.LIZ == c777000UTf.LIZ && Intrinsics.areEqual(this.LIZIZ, c777000UTf.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Result(code=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C777000UTf(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
