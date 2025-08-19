package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iW6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1249710iW6 {
    public final String LIZ;
    public final List<String> LIZIZ;
    public final String LIZJ;

    public C1249710iW6() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1249710iW6)) {
            return false;
        }
        C1249710iW6 c1249710iW6 = (C1249710iW6) obj;
        return Intrinsics.areEqual(this.LIZ, c1249710iW6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1249710iW6.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1249710iW6.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
        String str2 = this.LIZJ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ParseResult(methodName=");
        sb.append(this.LIZ);
        sb.append(", parameters=");
        sb.append(this.LIZIZ);
        sb.append(", errorMessage=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1249710iW6(String str, List parameters) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        this.LIZ = str;
        this.LIZIZ = parameters;
        this.LIZJ = null;
    }
}
