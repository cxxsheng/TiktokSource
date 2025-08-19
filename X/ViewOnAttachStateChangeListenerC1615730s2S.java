package X;

import android.view.MotionEvent;
import android.view.View;
import com.facebook.drawee.interfaces.DraweeHierarchy;
import com.facebook.drawee.view.DraweeHolder;

/* renamed from: X.0s2S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class ViewOnAttachStateChangeListenerC1615730s2S implements View.OnAttachStateChangeListener, View.OnTouchListener, InterfaceC1615740s2T {
    public final /* synthetic */ C1615710s2Q a;

    @Override // X.InterfaceC1615740s2T
    public final void LIZ() {
    }

    public ViewOnAttachStateChangeListenerC1615730s2S(C1615710s2Q c1615710s2Q) {
        this.a = c1615710s2Q;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        DraweeHolder<DraweeHierarchy> draweeHolder = this.a.LIZJ;
        if (draweeHolder != null) {
            draweeHolder.onAttach();
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        DraweeHolder<DraweeHierarchy> draweeHolder = this.a.LIZJ;
        if (draweeHolder != null) {
            draweeHolder.onDetach();
        }
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        DraweeHolder<DraweeHierarchy> draweeHolder = this.a.LIZJ;
        if (draweeHolder != null && draweeHolder.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
