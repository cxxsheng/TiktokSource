package X;

import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.commerce.service.models.ThemeConfig;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0NIS, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NIS implements Runnable {
    public static final C0NIS a = new C0NIS();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        String theme;
        Long endTime;
        C0NIQ c0niq = C0NIQ.LIZ;
        ThemeConfig themeConfig = C0NIQ.LIZLLL;
        if (themeConfig != null) {
            c0niq.getClass();
            theme = themeConfig.getTheme();
        } else {
            theme = null;
        }
        c0niq.getClass();
        C0NIQ.LJI = C0NIQ.LJI(theme);
        if (themeConfig != null && (endTime = themeConfig.getEndTime()) != null) {
            long jLongValue = endTime.longValue();
            TransmitHandler transmitHandler = C0NIQ.LIZJ;
            C0NIU c0niu = C0NIQ.LJIIL;
            QmiHandler.removeCallbacks2(transmitHandler, c0niu);
            transmitHandler.postDelayed(c0niu, jLongValue - C616680O0p.LIZLLL());
        }
    }
}
