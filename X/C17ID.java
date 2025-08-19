package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17ID, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17ID extends C17IF {
    public final String LIZIZ;

    @Override // X.C17IF
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append('_');
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17ID(String reqSrc) {
        super("UnExceptUnload");
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        this.LIZIZ = reqSrc;
    }
}
