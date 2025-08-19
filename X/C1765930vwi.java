package X;

import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vwi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1765930vwi extends AbstractC1765940vwj {
    public final Bitmap LIZ;
    public final boolean LIZIZ = false;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1765930vwi)) {
            return false;
        }
        C1765930vwi c1765930vwi = (C1765930vwi) obj;
        return Intrinsics.areEqual(this.LIZ, c1765930vwi.LIZ) && this.LIZIZ == c1765930vwi.LIZIZ;
    }

    public final int hashCode() {
        Bitmap bitmap = this.LIZ;
        return ((bitmap == null ? 0 : bitmap.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SingleShootResult(bitmap=");
        sb.append(this.LIZ);
        sb.append(", isTakePictureMode=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1765930vwi(Bitmap bitmap) {
        this.LIZ = bitmap;
    }
}
