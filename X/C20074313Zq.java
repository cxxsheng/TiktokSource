package X;

import com.ss.android.ugc.playerkit.config.BusinessType;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13Zq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20074313Zq {
    public String LJIIIIZZ;
    public String LJIIIZ;
    public Double LJIIJJI;
    public Double LJIIL;
    public int LIZ = -1;
    public int LIZIZ = -1;
    public long LIZJ = -1;
    public int LIZLLL = -1;
    public int LJ = -1;
    public final int LJFF = -1;
    public int LJI = -1;
    public boolean LJII = true;
    public Integer LJIIJ = -1;
    public final Boolean LJIILIIL = Boolean.FALSE;
    public final HashMap<String, Object> LJIILJJIL = new HashMap<>();

    public C20074313Zq() {
        BusinessType businessType = BusinessType.DEFAULT;
    }

    public final String toString() {
        return "VideoBlockInfo(is_net_block=" + this.LJII + ", position=" + this.LIZJ + ", internetSpeed=" + this.LJ + ", is_cache=" + this.LIZ + ", drop_cnt=" + this.LIZIZ + ", traffic_economy_mode=" + this.LJFF + ", play_sess=" + this.LJIIIIZZ + ", video_size=null, player_type=" + this.LJIIIZ + ", request_info=null, is_battery_saver=null, video_cache_read_time=" + this.LJIIJJI + ", video_cache_read_size=" + this.LJIIL + ", buffer_reason=" + this.LJI + "video_cache_read_cnt=" + this.LJIIJ + ", video_cache_use_ttnet=" + this.LJIILIIL + ", customMap=" + this.LJIILJJIL + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(HashMap map) {
        if (map != null) {
            for (Object obj : map.keySet()) {
                Object obj2 = map.get(obj);
                if (obj2 != null) {
                    this.LJIILJJIL.put(obj, obj2);
                }
            }
        }
    }

    public final void LIZ(Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj != null) {
            this.LJIILJJIL.put(key, obj);
        }
    }
}
