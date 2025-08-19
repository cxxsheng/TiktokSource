package X;

import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;

/* renamed from: X.0lSd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class ViewOnTouchListenerC1362880lSd implements View.OnTouchListener {
    public final void LIZ(View... viewArr) {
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
            C1362860lSb.LIZ(0.5f, view, false);
            return false;
        }
        C1362860lSb.LIZ(0.5f, view, true);
        return false;
    }
}
