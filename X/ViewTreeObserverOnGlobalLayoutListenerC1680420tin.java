package X;

import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.sticker.reply.comment.ConsumeCommentStickerOldView;

/* renamed from: X.0tin, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC1680420tin implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ ConsumeCommentStickerOldView a;

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        if (this.a.getRoot().getWidth() > 0 && this.a.getCommentTextView().getLineCount() > 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.getViewTreeObserver(), this);
            this.a.LIZIZ();
        }
    }

    public ViewTreeObserverOnGlobalLayoutListenerC1680420tin(ConsumeCommentStickerOldView consumeCommentStickerOldView) {
        this.a = consumeCommentStickerOldView;
    }
}
