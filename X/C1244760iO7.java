package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;

/* renamed from: X.0iO7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1244760iO7 {
    public final boolean LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1244760iO7)) {
            return false;
        }
        C1244760iO7 c1244760iO7 = (C1244760iO7) obj;
        return this.LIZ == c1244760iO7.LIZ && Intrinsics.areEqual(this.LIZIZ, c1244760iO7.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1244760iO7.LIZJ) && this.LIZLLL == c1244760iO7.LIZLLL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    public final int hashCode() {
        boolean z = this.LIZ;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.LIZJ;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{\n            |intercept=");
        sb.append(this.LIZ);
        sb.append(",\n            |message=");
        sb.append(this.LIZIZ);
        sb.append(",\n            |certToken=");
        sb.append(this.LIZJ);
        sb.append(",\n            |code=");
        sb.append(this.LIZLLL);
        sb.append(",\n            |}");
        return StringsKt__IndentKt.trimMargin$default(StringBuilderCache.release(sb), null, 1, null);
    }

    public C1244760iO7(boolean z, String str, String str2, int i) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = i;
    }
}
