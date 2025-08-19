package X;

import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0ei8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1103410ei8 {
    public final JSONObject LIZ;
    public final Map<String, Object> LIZIZ;

    public C1103410ei8(JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = data;
        this.LIZIZ = new HashMap();
    }

    public final Long LIZ(Long l) {
        Object objLIZIZ = LIZIZ("res_load_perf.res_load_finish");
        Object objLIZIZ2 = LIZIZ("res_load_perf.res_load_start");
        if (objLIZIZ != null && objLIZIZ2 != null && (objLIZIZ instanceof Number) && (objLIZIZ2 instanceof Number)) {
            return Long.valueOf(((Number) objLIZIZ).longValue() - ((Number) objLIZIZ2).longValue());
        }
        return l;
    }

    public final Object LIZIZ(String path) {
        boolean z;
        Intrinsics.checkNotNullParameter(path, "path");
        if (path.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        if (((HashMap) this.LIZIZ).containsKey(path)) {
            return ((HashMap) this.LIZIZ).get(path);
        }
        if (this.LIZ.has(path)) {
            Object o = this.LIZ.opt(path);
            if (!((HashMap) this.LIZIZ).containsKey(path)) {
                Map<String, Object> map = this.LIZIZ;
                Intrinsics.checkNotNullExpressionValue(o, "o");
                ((HashMap) map).put(path, o);
            }
            return o;
        }
        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) path, ".", 0, false, 6, (Object) null);
        if (iLastIndexOf$default < 0) {
            return null;
        }
        String strSubstring = path.substring(0, iLastIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        Object objLIZIZ = LIZIZ(strSubstring);
        if (objLIZIZ == null || !(objLIZIZ instanceof JSONObject)) {
            return null;
        }
        String strSubstring2 = path.substring(iLastIndexOf$default + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        Object objOpt = ((JSONObject) objLIZIZ).opt(strSubstring2);
        if (objOpt != null && !((HashMap) this.LIZIZ).containsKey(path)) {
            ((HashMap) this.LIZIZ).put(path, objOpt);
        }
        return objOpt;
    }

    public final Long LIZJ(Long l, String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        Object objLIZIZ = LIZIZ(path);
        if (objLIZIZ != null && (objLIZIZ instanceof Number)) {
            return Long.valueOf(((Number) objLIZIZ).longValue());
        }
        return l;
    }

    public final String LJ(String path, String str) {
        Intrinsics.checkNotNullParameter(path, "path");
        Object objLIZIZ = LIZIZ(path);
        if (objLIZIZ != null && (objLIZIZ instanceof String)) {
            return (String) objLIZIZ;
        }
        return str;
    }
}
