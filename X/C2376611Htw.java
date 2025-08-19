package X;

import android.text.TextUtils;
import com.bytedance.keva.Keva;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.exit.Summary;

/* renamed from: X.1Htw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2376611Htw {
    public final int[] LIZLLL;
    public int LJ = -1;
    public final C2376621Htx LIZJ = new C2376621Htx();
    public final C2376631Hty[] LJFF = new C2376631Hty[15];
    public final Gson LIZIZ = new Gson();
    public final Keva LIZ = Keva.getRepo("exit_reason_repo");

    public final Summary LIZ() {
        Summary summary;
        int i = this.LIZ.getInt("last_pid", 0);
        if (i == 0) {
            return null;
        }
        String string = this.LIZ.getString("last_data", "");
        if (TextUtils.isEmpty(string) || (summary = (Summary) GsonProtectorUtils.fromJson(this.LIZIZ, string, Summary.class)) == null || summary.pid != i) {
            return null;
        }
        return summary;
    }

    public final void LIZIZ() {
        int i = 0;
        this.LIZ.storeInt("last_pid", 0);
        this.LIZ.storeString("last_data", "");
        C2376621Htx c2376621Htx = this.LIZJ;
        c2376621Htx.LIZLLL = c2376621Htx.LJI;
        c2376621Htx.LJ = c2376621Htx.LJII;
        c2376621Htx.LJFF = c2376621Htx.LJIIIIZZ;
        c2376621Htx.LJI = System.currentTimeMillis();
        c2376621Htx.LJII = 0L;
        c2376621Htx.LJIIIIZZ = 0L;
        c2376621Htx.LJIIJJI = 0;
        c2376621Htx.LJIIL = 0.0f;
        c2376621Htx.LJIILIIL = 0;
        c2376621Htx.LJIILJJIL = 0.0f;
        this.LJ = 0;
        do {
            this.LJFF[i] = null;
            i++;
        } while (i < 15);
    }

    public C2376611Htw(int[] iArr) {
        this.LIZLLL = iArr;
    }
}
