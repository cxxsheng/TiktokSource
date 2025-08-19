package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.bytedance.scx.utils.SCXMonitor;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0FoU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C405550FoU {
    public static final Map<String, C404370Fma> LIZ = new LinkedHashMap();

    public static void LIZIZ(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        LIZ.remove(tag);
    }

    public static void LJ(String tag, Map map) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        C404370Fma c404370Fma = new C404370Fma(System.currentTimeMillis(), new ArrayList(), map);
        c404370Fma.LIZIZ.add(new C405560FoV("start", System.currentTimeMillis(), null));
        LIZ.put(tag, c404370Fma);
    }

    public static void LIZJ(String tag, Map map) {
        ArrayList<C405560FoV> arrayList;
        Intrinsics.checkNotNullParameter(tag, "tag");
        C404370Fma c404370Fma = (C404370Fma) ((LinkedHashMap) LIZ).get(tag);
        C405560FoV c405560FoV = null;
        if (c404370Fma != null && (arrayList = c404370Fma.LIZIZ) != null) {
            arrayList.add(new C405560FoV("end", System.currentTimeMillis(), null));
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (c404370Fma != null) {
            jSONObject.put("total_time", System.currentTimeMillis() - c404370Fma.LIZ);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject.put("detail", jSONObject3);
            Iterator<C405560FoV> it = c404370Fma.LIZIZ.iterator();
            while (it.hasNext()) {
                C405560FoV next = it.next();
                if (c405560FoV != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(c405560FoV.LIZ);
                    sb.append('-');
                    sb.append(next.LIZ);
                    jSONObject3.put(StringBuilderCache.release(sb), next.LIZIZ - c405560FoV.LIZIZ);
                }
                LIZLLL(next.LIZJ, jSONObject, jSONObject2);
                c405560FoV = next;
            }
            LIZLLL(c404370Fma.LIZJ, jSONObject, jSONObject2);
            LIZLLL(map, jSONObject, jSONObject2);
            LIZ.remove(tag);
            jSONObject2.put(Scene.SCENE_SERVICE, tag);
            jSONObject2.put("duration", jSONObject.optLong("total_time"));
            jSONObject2.put(MiPushMessage.KEY_EXTRA, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            SCXMonitor.LIZJ(jSONObject2);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(tag);
            sb2.append(" 耗时统计:");
            sb2.append(jSONObject);
            C19802412Tb.LIZ("TimeStatistics", StringBuilderCache.release(sb2));
        }
    }

    public static void LIZ(String tag, String splitName, Map map) {
        ArrayList<C405560FoV> arrayList;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(splitName, "splitName");
        C404370Fma c404370Fma = (C404370Fma) ((LinkedHashMap) LIZ).get(tag);
        if (c404370Fma != null && (arrayList = c404370Fma.LIZIZ) != null) {
            arrayList.add(new C405560FoV(splitName, System.currentTimeMillis(), map));
        }
    }

    public static void LIZLLL(Map map, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                if (entry.getValue() instanceof C405570FoW) {
                    Object value = entry.getValue();
                    Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.bytedance.scx.utils.TimeStatistics.ValueModel");
                    C405570FoW c405570FoW = (C405570FoW) value;
                    jSONObject.put((String) entry.getKey(), c405570FoW.LIZ);
                    if (c405570FoW.LIZIZ) {
                        jSONObject2.put((String) entry.getKey(), c405570FoW.LIZ);
                    }
                } else {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
            }
        }
    }
}
