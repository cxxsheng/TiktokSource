package X;

import android.animation.ObjectAnimator;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.03bK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C916303bK {
    public static final /* synthetic */ int LIZ = 0;

    static {
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "TouchAnimationUtilsForPushPermissionDialog_<clinit>_mainHander");
    }

    public static void LIZ(View view, boolean z) {
        float f;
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
        ObjectAnimator.ofFloat(view, "alpha", fArr).setDuration(100L).start();
    }
}
