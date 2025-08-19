package X;

import android.graphics.drawable.Drawable;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Umh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C786640Umh {
    public final int LIZ;
    public final Drawable LIZIZ;
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C786640Umh)) {
            return false;
        }
        C786640Umh c786640Umh = (C786640Umh) obj;
        return this.LIZ == c786640Umh.LIZ && Intrinsics.areEqual(this.LIZIZ, c786640Umh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c786640Umh.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Drawable drawable = this.LIZIZ;
        int iHashCode = (i + (drawable == null ? 0 : drawable.hashCode())) * 31;
        Integer num = this.LIZJ;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TipsColors(textColor=");
        sb.append(this.LIZ);
        sb.append(", background=");
        sb.append(this.LIZIZ);
        sb.append(", leftMargin=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C786640Umh(int i, Drawable drawable, Integer num) {
        this.LIZ = i;
        this.LIZIZ = drawable;
        this.LIZJ = num;
    }
}
