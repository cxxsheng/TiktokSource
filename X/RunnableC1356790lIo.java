package X;

import com.ss.android.ugc.aweme.interaction.clonex.compose.CloneXAvatarComposeLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0lIo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class RunnableC1356790lIo implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ CloneXAvatarComposeLayout a;

    public RunnableC1356790lIo(CloneXAvatarComposeLayout cloneXAvatarComposeLayout) {
        this.a = cloneXAvatarComposeLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.b.animate().alpha(1.0f).setDuration(80L).start();
    }
}
