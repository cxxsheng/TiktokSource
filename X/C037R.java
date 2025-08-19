package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.037R, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C037R {

    @SerializedName("name")
    public final String LIZ;

    @SerializedName("params")
    public final Map<String, Object> LIZIZ;

    @SerializedName("no_params")
    public final Map<String, Object> LIZJ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final Map<String, Object> LIZIZ() {
        return this.LIZIZ;
    }

    public C037R() {
        this(null, null, null);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TargetEvent(targetName='");
        sb.append(this.LIZ);
        sb.append("', targetParams=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZJ(String str, JSONObject jSONObject) {
        Object objOpt;
        Object objOpt2;
        if (!Intrinsics.areEqual(str, this.LIZ)) {
            return false;
        }
        Map<String, Object> map = this.LIZIZ;
        if (map != null) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                if (jSONObject != null) {
                    objOpt2 = jSONObject.opt(entry.getKey());
                } else {
                    objOpt2 = null;
                }
                if (!Intrinsics.areEqual(objOpt2, entry.getValue())) {
                    return false;
                }
            }
        }
        Map<String, Object> map2 = this.LIZJ;
        if (map2 != null) {
            for (Map.Entry<String, Object> entry2 : map2.entrySet()) {
                if (jSONObject != null) {
                    objOpt = jSONObject.opt(entry2.getKey());
                } else {
                    objOpt = null;
                }
                if (Intrinsics.areEqual(objOpt, entry2.getValue())) {
                    return false;
                }
            }
            return true;
        }
        return true;
    }

    public C037R(String str, Map<String, Object> map, Map<String, ? extends Object> map2) {
        this.LIZ = str;
        this.LIZIZ = map;
        this.LIZJ = map2;
    }
}
