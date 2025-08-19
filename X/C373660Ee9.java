package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ee9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C373660Ee9 {
    public final int LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final CharSequence LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C373660Ee9)) {
            return false;
        }
        C373660Ee9 c373660Ee9 = (C373660Ee9) obj;
        return this.LIZ == c373660Ee9.LIZ && Intrinsics.areEqual(this.LIZIZ, c373660Ee9.LIZIZ) && this.LIZJ == c373660Ee9.LIZJ && Intrinsics.areEqual(this.LIZLLL, c373660Ee9.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        CharSequence charSequence = this.LIZLLL;
        return iHashCode + (charSequence == null ? 0 : charSequence.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InterceptorResponse(barType=");
        sb.append(this.LIZ);
        sb.append(", barId=");
        sb.append(this.LIZIZ);
        sb.append(", available=");
        sb.append(this.LIZJ);
        sb.append(", barText=");
        sb.append((Object) this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C373660Ee9(CharSequence charSequence, String barId, int i, boolean z) {
        Intrinsics.checkNotNullParameter(barId, "barId");
        this.LIZ = i;
        this.LIZIZ = barId;
        this.LIZJ = z;
        this.LIZLLL = charSequence;
    }
}
