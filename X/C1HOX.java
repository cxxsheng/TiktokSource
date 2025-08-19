package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1HOX, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HOX {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI = true;
    public boolean LJII;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameStickerUIParams(topMargin=");
        sb.append(this.LIZ);
        sb.append(", height=");
        sb.append(this.LIZJ);
        sb.append(", firstFrame=");
        sb.append(this.LJ);
        sb.append(", hasStickerView=");
        sb.append(this.LJFF);
        sb.append(", stickerViewVisible=");
        sb.append(this.LJI);
        sb.append(", layouted=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
