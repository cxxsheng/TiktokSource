package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0url, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1724420url {
    public final boolean LIZ;
    public final CharSequence LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;

    public C1724420url() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1724420url)) {
            return false;
        }
        C1724420url c1724420url = (C1724420url) obj;
        return this.LIZ == c1724420url.LIZ && Intrinsics.areEqual(this.LIZIZ, c1724420url.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1724420url.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1724420url.LIZLLL);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        CharSequence charSequence = this.LIZIZ;
        int iHashCode = (i + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IdentifyGroupState(show=");
        sb.append(this.LIZ);
        sb.append(", text=");
        sb.append((Object) this.LIZIZ);
        sb.append(", color=");
        sb.append(this.LIZJ);
        sb.append(", bgRes=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1724420url(int i) {
        this(false, "", null, null);
    }

    public C1724420url(boolean z, CharSequence charSequence, Integer num, Integer num2) {
        this.LIZ = z;
        this.LIZIZ = charSequence;
        this.LIZJ = num;
        this.LIZLLL = num2;
    }
}
