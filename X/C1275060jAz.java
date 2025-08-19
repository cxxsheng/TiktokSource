package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0jAz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1275060jAz {
    public int LIZ;
    public int LIZIZ;
    public String LJFF;
    public boolean LJIIIIZZ;
    public long LJIIIZ;
    public int LJIIJ;
    public String LIZJ = "";
    public String LIZLLL = "";
    public String LJ = "";
    public String LJI = "";
    public String LJII = "";
    public String LJIIJJI = "";
    public int LJIIL = -1;
    public int LJIILIIL = -1;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("type = ");
        sb.append(this.LIZJ);
        sb.append(" sub_type = ");
        sb.append(this.LIZLLL);
        sb.append(" parseKey = ");
        sb.append(this.LJ);
        sb.append("preID = ");
        sb.append(this.LJIIL);
        sb.append(" curID = ");
        sb.append(this.LJIILIIL);
        sb.append("  duration = ");
        sb.append(this.LIZIZ);
        sb.append("  length = ");
        sb.append(this.LIZ);
        sb.append("  thread name = ");
        sb.append(this.LJI);
        sb.append(' ');
        return StringBuilderCache.release(sb);
    }
}
