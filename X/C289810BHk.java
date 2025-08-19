package X;

import com.bytedance.android.livesdk.announce.RedPacket;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BHk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C289810BHk {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final long LIZ;
    public final C289820BHl LIZIZ;
    public final int LIZJ;
    public int LIZLLL;
    public final C289830BHm LJ;
    public final C289840BHn LJFF;
    public final RedPacket LJI;
    public final C1488380oj3 LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C289810BHk)) {
            return false;
        }
        C289810BHk c289810BHk = (C289810BHk) obj;
        return this.LIZ == c289810BHk.LIZ && Intrinsics.areEqual(this.LIZIZ, c289810BHk.LIZIZ) && this.LIZJ == c289810BHk.LIZJ && this.LIZLLL == c289810BHk.LIZLLL && Intrinsics.areEqual(this.LJ, c289810BHk.LJ) && Intrinsics.areEqual(this.LJFF, c289810BHk.LJFF) && Intrinsics.areEqual(this.LJI, c289810BHk.LJI) && Intrinsics.areEqual(this.LJII, c289810BHk.LJII);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int iHashCode = ((((((((((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31;
        RedPacket redPacket = this.LJI;
        return ((iHashCode + (redPacket == null ? 0 : redPacket.hashCode())) * 31) + this.LJII.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnnounceChooseInfoItem(appointmentId=");
        sb.append(this.LIZ);
        sb.append(", announceDescInfo=");
        sb.append(this.LIZIZ);
        sb.append(", chooseRadioVis=");
        sb.append(this.LIZJ);
        sb.append(", chosenStatus=");
        sb.append(this.LIZLLL);
        sb.append(", auditText=");
        sb.append(this.LJ);
        sb.append(", createHelperLabel=");
        sb.append(this.LJFF);
        sb.append(", redPackage=");
        sb.append(this.LJI);
        sb.append(", extra=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        if (this.LJI != null) {
            return true;
        }
        return false;
    }

    public C289810BHk(long j, C289820BHl c289820BHl, int i, int i2, C289830BHm c289830BHm, C289840BHn c289840BHn, RedPacket redPacket, C1488380oj3 c1488380oj3) {
        this.LIZ = j;
        this.LIZIZ = c289820BHl;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = c289830BHm;
        this.LJFF = c289840BHn;
        this.LJI = redPacket;
        this.LJII = c1488380oj3;
    }
}
