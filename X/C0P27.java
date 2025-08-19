package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P27, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P27 {
    public final boolean LIZ;
    public final String LIZIZ;
    public final HashMap<String, Object> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0P27)) {
            return false;
        }
        C0P27 c0p27 = (C0P27) obj;
        return this.LIZ == c0p27.LIZ && Intrinsics.areEqual(this.LIZIZ, c0p27.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0p27.LIZJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        return ((i + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LinkInterceptorCallResult(result=");
        sb.append(this.LIZ);
        sb.append(", reason=");
        sb.append(this.LIZIZ);
        sb.append(", resultInfo=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C0P27(String str, boolean z) {
        this(z, str, new HashMap());
    }

    public C0P27(boolean z, String str, HashMap<String, Object> resultInfo) {
        Intrinsics.checkNotNullParameter(resultInfo, "resultInfo");
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = resultInfo;
    }
}
