package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0zH3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1893860zH3 {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public int LJII;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageCropStatsBean{imageNum=");
        sb.append(this.LIZ);
        sb.append(", imageReNum=");
        sb.append(this.LIZIZ);
        sb.append(", imageSizeTotal=");
        sb.append(this.LIZJ);
        sb.append(", imageResizeTotal=");
        sb.append(this.LIZLLL);
        sb.append(", imageDelayTotal=");
        sb.append(this.LJ);
        sb.append(", imageReDelayTotal=");
        sb.append(this.LJFF);
        sb.append(", imageFailTms=");
        sb.append(this.LJI);
        sb.append(", imageReFailTms=");
        sb.append(this.LJII);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
