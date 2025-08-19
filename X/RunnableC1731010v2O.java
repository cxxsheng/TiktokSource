package X;

import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.gif.GifViewHolder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v2O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class RunnableC1731010v2O implements Runnable {
    public CallbackRunnable _d_p;
    public final GifViewHolder a;
    public AnimatedDrawable2 b;

    @Override // java.lang.Runnable
    public final void run() {
        AnimatedDrawable2 animatedDrawable2 = this.b;
        if (animatedDrawable2 != null) {
            animatedDrawable2.stop();
        }
        this.b = null;
        this.a.C4();
    }

    public RunnableC1731010v2O(GifViewHolder gifViewHolder) {
        Intrinsics.checkNotNullParameter(gifViewHolder, "gifViewHolder");
        this.a = gifViewHolder;
    }
}
