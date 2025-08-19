package X;

import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18ge, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21390518ge implements C12EO {
    public static final C21390518ge LIZ = new C21390518ge();

    public static Map LIZLLL() {
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to(Scene.SCENE_SERVICE, "electricity"));
    }

    @Override // X.C12EO
    public final void LIZJ(Map<String, ? extends Object> map) {
        Object obj;
        String str;
        Object obj2;
        C1572920qvP c1572920qvP;
        if (map != null) {
            obj = map.get("ad_rit");
        } else {
            obj = null;
        }
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        if (map != null) {
            obj2 = map.get("AdSummerChargeTraceLogModel");
        } else {
            obj2 = null;
        }
        if (obj2 instanceof C1572920qvP) {
            c1572920qvP = (C1572920qvP) obj2;
        } else {
            c1572920qvP = null;
        }
        LJI("preload_start", str, c1572920qvP, null);
    }

    public static void LJ(C1572920qvP c1572920qvP, String failReason) {
        Intrinsics.checkNotNullParameter(failReason, "failReason");
        if (c1572920qvP == null) {
            return;
        }
        Map mapLIZLLL = LIZLLL();
        mapLIZLLL.put("fail_reason", failReason);
        LJFF("othershow_fail", UGCMonitor.TYPE_VIDEO, c1572920qvP, mapLIZLLL);
    }

    @Override // X.C12EO
    public final void LIZIZ(DownloadInfo downloadInfo, Map<String, ? extends Object> map) {
        Object obj;
        String str;
        Object obj2;
        int i;
        C1572920qvP c1572920qvP = null;
        if (map != null) {
            obj = map.get("ad_rit");
        } else {
            obj = null;
        }
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        if (map != null) {
            obj2 = map.get("AdSummerChargeTraceLogModel");
        } else {
            obj2 = null;
        }
        if (obj2 instanceof C1572920qvP) {
            c1572920qvP = (C1572920qvP) obj2;
        }
        Pair[] pairArr = new Pair[1];
        if (downloadInfo != null && downloadInfo.isSuccessByCache()) {
            i = 2;
        } else {
            i = 0;
        }
        pairArr[0] = TuplesKt.to("result", Integer.valueOf(i));
        LJI("preload_result", str, c1572920qvP, MapsKt__MapsKt.mutableMapOf(pairArr));
    }

    @Override // X.C12EO
    public final void LIZ(DownloadInfo downloadInfo, BaseException baseException, Map<String, ? extends Object> map) {
        Object obj;
        String str;
        Object obj2;
        String errorMessage;
        C1572920qvP c1572920qvP = null;
        if (map != null) {
            obj = map.get("ad_rit");
        } else {
            obj = null;
        }
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        if (map != null) {
            obj2 = map.get("AdSummerChargeTraceLogModel");
        } else {
            obj2 = null;
        }
        if (obj2 instanceof C1572920qvP) {
            c1572920qvP = (C1572920qvP) obj2;
        }
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("result", 1);
        if (baseException == null || (errorMessage = baseException.getErrorMessage()) == null) {
            errorMessage = "";
        }
        pairArr[1] = TuplesKt.to("error", errorMessage);
        LJI("preload_result", str, c1572920qvP, MapsKt__MapsKt.mutableMapOf(pairArr));
    }

    public static void LJFF(String str, String str2, C1572920qvP c1572920qvP, Map map) {
        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
        String str3 = c1572920qvP.LIZJ;
        if (str3 == null) {
            str3 = "0";
        }
        C19818112Zc c19818112ZcLIZ = iAdLogServiceLJI.LIZ("draw_ad", str, str3, c1572920qvP.LIZLLL, c1572920qvP.LJ, null);
        c19818112ZcLIZ.LIZLLL(str2, "refer");
        c19818112ZcLIZ.LIZ(map);
        c19818112ZcLIZ.LJIIIZ();
    }

    public static void LJI(String str, String str2, C1572920qvP c1572920qvP, Map map) {
        String str3;
        String str4;
        if (c1572920qvP == null || (str3 = c1572920qvP.LIZJ) == null) {
            str3 = "0";
        }
        String str5 = null;
        if (c1572920qvP != null) {
            str5 = c1572920qvP.LIZLLL;
            str4 = c1572920qvP.LJ;
        } else {
            str4 = null;
        }
        C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(new C1572920qvP("component_monitor", str, str3, str5, str4, null, "electricity", 32));
        c1570200qr1LIZ.LJIILIIL.LIZLLL(str2, "ad_rit");
        c1570200qr1LIZ.LJIILIIL.LIZ(map);
        c1570200qr1LIZ.LIZIZ();
    }
}
