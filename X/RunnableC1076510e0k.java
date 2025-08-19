package X;

import android.animation.ObjectAnimator;
import android.view.animation.LinearInterpolator;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.comment.audiocomment.ui.CommentAudioView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e0k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class RunnableC1076510e0k implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ CommentAudioView a;

    public RunnableC1076510e0k(CommentAudioView commentAudioView) {
        this.a = commentAudioView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DuxImageView duxImageView = this.a.h;
        DuxTextView duxTextView = null;
        if (duxImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioLoading");
            duxImageView = null;
        }
        duxImageView.setVisibility(0);
        CommentAudioView commentAudioView = this.a;
        DuxImageView duxImageView2 = commentAudioView.h;
        if (duxImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioLoading");
            duxImageView2 = null;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(duxImageView2, "rotation", 0.0f, 360.0f);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setDuration(1000L);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        commentAudioView.i = objectAnimatorOfFloat;
        ObjectAnimator objectAnimator = this.a.i;
        if (objectAnimator != null) {
            objectAnimator.start();
        }
        DuxTextView duxTextView2 = this.a.f;
        if (duxTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("audioTime");
        } else {
            duxTextView = duxTextView2;
        }
        duxTextView.setVisibility(8);
    }
}
