package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.client.Header;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LSP, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LSP<T> extends C0LSQ<T> {
    public final T LIZ;
    public List<Header> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0LSP) && Intrinsics.areEqual(this.LIZ, ((C0LSP) obj).LIZ);
    }

    public final int hashCode() {
        T t2 = this.LIZ;
        if (t2 == null) {
            return 0;
        }
        return t2.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Success(data=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0LSP(BaseResponse baseResponse) {
        this.LIZ = baseResponse;
    }
}
