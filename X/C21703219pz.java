package X;

import com.bytedance.lynx.webview.internal.EventStatistics;
import java.util.HashMap;

/* renamed from: X.19pz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21703219pz {
    public static final C21703219pz LJ = new C21703219pz();
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public boolean LIZLLL = true;

    public final synchronized void LIZ() {
        if (this.LIZ != 0 || this.LIZIZ != 0 || this.LIZJ != 0 || this.LIZLLL) {
            HashMap map = new HashMap();
            map.put("loadUrl", Integer.valueOf(this.LIZ));
            map.put("onPageStarted", Integer.valueOf(this.LIZIZ));
            map.put("onPageFinished", Integer.valueOf(this.LIZJ));
            EventStatistics.LIZLLL("ttwebview_pv", map, new HashMap());
            this.LIZ = 0;
            this.LIZIZ = 0;
            this.LIZJ = 0;
            this.LIZLLL = false;
        }
    }
}
