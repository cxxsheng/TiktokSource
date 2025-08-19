package X;

import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0vbF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1752620vbF implements InterfaceC1731210v2i {
    public static final List<C1752620vbF> LIZJ = new ArrayList();
    public WeakReference<AnimatedDrawable2> LIZ;
    public boolean LIZIZ;

    @Override // X.InterfaceC1731210v2i
    public final void recycle() {
        if (this.LIZIZ) {
            return;
        }
        WeakReference<AnimatedDrawable2> weakReference = this.LIZ;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.LIZ = null;
        RipsDslKt.push(this, LIZJ);
        this.LIZIZ = true;
    }

    @Override // X.InterfaceC1731210v2i
    public final void execute() {
        AnimatedDrawable2 animatedDrawable2;
        IMLog.LIZIZ("GifPlayTask", "execute start");
        WeakReference<AnimatedDrawable2> weakReference = this.LIZ;
        if (weakReference != null && (animatedDrawable2 = weakReference.get()) != null && animatedDrawable2.getCallback() != null) {
            IMLog.LIZIZ("GifPlayTask", "execute start2");
            animatedDrawable2.start();
        }
    }

    @Override // X.InterfaceC1731210v2i
    public final void pause() {
        AnimatedDrawable2 animatedDrawable2;
        IMLog.LIZIZ("GifPlayTask", "execute pause");
        WeakReference<AnimatedDrawable2> weakReference = this.LIZ;
        if (weakReference != null && (animatedDrawable2 = weakReference.get()) != null && animatedDrawable2.getCallback() != null) {
            IMLog.LIZIZ("GifPlayTask", "execute pause2");
            animatedDrawable2.pause();
        }
    }
}
