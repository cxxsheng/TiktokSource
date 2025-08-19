package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11j4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19621911j4 implements InterfaceC19675511ri {
    public final Context LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19621911j4)) {
            return false;
        }
        C19621911j4 c19621911j4 = (C19621911j4) obj;
        return Intrinsics.areEqual(this.LIZ, c19621911j4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19621911j4.LIZIZ) && this.LIZJ == c19621911j4.LIZJ && this.LIZLLL == c19621911j4.LIZLLL;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    @Override // X.InterfaceC19675511ri
    public final boolean isGlobal() {
        return true;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BetaApplySignUpClickIntent(ctx=");
        sb.append(this.LIZ);
        sb.append(", applyUrl=");
        sb.append(this.LIZIZ);
        sb.append(", supportPlatform=");
        sb.append(this.LIZJ);
        sb.append(", isApplied=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19621911j4(Context ctx, String str, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.LIZ = ctx;
        this.LIZIZ = str;
        this.LIZJ = z;
        this.LIZLLL = z2;
    }
}
