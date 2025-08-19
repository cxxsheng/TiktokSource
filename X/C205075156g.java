package X;

import android.os.SystemClock;
import androidx.collection.RenamedLruCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.experiment.NoticePreferenceSwitch;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;
import org.json.JSONObject;

/* renamed from: X.156g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C205075156g {
    public static final ConcurrentHashMap<Integer, Long> LIZ = new ConcurrentHashMap<>();
    public static final RenamedLruCache<Integer, C1758630vkw> LIZIZ = new RenamedLruCache<>(5);
    public static final RenamedLruCache<Integer, C0URK> LIZJ = new RenamedLruCache<>(5);

    public static void LIZ(Map map) {
        if (NoticePreferenceSwitch.LIZ()) {
            PlatformAbility.LIZIZ.getMobEvent().LIZIZ("notice_preformance_monitor", new JSONObject(map), null, null, 0, false);
        }
    }

    @JvmStatic
    public static final void LIZJ(int i) {
        if (NoticePreferenceSwitch.LIZ()) {
            if (i != -2 && i != 0) {
                return;
            }
            LIZ.put(2, Long.valueOf(SystemClock.elapsedRealtime()));
        }
    }

    @JvmStatic
    public static final void LJ(int i) {
        if (!NoticePreferenceSwitch.LIZ()) {
            return;
        }
        LIZIZ.put(Integer.valueOf(i), new C1758630vkw(SystemClock.elapsedRealtime()));
    }

    @JvmStatic
    public static final void LIZLLL(int i) {
        RenamedLruCache<Integer, C1758630vkw> renamedLruCache;
        C1758630vkw c1758630vkw;
        if (!NoticePreferenceSwitch.LIZ() || i == -1 || i == 0 || (c1758630vkw = (renamedLruCache = LIZIZ).get(Integer.valueOf(i))) == null) {
            return;
        }
        c1758630vkw.LIZIZ = SystemClock.elapsedRealtime();
        renamedLruCache.put(Integer.valueOf(i), c1758630vkw);
    }

    @JvmStatic
    public static final void LIZIZ(int i) {
        ConcurrentHashMap<Integer, Long> concurrentHashMap;
        Long l;
        int i2;
        if ((i != -2 && i != 0) || (l = (concurrentHashMap = LIZ).get(1)) == null) {
            return;
        }
        long jLongValue = l.longValue();
        Long l2 = concurrentHashMap.get(2);
        if (l2 == null) {
            return;
        }
        long jLongValue2 = l2.longValue();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (i == 0) {
            i2 = 1;
        } else {
            i2 = 5;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJIL(i2, "notice_duration_type");
        c1849320y7D.LJIJJLI(jLongValue2 - jLongValue, "duration_start_combine_return");
        c1849320y7D.LJIJJLI(jElapsedRealtime - jLongValue2, "duration_count_end");
        c1849320y7D.LJIJJLI(jElapsedRealtime - jLongValue, "duration_total_time");
        LIZ(c1849320y7D.builder());
        concurrentHashMap.remove(1);
        concurrentHashMap.remove(2);
    }
}
