package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oFn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1470240oFn {
    public static final /* synthetic */ int LJ = 0;
    public final int LIZ;
    public final String LIZIZ;
    public final Function0<Unit> LIZJ;
    public final Function0<Unit> LIZLLL;

    public C1470240oFn() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1470240oFn)) {
            return false;
        }
        C1470240oFn c1470240oFn = (C1470240oFn) obj;
        return this.LIZ == c1470240oFn.LIZ && Intrinsics.areEqual(this.LIZIZ, c1470240oFn.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1470240oFn.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1470240oFn.LIZLLL);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        Function0<Unit> function0 = this.LIZJ;
        int iHashCode2 = (iHashCode + (function0 == null ? 0 : function0.hashCode())) * 31;
        Function0<Unit> function02 = this.LIZLLL;
        return iHashCode2 + (function02 != null ? function02.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiniAppToolbarAnimConfig(animType=");
        sb.append(this.LIZ);
        sb.append(", animUrl=");
        sb.append(this.LIZIZ);
        sb.append(", onAnimStart=");
        sb.append(this.LIZJ);
        sb.append(", onAnimEnd=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1470240oFn(int i, String str, Function0 function0) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = null;
        this.LIZLLL = function0;
    }
}
