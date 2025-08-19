package X;

import android.graphics.drawable.Drawable;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.041V, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C041V {
    public final Drawable LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C041V)) {
            return false;
        }
        C041V c041v = (C041V) obj;
        return Intrinsics.areEqual(this.LIZ, c041v.LIZ) && Intrinsics.areEqual(this.LIZIZ, c041v.LIZIZ);
    }

    public final int hashCode() {
        Drawable drawable = this.LIZ;
        int iHashCode = (drawable == null ? 0 : drawable.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IconInfo(iconRes=");
        sb.append(this.LIZ);
        sb.append(", iconDesc=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C041V(Drawable drawable, String str) {
        this.LIZ = drawable;
        this.LIZIZ = str;
    }
}
