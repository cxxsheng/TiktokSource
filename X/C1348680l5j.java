package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l5j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1348680l5j {
    public final int LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1348680l5j)) {
            return false;
        }
        C1348680l5j c1348680l5j = (C1348680l5j) obj;
        return this.LIZ == c1348680l5j.LIZ && Intrinsics.areEqual(this.LIZIZ, c1348680l5j.LIZIZ) && this.LIZJ == c1348680l5j.LIZJ && this.LIZLLL == c1348680l5j.LIZLLL && this.LJ == c1348680l5j.LJ;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return ((((((i + (str == null ? 0 : str.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PadKeyEvent(keyCode=");
        sb.append(this.LIZ);
        sb.append(", aid=");
        sb.append(this.LIZIZ);
        sb.append(", isDoubleClick=");
        sb.append(this.LIZJ);
        sb.append(", isLongPressStart=");
        sb.append(this.LIZLLL);
        sb.append(", isLongPressEnd=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1348680l5j() {
        this(null, false, false, false, 0);
    }

    public C1348680l5j(String str, boolean z, boolean z2, boolean z3, int i) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = z3;
    }
}
