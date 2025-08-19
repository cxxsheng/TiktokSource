package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xkw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C861990Xkw {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C861990Xkw)) {
            return false;
        }
        C861990Xkw c861990Xkw = (C861990Xkw) obj;
        return Intrinsics.areEqual(this.LIZ, c861990Xkw.LIZ) && this.LIZIZ == c861990Xkw.LIZIZ && Intrinsics.areEqual(this.LIZJ, c861990Xkw.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c861990Xkw.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31;
        Integer num = this.LIZLLL;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenXiGuaParams(searchKeyWord=");
        sb.append(this.LIZ);
        sb.append(", clickMethod=");
        sb.append(this.LIZIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZJ);
        sb.append(", rank=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C861990Xkw(String searchKeyWord, int i, Integer num) {
        Intrinsics.checkNotNullParameter(searchKeyWord, "searchKeyWord");
        this.LIZ = searchKeyWord;
        this.LIZIZ = i;
        this.LIZJ = "general_search";
        this.LIZLLL = num;
    }
}
