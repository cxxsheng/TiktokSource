package X;

import com.ss.android.ugc.playerkit.config.BusinessType;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13a2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20075513a2 {
    public long LJIIL;
    public long LJIILIIL;
    public int LJIILJJIL;
    public long LJIILL;
    public int LJIILLIIL;
    public int LJIIZILJ;
    public int LJIJ;
    public String LIZ = "";
    public String LIZIZ = "";
    public String LIZJ = "";
    public int LIZLLL = -1;
    public int LJ = 2;
    public String LJFF = "";
    public String LJI = "";
    public int LJII = -1;
    public int LJIIIIZZ = -1;
    public int LJIIIZ = -3;
    public int LJIIJ = -1;
    public String LJIIJJI = "";
    public final HashMap<String, Object> LJIJI = new HashMap<>();
    public BusinessType LJIJJ = BusinessType.DEFAULT;

    public final String toString() {
        return "VideoPlayStartInfo(appVersion=" + this.LIZJ + ", appId=" + this.LIZ + ", videoDuration=" + this.LIZLLL + ", group_id=" + this.LIZIZ + ", preloader_type=" + this.LJ + ", play_sess=" + this.LJFF + ", access=" + this.LJI + ", isHitCache=" + this.LJII + ",isCacheCompleted=" + this.LJIIIIZZ + ", preCacheSize=" + this.LJIIIZ + ", customMap=" + this.LJIJI + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(HashMap map) {
        if (map != null) {
            for (Object obj : map.keySet()) {
                Object obj2 = map.get(obj);
                if (obj2 != null) {
                    this.LJIJI.put(obj, obj2);
                }
            }
        }
    }

    public final void LIZ(Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj != null) {
            this.LJIJI.put(key, obj);
        }
    }
}
