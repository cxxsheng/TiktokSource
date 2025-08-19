package X;

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.01cO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C413301cO {
    public static final C413301cO LIZIZ = new C413301cO();
    public final Map<String, Long> LIZ = new LinkedHashMap();

    public final void LIZ(String str) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        synchronized (this) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            ((LinkedHashMap) this.LIZ).clear();
            Map<String, Long> map = this.LIZ;
            if (map != null) {
                map.put("player_try_play", Long.valueOf(jElapsedRealtime));
            }
        }
    }
}
