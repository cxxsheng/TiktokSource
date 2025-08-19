package X;

import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;

/* renamed from: X.0Mlk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C582210Mlk {
    public static C582330Mlw LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public static String LIZ() {
        String strLIZIZ;
        IHybridHostABService hostAB;
        Object value;
        if (LIZ == null) {
            C582330Mlw c582330Mlw = new C582330Mlw(0, "", "", null);
            IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
            if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_search_pitaya_refresh_config", c582330Mlw)) != 0) {
                c582330Mlw = value;
            }
            Lazy lazy = ECMallLogUtil.LIZ;
            C0NBR c0nbr = C0NBR.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Key : ");
            sb.append("ec_mall_search_pitaya_refresh_config");
            sb.append(", Value: ");
            sb.append(c582330Mlw);
            ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
            LIZ = c582330Mlw;
        }
        C582330Mlw c582330Mlw2 = LIZ;
        if (c582330Mlw2 == null || (strLIZIZ = c582330Mlw2.LIZIZ()) == null) {
            return "";
        }
        return strLIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String LIZIZ() {
        String strLIZJ;
        IHybridHostABService hostAB;
        Object value;
        if (LIZ == null) {
            C582330Mlw c582330Mlw = new C582330Mlw(0, "", "", null);
            IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
            if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_search_pitaya_refresh_config", c582330Mlw)) != 0) {
                c582330Mlw = value;
            }
            Lazy lazy = ECMallLogUtil.LIZ;
            C0NBR c0nbr = C0NBR.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Key : ");
            sb.append("ec_mall_search_pitaya_refresh_config");
            sb.append(", Value: ");
            sb.append(c582330Mlw);
            ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
            LIZ = c582330Mlw;
        }
        C582330Mlw c582330Mlw2 = LIZ;
        if (c582330Mlw2 == null || (strLIZJ = c582330Mlw2.LIZJ()) == null) {
            return "";
        }
        return strLIZJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static List LIZJ() {
        List<String> listLIZLLL;
        IHybridHostABService hostAB;
        Object value;
        if (LIZ == null) {
            C582330Mlw c582330Mlw = new C582330Mlw(0, "", "", null);
            IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
            if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_search_pitaya_refresh_config", c582330Mlw)) != 0) {
                c582330Mlw = value;
            }
            Lazy lazy = ECMallLogUtil.LIZ;
            C0NBR c0nbr = C0NBR.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Key : ");
            sb.append("ec_mall_search_pitaya_refresh_config");
            sb.append(", Value: ");
            sb.append(c582330Mlw);
            ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
            LIZ = c582330Mlw;
        }
        C582330Mlw c582330Mlw2 = LIZ;
        if (c582330Mlw2 == null || (listLIZLLL = c582330Mlw2.LIZLLL()) == null) {
            return new ArrayList();
        }
        return listLIZLLL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LIZLLL() {
        boolean z;
        Integer numLIZ;
        IHybridHostABService hostAB;
        Object value;
        if (LIZ == null) {
            C582330Mlw c582330Mlw = new C582330Mlw(0, "", "", null);
            IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
            if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_search_pitaya_refresh_config", c582330Mlw)) != 0) {
                c582330Mlw = value;
            }
            Lazy lazy = ECMallLogUtil.LIZ;
            C0NBR c0nbr = C0NBR.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Key : ");
            sb.append("ec_mall_search_pitaya_refresh_config");
            sb.append(", Value: ");
            sb.append(c582330Mlw);
            ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
            LIZ = c582330Mlw;
        }
        C582330Mlw c582330Mlw2 = LIZ;
        if (c582330Mlw2 != null && (numLIZ = c582330Mlw2.LIZ()) != null && numLIZ.intValue() == 0) {
            z = true;
        } else {
            z = false;
        }
        return !z;
    }
}
