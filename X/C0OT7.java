package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OT7, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OT7 {
    public final String LIZ;
    public final String LIZIZ;
    public final transient C0OP6 LIZJ;
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0OT7)) {
            return false;
        }
        C0OT7 c0ot7 = (C0OT7) obj;
        return Intrinsics.areEqual(this.LIZ, c0ot7.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0ot7.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0ot7.LIZJ) && this.LIZLLL == c0ot7.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return ((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProductShowParamModel(roomId=");
        sb.append(this.LIZ);
        sb.append(", roomUniqueKey=");
        sb.append(this.LIZIZ);
        sb.append(", promotion=");
        sb.append(this.LIZJ);
        sb.append(", showArea=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0OT7(String str, String str2, C0OP6 promotion, int i) {
        Intrinsics.checkNotNullParameter(promotion, "promotion");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = promotion;
        this.LIZLLL = i;
    }
}
