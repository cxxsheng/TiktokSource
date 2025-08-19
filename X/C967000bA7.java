package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bA7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C967000bA7 {
    public final String LIZ;
    public final Object[] LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C967000bA7)) {
            return false;
        }
        C967000bA7 c967000bA7 = (C967000bA7) obj;
        return Intrinsics.areEqual(this.LIZ, c967000bA7.LIZ) && Intrinsics.areEqual(this.LIZIZ, c967000bA7.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c967000bA7.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + Arrays.hashCode(this.LIZIZ)) * 31;
        String str = this.LIZJ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MethodParams(method=");
        sb.append(this.LIZ);
        sb.append(", args=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(", onlyBusinessId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C967000bA7(String method, String str, Object[] args) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(args, "args");
        this.LIZ = method;
        this.LIZIZ = args;
        this.LIZJ = str;
    }
}
