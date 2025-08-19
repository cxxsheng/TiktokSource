package X;

import android.os.Handler;
import android.os.Message;
import android.view.WindowManager;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.reflect.Field;

/* renamed from: X.0WMq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C826250WMq implements UIUtils.ToastHook {
    public static final Field LIZ;
    public static final Field LIZIZ;

    static {
        try {
            Field declaredField = Toast.class.getDeclaredField("mTN");
            LIZ = declaredField;
            declaredField.setAccessible(true);
            Field declaredField2 = declaredField.getType().getDeclaredField("mHandler");
            LIZIZ = declaredField2;
            declaredField2.setAccessible(true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.toa6", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LIZ(Toast toast) {
        try {
            Object obj = LIZ.get(toast);
            Field field = LIZIZ;
            final Handler handler = (Handler) field.get(obj);
            TransmitHandler transmitHandler = new TransmitHandler(handler) { // from class: X.0WMp
                public final Handler r;

                {
                    this.r = handler;
                }

                @Override // android.os.Handler
                public final void handleMessage(Message message) {
                    try {
                        StackCarrier.replay(message);
                        this.r.handleMessage(message);
                    } finally {
                        StackCarrier.restore();
                    }
                }

                @Override // com.ss.android.ugc.bytex.async.stack.TransmitHandler, com.bytedance.qmi.handler.base.QmiHandler, android.os.Handler
                public final void dispatchMessage(Message message) {
                    try {
                        StackCarrier.replay(message);
                        try {
                            super.dispatchMessage(message);
                        } catch (WindowManager.BadTokenException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.toa4", "com_ss_android_ugc_aweme_utils_ToastHook$ToastHandlerWrapper_fork_by_async_dispatchMessage", "android/view/WindowManager$BadTokenException", ProfileManager.VERSION);
                            CrashlyticsWrapper.logException(e);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    } finally {
                        StackCarrier.restore();
                    }
                }
            };
            QmiHandler.setName2(transmitHandler, "ToastHook_hook");
            field.set(obj, (HandlerC826240WMp) transmitHandler);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.toa6", "ho", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
