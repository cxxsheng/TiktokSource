package X;

import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Zas, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C906710Zas {
    public final Rect LIZ = new Rect(0, 0, 0, 0);
    public final Rect LIZIZ = new Rect(0, 0, 0, 0);
    public final Point LIZJ = new Point(0, 0);
    public final PointF LIZLLL = new PointF(0.0f, 0.0f);
    public int LJ = 1;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Location(onScreenRect=");
        sb.append(this.LIZ.toShortString());
        sb.append(", onParentRect=");
        sb.append(this.LIZIZ.toShortString());
        sb.append(", translation=");
        sb.append(this.LIZJ);
        sb.append(", scale=");
        sb.append(this.LIZLLL);
        sb.append(", orientation=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
