package X;

import android.graphics.drawable.Drawable;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b4L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963420b4L {
    public final Drawable LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C963420b4L) && Intrinsics.areEqual(this.LIZ, ((C963420b4L) obj).LIZ);
    }

    public final int hashCode() {
        Drawable drawable = this.LIZ;
        if (drawable == null) {
            return 0;
        }
        return drawable.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EdgePropertyContainer(multiColumnIconDrawable=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C963420b4L(Drawable drawable) {
        this.LIZ = drawable;
    }
}
