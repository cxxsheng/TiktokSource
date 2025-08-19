package X;

import com.bytedance.lynx.hybrid.resource.config.TaskConfig;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0qdr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1562040qdr extends TaskConfig {
    public List<String> LJIJI;
    public int LJIJJ;
    public boolean LJIJJLI;
    public int LJIL;
    public boolean LJJ;
    public int LJJI;

    public C1562040qdr() {
        this("");
    }

    @Override // com.bytedance.lynx.hybrid.resource.config.TaskConfig
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(super.toString());
        sb.append("\n [fallbackDomains=");
        sb.append(this.LJIJI);
        sb.append(",shuffle = ");
        sb.append(this.LJIJJ);
        sb.append(",cdnNoCache=");
        sb.append(this.LJIJJLI);
        sb.append("，maxAttempt=");
        sb.append(this.LJIL);
        sb.append("，isRemote=");
        sb.append(this.LJJ);
        sb.append(",useInteraction = ");
        sb.append(this.LJJI);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public C1562040qdr(String str) {
        super(str);
        this.LJIJI = new ArrayList();
    }

    public final TaskConfig LIZ(TaskConfig taskConfig) {
        if (taskConfig instanceof C1562040qdr) {
            C1562040qdr c1562040qdr = (C1562040qdr) taskConfig;
            this.LJIJI = c1562040qdr.LJIJI;
            this.LJIJJ = c1562040qdr.LJIJJ;
            this.LJIJJLI = c1562040qdr.LJIJJLI;
            this.LJIL = c1562040qdr.LJIL;
            this.LJJI = c1562040qdr.LJJI;
        }
        this.LIZ = taskConfig.LIZ;
        this.LIZJ = taskConfig.LIZJ;
        this.LIZLLL = taskConfig.LIZLLL;
        this.LJ = taskConfig.LJ;
        this.LJFF = taskConfig.LJFF;
        this.LJI = taskConfig.LJI;
        this.LJII = taskConfig.LJII;
        this.LJIIIIZZ = taskConfig.LJIIIIZZ;
        this.LJIIJ = taskConfig.LJIIJ;
        this.LJIIJJI = taskConfig.LJIIJJI;
        this.LJIIL = taskConfig.LJIIL;
        this.LJIILJJIL = taskConfig.LJIILJJIL;
        this.LJIILL = taskConfig.LJIILL;
        this.LJIILIIL = taskConfig.LJIILIIL;
        return this;
    }
}
