package X;

import android.view.View;
import android.view.ViewStub;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dhT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractViewOnAttachStateChangeListenerC1064560dhT implements View.OnAttachStateChangeListener {
    public ViewStub a;
    public View b;
    public int c = -1;

    public abstract void LIZJ(View view);

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
    }

    public final boolean LJ() {
        View viewInflate;
        float translationY;
        if (this.b == null) {
            ViewStub viewStub = this.a;
            if (viewStub != null) {
                viewInflate = viewStub.inflate();
            } else {
                viewInflate = null;
            }
            this.b = viewInflate;
            if (viewInflate != null) {
                viewInflate.addOnAttachStateChangeListener(this);
                ViewStub viewStub2 = this.a;
                if (viewStub2 != null) {
                    translationY = viewStub2.getTranslationY();
                } else {
                    translationY = 0.0f;
                }
                viewInflate.setTranslationY(translationY);
                LIZJ(viewInflate);
                int i = this.c;
                if (i == 8) {
                    LIZLLL(i);
                }
            }
            this.a = null;
            return false;
        }
        return true;
    }

    public AbstractViewOnAttachStateChangeListenerC1064560dhT(ViewStub viewStub) {
        this.a = viewStub;
    }

    public final void LIZLLL(int i) {
        this.c = i;
        if (i == 8) {
            View view = this.b;
            if (view != null) {
                view.setVisibility(8);
                View view2 = this.b;
                if (view2 != null) {
                    view2.clearAnimation();
                    return;
                }
                return;
            }
            return;
        }
        LJ();
        View view3 = this.b;
        if (view3 == null) {
            return;
        }
        view3.setVisibility(i);
    }
}
