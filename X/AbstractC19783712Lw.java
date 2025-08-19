package X;

import com.bytedance.android.live.base.model.Extra;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;

/* renamed from: X.12Lw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public abstract class AbstractC19783712Lw extends AbstractC19783912Ly {
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EmptyResponse<");
        sb.append(this.LIZJ.getClass().getCanonicalName());
        sb.append("> : { log_id: ");
        sb.append(this.logId);
        sb.append(", extra: ");
        sb.append(this.LIZLLL);
        sb.append(" }");
        return StringBuilderCache.release(sb);
    }

    public AbstractC19783712Lw(final Extra extra) {
        new C12M5<Unit>(extra) { // from class: X.12Ly
            {
                Unit unit = Unit.INSTANCE;
            }
        };
    }
}
