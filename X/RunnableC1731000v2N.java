package X;

import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.GifCellUI;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v2N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class RunnableC1731000v2N implements Runnable {
    public CallbackRunnable _d_p;
    public final GifCellUI a;
    public AnimatedDrawable2 b;

    @Override // java.lang.Runnable
    public final void run() {
        AnimatedDrawable2 animatedDrawable2 = this.b;
        if (animatedDrawable2 != null) {
            animatedDrawable2.stop();
        }
        this.a.solidRandomResult();
    }

    public RunnableC1731000v2N(GifCellUI gifCellHolder) {
        Intrinsics.checkNotNullParameter(gifCellHolder, "gifCellHolder");
        this.a = gifCellHolder;
    }
}
