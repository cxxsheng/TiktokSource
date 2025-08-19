package X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.ArrayUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0HAP, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HAP implements WeakHandler.IHandler {
    public static C0HAP f;
    public Messenger a;
    public final WeakReference<Context> b;
    public final Messenger c;
    public long d;
    public final C0HAQ e = new ServiceConnection() { // from class: X.0HAQ
        public AsyncContext _async_context;

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            this.a.a = null;
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                C0HZA.LIZIZ("MessageLogClient", "[start]on LogService Connected");
                this.a.a = new Messenger(iBinder);
                this.a.LIZIZ();
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }
    };

    public final void LIZJ() {
        if (C0HZA.LIZ) {
            C0HZA.LIZIZ("PushLog", "hanldeEnd");
        }
        if (this.a != null) {
            try {
                try {
                    if (this.b.get() != null) {
                        this.b.get().unbindService(this.e);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.pus9.cli.MessageLogClient", "doUnbindService", "java/lang/Throwable", ProfileManager.VERSION);
                }
                this.a = null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.pus9.cli.MessageLogClient", "hanldeEnd", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public final void LIZ() {
        WeakReference<Context> weakReference = this.b;
        if (weakReference != null && weakReference.get() != null) {
            try {
                C0HZA.LIZIZ("MessageLogClient", "doBindService");
                Intent intent = new Intent();
                intent.setComponent(new ComponentName(this.b.get(), "com.ss.android.message.log.LogService"));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(this.b.get(), intent, this.e, 1);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.pus9.cli.MessageLogClient", "doBindService", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public final void LIZIZ() {
        try {
            Message messageObtain = Message.obtain((Handler) null, 0);
            messageObtain.replyTo = this.c;
            Bundle bundle = new Bundle();
            bundle.putLong("start_id", this.d);
            if (C0HZA.LIZ) {
                C0HZA.LIZIZ("PushLog", "start_id = " + this.d);
            }
            messageObtain.obj = bundle;
            AsyncStackHandler.send(this.a, messageObtain);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.pus9.cli.MessageLogClient", "getMessageLog", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            LIZJ();
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0HAQ] */
    public C0HAP(Context context) {
        this.b = new WeakReference<>(context.getApplicationContext());
        Looper looperLIZIZ = C440770HAa.LIZJ().LIZIZ();
        WeakHandler weakHandler = new WeakHandler(looperLIZIZ == null ? GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() : looperLIZIZ, this);
        QmiHandler.setName2(weakHandler, "MessageLogClient_<init>_mHandler");
        this.c = new Messenger(weakHandler);
        LIZ();
    }

    public static void LJ(Context context) {
        if (context == null) {
            return;
        }
        C0HZA.LIZIZ("MessageLogClient", "[start]");
        C0HAP c0hap = f;
        if (c0hap == null) {
            C0HZA.LIZIZ("MessageLogClient", "[start]init sMessageLogClient");
            f = new C0HAP(context);
        } else {
            if (c0hap.a != null) {
                return;
            }
            C0HZA.LIZIZ("MessageLogClient", "[start]init sMessageLogClient.mService");
            f.LIZ();
        }
    }

    public final void LIZLLL(List<Long> list) {
        if (((ArrayList) list).size() > 0) {
            try {
                Message messageObtain = Message.obtain((Handler) null, 1);
                messageObtain.replyTo = this.c;
                Bundle bundle = new Bundle();
                bundle.putLongArray("event_ids", ArrayUtils.toLongArray(list));
                if (C0HZA.LIZ) {
                    C0HZA.LIZIZ("PushLog", "event_ids = " + list);
                }
                messageObtain.obj = bundle;
                AsyncStackHandler.send(this.a, messageObtain);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.pus9.cli.MessageLogClient", "sendHanledMsg", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                LIZJ();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00d7 A[Catch: all -> 0x0145, TryCatch #1 {all -> 0x0145, blocks: (B:3:0x0008, B:6:0x0010, B:7:0x0025, B:11:0x002e, B:13:0x0032, B:14:0x0037, B:16:0x003b, B:18:0x0046, B:20:0x004c, B:22:0x0060, B:23:0x007b, B:25:0x0081, B:28:0x0094, B:30:0x009a, B:32:0x00c6, B:36:0x00d3, B:38:0x00d7, B:39:0x0102, B:41:0x0125, B:42:0x0127, B:34:0x00cd, B:43:0x012e, B:44:0x0132, B:46:0x0138, B:48:0x013d, B:50:0x0141), top: B:57:0x0008, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0125 A[Catch: all -> 0x0145, TryCatch #1 {all -> 0x0145, blocks: (B:3:0x0008, B:6:0x0010, B:7:0x0025, B:11:0x002e, B:13:0x0032, B:14:0x0037, B:16:0x003b, B:18:0x0046, B:20:0x004c, B:22:0x0060, B:23:0x007b, B:25:0x0081, B:28:0x0094, B:30:0x009a, B:32:0x00c6, B:36:0x00d3, B:38:0x00d7, B:39:0x0102, B:41:0x0125, B:42:0x0127, B:34:0x00cd, B:43:0x012e, B:44:0x0132, B:46:0x0138, B:48:0x013d, B:50:0x0141), top: B:57:0x0008, inners: #0 }] */
    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleMsg(android.os.Message r28) {
        /*
            Method dump skipped, instructions count: 335
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0HAP.handleMsg(android.os.Message):void");
    }
}
