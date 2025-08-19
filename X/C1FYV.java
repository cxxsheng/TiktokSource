package X;

import android.view.View;
import androidx.core.view.ViewCompat;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FYV, reason: invalid class name */
/* loaded from: classes47.dex */
public abstract class C1FYV<T> {
    public final View LIZ;
    public final View LIZIZ;
    public final float LIZJ;
    public T LIZLLL;

    public abstract void LIZ(View view, Object obj);

    public abstract boolean LIZIZ(T t2, T t3);

    public final void LIZJ(final T t2) {
        if (t2 == null) {
            return;
        }
        T t3 = this.LIZLLL;
        if (t3 == null) {
            LIZ(this.LIZ, t2);
            this.LIZ.setAlpha(1.0f);
            this.LIZIZ.setVisibility(4);
            this.LIZLLL = t2;
            return;
        }
        if (!LIZIZ(t3, t2)) {
            LIZ(this.LIZ, t2);
            this.LIZ.setAlpha(1.0f);
            this.LIZIZ.setVisibility(4);
            this.LIZLLL = t2;
            return;
        }
        LIZ(this.LIZ, this.LIZLLL);
        LIZ(this.LIZIZ, t2);
        View view = this.LIZIZ;
        if (ViewCompat.isLaidOut(view) && !view.isLayoutRequested()) {
            this.LIZ.animate().alpha(0.0f).setListener(null).setDuration(250L).start();
            this.LIZIZ.setVisibility(0);
            this.LIZIZ.setAlpha(0.0f);
            this.LIZIZ.setTranslationY(r4.getMeasuredHeight() * this.LIZJ);
            this.LIZIZ.animate().translationY(0.0f).alpha(1.0f).setListener(new C1FYX(this, t2)).setDuration(250L).start();
            return;
        }
        view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.1FYW
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                view2.removeOnLayoutChangeListener(this);
                this.a.LIZ.animate().alpha(0.0f).setListener(null).setDuration(250L).start();
                this.a.LIZIZ.setVisibility(0);
                this.a.LIZIZ.setAlpha(0.0f);
                this.a.LIZIZ.setTranslationY(r4.getMeasuredHeight() * this.a.LIZJ);
                this.a.LIZIZ.animate().translationY(0.0f).alpha(1.0f).setListener(new C1FYX(this.a, t2)).setDuration(250L).start();
            }
        });
    }

    public C1FYV(View hideView, View showView, float f) {
        Intrinsics.checkNotNullParameter(hideView, "hideView");
        Intrinsics.checkNotNullParameter(showView, "showView");
        this.LIZ = hideView;
        this.LIZIZ = showView;
        this.LIZJ = f;
    }
}
