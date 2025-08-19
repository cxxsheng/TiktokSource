package X;

import android.view.View;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YAG, reason: invalid class name */
/* loaded from: classes15.dex */
public class C0YAG extends AbsSearchViewHolder implements InterfaceC872110Y3a, C0Y8V {
    public ScrollStateObserver h;
    public InterfaceC872110Y3a i;

    @Override // X.C0YJ2
    public final void onStop() {
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder
    public ScrollStateObserver m2() {
        return this.h;
    }

    @Override // X.C0Y8V, X.C0YJ2
    public final void onPause() {
        LJIIIIZZ();
    }

    @Override // X.C0Y8V, X.C0YJ2
    public final void onResume() {
        LJJLI();
    }

    @Override // X.InterfaceC872110Y3a
    public final void LJIIIIZZ() {
        InterfaceC872110Y3a interfaceC872110Y3a = this.i;
        if (interfaceC872110Y3a != null) {
            interfaceC872110Y3a.LJIIIIZZ();
        }
    }

    @Override // X.InterfaceC872110Y3a
    public final void LJIIIZ() {
        InterfaceC872110Y3a interfaceC872110Y3a = this.i;
        if (interfaceC872110Y3a != null) {
            interfaceC872110Y3a.LJIIIZ();
        }
    }

    @Override // X.InterfaceC872110Y3a
    public void LJJLI() {
        InterfaceC872110Y3a interfaceC872110Y3a = this.i;
        if (interfaceC872110Y3a != null) {
            interfaceC872110Y3a.LJJLI();
        }
    }

    @Override // X.InterfaceC872110Y3a
    public void onDestroy() {
        InterfaceC872110Y3a interfaceC872110Y3a = this.i;
        if (interfaceC872110Y3a != null) {
            interfaceC872110Y3a.onDestroy();
        }
    }

    public void t2() {
        ScrollStateObserver scrollStateObserver;
        a0 a0VarL2 = l2();
        if (a0VarL2 == null || (scrollStateObserver = this.h) == null) {
            return;
        }
        a0VarL2.LJIJJ(scrollStateObserver);
    }

    public void s2() {
        ScrollStateObserver scrollStateObserver = this.h;
        final a0 a0VarL2 = l2();
        if (scrollStateObserver != null && a0VarL2 != null) {
            a0VarL2.LJIJI(scrollStateObserver);
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0YAH
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    a0VarL2.LJII();
                }
            });
        }
    }

    @Override // X.InterfaceC872110Y3a
    public final void LJLJLLL(long j) {
        InterfaceC872110Y3a interfaceC872110Y3a = this.i;
        if (interfaceC872110Y3a != null) {
            interfaceC872110Y3a.LJLJLLL(j);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0YAG(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewAttachedToWindow(v);
        s2();
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewDetachedFromWindow(v);
        t2();
    }
}
