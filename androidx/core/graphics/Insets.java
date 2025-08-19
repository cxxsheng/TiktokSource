package androidx.core.graphics;

import X.C1INM;
import android.graphics.Rect;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes49.dex */
public final class Insets {
    public static final Insets LIZ = new Insets(0, 0, 0, 0);
    public final int bottom;
    public final int left;
    public final int right;
    public final int top;

    public final android.graphics.Insets LIZLLL() {
        return C1INM.LIZ(this.left, this.top, this.right, this.bottom);
    }

    public final int hashCode() {
        return (((((this.left * 31) + this.top) * 31) + this.right) * 31) + this.bottom;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Insets{left=");
        sb.append(this.left);
        sb.append(", top=");
        sb.append(this.top);
        sb.append(", right=");
        sb.append(this.right);
        sb.append(", bottom=");
        sb.append(this.bottom);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public static Insets LIZJ(android.graphics.Insets insets) {
        return LIZIZ(insets.left, insets.top, insets.right, insets.bottom);
    }

    public static Insets of(Rect rect) {
        return LIZIZ(rect.left, rect.top, rect.right, rect.bottom);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Insets.class != obj.getClass()) {
            return false;
        }
        Insets insets = (Insets) obj;
        if (this.bottom == insets.bottom && this.left == insets.left && this.right == insets.right && this.top == insets.top) {
            return true;
        }
        return false;
    }

    public static Insets LIZ(Insets insets, Insets insets2) {
        return LIZIZ(Math.max(insets.left, insets2.left), Math.max(insets.top, insets2.top), Math.max(insets.right, insets2.right), Math.max(insets.bottom, insets2.bottom));
    }

    public Insets(int i, int i2, int i3, int i4) {
        this.left = i;
        this.top = i2;
        this.right = i3;
        this.bottom = i4;
    }

    public static Insets LIZIZ(int i, int i2, int i3, int i4) {
        if (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return LIZ;
        }
        return new Insets(i, i2, i3, i4);
    }
}
