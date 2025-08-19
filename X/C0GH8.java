package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.intercept.Interceptor;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GH8, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GH8 {
    public boolean LIZ;
    public List<? extends Interceptor> LIZIZ;
    public Object LIZJ;

    public C0GH8() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0GH8)) {
            return false;
        }
        C0GH8 c0gh8 = (C0GH8) obj;
        return this.LIZ == c0gh8.LIZ && Intrinsics.areEqual(this.LIZIZ, c0gh8.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0gh8.LIZJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<? extends Interceptor> list = this.LIZIZ;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        Object obj = this.LIZJ;
        return iHashCode + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CreativeNetkworkBuilder(needCommonParams=");
        sb.append(this.LIZ);
        sb.append(", interceptors=");
        sb.append(this.LIZIZ);
        sb.append(", commonExtra=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0GH8(int i) {
        this.LIZ = true;
        this.LIZIZ = null;
        this.LIZJ = null;
    }
}
