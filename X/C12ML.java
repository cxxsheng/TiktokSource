package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.format.base.network.Extra;

/* renamed from: X.12ML, reason: invalid class name */
/* loaded from: classes35.dex */
public abstract class C12ML<DATA> extends C12MO<DATA> {
    public C12ML() {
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

    public C12ML(Object obj, Extra extra) {
        super(obj, extra);
    }
}
