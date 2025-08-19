package X;

import android.os.SystemClock;
import com.bytedance.keva.Keva;

/* renamed from: X.0HGc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C442350HGc {
    public static String LIZ;

    public static String LIZ() {
        String str = LIZ;
        if (str != null && str.length() > 0) {
            return LIZ;
        }
        Keva repo = Keva.getRepo("rom_cache_repo");
        String string = repo.getString("rom_info", null);
        if (string == null) {
            return null;
        }
        long j = repo.getLong("boot_time_key", 0L);
        if (Math.abs((System.currentTimeMillis() - repo.getLong("last_cache_time_key", 0L)) - (SystemClock.elapsedRealtime() - j)) > 1000) {
            return null;
        }
        LIZ = string;
        return string;
    }

    public static void LIZIZ(String str) {
        LIZ = str;
        Keva repo = Keva.getRepo("rom_cache_repo");
        repo.storeString("rom_info", str);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jCurrentTimeMillis = System.currentTimeMillis();
        repo.storeLong("boot_time_key", jElapsedRealtime);
        repo.storeLong("last_cache_time_key", jCurrentTimeMillis);
    }
}
