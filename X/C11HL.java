package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11HL, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11HL {
    public final boolean LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11HL)) {
            return false;
        }
        C11HL c11hl = (C11HL) obj;
        return this.LIZ == c11hl.LIZ && Intrinsics.areEqual(this.LIZIZ, c11hl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c11hl.LIZJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DecodeResult(success=");
        sb.append(this.LIZ);
        sb.append(", result=");
        sb.append(this.LIZIZ);
        sb.append(", error=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C11HL(String str) {
        this(false, null, str);
    }

    public C11HL(boolean z, String str, String str2) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
