package X;

import com.bytedance.android.live.base.model.Extra;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.12Lz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public abstract class AbstractC19784012Lz<DATA> extends C12M5<DATA> {
    public AbstractC19784012Lz() {
        throw null;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SimpleResponse<");
        sb.append(this.LIZJ.getClass().getCanonicalName());
        sb.append("> : { log_id: ");
        sb.append(this.logId);
        sb.append(", data: ");
        sb.append(this.LIZJ);
        sb.append(", extra: ");
        sb.append(this.LIZLLL);
        sb.append(" }");
        return StringBuilderCache.release(sb);
    }

    public AbstractC19784012Lz(Object obj, Extra extra) {
        super(obj, extra);
    }
}
