package X;

import com.bytedance.android.ec.model.response.ECCommentVideo;
import com.bytedance.android.ec.model.response.anchorv3.PromotionVideoInfo;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentNodeVO;

/* renamed from: X.15TE, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15TE extends AbstractC20568415Tr {
    public final PromotionVideoInfo c;
    public final long d;
    public final CommentNodeVO e;
    public final boolean f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final ECCommentVideo k;

    @Override // X.AbstractC20568415Tr
    public final int LJI() {
        return 1;
    }

    @Override // X.AbstractC20568415Tr
    public final CommentNodeVO LIZ() {
        return this.e;
    }

    @Override // X.AbstractC20568415Tr
    public final int LIZJ() {
        return this.j;
    }

    @Override // X.AbstractC20568415Tr
    public final int LJ() {
        return this.g;
    }

    @Override // X.AbstractC20568415Tr
    public final int LJFF() {
        return this.i;
    }

    @Override // X.AbstractC20568415Tr
    public final PromotionVideoInfo LJII() {
        return this.c;
    }

    @Override // X.AbstractC20568415Tr
    public final int LJIIIIZZ() {
        return this.h;
    }

    @Override // X.AbstractC20568415Tr
    public final ECCommentVideo LJIIIZ() {
        return this.k;
    }

    @Override // X.AbstractC20568415Tr
    public final boolean LJIIJ() {
        return this.f;
    }

    @Override // X.AbstractC20568415Tr
    public final Long LIZIZ() {
        return Long.valueOf(this.d);
    }

    public C15TE(PromotionVideoInfo promotionVideoInfo, long j, CommentNodeVO commentNodeVO, boolean z, int i, int i2, int i3, int i4, ECCommentVideo eCCommentVideo) {
        this.c = promotionVideoInfo;
        this.d = j;
        this.e = commentNodeVO;
        this.f = z;
        this.g = i;
        this.h = i2;
        this.i = i3;
        this.j = i4;
        this.k = eCCommentVideo;
    }

    public /* synthetic */ C15TE(PromotionVideoInfo promotionVideoInfo, long j, CommentNodeVO commentNodeVO, boolean z, int i, int i2, int i3, ECCommentVideo eCCommentVideo, int i4) {
        this(promotionVideoInfo, (i4 & 2) != 0 ? 0L : j, (i4 & 4) != 0 ? null : commentNodeVO, (i4 & 8) != 0 ? false : z, (i4 & 16) != 0 ? 0 : i, (i4 & 32) != 0 ? 0 : i2, (i4 & 64) != 0 ? 0 : i3, 0, (i4 & 256) == 0 ? eCCommentVideo : null);
    }
}
