package X;

import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

/* renamed from: X.03Vi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C895903Vi {
    public final String LIZ;
    public final JSONObject LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JsBroadCastEvent{event='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", params=");
        sb.append(this.LIZIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C895903Vi(String str, JSONObject jSONObject) {
        this.LIZ = str;
        this.LIZIZ = jSONObject;
    }
}
