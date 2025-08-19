package X;

import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0dFQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1047170dFQ {
    public final int LIZ;
    public final Comment LIZIZ;
    public final int LIZJ;
    public final AbstractC1049810dJg LIZLLL;
    public final int LJ;
    public final Comment LJFF;
    public final int LJI;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public C1047170dFQ() {
        int i = 0;
        this(i, (Comment) null, i, (AbstractC1049810dJg) (0 == true ? 1 : 0), i, i, NitaOptAB.OPEN_ALL);
    }

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Integer.valueOf(this.LIZJ), this.LIZLLL, Integer.valueOf(this.LJ), this.LJFF, Integer.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1047170dFQ) {
            return CheckNpe.checkEqual(((C1047170dFQ) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommentPostingManager$CommentPostingStatus:%s,%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    public C1047170dFQ(int i, Comment comment, int i2, AbstractC1049810dJg abstractC1049810dJg, int i3, Comment comment2, int i4) {
        this.LIZ = i;
        this.LIZIZ = comment;
        this.LIZJ = i2;
        this.LIZLLL = abstractC1049810dJg;
        this.LJ = i3;
        this.LJFF = comment2;
        this.LJI = i4;
    }

    public /* synthetic */ C1047170dFQ(int i, Comment comment, int i2, AbstractC1049810dJg abstractC1049810dJg, int i3, int i4, int i5) {
        this((i5 & 1) != 0 ? -1 : i, (i5 & 2) != 0 ? null : comment, (i5 & 4) != 0 ? -1 : i2, (i5 & 8) == 0 ? abstractC1049810dJg : null, (i5 & 16) != 0 ? -1 : i3, (Comment) null, (i5 & 64) != 0 ? -1 : i4);
    }

    public static C1047170dFQ LIZ(C1047170dFQ c1047170dFQ, int i, Comment comment, int i2, AbstractC1049810dJg abstractC1049810dJg, int i3, int i4, int i5) {
        Comment comment2;
        int i6 = i4;
        int i7 = i3;
        AbstractC1049810dJg abstractC1049810dJg2 = abstractC1049810dJg;
        int i8 = i2;
        Comment comment3 = comment;
        int i9 = i;
        if ((i5 & 1) != 0) {
            i9 = c1047170dFQ.LIZ;
        }
        if ((i5 & 2) != 0) {
            comment3 = c1047170dFQ.LIZIZ;
        }
        if ((i5 & 4) != 0) {
            i8 = c1047170dFQ.LIZJ;
        }
        if ((i5 & 8) != 0) {
            abstractC1049810dJg2 = c1047170dFQ.LIZLLL;
        }
        if ((i5 & 16) != 0) {
            i7 = c1047170dFQ.LJ;
        }
        if ((i5 & 32) != 0) {
            comment2 = c1047170dFQ.LJFF;
        } else {
            comment2 = null;
        }
        if ((i5 & 64) != 0) {
            i6 = c1047170dFQ.LJI;
        }
        return new C1047170dFQ(i9, comment3, i8, abstractC1049810dJg2, i7, comment2, i6);
    }
}
