package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;

/* renamed from: X.13lB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20144613lB {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final String LJI;
    public final List<String> LJII;
    public final String LJIIIIZZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Extra{flag=");
        sb.append(this.LIZ);
        sb.append(", rawKey='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", key='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append(", from=");
        sb.append(this.LJ);
        sb.append(", to=");
        sb.append(this.LJFF);
        sb.append(", urls=");
        sb.append(this.LJII);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C20144613lB(int i, String str, String str2, String str3, int i2, int i3, String str4, List<String> list, String str5) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = i2;
        this.LJFF = i3;
        this.LJI = str4;
        this.LJII = list;
        this.LJIIIIZZ = str5;
    }
}
