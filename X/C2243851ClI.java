package X;

import com.bytedance.locallife.live.msgcenter.interfaces.ReleaseScene;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ClI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2243851ClI implements InterfaceC2243831ClG {
    public final Map<String, InterfaceC2243871ClK> a;

    public C2243851ClI() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("common_data_source", new C1299870jp0());
        this.a = linkedHashMap;
    }

    @Override // X.InterfaceC2243831ClG
    public final void LIZ(C2243891ClM subscriber) {
        Object obj;
        String str;
        InterfaceC2243871ClK interfaceC2243871ClK;
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        if (Intrinsics.areEqual(subscriber.LIZ, "live_life_listen_data")) {
            Map<String, Object> map = subscriber.LIZIZ;
            Object obj2 = null;
            if (map != null) {
                obj = map.get("data_name");
            } else {
                obj = null;
            }
            if (obj instanceof String) {
                str = (String) obj;
            } else {
                str = null;
            }
            Map<String, Object> map2 = subscriber.LIZIZ;
            if (map2 != null) {
                obj2 = map2.get("data_source_name");
            }
            if (!(obj2 instanceof String) || obj2 == null) {
                obj2 = "common_data_source";
            }
            if (str != null && (interfaceC2243871ClK = (InterfaceC2243871ClK) ((LinkedHashMap) this.a).get(obj2)) != null) {
                interfaceC2243871ClK.LIZLLL(subscriber, str);
            }
        }
    }

    @Override // X.InterfaceC2243831ClG
    public final boolean LIZIZ(C2243891ClM subscriber) {
        Object obj;
        String str;
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        if (Intrinsics.areEqual(subscriber.LIZ, "live_life_listen_data")) {
            Map<String, Object> map = subscriber.LIZIZ;
            Object obj2 = null;
            if (map != null) {
                obj = map.get("data_name");
            } else {
                obj = null;
            }
            if (obj instanceof String) {
                str = (String) obj;
            } else {
                str = null;
            }
            Map<String, Object> map2 = subscriber.LIZIZ;
            if (map2 != null) {
                obj2 = map2.get("data_source_name");
            }
            if (!(obj2 instanceof String) || obj2 == null) {
                obj2 = "common_data_source";
            }
            InterfaceC2243871ClK interfaceC2243871ClK = (InterfaceC2243871ClK) ((LinkedHashMap) this.a).get(obj2);
            if (interfaceC2243871ClK != null) {
                interfaceC2243871ClK.LIZJ(subscriber, str);
                return true;
            }
            return true;
        }
        return true;
    }

    @Override // X.InterfaceC2243831ClG
    public final void LIZLLL(ReleaseScene scene, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Iterator it = ((LinkedHashMap) this.a).entrySet().iterator();
        while (it.hasNext()) {
            ((InterfaceC2243871ClK) ((Map.Entry) it.next()).getValue()).LIZIZ(scene);
        }
    }

    @Override // X.InterfaceC2243831ClG
    public final boolean LIZJ(C2236851Ca0 msg, C2243891ClM c2243891ClM) {
        Object obj;
        String str;
        Object obj2;
        Object obj3;
        String str2;
        Object obj4;
        Object obj5;
        Object obj6;
        Intrinsics.checkNotNullParameter(msg, "msg");
        String str3 = msg.LIZ;
        Object obj7 = "common_data_source";
        Object data = null;
        Boolean bool = null;
        if (Intrinsics.areEqual(str3, "live_life_set_data")) {
            Map<String, Object> map = msg.LIZIZ;
            if (map != null) {
                obj3 = map.get("data_name");
            } else {
                obj3 = null;
            }
            if (obj3 instanceof String) {
                str2 = (String) obj3;
            } else {
                str2 = null;
            }
            Map<String, Object> map2 = msg.LIZIZ;
            if (map2 != null) {
                obj4 = map2.get("data_source_name");
            } else {
                obj4 = null;
            }
            if ((obj4 instanceof String) && obj4 != null) {
                obj7 = obj4;
            }
            Map<String, Object> map3 = msg.LIZIZ;
            if (map3 != null) {
                obj5 = map3.get("data");
            } else {
                obj5 = null;
            }
            Map<String, Object> map4 = msg.LIZJ;
            if (map4 != null) {
                obj6 = map4.get("is_app_life_cycle");
            } else {
                obj6 = null;
            }
            if (obj6 instanceof Boolean) {
                bool = (Boolean) obj6;
            }
            if (str2 != null && obj5 != null) {
                InterfaceC2243871ClK interfaceC2243871ClK = (InterfaceC2243871ClK) ((LinkedHashMap) this.a).get(obj7);
                if (interfaceC2243871ClK != null) {
                    interfaceC2243871ClK.LIZ(bool, obj5, str2);
                }
            } else {
                C2322351Foc.LIZ("data_center_error", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(MiPushCommandMessage.KEY_REASON, "data name or data is null")));
                return true;
            }
        } else {
            if (!Intrinsics.areEqual(str3, "live_life_get_data")) {
                return false;
            }
            Map<String, Object> map5 = msg.LIZIZ;
            if (map5 != null) {
                obj = map5.get("data_name");
            } else {
                obj = null;
            }
            if (obj instanceof String) {
                str = (String) obj;
            } else {
                str = null;
            }
            Map<String, Object> map6 = msg.LIZIZ;
            if (map6 != null) {
                obj2 = map6.get("data_source_name");
            } else {
                obj2 = null;
            }
            if ((obj2 instanceof String) && obj2 != null) {
                obj7 = obj2;
            }
            InterfaceC2243871ClK interfaceC2243871ClK2 = (InterfaceC2243871ClK) ((LinkedHashMap) this.a).get(obj7);
            if (interfaceC2243871ClK2 != null) {
                data = interfaceC2243871ClK2.getData(str);
            }
            if (msg.LIZLLL == null) {
                msg.LIZLLL = new HashMap<>();
            }
            HashMap<String, Object> map7 = msg.LIZLLL;
            if (map7 != null) {
                if (data == null) {
                    data = "";
                }
                map7.put("data", data);
            }
        }
        return true;
    }
}
