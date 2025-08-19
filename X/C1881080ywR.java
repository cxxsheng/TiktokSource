package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0ywR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1881080ywR<S> extends AbstractC1881090ywS {
    public final S LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Enterprise Failure State: ");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public C1881080ywR(S s) {
        this.LIZIZ = s;
    }
}
