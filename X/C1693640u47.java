package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0u47, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public class C1693640u47 {
    public int LIZ;
    public String LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public String LJ;
    public List<Integer> LJFF = new ArrayList();
    public Boolean LJI;
    public final int LJII;
    public Boolean LJIIIIZZ;
    public Boolean LJIIIZ;
    public Boolean LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public String LJIILIIL;
    public String LJIILJJIL;
    public List<String> LJIILL;
    public String LJIILLIIL;

    public String LIZ() {
        return "";
    }

    public C1693640u47() {
        Boolean bool = Boolean.FALSE;
        this.LJI = bool;
        this.LJII = -1;
        this.LJIIIIZZ = bool;
        this.LJIIIZ = bool;
        this.LJIIJ = bool;
        this.LJIILL = new ArrayList();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("status=");
        sb.append(this.LIZ);
        sb.append(" aid=");
        sb.append(this.LIZIZ);
        sb.append(" videoType=");
        sb.append(this.LIZJ);
        sb.append(" orderType=");
        sb.append(this.LIZLLL);
        sb.append(" containerId=");
        sb.append(this.LJ);
        sb.append(" unlockEpisodes=");
        sb.append(this.LJFF);
        sb.append(" adIndex=");
        sb.append(this.LJII);
        sb.append(" fromRepurchase=");
        sb.append(this.LJIIIIZZ);
        sb.append(" fromRecharge=");
        sb.append(this.LJIIIZ);
        sb.append(" isAutoUnlockOpen=");
        sb.append(this.LJIIJ);
        sb.append(" productId=");
        sb.append(this.LJIIL);
        return StringBuilderCache.release(sb);
    }
}
