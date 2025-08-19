package X;

import android.app.Activity;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.livesdk.feed.BannerSwipeRefreshLayout;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import t.TimonTransmit;

/* renamed from: X.1EOS, reason: invalid class name */
/* loaded from: classes46.dex */
public abstract class C1EOS implements ByteXGenericLifecycleObserver {
    public final RecyclerView a;
    public final C1ENQ b;
    public final BannerSwipeRefreshLayout c;
    public final ViewGroup d;
    public final Activity e;
    public C1EOT f;
    public final InterfaceC1046903wO g;
    public boolean h;
    public boolean i;
    public final C1EOU j = new RecyclerView.AdapterDataObserver() { // from class: X.1EOU
        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onChanged() {
            super.onChanged();
            LIZIZ(true);
        }

        public final void LIZIZ(boolean z) {
            boolean z2;
            C1EOS c1eos = this.LIZ;
            C1EOT c1eot = c1eos.f;
            boolean z3 = true;
            if (c1eot != null && c1eot.b > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (c1eos.b.getItemCount() > 0) {
                z3 = false;
            }
            this.LIZ.getClass();
            if (z2) {
                if (z3) {
                    this.LIZ.LJ();
                    return;
                } else {
                    if (!z) {
                        return;
                    }
                    this.LIZ.LJ();
                    this.LIZ.LIZLLL();
                    return;
                }
            }
            if (z3) {
                return;
            }
            this.LIZ.LIZLLL();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeInserted(int i, int i2) {
            boolean z;
            super.onItemRangeInserted(i, i2);
            if (i <= this.LIZ.f.a) {
                z = true;
            } else {
                z = false;
            }
            LIZIZ(z);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeRemoved(int i, int i2) {
            boolean z;
            super.onItemRangeRemoved(i, i2);
            if (i <= this.LIZ.f.a) {
                z = true;
            } else {
                z = false;
            }
            LIZIZ(z);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeMoved(int i, int i2, int i3) {
            boolean z;
            super.onItemRangeMoved(i, i2, i3);
            int i4 = this.LIZ.f.a;
            if (i > i4 && i2 > i4) {
                z = false;
            } else {
                z = true;
            }
            LIZIZ(z);
        }
    };
    public final C1EOX k = new Runnable() { // from class: X.1EOX
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            RecyclerView recyclerView;
            C1EOS c1eos;
            C1EOT c1eot;
            C1EOS c1eos2 = this.a;
            if (c1eos2.h && c1eos2.i && (recyclerView = c1eos2.a) != null && recyclerView.getAdapter() != null && this.a.a.getAdapter().getItemCount() != 0 && this.a.LIZ() && (c1eot = (c1eos = this.a).f) != null) {
                c1eot.onScrollStateChanged(c1eos.a, 0);
            }
        }
    };

    public abstract boolean LIZ();

    public abstract void LIZIZ();

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public void onCreate() {
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
            return;
        }
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
            return;
        }
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onStop();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        this.h = true;
        LIZLLL();
    }

    public final void LIZLLL() {
        if (LIZ() && this.h && this.i) {
            TimonTransmit.android_view_View_removeCallbacks(this.a, this.k);
            TimonTransmit.android_view_View_postDelayed(this.a, this.k, 1000L);
        }
    }

    public final void LJ() {
        RecyclerView recyclerView = this.a;
        if (recyclerView != null) {
            TimonTransmit.android_view_View_removeCallbacks(recyclerView, this.k);
        }
        ViewGroup viewGroup = this.d;
        if (viewGroup != null) {
            viewGroup.setVisibility(4);
        }
        LIZIZ();
        C1EOT c1eot = this.f;
        if (c1eot != null) {
            c1eot.reset();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
        this.h = false;
        if (LIZ() && this.i) {
            LJ();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onStop() {
        if (LIZ() && this.e.isFinishing()) {
            LJ();
        }
    }

    public final void LIZJ(boolean z) {
        if (this.i == z) {
            return;
        }
        this.i = z;
        if (z) {
            LIZLLL();
        } else {
            if (!LIZ() || !this.h) {
                return;
            }
            LJ();
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1EOU] */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.1EOX] */
    public C1EOS(C1EOW c1eow) {
        this.d = (ViewGroup) c1eow.qe();
        RecyclerView recyclerViewPe = c1eow.pe();
        this.a = recyclerViewPe;
        recyclerViewPe.getLayoutManager();
        this.b = c1eow.adapter();
        this.c = c1eow.oe();
        this.e = c1eow.activity();
        c1eow.me();
        c1eow.lifecycle().addObserver(this);
        new WeakReference(c1eow.lifecycle());
        this.g = c1eow.ne();
    }
}
