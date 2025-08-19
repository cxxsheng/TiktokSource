package X;

import com.bytedance.bdp.appbase.strategy.sensitive.NetInfoCollector;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Idw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C475450Idw {
    public final String LIZ;
    public final HashMap<String, String> LIZIZ;
    public final HashMap<String, String> LIZJ;
    public final HashMap<String, String> LIZLLL;
    public final SecureRandom LJ;

    public C475450Idw() {
        throw null;
    }

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C475450Idw) {
            return CheckNpe.checkEqual(((C475450Idw) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NetInfoCollector$NetRecord:%s,%s,%s,%s", LIZIZ());
    }

    public final JSONObject LIZ() throws JSONException {
        int size = this.LIZIZ.size() + this.LIZJ.size() + this.LIZLLL.size();
        JSONObject jSONObjectPut = new JSONObject().put("image", LIZJ(size, this.LIZIZ)).put("api", LIZJ(size, this.LIZJ)).put(UGCMonitor.TYPE_VIDEO, LIZJ(size, this.LIZLLL));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "JSONObject()\n           …sampleMap(videos, total))");
        return jSONObjectPut;
    }

    public C475450Idw(String pageId) {
        HashMap<String, String> map = new HashMap<>();
        HashMap<String, String> map2 = new HashMap<>();
        HashMap<String, String> map3 = new HashMap<>();
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        this.LIZ = pageId;
        this.LIZIZ = map;
        this.LIZJ = map2;
        this.LIZLLL = map3;
        this.LJ = new SecureRandom();
    }

    public final JSONObject LIZJ(int i, Map map) throws JSONException {
        Map map2 = MapsKt__MapsKt.toMap(map);
        if (i <= NetInfoCollector.LJIIJ) {
            return new JSONObject(map2);
        }
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : map2.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (this.LJ.nextInt(i) < NetInfoCollector.LJIIJ) {
                jSONObject.put(str, value);
            }
        }
        return jSONObject;
    }
}
