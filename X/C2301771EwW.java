package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.monitor.Error;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EwW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2301771EwW {
    public final String LIZ;
    public final C2301761EwV LIZIZ;
    public final Map<String, Object> LIZJ;
    public final Function2<String, Error, Unit> LIZLLL;

    public C2301771EwW() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2301771EwW)) {
            return false;
        }
        C2301771EwW c2301771EwW = (C2301771EwW) obj;
        return Intrinsics.areEqual(this.LIZ, c2301771EwW.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2301771EwW.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2301771EwW.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2301771EwW.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        Map<String, Object> map = this.LIZJ;
        return ((iHashCode + (map == null ? 0 : map.hashCode())) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Command(key=");
        sb.append(this.LIZ);
        sb.append(", rule=");
        sb.append(this.LIZIZ);
        sb.append(", param=");
        sb.append(this.LIZJ);
        sb.append(", errorHandler=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2301771EwW(String key, C2301761EwV rule, Function2 errorHandler) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(rule, "rule");
        Intrinsics.checkNotNullParameter(errorHandler, "errorHandler");
        this.LIZ = key;
        this.LIZIZ = rule;
        this.LIZJ = null;
        this.LIZLLL = errorHandler;
    }
}
