package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18cz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21367818cz implements InterfaceC21371018dV {
    public static final /* synthetic */ int LJFF = 0;
    public final C21342218Xh LIZ;
    public final int LIZIZ;
    public final C21342218Xh LIZJ;
    public final C21342218Xh LIZLLL;
    public final int LJ;

    @Override // X.InterfaceC21371018dV
    public final List<C20315714Um> LIZIZ() {
        return null;
    }

    @Override // X.InterfaceC21371018dV
    public final List<C21342618Xl> LIZJ() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21367818cz)) {
            return false;
        }
        C21367818cz c21367818cz = (C21367818cz) obj;
        return Intrinsics.areEqual(this.LIZ, c21367818cz.LIZ) && this.LIZIZ == c21367818cz.LIZIZ && Intrinsics.areEqual(this.LIZJ, c21367818cz.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c21367818cz.LIZLLL) && this.LJ == c21367818cz.LJ;
    }

    @Override // X.InterfaceC21371018dV
    public final List<C21342518Xk> getVideoInfoList() {
        return null;
    }

    public final int hashCode() {
        C21342218Xh c21342218Xh = this.LIZ;
        int iHashCode = (((c21342218Xh == null ? 0 : c21342218Xh.hashCode()) * 31) + this.LIZIZ) * 31;
        C21342218Xh c21342218Xh2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (c21342218Xh2 == null ? 0 : c21342218Xh2.hashCode())) * 31;
        C21342218Xh c21342218Xh3 = this.LIZLLL;
        return ((iHashCode2 + (c21342218Xh3 != null ? c21342218Xh3.hashCode() : 0)) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReputationStore(reputationLevelImage=");
        sb.append(this.LIZ);
        sb.append(", reputationScore=");
        sb.append(this.LIZIZ);
        sb.append(", lightStarImage=");
        sb.append(this.LIZJ);
        sb.append(", unlightedStarScore=");
        sb.append(this.LIZLLL);
        sb.append(", labelType=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC21371018dV
    public final List<C21342218Xh> LIZ() {
        ArrayList arrayList = new ArrayList();
        C21342218Xh c21342218Xh = this.LIZ;
        if (c21342218Xh != null) {
            arrayList.add(c21342218Xh);
        }
        C21342218Xh c21342218Xh2 = this.LIZJ;
        if (c21342218Xh2 != null) {
            arrayList.add(c21342218Xh2);
        }
        C21342218Xh c21342218Xh3 = this.LIZLLL;
        if (c21342218Xh3 != null) {
            arrayList.add(c21342218Xh3);
        }
        return arrayList;
    }

    public C21367818cz(C21342218Xh c21342218Xh, int i, C21342218Xh c21342218Xh2, C21342218Xh c21342218Xh3, int i2) {
        this.LIZ = c21342218Xh;
        this.LIZIZ = i;
        this.LIZJ = c21342218Xh2;
        this.LIZLLL = c21342218Xh3;
        this.LJ = i2;
    }
}
