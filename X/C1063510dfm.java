package X;

import android.content.Context;
import android.view.View;
import com.bytedance.dux.toast.DuxToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.comment.adapter.videoabstract.ExposedVHAudioComponent;
import com.ss.android.ugc.aweme.comment.audiocomment.ui.CommentAudioView;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentViewHolderParam;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.0dfm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1063510dfm implements InterfaceC1076560e0p {
    public final /* synthetic */ ExposedVHAudioComponent a;

    @Override // X.InterfaceC1076560e0p
    public final View.OnClickListener LJIIL() {
        return null;
    }

    @Override // X.InterfaceC1076560e0p
    public final void LJI() {
        this.a.LIZJ(true, false, true);
    }

    @Override // X.InterfaceC1076560e0p
    public final boolean LJ() {
        return this.a.LIZLLL().LJII();
    }

    @Override // X.InterfaceC1076560e0p
    public final boolean LJIILL() {
        return this.a.LIZLLL().LJI();
    }

    @Override // X.InterfaceC1076560e0p
    public final float LJIJ() {
        return this.a.LIZLLL().LJFF();
    }

    @Override // X.InterfaceC1076560e0p
    public final void LJIILJJIL() {
        CommentViewHolderParam commentViewHolderParam;
        ExposedVHAudioComponent exposedVHAudioComponent = this.a;
        Comment comment = exposedVHAudioComponent.LJI;
        if (comment != null && (commentViewHolderParam = comment.getCommentViewHolderParam()) != null) {
            commentViewHolderParam.LJII(exposedVHAudioComponent.LIZLLL().c.getCurrentPlaybackTime());
        }
    }

    @Override // X.InterfaceC1076560e0p
    public final boolean isDraggable() {
        if (!this.a.LIZLLL().LJII() && !this.a.LIZLLL().LJI()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1076560e0p
    public final void LJIIZILJ() {
        if (C1068710doA.LIZIZ()) {
            DuxToast.showText(this.a.LIZ, "该场景暂不支持语音评论");
            return;
        }
        if (this.a.LIZLLL().c.isPrepared()) {
            this.a.LJFF();
            this.a.LIZLLL().LJIIIZ();
            return;
        }
        if (!NetworkUtils.isNetworkAvailable(this.a.LIZ)) {
            Context context = this.a.LIZ;
            DuxToast.showToast(context, context.getResources().getString(R.string.__res_0x7f110933), 0);
            return;
        }
        this.a.LJFF();
        C14J8 c14j8LIZLLL = this.a.LIZLLL();
        c14j8LIZLLL.c.prepare();
        c14j8LIZLLL.e = null;
        this.a.LIZLLL().LJIIIZ();
        final ExposedVHAudioComponent exposedVHAudioComponent = this.a;
        CommentAudioView commentAudioView = exposedVHAudioComponent.LIZLLL;
        if (commentAudioView != null) {
            TimonTransmit.android_view_View_postDelayed(commentAudioView, new Runnable() { // from class: X.0dfx
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    CommentAudioView commentAudioView2;
                    if (!exposedVHAudioComponent.LIZLLL().c.isPrepared() && (commentAudioView2 = exposedVHAudioComponent.LIZLLL) != null) {
                        ThreadUtils.LIZIZ(new RunnableC1076510e0k(commentAudioView2));
                    }
                }
            }, 250L);
        }
    }

    public C1063510dfm(ExposedVHAudioComponent exposedVHAudioComponent) {
        this.a = exposedVHAudioComponent;
    }

    @Override // X.InterfaceC1076560e0p
    public final void LJIIJ(float f) {
        ExposedVHAudioComponent exposedVHAudioComponent = this.a;
        exposedVHAudioComponent.LJIILLIIL.LJFF = true;
        InterfaceC1052840dOZ interfaceC1052840dOZ = exposedVHAudioComponent.LJIIIZ;
        if (interfaceC1052840dOZ != null) {
            interfaceC1052840dOZ.B(new C1053950dQM(exposedVHAudioComponent.LJII));
        }
        this.a.LIZLLL().LJIIJ(f);
        this.a.LIZLLL().LJIIIZ();
    }

    @Override // X.InterfaceC1076560e0p
    public final void LJIIIIZZ(boolean z, boolean z2) {
        ExposedVHAudioComponent.LIZIZ(this.a, z, false, z2, false, 8);
    }
}
