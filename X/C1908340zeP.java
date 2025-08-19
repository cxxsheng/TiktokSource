package X;

import com.GlobalProxyLancet;
import com.bytedance.scene.Scene;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONObject;

/* renamed from: X.0zeP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1908340zeP {
    public static final Map LIZ(C1908380zeT c1908380zeT, boolean z) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
        Intrinsics.checkNotNullParameter(c1908380zeT, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(Scene.SCENE_SERVICE, "poi_detail");
        linkedHashMap.put("location_permission", Integer.valueOf(z ? 1 : 0));
        linkedHashMap.put("service_type", c1908380zeT.LJFF);
        Map<String, Object> map = c1908380zeT.LIZIZ;
        if (!TypeIntrinsics.isMutableMap(map) || map == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map))) == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        }
        linkedHashMap.put("params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        Map<String, Object> map2 = c1908380zeT.LIZJ;
        if (!TypeIntrinsics.isMutableMap(map2) || map2 == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map2))) == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("service_type", c1908380zeT.LJFF))));
        }
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "(this.ditoParams as? Mut… serviceType)).toString()");
        linkedHashMap.put("dito_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
        Object obj = c1908380zeT.LIZIZ.get("dito_retry");
        if (obj != null) {
            linkedHashMap.put("dito_retry", obj);
        }
        return linkedHashMap;
    }
}
