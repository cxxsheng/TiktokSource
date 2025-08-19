package X;

import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.card.popular.api.PopularRecommendEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YkD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C887020YkD implements InterfaceC887050YkG {
    public final InterfaceC886530YjQ LIZ;

    @Override // X.InterfaceC886930Yk4
    public final void onAttach() {
        this.LIZ.getParentView().setOnDispatchTouchEventListenerForDouble(new InterfaceC887040YkF() { // from class: X.0YkB
            public float LIZ;
            public float LIZIZ;
            public long LIZJ = -1;
            public int LIZLLL = -1;
            public long LJ = -1;

            @Override // X.InterfaceC887040YkF
            public void onDispatchTouchEvent(MotionEvent ev) {
                Intrinsics.checkNotNullParameter(ev, "ev");
                if (!this.LJFF.LIZ.LIZ()) {
                    return;
                }
                int actionMasked = ev.getActionMasked();
                if (actionMasked == 0) {
                    this.LIZ = ev.getX();
                    this.LIZIZ = ev.getY();
                    this.LIZJ = System.nanoTime();
                    return;
                }
                if (actionMasked != 1) {
                    return;
                }
                if (this.LIZLLL < 0) {
                    this.LIZLLL = ViewConfiguration.get(this.LJFF.LIZ.getContext()).getScaledTouchSlop();
                }
                if (this.LJ < 0) {
                    this.LJ = ViewConfiguration.getLongPressTimeout() * 1000000;
                }
                long jNanoTime = System.nanoTime();
                if (Math.abs(this.LIZ - ev.getX()) >= this.LIZLLL || Math.abs(this.LIZIZ - ev.getY()) >= this.LIZLLL || jNanoTime - this.LIZJ >= this.LJ) {
                    return;
                }
                InterfaceC887030YkE interfaceC887030YkELJLJI = this.LJFF.LIZ.LJLJI();
                if (interfaceC887030YkELJLJI != null && interfaceC887030YkELJLJI.LIZ(ev, this.LJFF.LIZ.getParentView())) {
                    return;
                }
                this.LJFF.LIZ.LJJJJJ().onEvent(PopularRecommendEvent.CLICK, null);
            }
        });
    }

    @Override // X.InterfaceC886930Yk4
    public final void onDetach() {
        this.LIZ.getParentView().setOnDispatchTouchEventListenerForDouble(null);
    }

    public C887020YkD(C886710Yji cardContext) {
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        this.LIZ = cardContext;
    }
}
