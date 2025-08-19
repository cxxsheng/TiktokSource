package X;

import android.view.View;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.android.bst.impl.event.OnDrawEventEmitter;
import com.bytedance.android.bst.impl.event.OnLayout;
import com.bytedance.android.bst.impl.event.OnScroll;
import com.bytedance.android.bst.impl.event.OnWindowFocusEventEmitter;
import com.bytedance.android.bst.impl.exception.PipelineExceptionKt;
import com.bytedance.android.bst.impl.pipeline.Pipeline;
import com.bytedance.android.bst.impl.pipeline.SampleMachine;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.1F2a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2304451F2a {
    public boolean LIZ;
    public final ArrayList<AbstractC2304601F2p> LIZIZ = new ArrayList<>();
    public final Pipeline LIZJ;
    public final C1F30 LIZLLL;

    public final void LIZ() {
        this.LIZIZ.add(new OnDrawEventEmitter());
        this.LIZIZ.add(new AbstractC2304601F2p() { // from class: X.1F32
            public ViewTreeObserver.OnGlobalLayoutListener LIZ;

            @Override // X.AbstractC2304601F2p
            public final void LIZJ() {
            }

            @Override // X.AbstractC2304601F2p
            public final void LIZIZ(ViewTreeObserver viewTreeObserver, final C1F30 c1f30) {
                if (viewTreeObserver.isAlive()) {
                    this.LIZ = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.1F31
                        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                        public final void onGlobalLayout() {
                            c1f30.LIZ(new OnLayout());
                        }
                    };
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, this.LIZ);
                }
            }
        });
        this.LIZIZ.add(new AbstractC2304601F2p() { // from class: X.1F33
            public ViewTreeObserver LIZ;
            public ViewTreeObserver.OnScrollChangedListener LIZIZ;

            @Override // X.AbstractC2304601F2p
            public final void LIZJ() {
                ViewTreeObserver.OnScrollChangedListener onScrollChangedListener;
                ViewTreeObserver viewTreeObserver = this.LIZ;
                if (viewTreeObserver != null && viewTreeObserver.isAlive() && (onScrollChangedListener = this.LIZIZ) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnScrollChangedListener(viewTreeObserver, onScrollChangedListener);
                }
            }

            @Override // X.AbstractC2304601F2p
            public final void LIZIZ(ViewTreeObserver viewTreeObserver, final C1F30 c1f30) {
                if (viewTreeObserver.isAlive()) {
                    this.LIZ = viewTreeObserver;
                    this.LIZIZ = new ViewTreeObserver.OnScrollChangedListener() { // from class: X.1F35
                        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                        public final void onScrollChanged() {
                            c1f30.LIZ(new OnScroll());
                        }
                    };
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnScrollChangedListener(viewTreeObserver, this.LIZIZ);
                }
            }
        });
        this.LIZIZ.add(new OnWindowFocusEventEmitter());
        this.LIZIZ.add(new C2304511F2g(this.LIZJ));
        this.LIZIZ.add(new C2304541F2j(this.LIZJ));
    }

    public final void LIZIZ() {
        ViewTreeObserver viewTreeObserver;
        if (this.LIZ) {
            PipelineExceptionKt.LIZ("Event Emitter,current is collecting,not need start!!!");
            return;
        }
        View view = this.LIZJ.LIZIZ;
        if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null && viewTreeObserver.isAlive()) {
            this.LIZ = true;
            Iterator<AbstractC2304601F2p> it = this.LIZIZ.iterator();
            while (it.hasNext()) {
                AbstractC2304601F2p next = it.next();
                next.LIZ(this.LIZJ);
                next.LIZIZ(viewTreeObserver, this.LIZLLL);
            }
            return;
        }
        PipelineExceptionKt.LIZ("Event Emitter,viewTreeObserver is unavailable, can't start collect");
    }

    public C2304451F2a(Pipeline pipeline, SampleMachine sampleMachine) {
        this.LIZJ = pipeline;
        this.LIZLLL = sampleMachine;
        C1F2X c1f2x = new C1F2X() { // from class: X.1F2Z
            @Override // X.C1F2X
            public final void LJFF() {
                this.LIZ.LIZIZ();
            }

            @Override // X.C1F2X
            public final void LIZIZ() {
                C2304451F2a c2304451F2a = this.LIZ;
                c2304451F2a.LIZ = false;
                Iterator<AbstractC2304601F2p> it = c2304451F2a.LIZIZ.iterator();
                while (it.hasNext()) {
                    it.next().LIZJ();
                }
            }
        };
        if (!pipeline.LJIJ) {
            PipelineExceptionKt.LIZ("pipeline is dead!");
            return;
        }
        LIZ();
        pipeline.LIZ(c1f2x);
        if (pipeline.LIZ == null) {
            return;
        }
        c1f2x.LJFF();
    }
}
