package X;

import android.graphics.drawable.Drawable;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b4J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963400b4J {
    public Drawable LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C963400b4J) && Intrinsics.areEqual(this.LIZ, ((C963400b4J) obj).LIZ);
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
        sb.append("EdgePropertyContainer(filterIconDrawable=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C963400b4J(Drawable drawable) {
        this.LIZ = drawable;
    }
}
