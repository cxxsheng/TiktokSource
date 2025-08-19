package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commercialize.monitor.AdComponentMonitor;
import org.json.JSONObject;

/* renamed from: X.194R, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C194R {
    public boolean LIZ;
    public long LIZIZ;
    public long LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public int LJII;
    public JSONObject LJIIIIZZ = new JSONObject();
    public final /* synthetic */ AdComponentMonitor LJIIIZ;

    public final String LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("e:");
        sb.append(LIZ(false));
        sb.append(", ");
        sb.append(LIZJ());
        return StringBuilderCache.release(sb);
    }

    public final String LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tl:");
        sb.append(this.LIZLLL);
        sb.append(",l:");
        sb.append(this.LJ);
        sb.append(",ts:");
        sb.append(this.LJFF);
        sb.append(",s:");
        sb.append(this.LJI);
        sb.append(",e:");
        sb.append(this.LJII);
        sb.append(",w:");
        sb.append(0);
        return StringBuilderCache.release(sb);
    }

    public C194R(AdComponentMonitor adComponentMonitor) {
        this.LJIIIZ = adComponentMonitor;
    }

    public final String LIZ(boolean z) {
        if (this.LJII > 0) {
            if (this.LJ > 0) {
                return "REASON_ERROR_BUT_LOADED";
            }
            return "REASON_LOAD_ERROR";
        }
        int i = this.LJFF;
        if (i != this.LJI) {
            return "REASON_SHOW_WARN";
        }
        if (this.LIZ && this.LIZLLL == 0) {
            return "REASON_NO_TRY_LOAD";
        }
        int i2 = this.LIZLLL;
        if (i2 > 0) {
            if (this.LJ == 0) {
                return "REASON_LOAD_TIMEOUT";
            }
            if (i2 > 1) {
                return "REASON_LOAD_WARN";
            }
        }
        if (i2 == this.LJ) {
            if (!z || i2 <= 0 || i != 0) {
                return null;
            }
            return "REASON_NO_TRY_SHOW";
        }
        return "REASON_LOAD_WARN";
    }
}
