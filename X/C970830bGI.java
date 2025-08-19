package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bGI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C970830bGI {
    public final int LIZ;
    public final String LIZIZ;
    public final Set<String> LIZJ;
    public Function1<? super Boolean, Unit> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C970830bGI)) {
            return false;
        }
        C970830bGI c970830bGI = (C970830bGI) obj;
        return this.LIZ == c970830bGI.LIZ && Intrinsics.areEqual(this.LIZIZ, c970830bGI.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c970830bGI.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31;
        Set<String> set = this.LIZJ;
        return iHashCode + (set == null ? 0 : set.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AchieveUpdateDetailReason(reason=");
        sb.append(this.LIZ);
        sb.append(", newClientVersion=");
        sb.append(this.LIZIZ);
        sb.append(", requestParams=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C970830bGI(String newClientVersion, Set set, int i) {
        Intrinsics.checkNotNullParameter(newClientVersion, "newClientVersion");
        this.LIZ = i;
        this.LIZIZ = newClientVersion;
        this.LIZJ = set;
    }

    public static C970830bGI LIZ(C970830bGI c970830bGI, int i, Set set, int i2) {
        String newClientVersion;
        if ((i2 & 1) != 0) {
            i = c970830bGI.LIZ;
        }
        if ((i2 & 2) != 0) {
            newClientVersion = c970830bGI.LIZIZ;
        } else {
            newClientVersion = null;
        }
        if ((i2 & 4) != 0) {
            set = c970830bGI.LIZJ;
        }
        Intrinsics.checkNotNullParameter(newClientVersion, "newClientVersion");
        return new C970830bGI(newClientVersion, set, i);
    }
}
