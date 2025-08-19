package X;

import com.ss.android.ugc.playerkit.config.BusinessType;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* renamed from: X.13ZX, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13ZX {
    public int LIZ;
    public int LJIIIIZZ;
    public boolean LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public C20094113d2 LJIILIIL;
    public List<C20117813gr> LJIILJJIL;
    public List<C13UU> LJIILL;
    public JSONArray LJIILLIIL;
    public long LJIJJLI;
    public long LJIL;
    public long LJJIFFI;
    public long LJJII;
    public long LJJIII;
    public long LJJIIJ;
    public long LJJIIJZLJL;
    public long LJJIIZ;
    public long LJJIIZI;
    public final int LIZIZ = -1;
    public long LIZJ = -1;
    public long LIZLLL = -1;
    public long LJ = -1;
    public int LJFF = -1;
    public int LJI = -1;
    public float LJII = 1.0f;
    public final int LJIIIZ = -1;
    public final HashMap<String, Object> LJIIZILJ = new HashMap<>();
    public int LJIJ = -1;
    public int LJIJI = -1;
    public long LJIJJ = -1;
    public int LJJ = -1;
    public int LJJI = -1;
    public BusinessType LJJIJ = BusinessType.DEFAULT;

    public final String toString() {
        return "VideoPlayStopInfo(isSuccess=" + this.LIZ + ", errorCode=" + this.LIZIZ + ", playDuration=" + this.LIZJ + ", curCacheSize=" + this.LIZLLL + ", waitDuration=" + this.LJ + ", isSuperResolution=" + this.LJFF + ", srFailReason=" + this.LJIIIIZZ + ", traffic_economy_mode=" + this.LJIIIZ + ", buffering=" + this.LJIIJ + ", networkLibType=" + this.LJIIJJI + ", playSess=" + this.LJIIL + ", metricsInfo=" + this.LJIILIIL + ", requests=" + this.LJIILJJIL + ", downloadInfos=" + this.LJIILL + ", customMap=" + this.LJIIZILJ + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(HashMap map) {
        if (map != null) {
            for (Object obj : map.keySet()) {
                Object obj2 = map.get(obj);
                if (obj2 != null) {
                    this.LJIIZILJ.put(obj, obj2);
                }
            }
        }
    }

    public final void LIZ(Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj != null) {
            this.LJIIZILJ.put(key, obj);
        }
    }
}
