package X;

import com.ss.android.ugc.aweme.commercialize.ab.AdPageOpenFailSettings;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0qie, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1565010qie {
    public C1554520qRj LIZ;
    public final RunnableC1565030qig LIZIZ = new Runnable() { // from class: X.0qig
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            C1565010qie c1565010qie = this.a;
            c1565010qie.getClass();
            if (((Boolean) AdPageOpenFailSettings.LIZ.getValue()).booleanValue() && c1565010qie.LJFF) {
                c1565010qie.LJFF = false;
                C1554520qRj c1554520qRj = c1565010qie.LIZ;
                if (c1554520qRj != null) {
                    C19818112Zc c19818112ZcLIZ = AdLogService.LJI().LIZ("draw_ad", "ad_page_open_fail", String.valueOf(c1554520qRj.LIZ.LIZIZ), c1554520qRj.LIZ.LIZJ, null, null);
                    c19818112ZcLIZ.LIZJ(c1565010qie.LJ, "handler_name");
                    c19818112ZcLIZ.LJIIIZ();
                }
            }
        }
    };
    public long LIZJ;
    public long LIZLLL;
    public String LJ;
    public boolean LJFF;
}
