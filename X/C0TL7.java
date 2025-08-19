package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TL7, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TL7 {
    public final Boolean LIZ;
    public final Boolean LIZIZ;
    public final String LIZJ;
    public final Boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0TL7)) {
            return false;
        }
        C0TL7 c0tl7 = (C0TL7) obj;
        return Intrinsics.areEqual(this.LIZ, c0tl7.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0tl7.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0tl7.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0tl7.LIZLLL);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool3 = this.LIZLLL;
        return iHashCode3 + (bool3 != null ? bool3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CloudCompileMobParams(isEnable=");
        sb.append(this.LIZ);
        sb.append(", ignoreCompile=");
        sb.append(this.LIZIZ);
        sb.append(", compileStage=");
        sb.append(this.LIZJ);
        sb.append(", isSkipSuccess=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0TL7(Boolean bool, Boolean bool2, String str, Boolean bool3) {
        this.LIZ = bool;
        this.LIZIZ = bool2;
        this.LIZJ = str;
        this.LIZLLL = bool3;
    }
}
