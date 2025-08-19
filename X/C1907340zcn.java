package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.poi.mob.SingleParamsConfig;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zcn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1907340zcn {
    public C412020Fyv LIZIZ;
    public C1015720cQh LIZJ;
    public final Map<String, String> LIZ = new LinkedHashMap();
    public final C1015320cQ3 LIZLLL = new InterfaceC1015310cQ2() { // from class: X.0cQ3
        @Override // X.InterfaceC1015310cQ2
        public final void LIZ(Context context, C1014730cP6 trackModel) {
            Intrinsics.checkNotNullParameter(trackModel, "trackModel");
            for (Map.Entry entry : ((LinkedHashMap) this.LIZ.LIZ).entrySet()) {
                trackModel.LIZIZ.LIZ(entry.getValue(), (String) entry.getKey());
            }
            C412020Fyv c412020Fyv = this.LIZ.LIZIZ;
            if (c412020Fyv != null) {
                for (Map.Entry<String, String> entry2 : c412020Fyv.LIZ.entrySet()) {
                    SingleParamsConfig singleParamsConfig = c412020Fyv.LIZIZ.get(entry2.getKey());
                    if (singleParamsConfig != null && !singleParamsConfig.LIZ()) {
                        if (singleParamsConfig.LIZIZ() == 0) {
                            AbstractC1015100cPh abstractC1015100cPh = trackModel.LIZIZ;
                            String key = entry2.getKey();
                            Intrinsics.checkNotNullExpressionValue(key, "paramEntry.key");
                            abstractC1015100cPh.LIZ(entry2.getValue(), key);
                        } else {
                            AbstractC1015100cPh abstractC1015100cPh2 = trackModel.LIZIZ;
                            String key2 = entry2.getKey();
                            Intrinsics.checkNotNullExpressionValue(key2, "paramEntry.key");
                            abstractC1015100cPh2.put(key2, entry2.getValue());
                        }
                    }
                }
            }
        }
    };

    public final void LJ(C412020Fyv mobManager) {
        Intrinsics.checkNotNullParameter(mobManager, "mobManager");
        this.LIZIZ = mobManager;
    }

    public final void LIZ(Context context) {
        C1015710cQg c1015710cQg = new C1015710cQg(context);
        C1015320cQ3 eventTrackNode = this.LIZLLL;
        Intrinsics.checkNotNullParameter(eventTrackNode, "eventTrackNode");
        ((ArrayList) c1015710cQg.LIZIZ).add(eventTrackNode);
        this.LIZJ = c1015710cQg.LIZ();
    }

    public final void LIZLLL(PoiBundle poiBundle) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        Map<String, String> map = this.LIZ;
        String str9 = null;
        if (poiBundle != null) {
            str = poiBundle.from;
        } else {
            str = null;
        }
        String str10 = "";
        if (str == null) {
            str = "";
        }
        map.put("enter_from", str);
        Map<String, String> map2 = this.LIZ;
        if (poiBundle == null || (str2 = poiBundle.poiId) == null) {
            str2 = "";
        }
        map2.put("poi_id", str2);
        Map<String, String> map3 = this.LIZ;
        if (poiBundle == null || (str3 = poiBundle.backendType) == null) {
            str3 = "";
        }
        map3.put("poi_backend_type", str3);
        Map<String, String> map4 = this.LIZ;
        InterfaceC207658167p interfaceC207658167pLJIILL = HostServiceUtilsKt.LJIILL();
        if (poiBundle != null) {
            str9 = poiBundle.cityCode;
        }
        if (interfaceC207658167pLJIILL.LIZ(str9)) {
            str4 = ProfileManager.VERSION;
        } else {
            str4 = "0";
        }
        map4.put("poi_device_samecity", str4);
        Map<String, String> map5 = this.LIZ;
        if (poiBundle == null || (str5 = poiBundle.awemeid) == null) {
            str5 = "";
        }
        map5.put("group_id", str5);
        Map<String, String> map6 = this.LIZ;
        if (poiBundle == null || (str6 = poiBundle.authorId) == null) {
            str6 = "";
        }
        map6.put("author_id", str6);
        Map<String, String> map7 = this.LIZ;
        if (poiBundle == null || (str7 = poiBundle.sessionId) == null) {
            str7 = "";
        }
        map7.put("poi_enter_id", str7);
        Map<String, String> map8 = this.LIZ;
        if (poiBundle != null && (str8 = poiBundle.bizCode) != null) {
            str10 = str8;
        }
        map8.put("biz_code", str10);
    }

    public final void LIZIZ(String eventName, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        HashMap<String, String> map = new HashMap<>();
        map.putAll(this.LIZ);
        map.putAll(params);
        C412020Fyv c412020Fyv = this.LIZIZ;
        if (c412020Fyv != null) {
            c412020Fyv.LIZ(null, map);
        }
        C1015280cPz.LIZJ(eventName, map);
    }

    public final void LIZJ(String type, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(params, "params");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(this.LIZ);
        linkedHashMap.putAll(params);
        linkedHashMap.put("scene_type", type);
        C1015280cPz.LIZJ("poi_fata_error", linkedHashMap);
        InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ = HostServiceUtilsKt.LJIIIIZZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scene_type: ");
        sb.append(type);
        sb.append(" params: ");
        sb.append(params);
        interfaceC1912620zlJLJIIIIZZ.e("poi_fata_error", StringBuilderCache.release(sb));
    }
}
