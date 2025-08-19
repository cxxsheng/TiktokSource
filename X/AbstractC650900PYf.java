package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStore;
import com.bytedance.android.livesdk.ktvimpl.base.frame.AbsKWidgetViewModel;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PYf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC650900PYf<T extends AbsKWidgetViewModel> extends AbstractC650920PYh<T> {
    public ViewGroup b;
    public InterfaceC650650PXg c;
    public final ViewModelStore d;
    public ViewGroup e;
    public final T f;

    public void LIZJ() {
    }

    public int LIZLLL() {
        return -1;
    }

    public abstract View LJ();

    public void LJFF() {
    }

    @Override // X.AbstractC650920PYh, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final ViewModelStore LJIIIIZZ() {
        return this.d;
    }

    public void LJII() {
        LJFF();
        LIZJ();
    }

    public final void LJI(ViewGroup.LayoutParams layoutParams) {
        ViewGroup viewGroup;
        View viewLJ = LJ();
        if (viewLJ != null) {
            if (viewLJ instanceof ViewGroup) {
                viewGroup = (ViewGroup) viewLJ;
            } else {
                viewGroup = null;
            }
            this.e = viewGroup;
            if (layoutParams != null) {
                this.b.addView(viewLJ, LIZLLL(), layoutParams);
            } else {
                this.b.addView(viewLJ, LIZLLL());
            }
            LJII();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC650900PYf(LifecycleOwner owner, ViewGroup containerView, InterfaceC650650PXg interfaceC650650PXg) {
        super(owner);
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        this.b = containerView;
        this.c = interfaceC650650PXg;
        this.d = new ViewModelStore();
        T t2 = (T) C650930PYi.LIZ(this);
        this.f = t2 == null ? null : t2;
        new CompositeDisposable();
    }
}
