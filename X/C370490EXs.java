package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EXs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C370490EXs {
    public final boolean LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C370490EXs)) {
            return false;
        }
        C370490EXs c370490EXs = (C370490EXs) obj;
        return this.LIZ == c370490EXs.LIZ && Intrinsics.areEqual(this.LIZIZ, c370490EXs.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RequestResult(isSuc=");
        sb.append(this.LIZ);
        sb.append(", reason=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C370490EXs() {
        this(true, null);
    }

    public C370490EXs(boolean z, String str) {
        this.LIZ = z;
        this.LIZIZ = str;
    }
}
