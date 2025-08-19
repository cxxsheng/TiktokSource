package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d2x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1039440d2x {
    public final int LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final String LIZLLL = "click_comment";

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1039440d2x)) {
            return false;
        }
        C1039440d2x c1039440d2x = (C1039440d2x) obj;
        return this.LIZ == c1039440d2x.LIZ && this.LIZIZ == c1039440d2x.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1039440d2x.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1039440d2x.LIZLLL);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        String str = this.LIZJ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiCloneFormatDialogParam(clickMethod=");
        sb.append(this.LIZ);
        sb.append(", isClickAvatar=");
        sb.append(this.LIZIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZJ);
        sb.append(", enterMethod=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1039440d2x(int i, boolean z, String str) {
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = str;
    }
}
