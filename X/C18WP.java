package X;

import java.util.HashMap;

/* renamed from: X.18WP, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18WP {
    public static volatile C18WP LJ;
    public int LIZ;
    public int LIZIZ;
    public final HashMap<String, Object> LIZJ = new HashMap<>();
    public boolean LIZLLL = false;

    public static C18WP LIZ() {
        if (LJ == null) {
            synchronized (C18W1.class) {
                if (LJ == null) {
                    LJ = new C18WP();
                }
            }
        }
        return LJ;
    }

    public static boolean LIZIZ() {
        if (C18WZ.LJIJ == 1) {
            return C18WZ.LIZLLL().LJIIJ;
        }
        return C18WZ.LIZLLL().LJIIJJI;
    }

    public final void LIZJ(boolean z) {
        int i;
        if (C18WZ.LJIJ == 0) {
            i = 1;
        } else {
            i = 0;
        }
        HashMap<String, Object> map = new HashMap<>();
        map.put("is_hot_launch", Integer.valueOf(i));
        map.put("bid_splash_no_show_reason", Integer.valueOf(this.LIZ));
        map.put("brand_splash_no_show_reason", Integer.valueOf(this.LIZIZ));
        map.put("bda_splash_cold_should_show_realtime_splash", Integer.valueOf(C18WZ.LIZLLL().LJIIJ ? 1 : 0));
        map.put("bda_splash_hot_should_show_realtime_splash", Integer.valueOf(C18WZ.LIZLLL().LJIIJJI ? 1 : 0));
        map.put("duration", Long.valueOf(System.currentTimeMillis() - 0));
        if (z) {
            map.putAll(this.LIZJ);
        }
        HashMap<String, Object> map2 = new HashMap<>();
        map2.put("ad_id", 84378473382L);
        map2.put("log_extra", C18WR.LJII().LIZ.getString("key_empty_log_extra_substitute", ""));
        C18XO.LIZ().LIZLLL(null, 84378473382L, "realtime_splash_result", map2, map);
    }
}
