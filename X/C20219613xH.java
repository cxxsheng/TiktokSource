package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13xH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20219613xH {
    public static final C20219613xH LIZJ = new C20219613xH(false, null);
    public final boolean LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20219613xH)) {
            return false;
        }
        C20219613xH c20219613xH = (C20219613xH) obj;
        return this.LIZ == c20219613xH.LIZ && Intrinsics.areEqual(this.LIZIZ, c20219613xH.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterResult(filtered=");
        sb.append(this.LIZ);
        sb.append(", reason=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20219613xH(boolean z, String str) {
        this.LIZ = z;
        this.LIZIZ = str;
    }
}
