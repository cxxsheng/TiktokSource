package X;

import com.bytedance.ies.ugc.nunki.impl.param.NunkiStrategyRule;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bEJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C969600bEJ implements InterfaceC20963083a {
    public final String LIZ;
    public final List<NunkiStrategyRule> LIZIZ;
    public boolean LIZJ;
    public C20170913pQ LIZLLL;
    public final List<String> LJ;

    public C969600bEJ() {
        this(null, null, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C969600bEJ)) {
            return false;
        }
        C969600bEJ c969600bEJ = (C969600bEJ) obj;
        return Intrinsics.areEqual(this.LIZ, c969600bEJ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c969600bEJ.LIZIZ) && this.LIZJ == c969600bEJ.LIZJ && Intrinsics.areEqual(this.LIZLLL, c969600bEJ.LIZLLL) && Intrinsics.areEqual(this.LJ, c969600bEJ.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<NunkiStrategyRule> list = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        C20170913pQ c20170913pQ = this.LIZLLL;
        return ((iHashCode2 + (c20170913pQ != null ? c20170913pQ.hashCode() : 0)) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NunkiDecisionConds(conditionsID=");
        sb.append(this.LIZ);
        sb.append(", conditions=");
        sb.append(this.LIZIZ);
        sb.append(", expire=");
        sb.append(this.LIZJ);
        sb.append(", result=");
        sb.append(this.LIZLLL);
        sb.append(", features=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC20963083a
    public final boolean LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LJ.contains(key);
    }

    @Override // X.InterfaceC20963083a
    public final void LIZIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZJ = true;
    }

    public C969600bEJ(String str, List list, int i) {
        boolean z;
        ArrayList features;
        str = (i & 1) != 0 ? "" : str;
        list = (i & 2) != 0 ? null : list;
        if ((i & 4) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i & 16) != 0) {
            features = new ArrayList();
        } else {
            features = null;
        }
        Intrinsics.checkNotNullParameter(features, "features");
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = z;
        this.LIZLLL = null;
        this.LJ = features;
    }
}
