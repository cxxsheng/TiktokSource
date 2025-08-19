package X;

import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.12M4, reason: invalid class name */
/* loaded from: classes35.dex */
public abstract class C12M4<DATA, EXTRA extends Extra> extends ExtraResponse<DATA, EXTRA> {
    public C12M4() {
        throw null;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExtraResponse<");
        sb.append(this.LIZJ.getClass().getCanonicalName());
        sb.append(", ");
        sb.append(this.LIZLLL.getClass().getCanonicalName());
        sb.append("> : { log_id: ");
        sb.append(this.logId);
        sb.append(", data: ");
        sb.append(this.LIZJ);
        sb.append(", extra: ");
        sb.append(this.LIZLLL);
        sb.append(" }");
        return StringBuilderCache.release(sb);
    }

    public C12M4(Object obj, Extra extra) {
        super(obj, extra);
    }
}
