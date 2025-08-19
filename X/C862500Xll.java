package X;

import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xll, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C862500Xll {
    public final Function1<Long, AbstractC20793016Ib<?>> LIZ;
    public long LIZIZ;
    public boolean LIZJ;

    public final void LIZIZ() {
        LIZ();
        this.LIZJ = false;
        this.LIZIZ = -1L;
    }

    public final void LIZJ() {
        this.LIZJ = true;
        if (this.LIZIZ == -1) {
            this.LIZIZ = System.currentTimeMillis();
        }
    }

    public final void LIZ() {
        long jCurrentTimeMillis;
        if (this.LIZIZ == -1) {
            jCurrentTimeMillis = -1;
        } else {
            jCurrentTimeMillis = System.currentTimeMillis() - this.LIZIZ;
        }
        this.LIZIZ = -1L;
        if (jCurrentTimeMillis == -1) {
            return;
        }
        this.LIZ.invoke(Long.valueOf(jCurrentTimeMillis)).post();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C862500Xll(View itemView, Function1<? super Long, ? extends AbstractC20793016Ib<?>> addMobParams) {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(addMobParams, "addMobParams");
        this.LIZ = addMobParams;
        this.LIZIZ = -1L;
        itemView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0Xlm
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                C862500Xll c862500Xll = this.a;
                c862500Xll.LIZIZ = -1L;
                c862500Xll.LIZJ = false;
            }
        });
        Object context = itemView.getContext();
        if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            final WeakReference weakReference = new WeakReference(this);
            lifecycle.addObserver(new ByteXGenericLifecycleObserver(weakReference) { // from class: X.0Xln
                public final WeakReference<C862500Xll> a;

                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_START) {
                        onStart();
                    } else if (event == Lifecycle.Event.ON_STOP) {
                        onStop();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
                public final void onStop() {
                    C862500Xll c862500Xll = this.a.get();
                    if (c862500Xll != null) {
                        c862500Xll.LIZ();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_START)
                public final void onStart() {
                    C862500Xll c862500Xll = this.a.get();
                    if (c862500Xll != null && c862500Xll.LIZJ && c862500Xll.LIZIZ == -1) {
                        c862500Xll.LIZIZ = System.currentTimeMillis();
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(weakReference, "searchTextTimeCalculateHelperRef");
                    this.a = weakReference;
                }
            });
        }
    }
}
