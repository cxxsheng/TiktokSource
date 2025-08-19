package X;

import android.graphics.Rect;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qA5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1543580qA5 {
    public final View LIZ;
    public final InterfaceC1543940qAf LIZIZ;
    public final Rect LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public final ViewTreeObserverOnPreDrawListenerC1543590qA6 LJI;
    public final C1543600qA7 LJII;

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0qA7] */
    public C1543580qA5(View view, C1543560qA3 observer) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZ = view;
        this.LIZIZ = observer;
        this.LIZJ = null;
        this.LJI = new ViewTreeObserverOnPreDrawListenerC1543590qA6(this);
        this.LJII = new ByteXGenericLifecycleObserver() { // from class: X.0qA7
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_PAUSE) {
                    onPause();
                } else if (event == Lifecycle.Event.ON_RESUME) {
                    onResume();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void onResume() {
                this.a.LIZLLL = true;
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
            public final void onPause() {
                C1543580qA5 c1543580qA5 = this.a;
                c1543580qA5.LIZLLL = false;
                if (!c1543580qA5.LJFF && c1543580qA5.LJ) {
                    c1543580qA5.LIZIZ.LJJIIZI();
                    this.a.LJ = false;
                }
            }
        };
    }
}
