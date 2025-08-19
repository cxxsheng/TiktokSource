package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VAh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C797560VAh {
    public final Integer LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final int LJ;
    public final String LJFF;
    public final boolean LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C797560VAh)) {
            return false;
        }
        C797560VAh c797560VAh = (C797560VAh) obj;
        return Intrinsics.areEqual(this.LIZ, c797560VAh.LIZ) && this.LIZIZ == c797560VAh.LIZIZ && this.LIZJ == c797560VAh.LIZJ && this.LIZLLL == c797560VAh.LIZLLL && this.LJ == c797560VAh.LJ && Intrinsics.areEqual(this.LJFF, c797560VAh.LJFF) && this.LJI == c797560VAh.LJI;
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (((((((((num == null ? 0 : num.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + this.LJ) * 31;
        String str = this.LJFF;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + (this.LJI ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QrSmsLoginUIStatus(currentLoginTab=");
        sb.append(this.LIZ);
        sb.append(", hasAgreedSmsProtocol=");
        sb.append(this.LIZIZ);
        sb.append(", hasAgreedPasswordProtocol=");
        sb.append(this.LIZJ);
        sb.append(", isCountDownFinished=");
        sb.append(this.LIZLLL);
        sb.append(", clickVoiceViewCount=");
        sb.append(this.LJ);
        sb.append(", errorToast=");
        sb.append(this.LJFF);
        sb.append(", hasShownVoiceCodeView=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C797560VAh() {
        this(0, false, false, false, 0, null, false);
    }

    public C797560VAh(Integer num, boolean z, boolean z2, boolean z3, int i, String str, boolean z4) {
        this.LIZ = num;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = z3;
        this.LJ = i;
        this.LJFF = str;
        this.LJI = z4;
    }
}
