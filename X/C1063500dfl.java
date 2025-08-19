package X;

import android.view.View;
import com.bytedance.dux.toast.DuxToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.comment.audiocomment.ui.CommentAudioView;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.model.CommentViewHolderParam;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.0dfl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1063500dfl implements InterfaceC1076560e0p {
    public final /* synthetic */ C1063470dfi a;

    @Override // X.InterfaceC1076560e0p
    public final View.OnClickListener LJIIL() {
        return null;
    }

    @Override // X.InterfaceC1076560e0p
    public final void LJI() {
        this.a.LJJI(true, false, true);
    }

    @Override // X.InterfaceC1076560e0p
    public final boolean LJ() {
        return this.a.LJJIFFI().LJII();
    }

    @Override // X.InterfaceC1076560e0p
    public final boolean LJIILL() {
        return this.a.LJJIFFI().LJI();
    }

    @Override // X.InterfaceC1076560e0p
    public final float LJIJ() {
        return this.a.LJJIFFI().LJFF();
    }

    @Override // X.InterfaceC1076560e0p
    public final boolean isDraggable() {
        if (!this.a.LJJIFFI().LJII() && !this.a.LJJIFFI().LJI()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1076560e0p
    public final void LJIILJJIL() {
        CommentItemViewState commentItemViewState;
        Comment comment;
        CommentViewHolderParam commentViewHolderParam;
        C1063470dfi c1063470dfi = this.a;
        C1037960d0Z c1037960d0Z = (C1037960d0Z) c1063470dfi.LIZLLL;
        if (c1037960d0Z != null && (commentItemViewState = c1037960d0Z.LIZ) != null && (comment = commentItemViewState.getComment()) != null && (commentViewHolderParam = comment.getCommentViewHolderParam()) != null) {
            commentViewHolderParam.LJII(c1063470dfi.LJJIFFI().c.getCurrentPlaybackTime());
        }
    }

    @Override // X.InterfaceC1076560e0p
    public final void LJIIZILJ() {
        if (C1068710doA.LIZIZ()) {
            DuxToast.showText(this.a.LJIIIZ(), "该场景暂不支持语音评论");
            return;
        }
        if (this.a.LJJIFFI().c.isPrepared()) {
            this.a.LJJIIJ();
            this.a.LJJIFFI().LJIIIZ();
            return;
        }
        if (!NetworkUtils.isNetworkAvailable(this.a.LJIIIZ())) {
            DuxToast.showToast(this.a.LJIIIZ(), this.a.LJIIIZ().getResources().getString(R.string.__res_0x7f110933), 0);
            return;
        }
        this.a.LJJIIJ();
        C14J8 c14j8LJJIFFI = this.a.LJJIFFI();
        c14j8LJJIFFI.c.prepare();
        c14j8LJJIFFI.e = null;
        this.a.LJJIFFI().LJIIIZ();
        final C1063470dfi c1063470dfi = this.a;
        CommentAudioView commentAudioView = c1063470dfi.LJIIIZ;
        if (commentAudioView != null) {
            TimonTransmit.android_view_View_postDelayed(commentAudioView, new Runnable() { // from class: X.0dfy
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    CommentAudioView commentAudioView2;
                    if (!c1063470dfi.LJJIFFI().c.isPrepared() && (commentAudioView2 = c1063470dfi.LJIIIZ) != null) {
                        ThreadUtils.LIZIZ(new RunnableC1076510e0k(commentAudioView2));
                    }
                }
            }, 250L);
        }
    }

    public C1063500dfl(C1063470dfi c1063470dfi) {
        this.a = c1063470dfi;
    }

    @Override // X.InterfaceC1076560e0p
    public final void LJIIJ(float f) {
        C1063470dfi c1063470dfi = this.a;
        c1063470dfi.LJIJ.LJFF = true;
        c1063470dfi.LJJIII();
        this.a.LJJIFFI().LJIIJ(f);
        this.a.LJJIFFI().LJIIIZ();
    }

    @Override // X.InterfaceC1076560e0p
    public final void LJIIIIZZ(boolean z, boolean z2) {
        C1063470dfi.LJJ(this.a, z, false, z2, false, 8);
    }
}
