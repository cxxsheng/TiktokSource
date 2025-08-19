package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.client.Header;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09I9, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09I9<T> extends C09I5<T> {
    public final T LIZIZ;
    public List<Header> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C09I9) && Intrinsics.areEqual(this.LIZIZ, ((C09I9) obj).LIZIZ);
    }

    public final int hashCode() {
        T t2 = this.LIZIZ;
        if (t2 == null) {
            return 0;
        }
        return t2.hashCode();
    }

    @Override // X.C09I5
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Success(data=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C09I9(T t2) {
        this.LIZIZ = t2;
    }
}
