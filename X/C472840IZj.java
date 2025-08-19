package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.kernel.WebKernelSwitcherLogic;
import java.util.Set;

/* renamed from: X.0IZj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C472840IZj {
    public int LIZ;
    public boolean LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public Set<String> LJI;
    public String LJII;
    public boolean LJIIIIZZ;
    public String LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIL;
    public boolean LIZIZ = true;
    public final int LJIIJJI = (int) WebKernelSwitcherLogic.Companion.getMaxWaitingTime();

    public final String toString() {
        String string;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{ timeoout: ");
        sb.append(this.LIZ);
        sb.append(", isSync: ");
        sb.append(this.LIZIZ);
        sb.append(" dependence: ");
        sb.append(this.LIZLLL);
        sb.append(" maxTotalTryTimes: ");
        sb.append(this.LJ);
        sb.append(" maxTryTimes:");
        sb.append(this.LJFF);
        sb.append(" keyComponent: ");
        sb.append(this.LJII);
        sb.append(" needHotReload: ");
        sb.append(this.LJIIIIZZ);
        sb.append(" components:  ");
        Set<String> set = this.LJI;
        if (set != null) {
            string = set.toString();
        } else {
            string = null;
        }
        sb.append(string);
        sb.append(" }");
        return StringBuilderCache.release(sb);
    }
}
