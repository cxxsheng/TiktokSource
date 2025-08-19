package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fIG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1125810fIG {
    public final int LIZ;
    public final C1125800fIF LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final C1125860fIL LJ;
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1125810fIG)) {
            return false;
        }
        C1125810fIG c1125810fIG = (C1125810fIG) obj;
        return this.LIZ == c1125810fIG.LIZ && Intrinsics.areEqual(this.LIZIZ, c1125810fIG.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1125810fIG.LIZJ) && this.LIZLLL == c1125810fIG.LIZLLL && Intrinsics.areEqual(this.LJ, c1125810fIG.LJ) && Intrinsics.areEqual(this.LJFF, c1125810fIG.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        C1125860fIL c1125860fIL = this.LJ;
        int iHashCode2 = (iHashCode + (c1125860fIL == null ? 0 : c1125860fIL.hashCode())) * 31;
        String str = this.LJFF;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BigAwardState(viewState=");
        sb.append(this.LIZ);
        sb.append(", bigAwardTaskData=");
        sb.append(this.LIZIZ);
        sb.append(", timerShowString=");
        sb.append(this.LIZJ);
        sb.append(", preloadPendantLottie=");
        sb.append(this.LIZLLL);
        sb.append(", bubble=");
        sb.append(this.LJ);
        sb.append(", bubbleType=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1125810fIG(int i, C1125800fIF c1125800fIF, String str, C1125860fIL c1125860fIL, String str2, int i2) {
        this(i, c1125800fIF, str, false, (i2 & 16) != 0 ? null : c1125860fIL, (i2 & 32) == 0 ? str2 : null);
    }

    public C1125810fIG(int i, C1125800fIF bigAwardTaskData, String timerShowString, boolean z, C1125860fIL c1125860fIL, String str) {
        Intrinsics.checkNotNullParameter(bigAwardTaskData, "bigAwardTaskData");
        Intrinsics.checkNotNullParameter(timerShowString, "timerShowString");
        this.LIZ = i;
        this.LIZIZ = bigAwardTaskData;
        this.LIZJ = timerShowString;
        this.LIZLLL = z;
        this.LJ = c1125860fIL;
        this.LJFF = str;
    }
}
