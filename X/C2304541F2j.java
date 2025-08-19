package X;

import android.view.ViewTreeObserver;
import com.bytedance.android.bst.impl.event.OnCoverViewAddOrRemoveEvent;
import com.bytedance.android.bst.impl.pipeline.Pipeline;
import com.bytedance.android.bst.impl.pipeline.ViewTreeTravel;

/* renamed from: X.1F2j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2304541F2j extends AbstractC2304601F2p {
    public C1F30 LIZ;
    public final C2304571F2m LIZIZ = new C1F2X() { // from class: X.1F2m
        @Override // X.C1F2X
        public final void LIZJ() {
            C1F30 c1f30 = this.LIZ.LIZ;
            if (c1f30 != null) {
                c1f30.LIZ(new OnCoverViewAddOrRemoveEvent());
            }
        }

        @Override // X.C1F2X
        public final void LJIIIIZZ() {
            C1F30 c1f30 = this.LIZ.LIZ;
            if (c1f30 != null) {
                c1f30.LIZ(new OnCoverViewAddOrRemoveEvent());
            }
        }
    };
    public final C2304581F2n LIZJ = new C1F36() { // from class: X.1F2n
        @Override // X.C1F36
        public final void onStart() {
        }

        @Override // X.C1F36
        public final void onFinished(boolean z) {
            C1F30 c1f30;
            if (z && (c1f30 = this.LIZ.LIZ) != null) {
                c1f30.LIZ(new OnCoverViewAddOrRemoveEvent());
            }
        }
    };
    public final Pipeline LIZLLL;

    @Override // X.AbstractC2304601F2p
    public final void LIZJ() {
        this.LIZ = null;
        this.LIZLLL.LIZ(this.LIZIZ);
        ViewTreeTravel viewTreeTravel = this.LIZLLL.LJIIIIZZ;
        viewTreeTravel.LIZLLL.remove(this.LIZJ);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1F2m] */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.1F2n] */
    public C2304541F2j(Pipeline pipeline) {
        this.LIZLLL = pipeline;
    }

    @Override // X.AbstractC2304601F2p
    public final void LIZIZ(ViewTreeObserver viewTreeObserver, C1F30 c1f30) {
        this.LIZ = c1f30;
        this.LIZLLL.LIZ(this.LIZIZ);
        ViewTreeTravel viewTreeTravel = this.LIZLLL.LJIIIIZZ;
        C2304581F2n c2304581F2n = this.LIZJ;
        if (!viewTreeTravel.LIZLLL.contains(c2304581F2n)) {
            viewTreeTravel.LIZLLL.add(c2304581F2n);
        }
    }
}
