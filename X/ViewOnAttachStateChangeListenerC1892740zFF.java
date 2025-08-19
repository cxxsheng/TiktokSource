package X;

import android.view.MotionEvent;
import android.view.View;
import com.facebook.drawee.interfaces.DraweeHierarchy;
import com.facebook.drawee.view.DraweeHolder;

/* renamed from: X.0zFF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class ViewOnAttachStateChangeListenerC1892740zFF implements View.OnAttachStateChangeListener, View.OnTouchListener, InterfaceC1892760zFH {
    public final /* synthetic */ C1892720zFD a;

    @Override // X.InterfaceC1892760zFH
    public final void LIZ() {
    }

    public ViewOnAttachStateChangeListenerC1892740zFF(C1892720zFD c1892720zFD) {
        this.a = c1892720zFD;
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
