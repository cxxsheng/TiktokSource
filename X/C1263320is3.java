package X;

import Y.ARunnableS363S0100000_27;
import android.os.Debug;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.memory.MemoryStateRig;
import com.ss.android.ugc.aweme.memory.MemoryStateUtils;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0is3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1263320is3 {
    public C1263330is4 LJ;
    public HashMap<String, Long> LIZ = new HashMap<>();
    public HashMap<String, Long> LIZIZ = new HashMap<>();
    public String LIZJ = "";
    public long LIZLLL = 0;
    public boolean LJFF = false;

    public final void LIZJ() {
        if (this != MemoryStateRig.LIZJ) {
            return;
        }
        C1263320is3 c1263320is3LIZIZ = LIZIZ(this.LJ);
        HashMap map = new HashMap();
        map.put("memory_info", this.LIZJ);
        c1263320is3LIZIZ.LJFF = this.LJFF;
        map.put("memory_diff", c1263320is3LIZIZ.LIZ(this.LIZ));
        if (this.LIZIZ.isEmpty()) {
            this.LIZIZ = c1263320is3LIZIZ.LIZ;
        } else {
            map.put("memory_loop_diff", c1263320is3LIZIZ.LIZ(this.LIZIZ));
        }
        map.put("reportTimes", 0L);
        this.LIZ = c1263320is3LIZIZ.LIZ;
        MemoryStateRig.LJFF(ApplicationHolder.getApplication().getApplicationContext(), "prf_memory_page_loop_usage", c1263320is3LIZIZ, map);
        if (this.LJ.LIZ() > 0) {
            MemoryStateUtils.LIZ().postDelayed(new ARunnableS363S0100000_27(this, 76), this.LJ.LIZ() * 1000);
        }
    }

    public static C1263320is3 LIZIZ(C1263330is4 c1263330is4) {
        Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
        Debug.getMemoryInfo(memoryInfo);
        C1263340is5 c1263340is5LIZJ = MemoryStateRig.LIZJ();
        C1263320is3 c1263320is3 = new C1263320is3();
        c1263320is3.LJ = c1263330is4;
        for (int i = 0; i <= c1263330is4.LIZIZ; i++) {
            c1263320is3.LIZ.put(String.valueOf(i), MemoryStateRig.LIZIZ(i, memoryInfo, c1263340is5LIZJ));
        }
        return c1263320is3;
    }

    public final HashMap<String, Long> LIZ(HashMap<String, Long> map) {
        Long l;
        HashMap<String, Long> map2 = new HashMap<>();
        for (Map.Entry<String, Long> entry : this.LIZ.entrySet()) {
            if (entry.getValue().longValue() > 0 && (l = map.get(entry.getKey())) != null && l.longValue() > 0) {
                map2.put(entry.getKey(), Long.valueOf(entry.getValue().longValue() - l.longValue()));
            }
        }
        return map2;
    }
}
