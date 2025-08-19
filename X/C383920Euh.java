package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Euh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C383920Euh {
    public final boolean LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C383920Euh)) {
            return false;
        }
        C383920Euh c383920Euh = (C383920Euh) obj;
        return this.LIZ == c383920Euh.LIZ && Intrinsics.areEqual(this.LIZIZ, c383920Euh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c383920Euh.LIZJ);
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
        sb.append("CheckResult(valid=");
        sb.append(this.LIZ);
        sb.append(", awemeId=");
        sb.append(this.LIZIZ);
        sb.append(", uid=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C383920Euh() {
        this(false, null, null);
    }

    public C383920Euh(boolean z, String str, String str2) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
