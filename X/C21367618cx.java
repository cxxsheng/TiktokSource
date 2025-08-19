package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18cx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21367618cx implements InterfaceC21371018dV {
    public static final /* synthetic */ int LJ = 0;
    public final C21342218Xh LIZ;
    public final double LIZIZ;
    public final C21342218Xh LIZJ;
    public final C21342218Xh LIZLLL;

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
        if (!(obj instanceof C21367618cx)) {
            return false;
        }
        C21367618cx c21367618cx = (C21367618cx) obj;
        return Intrinsics.areEqual(this.LIZ, c21367618cx.LIZ) && Double.compare(this.LIZIZ, c21367618cx.LIZIZ) == 0 && Intrinsics.areEqual(this.LIZJ, c21367618cx.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c21367618cx.LIZLLL);
    }

    @Override // X.InterfaceC21371018dV
    public final List<C21342518Xk> getVideoInfoList() {
        return null;
    }

    public final int hashCode() {
        C21342218Xh c21342218Xh = this.LIZ;
        int iHashCode = (c21342218Xh == null ? 0 : c21342218Xh.hashCode()) * 31;
        long jDoubleToLongBits = Double.doubleToLongBits(this.LIZIZ);
        int i = (iHashCode + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31;
        C21342218Xh c21342218Xh2 = this.LIZJ;
        int iHashCode2 = (i + (c21342218Xh2 == null ? 0 : c21342218Xh2.hashCode())) * 31;
        C21342218Xh c21342218Xh3 = this.LIZLLL;
        return iHashCode2 + (c21342218Xh3 != null ? c21342218Xh3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FlagshipStore(flagshipIcon=");
        sb.append(this.LIZ);
        sb.append(", flagshipScore=");
        sb.append(this.LIZIZ);
        sb.append(", scoreBackgroundImage=");
        sb.append(this.LIZJ);
        sb.append(", scoreImage=");
        sb.append(this.LIZLLL);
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

    public C21367618cx(C21342218Xh c21342218Xh, double d, C21342218Xh c21342218Xh2, C21342218Xh c21342218Xh3) {
        this.LIZ = c21342218Xh;
        this.LIZIZ = d;
        this.LIZJ = c21342218Xh2;
        this.LIZLLL = c21342218Xh3;
    }
}
