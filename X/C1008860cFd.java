package X;

import android.app.Activity;
import android.net.Uri;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmPageInfo;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.btm.api.model.PageShowParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.poi.toolkit.btm.bcm.BcmNode;
import com.bytedance.ies.ugc.aweme.poi.toolkit.btm.bcm.BcmStandTrackModel;
import com.bytedance.ies.ugc.aweme.poi.toolkit.tracer.simple.SimpleTrace;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* renamed from: X.0cFd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1008860cFd {
    public static final PageFinder LJIIJ(Object obj) {
        if (obj instanceof Fragment) {
            PageFinder pageFinderVia = PageFinder.via((Fragment) obj);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            return pageFinderVia;
        }
        if (obj instanceof View) {
            PageFinder pageFinderVia2 = PageFinder.via((View) obj);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
            return pageFinderVia2;
        }
        if (obj instanceof String) {
            PageFinder pageFinderVia3 = PageFinder.via((String) obj);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia3, "via(...)");
            return pageFinderVia3;
        }
        PageFinder pageFinderVia4 = PageFinder.via(obj);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia4, "via(...)");
        return pageFinderVia4;
    }

    public static void LJIJ(Fragment fragment, Map map) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        LJIIZILJ(fragment, map, null, false);
    }

    public static final Map<String, Object> LJIIIIZZ(Object obj, String str) {
        String str2;
        if (obj instanceof View) {
            obj = C1008870cFe.LIZ((View) obj, str);
        }
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        if (str == null) {
            str2 = "c0.d0";
        } else {
            str2 = str;
        }
        Map<String, Object> mapCreateReportParams = btmSDK.createReportParams(str2, LJIIJ(obj), SetsKt__SetsJVMKt.setOf("btm_pre_show_id"));
        if (mapCreateReportParams.isEmpty()) {
            if (str == null) {
                str = "c0.d0";
            }
            PageFinder pageFinderVia = PageFinder.via(btmSDK.getCurrentResumedPage());
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            return btmSDK.createReportParams(str, pageFinderVia, SetsKt__SetsJVMKt.setOf("btm_pre_show_id"));
        }
        return mapCreateReportParams;
    }

    public static final Map<String, Object> LJIIIZ(Object obj, String str) {
        if (str != null && (obj instanceof View)) {
            obj = C1008870cFe.LIZ((View) obj, str);
        }
        BtmPageInfo btmPageInfo = BtmSDK.INSTANCE.getBtmPageInfo(LJIIJ(obj));
        if (btmPageInfo != null) {
            return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("btm", btmPageInfo.getPageBtm()), TuplesKt.to("btm_show_id", btmPageInfo.getBtmShowId()));
        }
        return null;
    }

    public static void LJIILL(Fragment fragment, String btmAb, String str) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(btmAb, "btmAb");
        LJIILJJIL(btmAb, str, fragment, null);
    }

    public static String LIZJ(Activity activity, String sourceBtm, Map map) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(sourceBtm, "sourceBtm");
        return LIZIZ(activity, sourceBtm, map, null, false, true, null);
    }

    public static final JSONObject LJI(int i, Object obj, boolean z) {
        PageFinder pageFinderLJIIJ;
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        if (obj != null) {
            pageFinderLJIIJ = LJIIJ(obj);
        } else {
            pageFinderLJIIJ = null;
        }
        BcmRawChain bcmChainByFinder = btmSDK.getBcmChainByFinder(pageFinderLJIIJ, i, z);
        if (bcmChainByFinder == null) {
            return null;
        }
        return bcmChainByFinder.toJSON();
    }

    public static BcmRawChain LJII(int i, int i2, Object obj) {
        PageFinder pageFinderLJIIJ;
        if ((i2 & 2) != 0) {
            i = 20;
        }
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        if (obj != null) {
            pageFinderLJIIJ = LJIIJ(obj);
        } else {
            pageFinderLJIIJ = null;
        }
        return btmSDK.getBcmChainByFinder(pageFinderLJIIJ, i, false);
    }

    public static final void LJIIJJI(C1B2O c1b2o, String str, Map map) {
        Intrinsics.checkNotNullParameter(c1b2o, "<this>");
        Intrinsics.checkNotNullParameter(map, "map");
        for (Map.Entry<String, Object> entry : LJIIIIZZ(c1b2o, str).entrySet()) {
            if (entry.getValue() != null) {
                map.put(entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
    }

    public static void LJIIL(Fragment fragment, Boolean bool, int i) {
        boolean zBooleanValue;
        if ((i & 2) != 0) {
            bool = null;
        }
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageShowParams pageShowParams = new PageShowParams();
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        pageShowParams.setReuse(zBooleanValue);
        btmSDK.onPageShow(fragment, (Boolean) null, pageShowParams);
    }

    public static final Map<String, String> LJIILIIL(Object obj, String str, String str2) {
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
            Map<String, Object> mapLJIIIZ = LJIIIZ(obj, null);
            if (mapLJIIIZ != null) {
                obj2 = mapLJIIIZ.get("btm");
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
            bcmStandTrackModel = (BcmStandTrackModel) GsonUtil.fromJson(str, BcmStandTrackModel.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.p.too3.bt.btm3", "parseStandBcmData", "java/lang/Exception", ProfileManager.VERSION);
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

    public static final String LIZ(View view, String schema, String sourceBtm, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(sourceBtm, "sourceBtm");
        String strLIZIZ = LIZIZ(view, sourceBtm, map, null, false, true, null);
        Uri.Builder builderBuildUpon = Uri.parse(schema).buildUpon();
        if (StringExtKt.isNotNullOrEmpty(strLIZIZ)) {
            builderBuildUpon.appendQueryParameter("source_btm_token", strLIZIZ);
        }
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final boolean LJIILJJIL(String str, String str2, Object obj, Map map) {
        boolean zRegisterBtmPage;
        if (!StringsKt__StringsJVMKt.endsWith$default(str, "c0.d0", false, 2, null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(".c0.d0");
            str = StringBuilderCache.release(sb);
        }
        SimpleTrace.LJ(obj, null);
        if (obj instanceof Activity) {
            BtmSDK.INSTANCE.registerBtmPageOnCreate((Activity) obj, str, str2);
        } else if (obj instanceof Fragment) {
            BtmSDK.INSTANCE.registerBtmPageOnCreate((Fragment) obj, str, str2);
        } else {
            if (obj instanceof View) {
                zRegisterBtmPage = BtmSDK.INSTANCE.registerBtmPage((View) obj, str, str2);
                if (zRegisterBtmPage) {
                    LJIIZILJ(obj, map, null, false);
                }
                return zRegisterBtmPage;
            }
            return false;
        }
        zRegisterBtmPage = true;
        LJIIZILJ(obj, map, null, false);
        return zRegisterBtmPage;
    }

    public static final void LJIILLIIL(C1B2O c1b2o, String eventName, String str, Map map) {
        Intrinsics.checkNotNullParameter(c1b2o, "<this>");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(map, "map");
        for (Map.Entry<String, Object> entry : LJIIIIZZ(c1b2o, str).entrySet()) {
            if (entry.getValue() != null) {
                map.put(entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
        C1002310c54.LIZJ(eventName, map);
    }

    public static final void LJIIZILJ(Object obj, Map<String, ? extends Object> map, String str, boolean z) {
        Map<String, String> mapLJIILIIL = LJIILIIL(obj, str, null);
        if (map == null && mapLJIILIIL == null) {
            return;
        }
        BcmParams bcmParams = new BcmParams();
        if (map != null) {
            for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                bcmParams.putIfNull(entry.getKey(), entry.getValue());
            }
        }
        if (mapLJIILIIL != null) {
            for (Map.Entry entry2 : ((LinkedHashMap) mapLJIILIIL).entrySet()) {
                bcmParams.putIfNull((String) entry2.getKey(), entry2.getValue());
            }
        }
        C1014920cPP c1014920cPPLIZIZ = C1014910cPO.LIZIZ();
        if (c1014920cPPLIZIZ == null || !c1014920cPPLIZIZ.LJII()) {
            z = false;
        }
        BtmSDK.INSTANCE.setBcmPageParams(LJIIJ(obj), bcmParams, z);
    }

    public static String LJ(Fragment fragment, String sourceBtm, Map map, String str, boolean z, int i) {
        boolean z2 = z;
        String str2 = str;
        Map map2 = map;
        if ((i & 2) != 0) {
            map2 = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            z2 = true;
        }
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(sourceBtm, "sourceBtm");
        return LIZIZ(fragment, sourceBtm, map2, str2, false, z2, null);
    }

    public static String LIZLLL(View view, String sourceBtm, Map map, String str, boolean z, boolean z2, int i) {
        boolean z3 = z2;
        boolean z4 = z;
        String str2 = str;
        Map map2 = map;
        if ((i & 2) != 0) {
            map2 = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            z4 = false;
        }
        if ((i & 16) != 0) {
            z3 = true;
        }
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(sourceBtm, "sourceBtm");
        return LIZIZ(view, sourceBtm, map2, str2, z4, z3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00ab A[Catch: Exception -> 0x0217, TryCatch #0 {Exception -> 0x0217, blocks: (B:3:0x0005, B:5:0x000b, B:6:0x0012, B:27:0x0089, B:29:0x0091, B:35:0x009e, B:52:0x00fb, B:56:0x0105, B:58:0x0110, B:63:0x011b, B:66:0x012e, B:68:0x0138, B:73:0x0143, B:78:0x0159, B:79:0x015d, B:90:0x0190, B:93:0x0199, B:95:0x019f, B:97:0x01a6, B:99:0x01ae, B:102:0x01b7, B:103:0x01c5, B:105:0x01cf, B:117:0x01fd, B:118:0x0202, B:107:0x01d9, B:109:0x01dd, B:110:0x01e3, B:112:0x01e7, B:113:0x01f2, B:115:0x01f6, B:82:0x0166, B:87:0x0171, B:88:0x0175, B:89:0x0178, B:41:0x00ab, B:43:0x00b2, B:44:0x00ba, B:46:0x00c0, B:48:0x00d6, B:49:0x00e1, B:51:0x00e7, B:11:0x002b, B:13:0x0047, B:15:0x0055, B:23:0x006e, B:24:0x0072, B:26:0x0078), top: B:123:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZIZ(java.lang.Object r19, final java.lang.String r20, java.util.Map<java.lang.String, ? extends java.lang.Object> r21, java.lang.String r22, boolean r23, boolean r24, X.C970520bFn r25) {
        /*
            Method dump skipped, instructions count: 548
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1008860cFd.LIZIZ(java.lang.Object, java.lang.String, java.util.Map, java.lang.String, boolean, boolean, X.0bFn):java.lang.String");
    }
}
