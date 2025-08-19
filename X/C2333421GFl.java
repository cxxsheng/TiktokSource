package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1GFl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public class C2333421GFl<V> extends AbstractC2333431GFm<V> {
    public static final C2333421GFl<Object> c = new C2333421GFl<>(null);
    public final V b;

    @Override // X.AbstractC2333431GFm, java.util.concurrent.Future
    public final V get() {
        return this.b;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(super.toString());
        sb.append("[status=SUCCESS, result=[");
        sb.append(this.b);
        sb.append("]]");
        return StringBuilderCache.release(sb);
    }

    public C2333421GFl(V v) {
        this.b = v;
    }
}
