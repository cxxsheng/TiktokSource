package X;

import android.net.Uri;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.1ETm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2286111ETm {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public Integer LJ;
    public Integer LJFF;
    public Long LJI;
    public Integer LJII;
    public final List<String> LJIIIIZZ = new ArrayList();
    public final Map<String, Object> LJIIIZ = new LinkedHashMap();
    public final List<C2281081EAd> LJIIJ = new ArrayList();

    public final void LIZIZ() {
        String queryParameter = Uri.parse("").getQueryParameter("channel");
        C1532150pre c1532150pre = C1532150pre.LJ;
        c1532150pre.getClass();
        this.LJI = GeckoUtils.getLatestChannelVersion("offlineX", c1532150pre.LIZ(), queryParameter);
        this.LIZLLL = "";
    }

    public final void LIZ() {
        if (this.LIZIZ != null && this.LIZJ != null && this.LIZLLL != null && this.LJ != null && this.LJFF != null && this.LJII != null) {
            Iterator it = ((ArrayList) this.LJIIJ).iterator();
            while (it.hasNext()) {
                C2286091ETk c2286091ETk = new C2286091ETk((C2281081EAd) it.next());
                c2286091ETk.LJ.LJI(this.LIZIZ);
                c2286091ETk.LJ.LJII(this.LIZJ);
                c2286091ETk.LJ.LJIIIIZZ(this.LJ);
                c2286091ETk.LJ.LIZJ(String.valueOf(this.LJI));
                c2286091ETk.LJ.LIZLLL(this.LJFF);
                c2286091ETk.LJ.LJ(this.LJII);
                c2286091ETk.LJ.LJFF(this.LIZLLL);
                c2286091ETk.LJ.LJIIIZ(this.LJIIIIZZ);
                c2286091ETk.LJ.LIZIZ(this.LJIIIZ);
                C1185030gpm.LIZIZ(c2286091ETk);
            }
            ((ArrayList) this.LJIIJ).clear();
        }
    }
}
