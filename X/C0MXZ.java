package X;

import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;

/* renamed from: X.0MXZ, reason: invalid class name */
/* loaded from: classes6.dex */
public class C0MXZ implements View.OnTouchListener {
    public C0MXY a;

    public static void LJIIJJI(View... viewArr) {
        if (viewArr.length > 0) {
            for (View view : viewArr) {
                if (view != null) {
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, null);
                }
            }
        }
    }

    public final void LJIIJ(View... viewArr) {
        if (viewArr.length > 0) {
            for (View view : viewArr) {
                if (view != null) {
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, this);
                }
            }
        }
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return false;
            }
            C1720800ulv.LIZ(view, false);
            return false;
        }
        C0MXY c0mxy = this.a;
        if (c0mxy != null) {
            c0mxy.onActionDown();
        }
        C1720800ulv.LIZ(view, true);
        return false;
    }
}
