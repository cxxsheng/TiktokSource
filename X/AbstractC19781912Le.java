package X;

import com.bytedance.android.gamecp.host_api.model.network.Extra;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;

/* renamed from: X.12Le, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public abstract class AbstractC19781912Le extends AbstractC19782412Lj {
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

    public AbstractC19781912Le(final Extra extra) {
        new AbstractC19782212Lh<Unit>(extra) { // from class: X.12Lj
            {
                Unit unit = Unit.INSTANCE;
            }
        };
    }
}
