package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S0X, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S0X {
    public final CharSequence LIZ;
    public final CharSequence LIZIZ;
    public final boolean LIZJ;
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0S0X)) {
            return false;
        }
        C0S0X c0s0x = (C0S0X) obj;
        return Intrinsics.areEqual(this.LIZ, c0s0x.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0s0x.LIZIZ) && this.LIZJ == c0s0x.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0s0x.LIZLLL);
    }

    public final int hashCode() {
        CharSequence charSequence = this.LIZ;
        int iHashCode = (charSequence == null ? 0 : charSequence.hashCode()) * 31;
        CharSequence charSequence2 = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        Integer num = this.LIZLLL;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DuxPromptHeader(title=");
        sb.append((Object) this.LIZ);
        sb.append(", subTitle=");
        sb.append((Object) this.LIZIZ);
        sb.append(", subTitleClickable=");
        sb.append(this.LIZJ);
        sb.append(", iconRes=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C0S0X(CharSequence charSequence, CharSequence charSequence2, int i) {
        this(charSequence, (i & 2) != 0 ? null : charSequence2, false, null);
    }

    public C0S0X(CharSequence charSequence, CharSequence charSequence2, boolean z, Integer num) {
        this.LIZ = charSequence;
        this.LIZIZ = charSequence2;
        this.LIZJ = z;
        this.LIZLLL = num;
    }
}
