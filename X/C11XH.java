package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.11XH, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11XH {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final long LJ;
    public final String LJFF;
    public final long LJI;
    public final JSONObject LJII;
    public final JSONObject LJIIIIZZ;
    public final List<String> LJIIIZ;
    public final int LJIIJ;
    public final Object LJIIJJI;
    public final boolean LJIIL;
    public final String LJIILIIL;
    public final JSONObject LJIILJJIL;

    public final String toString() {
        String string;
        String string2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("category: ");
        sb.append(this.LIZ);
        sb.append("\ttag: ");
        sb.append(this.LIZIZ);
        sb.append("\tlabel: ");
        sb.append(this.LIZJ);
        sb.append("\nisAd: ");
        sb.append(this.LIZLLL);
        sb.append("\tadId: ");
        sb.append(this.LJ);
        sb.append("\tlogExtra: ");
        sb.append(this.LJFF);
        sb.append("\textValue: ");
        sb.append(this.LJI);
        sb.append("\nextJson: ");
        sb.append(this.LJII);
        sb.append("\nparamsJson: ");
        sb.append(this.LJIIIIZZ);
        sb.append("\nclickTrackUrl: ");
        List<String> list = this.LJIIIZ;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        if (list == null) {
            string = "";
        } else {
            string = list.toString();
        }
        sb.append(string);
        sb.append("\teventSource: ");
        sb.append(this.LJIIJ);
        sb.append("\textraObject: ");
        Object obj = this.LJIIJJI;
        if (obj == null) {
            string2 = "";
        } else {
            string2 = obj.toString();
        }
        sb.append(string2);
        sb.append("\nisV3: ");
        sb.append(this.LJIIL);
        sb.append("\tV3EventName: ");
        sb.append(this.LJIILIIL);
        sb.append("\tV3EventParams: ");
        JSONObject jSONObject = this.LJIILJJIL;
        if (jSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        }
        sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        return StringBuilderCache.release(sb);
    }

    public C11XH(C11XG c11xg) {
        this.LIZ = c11xg.LIZ;
        this.LIZIZ = c11xg.LIZIZ;
        this.LIZJ = c11xg.LIZJ;
        this.LIZLLL = c11xg.LIZLLL;
        this.LJ = c11xg.LJ;
        this.LJFF = c11xg.LJFF;
        this.LJI = c11xg.LJI;
        this.LJII = c11xg.LJII;
        this.LJIIIIZZ = c11xg.LJIIIIZZ;
        this.LJIIIZ = c11xg.LJIIIZ;
        this.LJIIJ = c11xg.LJIIJ;
        this.LJIIJJI = c11xg.LJIIJJI;
        this.LJIIL = c11xg.LJIILIIL;
        this.LJIILIIL = c11xg.LJIILJJIL;
        this.LJIILJJIL = c11xg.LJIILL;
    }
}
