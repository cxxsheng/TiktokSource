package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OSa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C623810OSa {
    public final String LIZ;
    public final String LIZIZ;
    public final transient C0OP6 LIZJ;
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C623810OSa)) {
            return false;
        }
        C623810OSa c623810OSa = (C623810OSa) obj;
        return Intrinsics.areEqual(this.LIZ, c623810OSa.LIZ) && Intrinsics.areEqual(this.LIZIZ, c623810OSa.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c623810OSa.LIZJ) && this.LIZLLL == c623810OSa.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return ((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProductClickParamModel(roomId=");
        sb.append(this.LIZ);
        sb.append(", roomUniqueKey=");
        sb.append(this.LIZIZ);
        sb.append(", promotion=");
        sb.append(this.LIZJ);
        sb.append(", productClickType=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C623810OSa(String str, String str2, C0OP6 promotion, int i) {
        Intrinsics.checkNotNullParameter(promotion, "promotion");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = promotion;
        this.LIZLLL = i;
    }
}
