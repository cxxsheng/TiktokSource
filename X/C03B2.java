package X;

import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.util.ThreadSafeLinkedHashMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.03B2, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03B2 implements C03BB {
    public final ThreadSafeLinkedHashMap<String, C8150030f> LIZ = new ThreadSafeLinkedHashMap<>(5);

    @Override // X.C03BB
    public final void setUrl(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        LIZJ(path);
    }

    public final C8150030f LIZJ(String str) {
        C8150030f c8150030f = this.LIZ.get(str);
        if (c8150030f == null) {
            C8150030f c8150030f2 = new C8150030f(null);
            this.LIZ.put(str, c8150030f2);
            return c8150030f2;
        }
        return c8150030f;
    }

    @Override // X.C03BB
    public final void LIZ(String path, boolean z) {
        Intrinsics.checkNotNullParameter(path, "path");
        LIZJ(path).LJ = z;
    }

    @Override // X.C03BB
    public final void LIZIZ(String path, Map<String, ? extends Object> sequences) throws JSONException {
        List<String> list;
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(sequences, "sequences");
        Set<String> sequences2 = sequences.keySet();
        Intrinsics.checkNotNullParameter(sequences2, "sequences");
        LIZJ(path).LIZIZ.addAll(sequences2);
        for (Map.Entry<String, ? extends Object> entry : sequences.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof JSONObject) {
                LIZJ(path).LJI.put(key, ((JSONObject) value).length());
                LIZJ(path).LJII.put(key, "jsonobject");
            } else if (value instanceof JSONArray) {
                LIZJ(path).LJI.put(key, ((JSONArray) value).length());
                LIZJ(path).LJII.put(key, "jsonarray");
            } else if (value instanceof String) {
                LIZJ(path).LJI.put(key, ((String) value).length());
                LIZJ(path).LJII.put(key, "string");
            } else {
                LIZJ(path).LJI.put(key, -1);
                LIZJ(path).LJII.put(key, "else");
            }
        }
        HashMap<String, List<String>> map = C03B3.LIZLLL;
        if (map != null && map.containsKey(path) && (list = map.get(path)) != null) {
            for (String str : list) {
                Object obj = sequences.get(str);
                if (obj != null) {
                    LIZJ(path).LJFF.put(str, obj);
                }
            }
        }
    }
}
