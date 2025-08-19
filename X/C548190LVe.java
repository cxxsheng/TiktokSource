package X;

import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LVe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C548190LVe {
    public int LIZ = 1;
    public Bitmap LIZIZ = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C548190LVe)) {
            return false;
        }
        C548190LVe c548190LVe = (C548190LVe) obj;
        return this.LIZ == c548190LVe.LIZ && Intrinsics.areEqual(this.LIZIZ, c548190LVe.LIZIZ);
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
