package X;

import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

/* renamed from: X.0iN4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1244110iN4 implements InterfaceC1244050iMy {
    public JSONObject LIZ;

    public abstract void LIZIZ(JSONObject jSONObject);

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass().getSimpleName());
        sb.append(' ');
        sb.append(this.LIZ);
        return StringBuilderCache.release(sb);
    }
}
