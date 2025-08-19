package X;

import com.bytedance.android.format.live.feedcard.FormatFeedRtcManager;
import com.bytedance.android.format.model.FormatLiveRoom;
import java.util.HashMap;

/* renamed from: X.1Dzr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2278361Dzr {
    public static final HashMap<String, C1E0A> LIZ = new HashMap<>();

    public static void LJIIJ(String str) {
        if (str != null && str.length() != 0) {
            LIZ.remove(str);
        }
    }

    public static C1E1A LJ(String str) {
        boolean z;
        C1E0A c1e0a;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z || (c1e0a = LIZ.get(str)) == null) {
            return null;
        }
        return c1e0a.LJI;
    }

    public static long LJFF(String str) {
        boolean z;
        C1E0A c1e0a;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z || (c1e0a = LIZ.get(str)) == null) {
            return 0L;
        }
        return c1e0a.LJ;
    }

    public static FormatLiveRoom LJI(String str) {
        boolean z;
        C1E0A c1e0a;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z || (c1e0a = LIZ.get(str)) == null) {
            return null;
        }
        return c1e0a.LIZJ;
    }

    public static InterfaceC2278411Dzw LJII(String str) {
        boolean z;
        C1E0A c1e0a;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z || (c1e0a = LIZ.get(str)) == null) {
            return null;
        }
        return c1e0a.LIZIZ;
    }

    public static long LJIIIIZZ(String str) {
        boolean z;
        C1E0A c1e0a;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z || (c1e0a = LIZ.get(str)) == null) {
            return 0L;
        }
        return c1e0a.LIZLLL;
    }

    public static C1E0A LJIIIZ(String str) {
        if (str != null && str.length() != 0) {
            return LIZ.get(str);
        }
        return null;
    }

    public static void LIZIZ(String str, FormatLiveRoom formatLiveRoom) {
        if (str != null && str.length() != 0) {
            HashMap<String, C1E0A> map = LIZ;
            C1E0A c1e0a = map.get(str);
            if (c1e0a == null) {
                c1e0a = new C1E0A();
            }
            c1e0a.LIZJ = formatLiveRoom;
            map.put(str, c1e0a);
        }
    }

    public static void LIZ(String str, C1E0A c1e0a) {
        if (str != null && str.length() != 0) {
            HashMap<String, C1E0A> map = LIZ;
            C1E0A c1e0a2 = map.get(str);
            if (c1e0a2 != null) {
                FormatFeedRtcManager formatFeedRtcManager = c1e0a2.LIZ;
                if (formatFeedRtcManager != null) {
                    formatFeedRtcManager.LIZ();
                }
                InterfaceC2278411Dzw interfaceC2278411Dzw = c1e0a2.LIZIZ;
                if (interfaceC2278411Dzw != null) {
                    interfaceC2278411Dzw.LIZIZ();
                }
            }
            map.put(str, c1e0a);
        }
    }

    public static void LIZJ(long j, String str) {
        if (str != null && str.length() != 0 && j > 0) {
            HashMap<String, C1E0A> map = LIZ;
            C1E0A c1e0a = map.get(str);
            if (c1e0a == null) {
                c1e0a = new C1E0A();
            }
            c1e0a.LIZLLL = j;
            map.put(str, c1e0a);
        }
    }

    public static void LIZLLL(long j, String str) {
        if (str != null && str.length() != 0 && j > 0) {
            HashMap<String, C1E0A> map = LIZ;
            C1E0A c1e0a = map.get(str);
            if (c1e0a == null) {
                c1e0a = new C1E0A();
            }
            c1e0a.LJ = j;
            map.put(str, c1e0a);
        }
    }
}
