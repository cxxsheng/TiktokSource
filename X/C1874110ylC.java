package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ylC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1874110ylC {
    public final String LIZ;
    public final String LIZIZ;
    public final List<Object> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1874110ylC)) {
            return false;
        }
        C1874110ylC c1874110ylC = (C1874110ylC) obj;
        return Intrinsics.areEqual(this.LIZ, c1874110ylC.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1874110ylC.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1874110ylC.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
        List<Object> list = this.LIZJ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VMFunction(moduleName=");
        sb.append(this.LIZ);
        sb.append(", functionName=");
        sb.append(this.LIZIZ);
        sb.append(", params=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1874110ylC(String str, String functionName, List<? extends Object> list) {
        Intrinsics.checkNotNullParameter(functionName, "functionName");
        this.LIZ = str;
        this.LIZIZ = functionName;
        this.LIZJ = list;
    }
}
