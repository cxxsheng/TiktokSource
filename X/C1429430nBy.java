package X;

import com.bytedance.ies.web.jsbridge2.IDataConverter;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0nBy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1429430nBy {
    public final IDataConverter LIZ;
    public boolean LIZIZ;

    public C1429430nBy(IDataConverter iDataConverter) {
        this.LIZ = iDataConverter;
    }

    public final <T> String LIZIZ(T t2) {
        String string;
        if (t2 == null) {
            return "{}";
        }
        if (!(t2 instanceof JSONObject) && !(t2 instanceof JSONArray)) {
            string = this.LIZ.toRawData(t2);
        } else {
            string = t2.toString();
        }
        LIZ(string);
        return string;
    }

    public static void LIZ(String str) {
        if (!str.startsWith("{") || !str.endsWith("}")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Param is not allowed to be List or JSONArray, rawString:\n ");
            sb.append(str);
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(StringBuilderCache.release(sb));
            if (C1429440nBz.LIZ) {
                throw illegalArgumentException;
            }
        }
    }
}
