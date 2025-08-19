package X;

import android.view.MotionEvent;
import android.view.View;
import com.facebook.drawee.interfaces.DraweeHierarchy;
import com.facebook.drawee.view.DraweeHolder;

/* renamed from: X.0zEh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class ViewOnAttachStateChangeListenerC1892400zEh implements View.OnAttachStateChangeListener, View.OnTouchListener, InterfaceC1892610zF2 {
    public final DraweeHolder<DraweeHierarchy> a;

    @Override // X.InterfaceC1892610zF2
    public final void LIZ() {
    }

    public ViewOnAttachStateChangeListenerC1892400zEh(DraweeHolder<DraweeHierarchy> draweeHolder) {
        this.a = draweeHolder;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        DraweeHolder<DraweeHierarchy> draweeHolder = this.a;
        if (draweeHolder != null) {
            draweeHolder.onAttach();
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        DraweeHolder<DraweeHierarchy> draweeHolder = this.a;
        if (draweeHolder != null) {
            draweeHolder.onDetach();
        }
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        DraweeHolder<DraweeHierarchy> draweeHolder = this.a;
        if (draweeHolder != null && draweeHolder.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }
}
