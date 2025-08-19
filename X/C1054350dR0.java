package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dR0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1054350dR0 {
    public boolean LIZ;
    public Boolean LIZIZ;
    public String LIZJ;

    public C1054350dR0() {
        this(false, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1054350dR0)) {
            return false;
        }
        C1054350dR0 c1054350dR0 = (C1054350dR0) obj;
        return this.LIZ == c1054350dR0.LIZ && Intrinsics.areEqual(this.LIZIZ, c1054350dR0.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1054350dR0.LIZJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode = (i + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.LIZJ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditBehavior(hasPaste=");
        sb.append(this.LIZ);
        sb.append(", hasModifiedAfterPaste=");
        sb.append(this.LIZIZ);
        sb.append(", content=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1054350dR0(boolean z, int i) {
        this((i & 1) != 0 ? false : z, null, null);
    }

    public C1054350dR0(boolean z, Boolean bool, String str) {
        this.LIZ = z;
        this.LIZIZ = bool;
        this.LIZJ = str;
    }
}
