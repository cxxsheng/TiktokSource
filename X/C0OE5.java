package X;

import android.graphics.Paint;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OE5, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OE5 {
    public static final /* synthetic */ int LIZ = 0;

    static {
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "CommonUIUtils_<clinit>_uiHandler");
    }

    @JvmStatic
    public static final int LIZIZ(float f) {
        return (int) ((f * GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density) + 0.5f);
    }

    public static float[] LIZJ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, new int[2]);
        return new float[]{r4[0] + (view.getWidth() / 2), r4[1] + (view.getHeight() / 2)};
    }

    public static void LIZ(int i, int i2, int i3, String showText, TextView textView, int i4) {
        Intrinsics.checkNotNullParameter(showText, "showText");
        Intrinsics.checkNotNullParameter(textView, "textView");
        if (i2 <= i) {
            while (true) {
                Paint paint = new Paint();
                float f = i;
                paint.setTextSize(LIZIZ(f));
                if (i3 - i4 > paint.measureText(showText)) {
                    textView.setTextSize(f);
                    return;
                } else if (i == i2) {
                    break;
                } else {
                    i--;
                }
            }
        }
        textView.setTextSize(i2);
    }
}
