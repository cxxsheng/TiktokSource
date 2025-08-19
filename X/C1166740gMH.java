package X;

import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gMH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1166740gMH {
    public String LIZ;
    public final long LIZIZ;
    public final Bitmap LIZJ;
    public final Integer LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    public C1166740gMH() {
        this((String) null, 0L, (Integer) (0 == true ? 1 : 0), 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1166740gMH)) {
            return false;
        }
        C1166740gMH c1166740gMH = (C1166740gMH) obj;
        return Intrinsics.areEqual(this.LIZ, c1166740gMH.LIZ) && this.LIZIZ == c1166740gMH.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1166740gMH.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1166740gMH.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        long j = this.LIZIZ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        Bitmap bitmap = this.LIZJ;
        int iHashCode2 = (i + (bitmap == null ? 0 : bitmap.hashCode())) * 31;
        Integer num = this.LIZLLL;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageData(path=");
        sb.append(this.LIZ);
        sb.append(", date=");
        sb.append(this.LIZIZ);
        sb.append(", bitmap=");
        sb.append(this.LIZJ);
        sb.append(", rotateDegree=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1166740gMH(String path, long j, Bitmap bitmap, Integer num) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.LIZ = path;
        this.LIZIZ = j;
        this.LIZJ = bitmap;
        this.LIZLLL = num;
    }

    public /* synthetic */ C1166740gMH(String str, long j, Integer num, int i) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? 0L : j, (Bitmap) null, (i & 8) != 0 ? null : num);
    }
}
