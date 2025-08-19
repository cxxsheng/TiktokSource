package X;

import android.app.Activity;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.btm.bcm.BcmNode;
import com.bytedance.locallife.biz.btm.bcm.BcmStandTrackModel;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.live.goodsshelves.ui.GoodsShelvesDialogFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS17S3100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0cQa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1015650cQa {
    public static final Map<String, Object> LJFF(Object obj, String str) {
        String str2;
        if (obj instanceof View) {
            obj = C1008890cFg.LIZ((View) obj, str);
        }
        InterfaceC1015660cQb interfaceC1015660cQbLJIIL = HostServiceUtilsKt.LJIIL();
        if (str == null) {
            str2 = "c0.d0";
        } else {
            str2 = str;
        }
        Map<String, Object> mapLJFF = interfaceC1015660cQbLJIIL.LJFF(obj, str2);
        if (mapLJFF.isEmpty()) {
            Map<String, Object> mapEmptyMap = MapsKt__MapsKt.emptyMap();
            Object objLJIILIIL = HostServiceUtilsKt.LJIIL().LJIILIIL();
            if (objLJIILIIL != null) {
                InterfaceC1015660cQb interfaceC1015660cQbLJIIL2 = HostServiceUtilsKt.LJIIL();
                if (str == null) {
                    str = "c0.d0";
                }
                return interfaceC1015660cQbLJIIL2.LJFF(objLJIILIIL, str);
            }
            return mapEmptyMap;
        }
        return mapLJFF;
    }

    public static final Map<String, Object> LJI(Object obj, String str) {
        if (str != null && (obj instanceof View)) {
            obj = C1008890cFg.LIZ((View) obj, str);
        }
        C1015670cQc c1015670cQcLJIJJ = HostServiceUtilsKt.LJIIL().LJIJJ(obj);
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("btm", c1015670cQcLJIJJ.LIZIZ), TuplesKt.to("btm_show_id", c1015670cQcLJIJJ.LIZ));
    }

    public static String LIZIZ(Activity activity, String sourceBtm, Map map) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(sourceBtm, "sourceBtm");
        return LIZ(activity, sourceBtm, map, null, false, true);
    }

    public static String LIZJ(View view, String sourceBtm, Map map) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(sourceBtm, "sourceBtm");
        return LIZ(view, sourceBtm, map, null, false, true);
    }

    public static String LIZLLL(GoodsShelvesDialogFragment goodsShelvesDialogFragment, String sourceBtm, Map map) {
        Intrinsics.checkNotNullParameter(goodsShelvesDialogFragment, "<this>");
        Intrinsics.checkNotNullParameter(sourceBtm, "sourceBtm");
        return LIZ(goodsShelvesDialogFragment, sourceBtm, map, null, false, true);
    }

    public static final Map<String, String> LJII(Object obj, String str, String str2) {
        Object obj2;
        BcmStandTrackModel bcmStandTrackModel;
        Map<String, String> unit;
        Map<String, String> page;
        Map<String, String> page2;
        boolean z;
        Map<String, String> unit2;
        List<BcmNode> bcmParam;
        if (str == null) {
            return null;
        }
        if (str2 == null) {
            Map<String, Object> mapLJI = LJI(obj, null);
            if (mapLJI != null) {
                obj2 = mapLJI.get("btm");
            } else {
                obj2 = null;
            }
        } else {
            obj2 = str2;
        }
        if (!(obj2 instanceof String)) {
            obj2 = null;
        }
        if (obj2 == null) {
            return null;
        }
        try {
            bcmStandTrackModel = (BcmStandTrackModel) C02A8.LIZ(str, BcmStandTrackModel.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.biz.bt.btm3", "parseStandBcmData", "java/lang/Exception", ProfileManager.VERSION);
            bcmStandTrackModel = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (bcmStandTrackModel != null && (bcmParam = bcmStandTrackModel.getBcmParam()) != null) {
            for (BcmNode bcmNode : bcmParam) {
                if (bcmNode.getBtm() != null) {
                    linkedHashMap.put(bcmNode.getBtm(), bcmNode);
                }
            }
        }
        if (str2 != null) {
            obj2 = str2;
        }
        BcmNode bcmNode2 = (BcmNode) linkedHashMap.get(obj2);
        boolean z2 = true;
        if (str2 != null) {
            if (bcmNode2 != null && (unit2 = bcmNode2.getUnit()) != null && unit2.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                return null;
            }
        }
        if (str2 == null) {
            if (bcmNode2 == null || (page2 = bcmNode2.getPage()) == null || !page2.isEmpty()) {
                z2 = false;
            }
            if (z2) {
                return null;
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (bcmNode2 != null && (page = bcmNode2.getPage()) != null) {
            linkedHashMap2.putAll(page);
        }
        if (bcmNode2 != null && (unit = bcmNode2.getUnit()) != null) {
            linkedHashMap2.putAll(unit);
        }
        return linkedHashMap2;
    }

    public static final void LJIIIZ(Object obj, Map<String, ? extends Object> map, String str, boolean z) {
        Map<String, String> mapLJII = LJII(obj, str, null);
        if (!HostServiceUtilsKt.LJIIL().LJIILLIIL()) {
            z = false;
        }
        InterfaceC1015660cQb interfaceC1015660cQbLJIIL = HostServiceUtilsKt.LJIIL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        if (mapLJII != null) {
            linkedHashMap.putAll(mapLJII);
        }
        interfaceC1015660cQbLJIIL.LIZIZ(obj, linkedHashMap, z);
    }

    public static final boolean LJIIIIZZ(String str, String str2, Object obj, Map map) {
        boolean zRegisterBtmPage;
        if (!StringsKt__StringsJVMKt.endsWith$default(str, "c0.d0", false, 2, null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(".c0.d0");
            str = StringBuilderCache.release(sb);
        }
        HostServiceUtilsKt.LJIIL().bind(obj);
        if (obj instanceof Activity) {
            HostServiceUtilsKt.LJIIL().registerBtmPageOnCreate((Activity) obj, str, str2);
        } else if (obj instanceof Fragment) {
            HostServiceUtilsKt.LJIIL().registerBtmPageOnCreate((Fragment) obj, str, str2);
        } else {
            if (obj instanceof View) {
                zRegisterBtmPage = HostServiceUtilsKt.LJIIL().registerBtmPage((View) obj, str, str2);
                if (zRegisterBtmPage) {
                    LJIIIZ(obj, map, null, false);
                }
                return zRegisterBtmPage;
            }
            return false;
        }
        zRegisterBtmPage = true;
        LJIIIZ(obj, map, null, false);
        return zRegisterBtmPage;
    }

    public static final String LIZ(Object obj, String str, Map<String, ? extends Object> map, String str2, boolean z, boolean z2) {
        Object objLIZ;
        String strLJIIIZ;
        String str3;
        String str4;
        String finalBtm = "";
        if (obj instanceof View) {
            objLIZ = C1008890cFg.LIZ((View) obj, "");
        } else {
            objLIZ = obj;
        }
        C1015670cQc c1015670cQcLJIJJ = HostServiceUtilsKt.LJIIL().LJIJJ(objLIZ);
        String btmCD = str;
        if (C01XJ.LIZ(btmCD)) {
            finalBtm = btmCD;
        } else {
            Intrinsics.checkNotNullParameter(btmCD, "<this>");
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) btmCD, new String[]{"."}, false, 0, 6, (Object) null);
            if (listSplit$default.size() == 2 && StringsKt__StringsJVMKt.startsWith$default((String) listSplit$default.get(0), "c", false, 2, null) && StringsKt__StringsJVMKt.startsWith$default((String) listSplit$default.get(1), "d", false, 2, null)) {
                String str5 = c1015670cQcLJIJJ.LIZIZ;
                if (C028N.LIZ(str5)) {
                    Intrinsics.checkNotNull(str5);
                    btmCD = btmCD;
                    finalBtm = StringsKt__StringsJVMKt.replace$default(str5, "c0.d0", btmCD, false, 4, (Object) null);
                }
            }
        }
        Map<String, String> mapLJII = LJII(objLIZ, str2, finalBtm);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        if (mapLJII != null) {
            linkedHashMap.putAll(mapLJII);
        }
        if (!z2 && mapLJII != null && (str4 = (String) ((LinkedHashMap) mapLJII).get("life_candidate_info_array")) != null && str4.length() > 0) {
            LJIIIZ(obj, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("life_candidate_info_array", str4)), null, false);
        }
        if (!HostServiceUtilsKt.LJIIL().LJJIFFI() && mapLJII != null && (str3 = (String) ((LinkedHashMap) mapLJII).get("life_candidate_info_array")) != null && str3.length() > 0) {
            LJIIIZ(obj, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("life_candidate_info_array", str3)), null, false);
        }
        if (z) {
            strLJIIIZ = HostServiceUtilsKt.LJIIL().LIZJ(finalBtm, linkedHashMap);
        } else {
            if (z2) {
                HostServiceUtilsKt.LJIIL().LIZLLL(c1015670cQcLJIJJ.LIZ, finalBtm, linkedHashMap);
            }
            strLJIIIZ = HostServiceUtilsKt.LJIIL().LJIIIZ(objLIZ, finalBtm, linkedHashMap);
        }
        HostServiceUtilsKt.LJIIL().LJIIJJI(objLIZ, linkedHashMap);
        Intrinsics.checkNotNullParameter(btmCD, "btmCD");
        Intrinsics.checkNotNullParameter(finalBtm, "finalBtm");
        C830980Wc1.LIZIZ(0L, new ALambdaS17S3100000_19((Map) linkedHashMap, (Map<String, ? extends Object>) btmCD, finalBtm, strLJIIIZ, (String) 0));
        return strLJIIIZ;
    }
}
