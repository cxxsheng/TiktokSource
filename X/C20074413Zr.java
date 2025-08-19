package X;

import com.ss.android.ugc.playerkit.config.BusinessType;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13Zr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20074413Zr {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public Map<String, ? extends Object> LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;
    public String LJIILIIL;
    public String LJIILJJIL;
    public String LJIILL;
    public int LJIIZILJ;
    public int LJIIIZ = -1;
    public long LJIIJ = -1;
    public long LJIIJJI = -1;
    public long LJIIL = -1;
    public final HashMap<String, Object> LJIILLIIL = new HashMap<>();

    public C20074413Zr() {
        BusinessType businessType = BusinessType.DEFAULT;
    }

    public final String toString() {
        return "VideoPlayFailInfo(error_code=" + this.LIZ + ", error_internal_code=" + this.LIZIZ + ", error_info=" + this.LIZJ + ", group_id=" + this.LJ + ", video_id=" + this.LJFF + ", is_bytevc1=" + this.LJI + ", is_dash=" + this.LJII + ", is_ad=null, internet_speed=" + this.LJIIIIZZ + ", cache_size=" + this.LJIIJ + ", video_size=" + this.LJIIJJI + ", video_duration=" + this.LJIIL + ", play_url=" + this.LJIILIIL + ", player_type=" + this.LJIILJJIL + ", is_from_feed_cache=null, play_sess=" + this.LJIILL + ", traffic_economy_mode=null, customMap=" + this.LJIILLIIL + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(HashMap map) {
        if (map != null) {
            for (Object obj : map.keySet()) {
                Object obj2 = map.get(obj);
                if (obj2 != null) {
                    this.LJIILLIIL.put(obj, obj2);
                }
            }
        }
    }

    public final void LIZ(Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj != null) {
            this.LJIILLIIL.put(key, obj);
        }
    }
}
