package X;

import com.bytedance.apm6.hub.config.internal.ConfigManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONObject;

/* renamed from: X.0iyt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1267560iyt implements InterfaceC1267570iyu {
    public volatile C432701fW LIZ;

    @Override // X.InterfaceC1267570iyu
    public final C432701fW getConfig() {
        return this.LIZ;
    }

    public C1267560iyt() {
        ConfigManager.getInstance().init();
        ConfigManager.getInstance().registerConfigListener(new InterfaceC1267160iyF() { // from class: X.0iys
            @Override // X.InterfaceC1267160iyF
            public final void LIZ(JSONObject jSONObject) {
                C1267560iyt c1267560iyt = this.LIZ;
                c1267560iyt.getClass();
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("custom_event_settings");
                if (jSONObjectOptJSONObject != null) {
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("allow_service_name");
                    HashSet hashSet = new HashSet();
                    if (jSONObjectOptJSONObject2 != null) {
                        Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
                        while (itKeys.hasNext()) {
                            hashSet.add(itKeys.next());
                        }
                    }
                    HashSet hashSet2 = new HashSet();
                    JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("allow_log_type");
                    if (jSONObjectOptJSONObject3 != null) {
                        Iterator<String> itKeys2 = jSONObjectOptJSONObject3.keys();
                        while (itKeys2.hasNext()) {
                            String next = itKeys2.next();
                            if (jSONObjectOptJSONObject3.optInt(next) == 1) {
                                hashSet2.add(next);
                            }
                        }
                    }
                    HashMap map = new HashMap();
                    JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject.optJSONObject("custom_allow_log_type");
                    if (jSONObjectOptJSONObject4 != null) {
                        Iterator<String> itKeys3 = jSONObjectOptJSONObject4.keys();
                        while (itKeys3.hasNext()) {
                            String next2 = itKeys3.next();
                            map.put(next2, jSONObjectOptJSONObject4.optString(next2));
                        }
                    }
                    c1267560iyt.LIZ = new C432701fW(hashSet, hashSet2, map);
                    if (C1284350jPy.LIZ()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("received customEventSettings=");
                        sb.append(jSONObjectOptJSONObject);
                        C1284320jPv.LIZ("APM-Config", StringBuilderCache.release(sb));
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("parsed CommonEventConfig=");
                        sb2.append(c1267560iyt.LIZ);
                        C1284320jPv.LIZ("APM-Config", StringBuilderCache.release(sb2));
                    }
                    C1284060jPV.LJIIIIZZ(c1267560iyt.LIZ);
                }
            }
        });
    }
}
