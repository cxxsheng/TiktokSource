package X;

import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AxH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C283600AxH {
    public final Bitmap LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C283600AxH) && Intrinsics.areEqual(this.LIZ, ((C283600AxH) obj).LIZ);
    }

    public final int hashCode() {
        Bitmap bitmap = this.LIZ;
        if (bitmap == null) {
            return 0;
        }
        return bitmap.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EPBitmapThumbResult(bitmap=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C283600AxH(Bitmap bitmap) {
        this.LIZ = bitmap;
    }
}
