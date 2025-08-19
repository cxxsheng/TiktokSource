package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import pl.droidsonroids.gif.GifDrawable;

/* renamed from: X.1H1n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2355281H1n extends AbstractRunnableC2355301H1p {
    public CallbackRunnable _d_p;
    public final /* synthetic */ GifDrawable b;

    @Override // X.AbstractRunnableC2355301H1p
    public final void LIZ() {
        if (this.b.g.LJIILLIIL()) {
            this.b.start();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2355281H1n(GifDrawable gifDrawable, GifDrawable gifDrawable2) {
        super(gifDrawable2);
        this.b = gifDrawable;
    }
}
