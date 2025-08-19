package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONObject;

/* renamed from: X.0zcq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1907370zcq {
    public final Map<String, String> LIZ = new LinkedHashMap();
    public boolean LIZIZ;

    public final void LIZ(String event, String str, Map map) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(event, "event");
        if (map != null) {
            obj = map.get("node_tag");
        } else {
            obj = null;
        }
        if (!Intrinsics.areEqual(obj, "default_status_view")) {
            if (map != null) {
                obj2 = map.get("node_tag");
            } else {
                obj2 = null;
            }
            if (!Intrinsics.areEqual(obj2, "goods_detail_status_view")) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (map != null) {
                    for (Map.Entry entry : map.entrySet()) {
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        if (value != null) {
                            linkedHashMap.put(key, value);
                        }
                    }
                }
                linkedHashMap.put("event", event);
                for (Map.Entry entry2 : ((LinkedHashMap) this.LIZ).entrySet()) {
                    C1022990ccQ.LIZLLL(linkedHashMap, entry2.getKey(), entry2.getValue());
                }
                C1015280cPz.LIZJ("poi_goods_detail_error", linkedHashMap);
                InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ = HostServiceUtilsKt.LJIIIIZZ();
                if (interfaceC1912620zlJLJIIIIZZ != null) {
                    interfaceC1912620zlJLJIIIIZZ.e("poi_goods_detail_error", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C600502Fs.LIZLLL(linkedHashMap).put("detail", str)));
                }
                if (this.LIZIZ) {
                    return;
                }
                try {
                    HostServiceUtilsKt.LJIIIZ().LIZ("poi_goods_detail_error", new JSONObject(TypeIntrinsics.asMutableMap(linkedHashMap)), null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.lo.pd.mob.abn", "m", "java/lang/Exception", ProfileManager.VERSION);
                    InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ2 = HostServiceUtilsKt.LJIIIIZZ();
                    if (interfaceC1912620zlJLJIIIIZZ2 != null) {
                        interfaceC1912620zlJLJIIIIZZ2.e("poi_goods_detail_error", "error when use Apm to monitorEvent", e);
                    }
                }
            }
        }
    }
}
