package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.format.base.network.Extra;
import com.ss.android.ugc.aweme.im.format.base.network.ExtraResponse;

/* renamed from: X.12MK, reason: invalid class name */
/* loaded from: classes35.dex */
public abstract class C12MK<DATA, EXTRA extends Extra> extends ExtraResponse<DATA, EXTRA> {
    public C12MK() {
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

    public C12MK(Object obj, Extra extra) {
        super(obj, extra);
    }
}
