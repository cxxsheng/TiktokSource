package X;

import android.view.MotionEvent;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.search.component.ui.input.state.VoiceInputEndEvent;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hGg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1201710hGg extends AbstractViewOnTouchListenerC1201650hGa {
    public boolean d;
    public final long e;
    public final RunnableC1201770hGm f;
    public final /* synthetic */ C1201690hGe g;

    @Override // X.AbstractViewOnTouchListenerC1201650hGa
    public final void LJ() {
        super.LJ();
        QmiHandler.removeCallbacks2(SearchTool.LJII(), this.f);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0hGm] */
    public C1201710hGg(final C1201690hGe c1201690hGe) {
        this.g = c1201690hGe;
        this.e = c1201690hGe.LJI.getPressInputboxInterval();
        this.f = new Runnable() { // from class: X.0hGm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.d = true;
                c1201690hGe.LJI();
            }
        };
    }

    @Override // X.AbstractViewOnTouchListenerC1201650hGa
    public final void LIZ(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        QmiHandler.removeCallbacks2(SearchTool.LJII(), this.f);
        if (this.d) {
            this.g.LIZ(VoiceInputEndEvent.TOUCH_CANCEL);
        }
    }

    @Override // X.AbstractViewOnTouchListenerC1201650hGa
    public final void LIZIZ(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.d = false;
        SearchTool.LJII().postDelayed(this.f, this.e);
    }

    @Override // X.AbstractViewOnTouchListenerC1201650hGa
    public final void LIZJ(MotionEvent event) {
        boolean z;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getY() >= 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z != this.b) {
            this.b = z;
            if (this.d) {
                if (z) {
                    this.g.LJ();
                    return;
                } else {
                    this.g.LJFF();
                    return;
                }
            }
            if (z) {
                return;
            }
            QmiHandler.removeCallbacks2(SearchTool.LJII(), this.f);
        }
    }

    @Override // X.AbstractViewOnTouchListenerC1201650hGa
    public final void LIZLLL(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        QmiHandler.removeCallbacks2(SearchTool.LJII(), this.f);
        if (System.currentTimeMillis() - this.a > this.e && this.d) {
            if (this.b) {
                this.g.LIZ(VoiceInputEndEvent.NORMAL);
                return;
            } else {
                this.g.LIZ(VoiceInputEndEvent.TOUCH_OUTSIDE);
                return;
            }
        }
        if (!this.b) {
            return;
        }
        this.g.LIZIZ.LJIILLIIL();
    }
}
