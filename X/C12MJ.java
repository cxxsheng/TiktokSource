package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.format.base.network.Extra;
import kotlin.Unit;

/* renamed from: X.12MJ, reason: invalid class name */
/* loaded from: classes35.dex */
public abstract class C12MJ extends C12MR {
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EmptyResponse<");
        sb.append(this.LIZ.getClass().getCanonicalName());
        sb.append("> : { log_id: ");
        sb.append(this.logId);
        sb.append(", extra: ");
        sb.append(this.LIZIZ);
        sb.append(" }");
        return StringBuilderCache.release(sb);
    }

    public C12MJ(Extra extra) {
        new C12MO<Unit>(extra) { // from class: X.12MR
            {
                Unit unit = Unit.INSTANCE;
            }
        };
    }
}
