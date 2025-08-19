package X;

import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LVO, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LVO {
    public int LIZ = 1;
    public Bitmap LIZIZ = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0LVO)) {
            return false;
        }
        C0LVO c0lvo = (C0LVO) obj;
        return this.LIZ == c0lvo.LIZ && Intrinsics.areEqual(this.LIZIZ, c0lvo.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Bitmap bitmap = this.LIZIZ;
        return i + (bitmap == null ? 0 : bitmap.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BitmapCache(referenceCount=");
        sb.append(this.LIZ);
        sb.append(", bitmap=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
