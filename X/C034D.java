package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.034D, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C034D {
    public String LIZ = "";
    public String LIZIZ = "";
    public JSONObject LIZJ;
    public List<Pair<String, String>> LIZLLL;
    public boolean LJ;

    public final String toString() throws JSONException {
        StringBuilder sb = new StringBuilder();
        List<Pair<String, String>> list = this.LIZLLL;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append('[');
                sb2.append((String) pair.getFirst());
                sb2.append(':');
                sb2.append((String) pair.getSecond());
                sb2.append(']');
                sb.append(StringBuilderCache.release(sb2));
            }
        }
        JSONObject jSONObject = this.LIZJ;
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObject.get(next);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append('[');
                sb3.append(next);
                sb3.append(':');
                sb3.append(obj);
                sb3.append(']');
                sb.append(StringBuilderCache.release(sb3));
            }
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append('[');
        sb4.append(this.LIZ);
        sb4.append(']');
        sb4.append((Object) sb);
        sb4.append(' ');
        sb4.append(this.LIZIZ);
        return StringBuilderCache.release(sb4);
    }
}
