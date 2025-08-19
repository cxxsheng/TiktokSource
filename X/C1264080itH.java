package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Set;
import org.json.JSONObject;

/* renamed from: X.0itH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1264080itH {
    public static boolean LJ;
    public final Set<String> LIZ;
    public final boolean LIZIZ;
    public final JSONObject LIZJ;
    public final boolean LIZLLL;

    public C1264080itH() {
        this.LIZLLL = true;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnsureConfig{sampledLogType=");
        sb.append(this.LIZ);
        sb.append(", isCoreExceptionEnable=");
        sb.append(this.LIZIZ);
        sb.append(", exceptionMessage=");
        sb.append(this.LIZJ);
        sb.append(", isAllEnable=");
        sb.append(this.LIZLLL);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ(String str) {
        if (LJ) {
            return false;
        }
        if (this.LIZLLL) {
            return true;
        }
        if ("core_exception_monitor".equals(str)) {
            return this.LIZIZ;
        }
        Set<String> set = this.LIZ;
        if (set == null || !set.contains(str)) {
            return false;
        }
        return true;
    }

    public final boolean LIZIZ(String str, String str2) {
        JSONObject jSONObject;
        if (LJ || !LIZ(str)) {
            return false;
        }
        if (!this.LIZLLL && (jSONObject = this.LIZJ) != null) {
            if (Math.random() > jSONObject.optDouble(str2, 1.0d)) {
                return false;
            }
        }
        return true;
    }

    public C1264080itH(Set<String> set, JSONObject jSONObject, boolean z) {
        this.LIZ = set;
        this.LIZIZ = z;
        if (jSONObject != null) {
            this.LIZJ = jSONObject;
        } else {
            this.LIZJ = new JSONObject();
        }
    }
}
