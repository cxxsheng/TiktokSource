package X;

import Y.ATListenerS248S0000000_4;
import android.animation.ObjectAnimator;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.0ulv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1720800ulv {
    public static final /* synthetic */ int LIZ = 0;

    static {
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "TouchAnimationUtils_<clinit>_mainHander");
    }

    public static void LIZIZ(View view) {
        if (view == null) {
            return;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new View.OnTouchListener() { // from class: X.0ulw
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action != 1 && action != 3) {
                        return false;
                    }
                    C1720800ulv.LIZ(view2, false);
                    return false;
                }
                C1720800ulv.LIZ(view2, true);
                return false;
            }
        });
    }

    public static void LIZJ(View view) {
        if (view == null) {
            return;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new ATListenerS248S0000000_4(0));
    }

    public static void LIZ(View view, boolean z) {
        float f;
        if (view == null) {
            return;
        }
        float[] fArr = new float[2];
        float f2 = 1.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        fArr[0] = f;
        if (z) {
            f2 = 0.5f;
        }
        fArr[1] = f2;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", fArr);
        objectAnimatorOfFloat.setDuration(100L);
        objectAnimatorOfFloat.start();
    }
}
