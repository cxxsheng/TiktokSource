package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0WLB, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WLB {
    public int LIZ = -1;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DetectRecord{status=");
        sb.append(this.LIZ);
        sb.append(", ts=");
        sb.append(this.LIZIZ);
        sb.append(", ptyTime=");
        sb.append(this.LIZJ);
        sb.append(", dataConvertTime=");
        sb.append(this.LIZLLL);
        sb.append(", image_width=");
        sb.append(this.LJ);
        sb.append(", image_height=");
        sb.append(this.LJFF);
        sb.append(", image_size=");
        sb.append(this.LJI);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
