package X;

import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WiZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C835040WiZ {
    public final Bitmap LIZ;
    public final Bitmap LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C835040WiZ)) {
            return false;
        }
        C835040WiZ c835040WiZ = (C835040WiZ) obj;
        return Intrinsics.areEqual(this.LIZ, c835040WiZ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c835040WiZ.LIZIZ);
    }

    public final int hashCode() {
        Bitmap bitmap = this.LIZ;
        int iHashCode = (bitmap == null ? 0 : bitmap.hashCode()) * 31;
        Bitmap bitmap2 = this.LIZIZ;
        return iHashCode + (bitmap2 != null ? bitmap2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageSet(image=");
        sb.append(this.LIZ);
        sb.append(", qrCode=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C835040WiZ(Bitmap bitmap, Bitmap bitmap2) {
        this.LIZ = bitmap;
        this.LIZIZ = bitmap2;
    }
}
