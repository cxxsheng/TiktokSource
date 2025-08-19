package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eh3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1102740eh3 {
    public final boolean LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1102740eh3)) {
            return false;
        }
        C1102740eh3 c1102740eh3 = (C1102740eh3) obj;
        return this.LIZ == c1102740eh3.LIZ && Intrinsics.areEqual(this.LIZIZ, c1102740eh3.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1102740eh3.LIZJ) && this.LIZLLL == c1102740eh3.LIZLLL;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        return ((((i + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ.hashCode()) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayerStatus(playing=");
        sb.append(this.LIZ);
        sb.append(", videoId=");
        sb.append(this.LIZIZ);
        sb.append(", status=");
        sb.append(this.LIZJ);
        sb.append(", isFromResume=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    static {
        new Object() { // from class: X.0eh4
        };
    }

    public C1102740eh3(boolean z, String str, String status, boolean z2, int i) {
        status = (i & 4) != 0 ? "others" : status;
        z2 = (i & 8) != 0 ? false : z2;
        Intrinsics.checkNotNullParameter(status, "status");
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = status;
        this.LIZLLL = z2;
    }
}
