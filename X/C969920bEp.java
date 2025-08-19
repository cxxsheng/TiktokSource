package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bEp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C969920bEp {
    public final List<C837910WnC> LIZ;
    public final int LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SelectorItems(data=");
        sb.append(this.LIZ);
        sb.append(", resultType=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        return (this.LIZ.hashCode() * 31) + this.LIZIZ;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C969920bEp) || !Intrinsics.areEqual(this.LIZ, obj) || this.LIZIZ != ((C969920bEp) obj).LIZIZ) {
            return false;
        }
        return true;
    }

    public C969920bEp(List<C837910WnC> data, int i) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = data;
        this.LIZIZ = i;
    }
}
