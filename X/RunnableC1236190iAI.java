package X;

import android.net.Uri;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0iAI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1236190iAI implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1236380iAb a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Map c;
    public final /* synthetic */ String d;

    public RunnableC1236190iAI(C1236380iAb c1236380iAb, String str, String str2, Map map) {
        this.a = c1236380iAb;
        this.b = str;
        this.c = map;
        this.d = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String strLJ;
        Object obj;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, ? extends Object> map = this.a.LJIILJJIL;
        if (map != null && (obj = map.get("__CONTAINER_LOAD_URL__")) != null) {
            linkedHashMap.put("hybrid_page_id", obj.toString());
        }
        Map<String, ? extends Object> map2 = this.a.LJIILJJIL;
        if (map2 != null) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry<String, ? extends Object> entry : map2.entrySet()) {
                if (!Intrinsics.areEqual(entry.getKey(), "__CONTAINER_LOAD_URL__")) {
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
            }
            for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                Object key = entry2.getKey();
                Object value = entry2.getValue();
                if (value != null) {
                    strLJ = C1242220iK1.LJ(value);
                } else {
                    strLJ = null;
                }
                linkedHashMap.put(key, strLJ);
            }
        }
        Uri uri = this.a.LJIILL;
        if (uri != null) {
            linkedHashMap.put("jump_url", uri.toString());
        }
        String str = this.a.LJ;
        if (str != null) {
            linkedHashMap.put("cert_token", str);
        }
        linkedHashMap.put("show_page", this.b);
        Map map3 = this.c;
        if (map3 != null) {
            linkedHashMap.putAll(map3);
        }
        boolean z = C1236240iAN.LIZ;
        C1236240iAN.LIZIZ(new JSONObject(C1242220iK1.LJ(linkedHashMap)), null, this.d);
    }
}
