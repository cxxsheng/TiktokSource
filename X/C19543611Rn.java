package X;

import android.util.LruCache;
import com.bytedance.android.gamecp.business.download.GameStatusCacheHelper;
import com.bytedance.android.gamecp.common.utils.PkgInstallChecker;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.11Rn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19543611Rn {
    public static final /* synthetic */ int LIZ = 0;

    public static Map LIZ(C19545211Sd c19545211Sd, C1296280jjD c1296280jjD, long j) {
        Map mapMutableMapOf;
        LruCache<String, Triple<Integer, Object, Boolean>> lruCache = GameStatusCacheHelper.LIZ;
        if (!GameStatusCacheHelper.LIZIZ() && !PkgInstallChecker.LIZLLL()) {
            mapMutableMapOf = C19547411Sz.LIZJ(c19545211Sd);
        } else {
            mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("game_id", String.valueOf(c19545211Sd.LJIIJ)), TuplesKt.to("game_name", c19545211Sd.LJJJJZI), TuplesKt.to(Constants.PACKAGE_NAME, String.valueOf(c19545211Sd.LJJLIIIJJIZ)));
        }
        mapMutableMapOf.put("g_cost_mills", String.valueOf(j));
        if (c1296280jjD != null) {
            mapMutableMapOf.put("g_install_pkg", c1296280jjD.LIZ);
            mapMutableMapOf.put("g_ver_code", String.valueOf(c1296280jjD.LIZJ));
            mapMutableMapOf.put("g_install_time", String.valueOf(c1296280jjD.LJ));
        }
        return mapMutableMapOf;
    }
}
