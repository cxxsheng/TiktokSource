package X;

import com.bytedance.android.ec.model.response.PromotionProductCommentDTO;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0dMh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1051680dMh implements InterfaceC1051710dMk {
    public final C1051770dMq LIZ;
    public String LIZIZ;
    public int LIZJ;
    public long LIZLLL;
    public boolean LJ;
    public int LJFF;
    public int LJI;
    public int LJII;

    @Override // X.InterfaceC1051710dMk
    public final void LJIIJ() {
        this.LJFF = 1;
    }

    @Override // X.InterfaceC1051710dMk
    public final int LIZIZ() {
        return this.LJFF;
    }

    @Override // X.InterfaceC1051710dMk
    public final int LJ() {
        return this.LJII;
    }

    @Override // X.InterfaceC1051710dMk
    public final int LJFF() {
        return this.LJI;
    }

    @Override // X.InterfaceC1051710dMk
    public final int getButtonStatus() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1051710dMk
    public final long getCursor() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1051710dMk
    public final String getId() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1051710dMk
    public final boolean isHasMore() {
        return this.LJ;
    }

    @Override // X.InterfaceC1051710dMk
    public final int LIZ() {
        return this.LJI + this.LJFF;
    }

    @Override // X.InterfaceC1051710dMk
    public final int LIZJ() {
        return this.LJII + this.LJFF;
    }

    @Override // X.InterfaceC1051710dMk
    public final long LIZLLL() {
        C1051770dMq c1051770dMq = this.LIZ;
        if (c1051770dMq != null) {
            return c1051770dMq.LIZ.getReplyCount();
        }
        return 0L;
    }

    @Override // X.InterfaceC1051710dMk
    public final Long LJI() {
        PromotionProductCommentDTO promotionProductCommentDTO;
        C1051770dMq c1051770dMq = this.LIZ;
        if (c1051770dMq != null && (promotionProductCommentDTO = c1051770dMq.LIZ) != null) {
            return promotionProductCommentDTO.getUserId();
        }
        return null;
    }

    @Override // X.InterfaceC1051710dMk
    public final String getParentCommentId() {
        String str;
        C1051770dMq c1051770dMq = this.LIZ;
        if (c1051770dMq == null || (str = c1051770dMq.LIZIZ) == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC1051710dMk
    public final void LJII(int i) {
        this.LIZJ = i;
    }

    @Override // X.InterfaceC1051710dMk
    public final void LJIIIIZZ(long j) {
        this.LIZLLL = j;
    }

    @Override // X.InterfaceC1051710dMk
    public final void setHasMore(boolean z) {
        this.LJ = z;
    }

    @Override // X.InterfaceC1051710dMk
    public final void LJIIIZ(int i) {
        this.LJI = RangesKt___RangesKt.coerceAtLeast(i, 0);
    }

    public final void LJIIJJI(long j) {
        C1051770dMq c1051770dMq = this.LIZ;
        if (c1051770dMq != null) {
            c1051770dMq.LIZ.setReplyCount(C0G0D.LJII(Long.valueOf(RangesKt___RangesKt.coerceAtLeast(j, 0L))));
        }
    }

    public C1051680dMh(C1051770dMq comment, int i) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        this.LIZIZ = "";
        this.LJ = true;
        this.LIZ = comment;
        LJIIJJI(comment.LIZ.getReplyCount());
        String strValueOf = String.valueOf(i);
        Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
        this.LIZIZ = strValueOf;
    }
}
