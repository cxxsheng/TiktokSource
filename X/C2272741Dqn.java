package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1Dqn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2272741Dqn implements InterfaceC1686590tsk {
    public final RecyclerView LIZ;
    public Runnable LIZIZ;

    @Override // X.InterfaceC1686590tsk
    public final void LIZ() {
        this.LIZIZ = new Runnable() { // from class: X.1Dqp
            public CallbackRunnable _d_p;
            public final /* synthetic */ int b = 0;

            @Override // java.lang.Runnable
            public final void run() {
                RecyclerView recyclerView = this.a.LIZ;
                if (recyclerView != null) {
                    recyclerView.scrollToPosition(this.b);
                }
            }
        };
    }

    @Override // X.InterfaceC1686590tsk
    public final void LIZIZ(final int i) {
        this.LIZIZ = new Runnable() { // from class: X.1Dqo
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RecyclerView recyclerView = this.a.LIZ;
                if (recyclerView != null) {
                    recyclerView.scrollBy(0, i);
                }
            }
        };
    }

    public C2272741Dqn(C2203591B6c lifecycleOwner, RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.LIZ = recyclerView;
        lifecycleOwner.b.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.1Dqm
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_PAUSE) {
                    onPause();
                } else if (event == Lifecycle.Event.ON_RESUME) {
                    onResume();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void onResume() {
                this.a.LIZIZ = null;
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
            public final void onPause() {
                C2272741Dqn c2272741Dqn = this.a;
                RecyclerView recyclerView2 = c2272741Dqn.LIZ;
                if (recyclerView2 != null) {
                    TimonTransmit.android_view_View_postDelayed(recyclerView2, c2272741Dqn.LIZIZ, 200L);
                }
            }
        });
    }
}
