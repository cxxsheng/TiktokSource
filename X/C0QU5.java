package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QU5, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QU5 {
    public final Integer LIZ;
    public final String LIZIZ;
    public final List<String> LIZJ;
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0QU5)) {
            return false;
        }
        C0QU5 c0qu5 = (C0QU5) obj;
        return Intrinsics.areEqual(this.LIZ, c0qu5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0qu5.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0qu5.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0qu5.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (((((num == null ? 0 : num.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        Integer num2 = this.LIZLLL;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AlbumSearchEntranceState(visibility=");
        sb.append(this.LIZ);
        sb.append(", hintText=");
        sb.append(this.LIZIZ);
        sb.append(", searchTagResult=");
        sb.append(this.LIZJ);
        sb.append(", searchBtnVisibility=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0QU5(Integer num, String hintText, List<String> searchTagResult, Integer num2) {
        Intrinsics.checkNotNullParameter(hintText, "hintText");
        Intrinsics.checkNotNullParameter(searchTagResult, "searchTagResult");
        this.LIZ = num;
        this.LIZIZ = hintText;
        this.LIZJ = searchTagResult;
        this.LIZLLL = num2;
    }

    public static C0QU5 LIZ(C0QU5 c0qu5, Integer num, String hintText, List searchTagResult, Integer num2, int i) {
        if ((i & 1) != 0) {
            num = c0qu5.LIZ;
        }
        if ((i & 2) != 0) {
            hintText = c0qu5.LIZIZ;
        }
        if ((i & 4) != 0) {
            searchTagResult = c0qu5.LIZJ;
        }
        if ((i & 8) != 0) {
            num2 = c0qu5.LIZLLL;
        }
        c0qu5.getClass();
        Intrinsics.checkNotNullParameter(hintText, "hintText");
        Intrinsics.checkNotNullParameter(searchTagResult, "searchTagResult");
        return new C0QU5(num, hintText, searchTagResult, num2);
    }
}
