package X;

import com.bytedance.android.gamecp.host_api.model.network.Extra;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.12Lg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public abstract class AbstractC19782112Lg<DATA> extends AbstractC19782212Lh<DATA> {
    public AbstractC19782112Lg() {
        throw null;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SimpleResponse<");
        sb.append(this.LIZ.getClass().getCanonicalName());
        sb.append("> : { log_id: ");
        sb.append(this.logId);
        sb.append(", data: ");
        sb.append(this.LIZ);
        sb.append(", extra: ");
        sb.append(this.LIZIZ);
        sb.append(" }");
        return StringBuilderCache.release(sb);
    }

    public AbstractC19782112Lg(Object obj, Extra extra) {
        super(obj, extra);
    }
}
