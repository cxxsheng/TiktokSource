package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.dcard.DCardLayerType;
import com.ss.android.ugc.aweme.poi.dcard.DCardLynxLayerLoaderConfig;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.ugc.aweme.PoiDcardLayer;
import com.ss.ugc.aweme.PoiDcardStruct;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0cJQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1011210cJQ {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1, types: [X.0cJP] */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v3, types: [X.0cJO] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, java.util.List<? extends X.0cJP>] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.ArrayList] */
    public static C1011150cJK LIZ(Aweme aweme) {
        ?? EmptyList;
        List<PoiDcardLayer> listFilterNotNull;
        ?? c1011200cJP;
        Map<String, Object> mapEmptyMap;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        PoiDcardStruct poiDcardStruct = aweme.poiDcardStruct;
        if (poiDcardStruct == null) {
            return null;
        }
        C1011150cJK c1011150cJK = new C1011150cJK();
        C1011470cJq c1011470cJq = c1011150cJK.LIZ;
        String str = poiDcardStruct.scene;
        if (str == null) {
            str = "";
        }
        c1011470cJq.getClass();
        c1011470cJq.LIZ = str;
        c1011470cJq.LIZIZ = aweme;
        Map<String, Object> mapEmptyMap2 = MapsKt__MapsKt.emptyMap();
        try {
            String str2 = poiDcardStruct.commonBizData;
            if (str2 == null) {
                str2 = "{}";
            }
            mapEmptyMap2 = C1012160cKx.LJFF(new JSONObject(str2));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.dc.dca", "f", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.e("DCardConfig", "failed to parse common biz data!");
        }
        try {
            Map<String, Object> mapLJFF = C1012160cKx.LJFF(new JSONObject(FormatExtensionKtKt.toJSONString(aweme)));
            ((HashMap) mapLJFF).remove("poi_dcard_struct");
            if (mapLJFF != null) {
                List<PoiDcardLayer> list = poiDcardStruct.layers;
                if (list != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list)) != null) {
                    EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFilterNotNull, 10));
                    for (PoiDcardLayer poiDcardLayer : listFilterNotNull) {
                        if (poiDcardLayer.type == DCardLayerType.LYNX_LAYER.getType()) {
                            c1011200cJP = new C1011190cJO();
                            DCardLynxLayerLoaderConfig dCardLynxLayerLoaderConfig = new DCardLynxLayerLoaderConfig();
                            dCardLynxLayerLoaderConfig.LIZ = poiDcardLayer.uri;
                            try {
                                if (C1012160cKx.LIZIZ(poiDcardLayer.templateData)) {
                                    String str3 = poiDcardLayer.templateData;
                                    Intrinsics.checkNotNull(str3);
                                    mapEmptyMap = C1012160cKx.LJFF(new JSONObject(str3));
                                } else {
                                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                                }
                                HashMap map = new HashMap();
                                map.putAll(mapEmptyMap);
                                map.put("common_biz_data", mapEmptyMap2);
                                map.put("aweme", mapLJFF);
                                dCardLynxLayerLoaderConfig.LIZLLL = map;
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.p.dc.dca", "f", "java/lang/Throwable", ProfileManager.VERSION);
                                ALog.e("DCardConfig", "Parse template data failed: " + th2);
                            }
                            c1011200cJP.LIZJ = dCardLynxLayerLoaderConfig;
                        } else {
                            ALog.e("DCardConfig", "unknown layer type " + poiDcardLayer.type);
                            c1011200cJP = new C1011200cJP();
                        }
                        EmptyList.add(c1011200cJP);
                    }
                } else {
                    EmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                Intrinsics.checkNotNullParameter(EmptyList, "<set-?>");
                c1011150cJK.LIZIZ = EmptyList;
                return c1011150cJK;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.dc.dca", "f", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("DCardConfig", "failed to get Aweme Json/Map", e);
            C1011360cJf c1011360cJf = new C1011360cJf();
            c1011360cJf.LIZ = "failed to get Aweme Json/Map";
            c1011360cJf.LIZLLL = Integer.valueOf(aweme.getAwemeType());
            C1011780cKL.LIZIZ(c1011360cJf);
        }
        return null;
    }
}
