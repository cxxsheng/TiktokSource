package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.0hbI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1214490hbI {
    public final List<String> LIZ;
    public final List<String> LIZIZ;
    public final HashMap<String, JSONObject> LIZJ;
    public final boolean LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Data{taskList=");
        sb.append(this.LIZ.toString());
        sb.append("delayTaskList=");
        sb.append(this.LIZIZ.toString());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C1214490hbI(List<String> list, List<String> list2, HashMap<String, JSONObject> map, boolean z) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = map;
        this.LIZLLL = z;
    }
}
