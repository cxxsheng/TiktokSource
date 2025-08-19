package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11H7, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11H7 {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11H7)) {
            return false;
        }
        C11H7 c11h7 = (C11H7) obj;
        return this.LIZ == c11h7.LIZ && this.LIZIZ == c11h7.LIZIZ && this.LIZJ == c11h7.LIZJ && Intrinsics.areEqual(this.LIZLLL, c11h7.LIZLLL) && Intrinsics.areEqual(this.LJ, c11h7.LJ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v2, types: [boolean] */
    public final int hashCode() {
        boolean z = this.LIZ;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        ?? r02 = this.LIZIZ;
        int i2 = r02;
        if (r02 != 0) {
            i2 = 1;
        }
        int i3 = (((i + i2) * 31) + (this.LIZJ ? 1 : 0)) * 31;
        String str = this.LIZLLL;
        int iHashCode = (i3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MannorCommentAreaElement(largeFontMode=");
        sb.append(this.LIZ);
        sb.append(", darkMode=");
        sb.append(this.LIZIZ);
        sb.append(", useCommentStructButtonText=");
        sb.append(this.LIZJ);
        sb.append(", commentAvatar=");
        sb.append((Object) this.LIZLLL);
        sb.append(", commentSourceText=");
        sb.append((Object) this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C11H7() {
        this(null, null, false, false, false);
    }

    public C11H7(String str, String str2, boolean z, boolean z2, boolean z3) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = str;
        this.LJ = str2;
    }
}
