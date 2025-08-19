package X;

import com.bytedance.ies.ugc.aweme.classroom.player.fullscreen.VideoFullScreenOperator;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1HS8, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HS8 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ VideoFullScreenOperator a;

    public C1HS8(VideoFullScreenOperator videoFullScreenOperator) {
        this.a = videoFullScreenOperator;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.LJIIL(true);
    }
}
