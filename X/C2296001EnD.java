package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1EnD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2296001EnD {
    public boolean LIZIZ;
    public float LJI;
    public boolean LIZ = true;
    public int LIZJ = -1513240;
    public int LIZLLL = -6710887;
    public int LJ = 100;
    public int LJFF = 220;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("visible=");
        sb.append(this.LIZ);
        sb.append(",color=");
        sb.append(this.LIZJ);
        sb.append(",alpha=");
        sb.append(this.LJFF);
        sb.append(",thick=");
        sb.append(2.0f);
        return StringBuilderCache.release(sb);
    }

    public final void LIZ(boolean z) {
        this.LIZIZ = z;
        if (z && this.LIZJ == -1513240) {
            this.LIZJ = this.LIZLLL;
            this.LJFF = 255;
        }
    }
}
