package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FuM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409190FuM {
    public final int LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C409190FuM)) {
            return false;
        }
        C409190FuM c409190FuM = (C409190FuM) obj;
        return this.LIZ == c409190FuM.LIZ && Intrinsics.areEqual(this.LIZIZ, c409190FuM.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MediaSearchResult(index=");
        sb.append(this.LIZ);
        sb.append(", vid=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C409190FuM(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
