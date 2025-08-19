package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SqQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C737990SqQ {
    public final Integer LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;
    public final String LIZLLL;
    public final Integer LJ;
    public final boolean LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    public C737990SqQ() {
        this((Integer) null, (Integer) (0 == true ? 1 : 0), (Integer) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (Integer) (0 == true ? 1 : 0), 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C737990SqQ)) {
            return false;
        }
        C737990SqQ c737990SqQ = (C737990SqQ) obj;
        return Intrinsics.areEqual(this.LIZ, c737990SqQ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c737990SqQ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c737990SqQ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c737990SqQ.LIZLLL) && Intrinsics.areEqual(this.LJ, c737990SqQ.LJ) && this.LJFF == c737990SqQ.LJFF;
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num4 = this.LJ;
        return ((iHashCode4 + (num4 != null ? num4.hashCode() : 0)) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NativeSetData(shade=");
        sb.append(this.LIZ);
        sb.append(", color=");
        sb.append(this.LIZIZ);
        sb.append(", align=");
        sb.append(this.LIZJ);
        sb.append(", fontType=");
        sb.append(this.LIZLLL);
        sb.append(", fontSize=");
        sb.append(this.LJ);
        sb.append(", isAIEffectCaption=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C737990SqQ(Integer num, Integer num2, Integer num3, Integer num4, boolean z, String str) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
        this.LIZLLL = str;
        this.LJ = num4;
        this.LJFF = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C737990SqQ(Integer num, Integer num2, Integer num3, String str, Integer num4, int i) {
        String str2 = str;
        Integer num5 = num3;
        Integer num6 = num2;
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num6, (i & 4) != 0 ? null : num5, (i & 16) == 0 ? num4 : null, false, (i & 8) != 0 ? null : str2);
    }
}
