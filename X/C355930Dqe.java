package X;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dqe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C355930Dqe extends AbstractC356090Dqu {
    public final TextView LIZIZ;

    @Override // X.AbstractC356380DrN
    public final View LIZ() {
        return this.LIZIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C355930Dqe(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZIZ = new TextView(context);
    }

    @Override // X.AbstractC356090Dqu
    public final void LIZIZ(C354970Dp6 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append("Not yet implemented");
        throw new NotImplementedError(StringBuilderCache.release(sb));
    }
}
