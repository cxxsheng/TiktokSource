package X;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.ui.framework.widget.gesture.GestureWidget;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05tp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class ViewOnTouchListenerC1540605tp implements View.OnTouchListener {
    public float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public float f;
    public final /* synthetic */ GestureWidget g;

    public ViewOnTouchListenerC1540605tp(GestureWidget gestureWidget) {
        this.g = gestureWidget;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View v, MotionEvent event) {
        boolean z;
        RoomContext roomContextZh;
        InterfaceC1162204Zt<List<View.OnTouchListener>> interfaceC1162204ZtZl1;
        List<View.OnTouchListener> value;
        C067N c067nXC0;
        List<View.OnTouchListener> listTm0;
        InterfaceC1572905z2 interfaceC1572905z2LIZ;
        InterfaceC1541305tw interfaceC1541305tw;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.a == 0.0f) {
            this.f = event.getY();
            this.e = event.getX();
        } else {
            this.g.Lh(event.getX(), event.getY(), this.a, this.d, this.e, this.f);
        }
        this.a = event.getX();
        this.d = event.getY();
        if (event.getAction() == 1 || event.getAction() == 3) {
            C1EL5.LIZ((FragmentActivity) this.g.uh());
            this.a = 0.0f;
            this.d = 0.0f;
            this.e = 0.0f;
            this.f = 0.0f;
        }
        int action = event.getAction();
        if (action != 0) {
            if (action == 1) {
                this.a = 0.0f;
                if (Math.abs(this.b - event.getX()) <= 30.0f) {
                    Math.abs(this.c - event.getY());
                }
            }
        } else {
            this.b = event.getX();
            this.c = event.getY();
        }
        if (this.g.isAnchor() && C1797806uD.LIZ()) {
            this.g.Ah(event);
        }
        GestureWidget gestureWidget = this.g;
        if (event.getAction() != 0) {
            z = true;
        } else {
            z = false;
        }
        if (!gestureWidget.Ih(z) && !this.g.Eh(event)) {
            GestureWidget gestureWidget2 = this.g;
            if (gestureWidget2.g != null) {
                LayerContext componentContext = gestureWidget2.getComponentContext();
                if (componentContext != null && (interfaceC1572905z2LIZ = componentContext.LIZ()) != null && (interfaceC1541305tw = (InterfaceC1541305tw) interfaceC1572905z2LIZ.getAbility(InterfaceC1541305tw.class)) != null && interfaceC1541305tw.onTouchEvent(event)) {
                    ALogger.i("GestureWidget", "mScaleGestureDetector intercept event");
                    event.setAction(3);
                }
                GestureDetector gestureDetector = this.g.g;
                if ((gestureDetector == null || !gestureDetector.onTouchEvent(event)) && (event.getAction() == 1 || event.getAction() == 3)) {
                    this.g.Mh();
                }
            }
        }
        C1533805sj c1533805sj = this.g.k;
        if (c1533805sj != null) {
            c1533805sj.onTouchEvent(event);
        }
        View.OnTouchListener onTouchListenerWh = this.g.wh();
        if (onTouchListenerWh != null) {
            onTouchListenerWh.onTouch(v, event);
        }
        InterfaceC1540405tn interfaceC1540405tn = this.g.a;
        if (interfaceC1540405tn != null && (listTm0 = interfaceC1540405tn.Tm0()) != null) {
            Iterator<View.OnTouchListener> it = listTm0.iterator();
            while (it.hasNext()) {
                it.next().onTouch(v, event);
            }
        }
        InterfaceC1554905w8 interfaceC1554905w8 = this.g.c;
        if ((interfaceC1554905w8 == null || (c067nXC0 = interfaceC1554905w8.xC0()) == null || !c067nXC0.LIZ(new C061V(v, event))) && (roomContextZh = this.g.zh()) != null && (interfaceC1162204ZtZl1 = roomContextZh.Zl1()) != null && (value = interfaceC1162204ZtZl1.getValue()) != null) {
            Iterator<View.OnTouchListener> it2 = value.iterator();
            if (it2.hasNext()) {
                return it2.next().onTouch(v, event);
            }
        }
        return false;
    }
}
