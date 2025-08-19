package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bJf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C972920bJf {
    public final int LIZ;
    public final InterfaceC1790950wb4 LIZIZ;
    public final String LIZJ;
    public final AbstractC1022140cb3 LIZLLL;
    public final C1791600wc7 LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C972920bJf)) {
            return false;
        }
        C972920bJf c972920bJf = (C972920bJf) obj;
        return this.LIZ == c972920bJf.LIZ && Intrinsics.areEqual(this.LIZIZ, c972920bJf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c972920bJf.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c972920bJf.LIZLLL) && Intrinsics.areEqual(this.LJ, c972920bJf.LJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        InterfaceC1790950wb4 interfaceC1790950wb4 = this.LIZIZ;
        int iHashCode = (i + (interfaceC1790950wb4 == null ? 0 : interfaceC1790950wb4.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        AbstractC1022140cb3 abstractC1022140cb3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (abstractC1022140cb3 == null ? 0 : abstractC1022140cb3.hashCode())) * 31;
        C1791600wc7 c1791600wc7 = this.LJ;
        return iHashCode3 + (c1791600wc7 != null ? c1791600wc7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MsgReachVerifyResultObject(resultCode=");
        sb.append(this.LIZ);
        sb.append(", component=");
        sb.append(this.LIZIZ);
        sb.append(", blockDesc=");
        sb.append(this.LIZJ);
        sb.append(", bubbleFailedInfo=");
        sb.append(this.LIZLLL);
        sb.append(", pzResult=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C972920bJf(int i, InterfaceC1790950wb4 interfaceC1790950wb4, String str) {
        this(i, interfaceC1790950wb4, str, null, null);
    }

    public C972920bJf(int i, InterfaceC1790950wb4 interfaceC1790950wb4, String str, AbstractC1022140cb3 abstractC1022140cb3, C1791600wc7 c1791600wc7) {
        this.LIZ = i;
        this.LIZIZ = interfaceC1790950wb4;
        this.LIZJ = str;
        this.LIZLLL = abstractC1022140cb3;
        this.LJ = c1791600wc7;
    }
}
