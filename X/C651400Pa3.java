package X;

import com.bytedance.android.live.ktv.common.model.bean.ChallengeChangeType;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.setting.CloseChallengeType;
import com.bytedance.android.livesdk.message.model.KtvChallengeType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pa3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C651400Pa3 {
    public final long LIZ;
    public final long LIZIZ;
    public final ChallengeChangeType LIZJ;
    public final long LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final int LJI;
    public final boolean LJII;
    public final CloseChallengeType LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C651400Pa3)) {
            return false;
        }
        C651400Pa3 c651400Pa3 = (C651400Pa3) obj;
        return this.LIZ == c651400Pa3.LIZ && this.LIZIZ == c651400Pa3.LIZIZ && this.LIZJ == c651400Pa3.LIZJ && this.LIZLLL == c651400Pa3.LIZLLL && Intrinsics.areEqual(this.LJ, c651400Pa3.LJ) && Intrinsics.areEqual(this.LJFF, c651400Pa3.LJFF) && this.LJI == c651400Pa3.LJI && this.LJII == c651400Pa3.LJII && this.LJIIIIZZ == c651400Pa3.LJIIIIZZ;
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.LIZIZ;
        int iHashCode = (((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.LIZJ.hashCode()) * 31;
        long j3 = this.LIZLLL;
        int i2 = (iHashCode + ((int) ((j3 >>> 32) ^ j3))) * 31;
        String str = this.LJ;
        int iHashCode2 = (i2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJFF;
        return ((((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LJI) * 31) + (this.LJII ? 1231 : 1237)) * 31) + this.LJIIIIZZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenVideoChallengeOrder(score=");
        sb.append(this.LIZ);
        sb.append(", duration=");
        sb.append(this.LIZIZ);
        sb.append(", changeType=");
        sb.append(this.LIZJ);
        sb.append(", switchStatus=");
        sb.append(this.LIZLLL);
        sb.append(", fromPage=");
        sb.append(this.LJ);
        sb.append(", openSource=");
        sb.append(this.LJFF);
        sb.append(", challengeType=");
        sb.append(this.LJI);
        sb.append(", isAuto=");
        sb.append(this.LJII);
        sb.append(", closeChallengeType=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C651400Pa3(long j, long j2, ChallengeChangeType challengeChangeType, long j3, String str, String str2, int i, int i2) {
        boolean z;
        int value = i;
        String str3 = (i2 & 32) != 0 ? null : str2;
        value = (i2 & 64) != 0 ? KtvChallengeType.KTV_CHALLENGE_TYPE_GIFT.getValue() : value;
        if ((i2 & 128) != 0) {
            z = true;
        } else {
            z = false;
        }
        this(j, j2, challengeChangeType, j3, str, str3, value, z, (i2 & 256) != 0 ? CloseChallengeType.UNKNOWN : null);
    }

    public C651400Pa3(long j, long j2, ChallengeChangeType changeType, long j3, String str, String str2, int i, boolean z, CloseChallengeType closeChallengeType) {
        Intrinsics.checkNotNullParameter(changeType, "changeType");
        Intrinsics.checkNotNullParameter(closeChallengeType, "closeChallengeType");
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = changeType;
        this.LIZLLL = j3;
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = i;
        this.LJII = z;
        this.LJIIIIZZ = closeChallengeType;
    }
}
