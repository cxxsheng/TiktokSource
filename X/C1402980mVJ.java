package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mVJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1402980mVJ {
    public final Triple<Integer, Float, Integer> LIZ;
    public final InterfaceC1400690mRc LIZIZ;
    public final InterfaceC1400690mRc LIZJ;
    public final Integer LIZLLL;
    public final Integer LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1402980mVJ)) {
            return false;
        }
        C1402980mVJ c1402980mVJ = (C1402980mVJ) obj;
        return Intrinsics.areEqual(this.LIZ, c1402980mVJ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1402980mVJ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1402980mVJ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1402980mVJ.LIZLLL) && Intrinsics.areEqual(this.LJ, c1402980mVJ.LJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        InterfaceC1400690mRc interfaceC1400690mRc = this.LIZIZ;
        int iHashCode2 = (iHashCode + (interfaceC1400690mRc == null ? 0 : interfaceC1400690mRc.hashCode())) * 31;
        InterfaceC1400690mRc interfaceC1400690mRc2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (interfaceC1400690mRc2 == null ? 0 : interfaceC1400690mRc2.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJ;
        return iHashCode4 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PagerScrollState(scrollState=");
        sb.append(this.LIZ);
        sb.append(", firstItem=");
        sb.append(this.LIZIZ);
        sb.append(", secondItem=");
        sb.append(this.LIZJ);
        sb.append(", firstItemPosition=");
        sb.append(this.LIZLLL);
        sb.append(", secondItemPosition=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ.getFirst().intValue();
    }

    public C1402980mVJ(Triple<Integer, Float, Integer> scrollState, InterfaceC1400690mRc interfaceC1400690mRc, InterfaceC1400690mRc interfaceC1400690mRc2, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(scrollState, "scrollState");
        this.LIZ = scrollState;
        this.LIZIZ = interfaceC1400690mRc;
        this.LIZJ = interfaceC1400690mRc2;
        this.LIZLLL = num;
        this.LJ = num2;
    }
}
