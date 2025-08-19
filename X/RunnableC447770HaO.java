package X;

import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0HaO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC447770HaO implements Runnable {
    public static final Object f = new Object();
    public CallbackRunnable _d_p;
    public final InterfaceC448970HcK a;
    public int b = 10;
    public final Context c;
    public final HandlerC447810HaS d;
    public int e;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.c != null && this.a != null) {
            synchronized (f) {
                LIZIZ(this.a);
            }
        }
    }

    public final void LIZ(String str) {
        try {
            int i = this.e + 1;
            this.e = i;
            if (i <= 3 && !TextUtils.isEmpty(str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("token fail, token = ");
                sb.append(str);
                sb.append(". retry = ");
                sb.append(this.e);
                C0HZA.LJ("SendTokenTask", StringBuilderCache.release(sb));
                C440770HAa.LIZJ().LJ(new Runnable() { // from class: X.0HaY
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.run();
                    }
                }, TimeUnit.SECONDS.toMillis(4L) * this.e);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pus.ta.SendTokenTask", "markTokenSendFail", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(4:(4:94|48|(1:50)|51)|88|62|(1:66)(1:67)) */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0303, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0304, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, "c.b.pus.ta.SendTokenTask", "sendToken", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1);
     */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01c6 A[Catch: all -> 0x01d2, TRY_ENTER, TRY_LEAVE, TryCatch #7 {all -> 0x01d2, blocks: (B:22:0x00e3, B:25:0x0108, B:27:0x010c, B:29:0x0114, B:31:0x011c, B:33:0x0124, B:35:0x012c, B:37:0x013c, B:41:0x01c6), top: B:99:0x00e3 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x030e A[Catch: all -> 0x032d, TryCatch #5 {all -> 0x032d, blocks: (B:66:0x030e, B:67:0x0313, B:64:0x0304, B:61:0x02c7, B:72:0x031c, B:62:0x02e0), top: B:96:0x0043, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0313 A[Catch: all -> 0x032d, TRY_LEAVE, TryCatch #5 {all -> 0x032d, blocks: (B:66:0x030e, B:67:0x0313, B:64:0x0304, B:61:0x02c7, B:72:0x031c, B:62:0x02e0), top: B:96:0x0043, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02ae A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0234 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.InterfaceC448970HcK r33) {
        /*
            Method dump skipped, instructions count: 855
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC447770HaO.LIZIZ(X.0HcK):void");
    }

    public RunnableC447770HaO(Context context, C447910Hac c447910Hac) {
        final Looper looperLIZIZ = C440770HAa.LIZJ().LIZIZ();
        TransmitHandler transmitHandler = new TransmitHandler(looperLIZIZ) { // from class: X.0HaS
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message message) {
                String str;
                super.handleMessage(message);
                RunnableC447770HaO runnableC447770HaO = this.r;
                runnableC447770HaO.getClass();
                boolean z = true;
                if (message.what == 1) {
                    try {
                        int i = message.arg1;
                        if (i == 10 || i != 11) {
                            z = false;
                        }
                        if (z) {
                            str = "success";
                        } else {
                            str = "fail";
                        }
                        C0HZA.LJI("SendTokenTask", "Send token ".concat(str));
                        if (!z) {
                            runnableC447770HaO.LIZ((String) message.obj);
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.pus.ta.SendTokenTask", "handleSentTokenResult", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "SendTokenTask_<init>_mHandler");
        this.d = (HandlerC447810HaS) transmitHandler;
        this.e = 0;
        this.c = context;
        this.a = c447910Hac;
    }
}
