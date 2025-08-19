package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Stack;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0iM9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1243540iM9 {
    public final Stack<C1243540iM9> LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final JSONObject LIZLLL;

    public C1243540iM9() {
        this(null, 7);
    }

    public final void LIZ() throws JSONException {
        if (this.LIZ.isEmpty()) {
            return;
        }
        C1243540iM9 c1243540iM9Pop = this.LIZ.pop();
        JSONObject jSONObject = this.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sub_");
        sb.append(c1243540iM9Pop.LIZIZ);
        jSONObject.put(StringBuilderCache.release(sb), System.currentTimeMillis() - c1243540iM9Pop.LIZJ);
    }

    public final void LIZIZ(String str) {
        this.LIZ.push(new C1243540iM9(str, 6));
    }

    public C1243540iM9(String str, int i) {
        long jCurrentTimeMillis;
        JSONObject jSONObject;
        str = (i & 1) != 0 ? "main_cost" : str;
        if ((i & 2) != 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = 0;
        }
        if ((i & 4) != 0) {
            jSONObject = new JSONObject();
        } else {
            jSONObject = null;
        }
        this.LIZIZ = str;
        this.LIZJ = jCurrentTimeMillis;
        this.LIZLLL = jSONObject;
        this.LIZ = new Stack<>();
    }
}
