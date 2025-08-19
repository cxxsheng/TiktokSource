package X;

import com.bytedance.android.gamecp.common.network.networklib.response.ExtraResponse;
import com.bytedance.android.gamecp.host_api.model.network.Extra;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.12Lf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public abstract class AbstractC19782012Lf<DATA, EXTRA extends Extra> extends ExtraResponse<DATA, EXTRA> {
    public AbstractC19782012Lf() {
        throw null;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExtraResponse<");
        sb.append(this.LIZ.getClass().getCanonicalName());
        sb.append(", ");
        sb.append(this.LIZIZ.getClass().getCanonicalName());
        sb.append("> : { log_id: ");
        sb.append(this.logId);
        sb.append(", data: ");
        sb.append(this.LIZ);
        sb.append(", extra: ");
        sb.append(this.LIZIZ);
        sb.append(" }");
        return StringBuilderCache.release(sb);
    }

    public AbstractC19782012Lf(Object obj, Extra extra) {
        super(obj, extra);
    }
}
