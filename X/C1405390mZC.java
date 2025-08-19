package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mZC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1405390mZC {
    public final String LIZ;
    public final boolean LIZIZ;
    public final Function1<List<? extends C1402430mUQ>, Unit> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1405390mZC)) {
            return false;
        }
        C1405390mZC c1405390mZC = (C1405390mZC) obj;
        return Intrinsics.areEqual(this.LIZ, c1405390mZC.LIZ) && this.LIZIZ == c1405390mZC.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1405390mZC.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Param(insertAwemeId=");
        sb.append(this.LIZ);
        sb.append(", canUseFeedCache=");
        sb.append(this.LIZIZ);
        sb.append(", callback=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1405390mZC() {
        this(null, AFLambdaS387S0000000_29.get$arr$(44), false);
    }

    public C1405390mZC(String str, Function1 callback, boolean z) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = str;
        this.LIZIZ = z;
        this.LIZJ = callback;
    }
}
