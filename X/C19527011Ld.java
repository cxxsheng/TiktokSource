package X;

import com.GlobalProxyLancet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11Ld, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19527011Ld {
    public final Map<String, String> LIZ = new LinkedHashMap();
    public final ConcurrentHashMap<String, ConcurrentHashMap<String, String>> LIZIZ = new ConcurrentHashMap<>();
    public long LIZJ;
    public long LIZLLL;
    public long LJ;

    public final long LIZ() {
        return this.LJ;
    }

    public final Map<String, String> LIZIZ() throws JSONException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ConcurrentHashMap<String, String>> entry : this.LIZIZ.entrySet()) {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry<String, String> entry2 : entry.getValue().entrySet()) {
                jSONObject.put(entry2.getKey(), entry2.getValue());
            }
            String key = entry.getKey();
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "jsonObject.toString()");
            linkedHashMap.put(key, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
        return linkedHashMap;
    }

    public final void LJ(long j, String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ.put(tag, String.valueOf(j));
    }

    public final void LIZLLL(long j, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (Intrinsics.areEqual(name, "main")) {
            this.LIZJ = j;
        } else {
            this.LIZLLL = Math.max(this.LIZLLL, j);
        }
    }

    public final void LIZJ(long j, String stage, String name) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(name, "name");
        ConcurrentHashMap<String, String> concurrentHashMap = this.LIZIZ.get(stage);
        if (concurrentHashMap == null) {
            concurrentHashMap = new ConcurrentHashMap<>();
            this.LIZIZ.put(stage, concurrentHashMap);
        }
        concurrentHashMap.put(name, String.valueOf(j));
    }
}
