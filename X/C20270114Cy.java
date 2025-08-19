package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.14Cy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20270114Cy extends AbstractRunnableC20270014Cx {
    public CallbackRunnable _d_p;

    @Override // X.AbstractRunnableC20270014Cx
    public final void LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayerTaskExecutor");
        sb.append(LIZ().hashCode());
        sb.append(" run ");
        sb.append(LIZJ());
        C20269114Co.LIZ(StringBuilderCache.release(sb));
    }

    public C20270114Cy(int i) {
        super(i);
    }
}
