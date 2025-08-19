package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I44, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I44 extends C1I4G {
    public final Object LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TotalFinish-Success result:");
        sb.append(this.LIZJ);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1I44(C1I45<C1I47> context, Object obj) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZJ = obj;
    }
}
