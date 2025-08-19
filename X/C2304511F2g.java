package X;

import android.view.ViewTreeObserver;
import com.bytedance.android.bst.impl.pipeline.Pipeline;

/* renamed from: X.1F2g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2304511F2g extends AbstractC2304601F2p {
    public C1F30 LIZ;
    public final C2304501F2f LIZIZ = new C2304501F2f(this);
    public final Pipeline LIZJ;

    @Override // X.AbstractC2304601F2p
    public final void LIZJ() {
        this.LIZ = null;
        Pipeline pipeline = this.LIZJ;
        pipeline.LJJIIJ.LIZ.remove(this.LIZIZ);
    }

    public C2304511F2g(Pipeline pipeline) {
        this.LIZJ = pipeline;
    }

    @Override // X.AbstractC2304601F2p
    public final void LIZIZ(ViewTreeObserver viewTreeObserver, C1F30 c1f30) {
        this.LIZ = c1f30;
        this.LIZJ.LIZ(this.LIZIZ);
    }
}
