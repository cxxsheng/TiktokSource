package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rVD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1595120rVD {
    public final long LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final long LJ;
    public final String LJFF;
    public final Long LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1595120rVD)) {
            return false;
        }
        C1595120rVD c1595120rVD = (C1595120rVD) obj;
        return this.LIZ == c1595120rVD.LIZ && Intrinsics.areEqual(this.LIZIZ, c1595120rVD.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1595120rVD.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1595120rVD.LIZLLL) && this.LJ == c1595120rVD.LJ && Intrinsics.areEqual(this.LJFF, c1595120rVD.LJFF) && Intrinsics.areEqual(this.LJI, c1595120rVD.LJI);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int iHashCode = ((((((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        long j2 = this.LJ;
        int iHashCode2 = (((iHashCode + ((int) ((j2 >>> 32) ^ j2))) * 31) + this.LJFF.hashCode()) * 31;
        Long l = this.LJI;
        return iHashCode2 + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PinAnswerData(questionMsgId=");
        sb.append(this.LIZ);
        sb.append(", question=");
        sb.append(this.LIZIZ);
        sb.append(", questionerId=");
        sb.append(this.LIZJ);
        sb.append(", questionerNickname=");
        sb.append(this.LIZLLL);
        sb.append(", answerMsgId=");
        sb.append(this.LJ);
        sb.append(", answer=");
        sb.append(this.LJFF);
        sb.append(", answerId=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1595120rVD(long j, long j2, Long l, String question, String questionerId, String questionerNickname, String answer) {
        Intrinsics.checkNotNullParameter(question, "question");
        Intrinsics.checkNotNullParameter(questionerId, "questionerId");
        Intrinsics.checkNotNullParameter(questionerNickname, "questionerNickname");
        Intrinsics.checkNotNullParameter(answer, "answer");
        this.LIZ = j;
        this.LIZIZ = question;
        this.LIZJ = questionerId;
        this.LIZLLL = questionerNickname;
        this.LJ = j2;
        this.LJFF = answer;
        this.LJI = l;
    }
}
