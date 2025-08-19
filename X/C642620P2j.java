package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0P2j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C642620P2j {
    public double LIZ;
    public double LIZIZ;
    public double LIZJ = 1.0d;
    public double LIZLLL = 1.0d;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CropRegion(locationX=");
        sb.append(this.LIZ);
        sb.append(", locationY=");
        sb.append(this.LIZIZ);
        sb.append(", widthProportion=");
        sb.append(this.LIZJ);
        sb.append(", heightProportion=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
