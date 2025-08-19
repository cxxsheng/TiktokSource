package X;

import com.ss.android.ugc.aweme.base.ui.SmartAvatarBorderView;
import com.ss.android.ugc.aweme.feed.ui.AvatarImageWithLive;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Zr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class RunnableC21603219Zr implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ViewOnTouchListenerC21603019Zp a;

    public RunnableC21603219Zr(ViewOnTouchListenerC21603019Zp viewOnTouchListenerC21603019Zp) {
        this.a = viewOnTouchListenerC21603019Zp;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [com.ss.android.ugc.aweme.feed.ui.AvatarImageWithLive] */
    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.j == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAvatarView");
        }
        if (this.a.k == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAvatarLiveView");
        }
        ViewOnTouchListenerC21603019Zp viewOnTouchListenerC21603019Zp = this.a;
        boolean zLJIILLIIL = viewOnTouchListenerC21603019Zp.LJIILLIIL(viewOnTouchListenerC21603019Zp.LJ().getAuthor());
        SmartAvatarBorderView smartAvatarBorderView = null;
        if (zLJIILLIIL) {
            AvatarImageWithLive avatarImageWithLive = this.a.k;
            if (avatarImageWithLive == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAvatarLiveView");
                avatarImageWithLive = null;
            }
            avatarImageWithLive.setVisibility(0);
            SmartAvatarBorderView smartAvatarBorderView2 = this.a.j;
            if (smartAvatarBorderView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAvatarView");
            } else {
                smartAvatarBorderView = smartAvatarBorderView2;
            }
            smartAvatarBorderView.setVisibility(8);
            return;
        }
        SmartAvatarBorderView smartAvatarBorderView3 = this.a.j;
        if (smartAvatarBorderView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAvatarView");
            smartAvatarBorderView3 = null;
        }
        smartAvatarBorderView3.setVisibility(0);
        ?? r0 = this.a.k;
        if (r0 == 0) {
            Intrinsics.throwUninitializedPropertyAccessException("mAvatarLiveView");
        } else {
            smartAvatarBorderView = r0;
        }
        smartAvatarBorderView.setVisibility(8);
    }
}
