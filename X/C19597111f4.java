package X;

import android.os.SystemClock;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.11f4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19597111f4 {
    public static final boolean LIZ = C11T0.LIZ.getValue().LJ();
    public static final Map<String, C19597611f9> LIZIZ = new LinkedHashMap();
    public static final Map<String, String> LIZJ = new LinkedHashMap();

    public static C19597611f9 LIZIZ(String str) {
        Map<String, C19597611f9> map = LIZIZ;
        C19597611f9 c19597611f9 = (C19597611f9) ((LinkedHashMap) map).get(str);
        if (c19597611f9 == null) {
            C19597611f9 c19597611f92 = new C19597611f9();
            map.put(str, c19597611f92);
            return c19597611f92;
        }
        return c19597611f9;
    }

    public static void LIZJ(int i, String str, String str2, String str3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("downloadStart:scene=");
        sb.append(i);
        sb.append(",roomId=");
        sb.append(str);
        sb.append(",videoId=");
        sb.append(str2);
        sb.append(",gameId=");
        sb.append(str3);
        GameCPLogger.LIZ("GameTrackerForDownload", StringBuilderCache.release(sb));
        if (!LIZ) {
            return;
        }
        if (i == 0) {
            if (str != null && str.length() != 0 && str3 != null && str3.length() != 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append('_');
                sb2.append(str3);
                C19597611f9 c19597611f9LIZIZ = LIZIZ(StringBuilderCache.release(sb2));
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                c19597611f9LIZIZ.LIZ = jElapsedRealtime;
                c19597611f9LIZIZ.LJFF = jElapsedRealtime;
                if (c19597611f9LIZIZ.LJII) {
                    c19597611f9LIZIZ.LJIIIIZZ = jElapsedRealtime;
                }
                if (c19597611f9LIZIZ.LJIIJ) {
                    c19597611f9LIZIZ.LJIIJJI = jElapsedRealtime;
                    return;
                }
                return;
            }
            return;
        }
        if (str2 == null || str2.length() == 0 || str3 == null || str3.length() == 0) {
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(str2);
        sb3.append('_');
        sb3.append(str3);
        C19597611f9 c19597611f9LIZIZ2 = LIZIZ(StringBuilderCache.release(sb3));
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        c19597611f9LIZIZ2.LIZ = jElapsedRealtime2;
        c19597611f9LIZIZ2.LIZJ = jElapsedRealtime2;
        if (!c19597611f9LIZIZ2.LJIIJ) {
            return;
        }
        c19597611f9LIZIZ2.LJIIJJI = jElapsedRealtime2;
    }

    public static Map LIZ(int i, String str, String str2, String str3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getRouteTimeInfo:scene=");
        sb.append(i);
        sb.append(",roomId=");
        sb.append(str);
        sb.append(",videoId=");
        sb.append(str2);
        sb.append(",gameId=");
        sb.append(str3);
        GameCPLogger.LIZ("GameTrackerForDownload", StringBuilderCache.release(sb));
        if (!LIZ) {
            return new LinkedHashMap();
        }
        if (i != 0) {
            str = str2;
        }
        if (str != null && str.length() != 0 && str3 != null && str3.length() != 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append('_');
            sb2.append(str3);
            C19597611f9 c19597611f9 = (C19597611f9) ((LinkedHashMap) LIZIZ).get(StringBuilderCache.release(sb2));
            if (c19597611f9 == null) {
                return new LinkedHashMap();
            }
            if (c19597611f9.LIZ == 0) {
                return new LinkedHashMap();
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            boolean z = c19597611f9.LIZIZ;
            if (z) {
                c19597611f9.LIZLLL += jElapsedRealtime - c19597611f9.LIZJ;
                c19597611f9.LIZJ = jElapsedRealtime;
            }
            if (c19597611f9.LJ) {
                c19597611f9.LJI += jElapsedRealtime - c19597611f9.LJFF;
                c19597611f9.LJFF = jElapsedRealtime;
            }
            if (c19597611f9.LJII) {
                c19597611f9.LJIIIZ += jElapsedRealtime - c19597611f9.LJIIIIZZ;
                c19597611f9.LJIIIIZZ = jElapsedRealtime;
            }
            if (c19597611f9.LJIIJ) {
                c19597611f9.LJIIL += jElapsedRealtime - c19597611f9.LJIIJJI;
                c19597611f9.LJIIJJI = jElapsedRealtime;
            }
            return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("anchor_is_show", String.valueOf(z)), TuplesKt.to("anchor_duration", String.valueOf(c19597611f9.LIZLLL)), TuplesKt.to("room_is_show", String.valueOf(c19597611f9.LJ)), TuplesKt.to("room_duration", String.valueOf(c19597611f9.LJI)), TuplesKt.to("promote_is_show", String.valueOf(c19597611f9.LJII)), TuplesKt.to("promote_duration", String.valueOf(c19597611f9.LJIIIZ)), TuplesKt.to("detail_is_show", String.valueOf(c19597611f9.LJIIJ)), TuplesKt.to("detail_duration", String.valueOf(c19597611f9.LJIIL)));
        }
        return new LinkedHashMap();
    }
}
