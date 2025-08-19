package X;

import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0al8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C951510al8 {
    public final Bitmap LIZ;
    public final Bitmap LIZIZ;
    public final Bitmap LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C951510al8)) {
            return false;
        }
        C951510al8 c951510al8 = (C951510al8) obj;
        return Intrinsics.areEqual(this.LIZ, c951510al8.LIZ) && Intrinsics.areEqual(this.LIZIZ, c951510al8.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c951510al8.LIZJ);
    }

    public final int hashCode() {
        Bitmap bitmap = this.LIZ;
        int iHashCode = (bitmap == null ? 0 : bitmap.hashCode()) * 31;
        Bitmap bitmap2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bitmap2 == null ? 0 : bitmap2.hashCode())) * 31;
        Bitmap bitmap3 = this.LIZJ;
        return iHashCode2 + (bitmap3 != null ? bitmap3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageBitmapStore(photo=");
        sb.append(this.LIZ);
        sb.append(", avatar=");
        sb.append(this.LIZIZ);
        sb.append(", qrCode=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C951510al8(Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3) {
        this.LIZ = bitmap;
        this.LIZIZ = bitmap2;
        this.LIZJ = bitmap3;
    }
}
