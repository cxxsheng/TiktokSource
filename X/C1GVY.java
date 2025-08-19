package X;

import com.ss.android.ugc.aweme.shortvideo.edit.newcover.nle.PreviewNleImageRender;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;

/* renamed from: X.1GVY, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GVY implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ PreviewNleImageRender a;

    public C1GVY(PreviewNleImageRender previewNleImageRender) {
        this.a = previewNleImageRender;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Iterator<C1H2L> it = this.a.r.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ();
        }
    }
}
