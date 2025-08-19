package X;

import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.commerce.service.models.BottomThemeConfig;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0NIR, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NIR implements Runnable {
    public static final C0NIR a = new C0NIR();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        String theme;
        Long endTime;
        C0NIQ c0niq = C0NIQ.LIZ;
        BottomThemeConfig bottomThemeConfig = C0NIQ.LJ;
        if (bottomThemeConfig != null) {
            c0niq.getClass();
            theme = bottomThemeConfig.getTheme();
        } else {
            theme = null;
        }
        c0niq.getClass();
        C0NIQ.LJIIIIZZ = C0NIQ.LJI(theme);
        if (bottomThemeConfig != null && (endTime = bottomThemeConfig.getEndTime()) != null) {
            long jLongValue = endTime.longValue();
            TransmitHandler transmitHandler = C0NIQ.LIZJ;
            C0NIT c0nit = C0NIQ.LJIILJJIL;
            QmiHandler.removeCallbacks2(transmitHandler, c0nit);
            transmitHandler.postDelayed(c0nit, jLongValue - C616680O0p.LIZLLL());
        }
    }
}
