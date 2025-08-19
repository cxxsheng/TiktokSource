package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cVc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1018770cVc {
    public final C1HO0 LIZ;
    public final int LIZIZ;
    public final C1018670cVS LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1018770cVc)) {
            return false;
        }
        C1018770cVc c1018770cVc = (C1018770cVc) obj;
        return Intrinsics.areEqual(this.LIZ, c1018770cVc.LIZ) && this.LIZIZ == c1018770cVc.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1018770cVc.LIZJ);
    }

    public final int hashCode() {
        C1HO0 c1ho0 = this.LIZ;
        int iHashCode = (((c1ho0 == null ? 0 : c1ho0.hashCode()) * 31) + this.LIZIZ) * 31;
        C1018670cVS c1018670cVS = this.LIZJ;
        return iHashCode + (c1018670cVS != null ? c1018670cVS.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FoodBigImagePageData(actionParams=");
        sb.append(this.LIZ);
        sb.append(", position=");
        sb.append(this.LIZIZ);
        sb.append(", itemInfo=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1018770cVc() {
        this(null, 0, null);
    }

    public C1018770cVc(C1HO0 c1ho0, int i, C1018670cVS c1018670cVS) {
        this.LIZ = c1ho0;
        this.LIZIZ = i;
        this.LIZJ = c1018670cVS;
    }
}
