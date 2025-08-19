package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.module.OperationType;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hQx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1208080hQx<T> {
    public final String LIZ;
    public final OperationType LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final Integer LJ;
    public final Integer LJFF;
    public final Function2<C1208080hQx<T>, T, Unit> LJI;

    public C1208080hQx() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1208080hQx)) {
            return false;
        }
        C1208080hQx c1208080hQx = (C1208080hQx) obj;
        return Intrinsics.areEqual(this.LIZ, c1208080hQx.LIZ) && this.LIZIZ == c1208080hQx.LIZIZ && this.LIZJ == c1208080hQx.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1208080hQx.LIZLLL) && Intrinsics.areEqual(this.LJ, c1208080hQx.LJ) && Intrinsics.areEqual(this.LJFF, c1208080hQx.LJFF) && Intrinsics.areEqual(this.LJI, c1208080hQx.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31;
        String str = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.LJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJFF;
        return ((iHashCode3 + (num2 != null ? num2.hashCode() : 0)) * 31) + this.LJI.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WidgetInfo(title=");
        sb.append(this.LIZ);
        sb.append(", operationType=");
        sb.append(this.LIZIZ);
        sb.append(", imageId=");
        sb.append(this.LIZJ);
        sb.append(", imageUrl=");
        sb.append(this.LIZLLL);
        sb.append(", tintColor=");
        sb.append(this.LJ);
        sb.append(", imageViewId=");
        sb.append(this.LJFF);
        sb.append(", onClick=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1208080hQx(String title, OperationType operationType, int i, String str, Integer num, Integer num2, Function2 onClick, int i2) {
        i = (i2 & 4) != 0 ? -1 : i;
        str = (i2 & 8) != 0 ? null : str;
        num = (i2 & 16) != 0 ? null : num;
        num2 = (i2 & 32) != 0 ? null : num2;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(operationType, "operationType");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.LIZ = title;
        this.LIZIZ = operationType;
        this.LIZJ = i;
        this.LIZLLL = str;
        this.LJ = num;
        this.LJFF = num2;
        this.LJI = onClick;
    }
}
