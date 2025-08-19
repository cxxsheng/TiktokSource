package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.tools.CukaieManifest;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lpw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1377330lpw {
    public static long LIZ;
    public static long LIZIZ;
    public static long LIZJ;
    public static long LIZLLL;
    public static long LJ;
    public static long LJFF;
    public static long LJI;
    public static long LJII;
    public static long LJIIIIZZ;
    public static final /* synthetic */ int LJIIIZ = 0;

    public static void LIZ(boolean z) {
        String str;
        if (LIZ <= 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        InterfaceC1377350lpy interfaceC1377350lpyLJI = CukaieManifest.LJI();
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("duration", String.valueOf(jCurrentTimeMillis - LIZ));
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[1] = TuplesKt.to("isFromCache", str);
        interfaceC1377350lpyLJI.onEvent("camera_kit_init_btc_info", MapsKt__MapsKt.mutableMapOf(pairArr));
        LIZ = 0L;
    }

    public static void LIZIZ(String str, String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        if (LJIIIIZZ <= 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        InterfaceC1377350lpy interfaceC1377350lpyLJI = CukaieManifest.LJI();
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("duration", String.valueOf(jCurrentTimeMillis - LJIIIIZZ));
        if (str == null) {
            str = "mainSpace";
        }
        pairArr[1] = TuplesKt.to("space_id", str);
        pairArr[2] = TuplesKt.to("status", status);
        interfaceC1377350lpyLJI.onEvent("camera_kit_get_btc_session_context", MapsKt__MapsKt.mutableMapOf(pairArr));
    }
}
