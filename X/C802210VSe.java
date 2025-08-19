package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VSe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C802210VSe {
    public final boolean LIZ;
    public final String LIZIZ;

    public C802210VSe() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C802210VSe)) {
            return false;
        }
        C802210VSe c802210VSe = (C802210VSe) obj;
        return this.LIZ == c802210VSe.LIZ && Intrinsics.areEqual(this.LIZIZ, c802210VSe.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AppBindResult(isSuccess=");
        sb.append(this.LIZ);
        sb.append(", errorCause=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C802210VSe(boolean z, String str) {
        this.LIZ = z;
        this.LIZIZ = str;
    }
}
