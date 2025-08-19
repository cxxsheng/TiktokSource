package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0bFI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C970210bFI<T> {
    public static final /* synthetic */ int LIZJ = 0;
    public final int LIZ;
    public final T LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InterceptResult(type=");
        sb.append(this.LIZ);
        sb.append(", result=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C970210bFI(int i, Object obj) {
        this.LIZ = i;
        this.LIZIZ = obj;
    }
}
