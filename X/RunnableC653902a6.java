package X;

import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.platform.horae.common.Logger;
import com.bytedance.platform.horae.java_impl.async.AsyncMessageHandleUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;

/* renamed from: X.02a6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC653902a6 implements Runnable {
    public static RunnableC653902a6 i;
    public CallbackRunnable _d_p;
    public HandlerC653402a1 a;
    public boolean b;
    public Looper c;
    public InterfaceC653602a3 d;
    public boolean e;
    public MessageQueue f;
    public Field g;
    public Field h;

    public static RunnableC653902a6 LIZ() {
        if (i == null) {
            synchronized (RunnableC653902a6.class) {
                if (i == null) {
                    i = new RunnableC653902a6();
                }
            }
        }
        return i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long jMax;
        Message message;
        int iLIZJ;
        Logger.LIZ();
        if (this.f == null || this.g == null || this.h == null) {
            try {
                this.f = (MessageQueue) C02T7.LIZ(Looper.class, "mQueue").get(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                this.h = C02T7.LIZ(MessageQueue.class, "mMessages");
                this.g = C02T7.LIZ(Message.class, "next");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.pla.horae.java_impl.asy.AsyncServiceScheduleManager", "ru", "java/lang/Exception", ProfileManager.VERSION);
                Logger.LIZ();
                return;
            }
        }
        if (this.e) {
            C654102a8.LIZLLL.LIZIZ();
        }
        try {
        } catch (Exception e2) {
            e = e2;
            jMax = 2000;
        }
        synchronized (this.f) {
            Message message2 = (Message) this.h.get(this.f);
            message = null;
            if (message2 != null && this.e) {
                iLIZJ = C654102a8.LIZLLL.LIZJ(new WeakReference<>(message2));
            } else {
                iLIZJ = -1;
                if (message2 == null) {
                }
                postDelayed(this, jMax);
            }
            do {
                if (AsyncMessageHandleUtils.isServiceOrReceiverMessage(message2)) {
                    Message messageObtain = Message.obtain(message2);
                    message2.what = -message2.what;
                    Message messageObtain2 = Message.obtain(this.a);
                    messageObtain2.obj = messageObtain;
                    sendMessageAtTime(messageObtain2, message2.getWhen());
                    message = message2;
                }
                message2 = (Message) this.g.get(message2);
            } while (message2 != null);
        }
        if (iLIZJ != -1 && Logger.Level.ERROR.ordinal() >= Logger.LIZ.ordinal()) {
            Logger.LIZIZ.getClass();
        }
        if (message != null) {
            jMax = message.getWhen() - SystemClock.uptimeMillis();
            if (jMax < 0) {
                try {
                    Logger.LIZ();
                } catch (Exception e3) {
                    e = e3;
                    CatcherTrace.reportThrowable(e, "c.b.pla.horae.java_impl.asy.AsyncServiceScheduleManager", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    e.toString();
                    Logger.LIZ();
                    postDelayed(this, jMax);
                }
            }
        } else {
            jMax = 2000;
        }
        jMax = Math.max(jMax, 2000L);
        postDelayed(this, jMax);
    }
}
