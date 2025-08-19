package X;

import android.view.MotionEvent;
import android.view.View;
import com.facebook.drawee.interfaces.DraweeHierarchy;
import com.facebook.drawee.view.DraweeHolder;

/* renamed from: X.0s2O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class ViewOnAttachStateChangeListenerC1615690s2O implements View.OnAttachStateChangeListener, View.OnTouchListener, InterfaceC1615700s2P {
    public final /* synthetic */ C1615680s2N a;

    @Override // X.InterfaceC1615700s2P
    public final void LIZ() {
    }

    public ViewOnAttachStateChangeListenerC1615690s2O(C1615680s2N c1615680s2N) {
        this.a = c1615680s2N;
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
