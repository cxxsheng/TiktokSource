package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* renamed from: X.0Nzw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C616490Nzw {

    @SerializedName("action_type")
    public final String LIZ;

    @SerializedName("action_params")
    public final Map<String, Object> LIZIZ;

    public final Map<String, Object> LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PageEventAction(actionType=");
        sb.append(this.LIZ);
        sb.append(", actionParams=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C616490Nzw(C616480Nzv c616480Nzv, String str, Map<String, ? extends Object> map) {
        this.LIZ = str;
        this.LIZIZ = map;
    }
}
