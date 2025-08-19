package X;

import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

/* renamed from: X.1GYL, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GYL extends C1GYK {
    @Override // X.C1GYV
    public final void LIZ(JSONObject jSONObject) {
    }

    public C1GYL() {
        super("containerError");
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("event_type:");
        sb.append(this.LIZ);
        return StringBuilderCache.release(sb);
    }
}
