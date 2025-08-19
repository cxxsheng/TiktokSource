package X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0H2F, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H2F extends TransmitThread implements Handler.Callback {
    public static final C0H2J y = new C0H2N<C0H2F>() { // from class: X.0H2J
        @Override // X.C0H2N
        public final C0H2F LIZ(Object[] objArr) {
            return new C0H2F();
        }
    };
    public CallbackRunnable _d_p;
    public final Map<String, List<C0H2I>> u = new ConcurrentHashMap();
    public final int v = 1000;
    public final LinkedList<C0H2G> w = new LinkedList<>();
    public TransmitHandler x;

    public C0H2F() {
        ThreadMethodProxy.start(this);
    }

    @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            StackCarrier.replay((IContextGetter) this);
            super.run();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_prepare();
            TransmitHandler transmitHandler = new TransmitHandler(this);
            QmiHandler.setName2(transmitHandler, "EventBus_com_bytedance_applog_log_EventBus_fork_by_async_run_eventHandler");
            this.x = transmitHandler;
            Looper.loop();
        } finally {
            StackCarrier.restore((IContextGetter) this);
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            if (message.what == 1) {
                LJFF((C0H2G) message.obj);
            }
            return true;
        } finally {
            StackCarrier.restore();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0049 A[Catch: all -> 0x00b9, TryCatch #1 {all -> 0x00b9, blocks: (B:6:0x001a, B:9:0x0029, B:11:0x002f, B:13:0x0037, B:15:0x0043, B:25:0x0075, B:26:0x0079, B:28:0x007f, B:30:0x008b, B:32:0x009c, B:34:0x00a1, B:35:0x00a4, B:38:0x00b3, B:37:0x00a9, B:16:0x0049, B:18:0x0053, B:20:0x0059, B:22:0x0061, B:24:0x006d), top: B:45:0x001a, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(X.C0H2G r12) {
        /*
            r11 = this;
            java.lang.String r7 = "1"
            java.lang.String r6 = "emitEvent"
            java.lang.String r5 = "c.b.app1.log.EventBus"
            java.util.Map<java.lang.String, java.util.List<X.0H2I>> r1 = r11.u
            java.lang.String r0 = r12.LIZ
            java.util.concurrent.ConcurrentHashMap r1 = (java.util.concurrent.ConcurrentHashMap) r1
            java.lang.Object r2 = r1.get(r0)
            java.util.List r2 = (java.util.List) r2
            if (r2 != 0) goto L15
            return
        L15:
            java.util.HashSet r9 = new java.util.HashSet
            r9.<init>()
            java.lang.String r1 = "applog_event_upload_eid"
            java.lang.String r0 = r12.LIZ     // Catch: java.lang.Throwable -> Lb9
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> Lb9
            java.lang.String r8 = "responseByte"
            java.lang.String r4 = "$$EVENT_LOCAL_IDS"
            if (r0 == 0) goto L49
            java.lang.Object r1 = r12.LIZIZ     // Catch: java.lang.Throwable -> Lb9
            boolean r0 = r1 instanceof org.json.JSONObject     // Catch: java.lang.Throwable -> Lb9
            if (r0 == 0) goto L49
            org.json.JSONObject r1 = (org.json.JSONObject) r1     // Catch: java.lang.Throwable -> Lb9
            boolean r0 = r1.has(r4)     // Catch: java.lang.Throwable -> Lb9
            if (r0 == 0) goto L49
            java.lang.Object r0 = r12.LIZIZ     // Catch: java.lang.Throwable -> Lb9
            org.json.JSONObject r0 = (org.json.JSONObject) r0     // Catch: java.lang.Throwable -> Lb9
            java.lang.Object r1 = r0.opt(r4)     // Catch: java.lang.Throwable -> Lb9
            boolean r0 = r1 instanceof java.util.Collection     // Catch: java.lang.Throwable -> Lb9
            if (r0 == 0) goto Lb7
            java.util.Collection r1 = (java.util.Collection) r1     // Catch: java.lang.Throwable -> Lb9
            r9.addAll(r1)     // Catch: java.lang.Throwable -> Lb9
            goto Lb7
        L49:
            java.lang.String r1 = "applog_do_request_end"
            java.lang.String r0 = r12.LIZ     // Catch: java.lang.Throwable -> Lb9
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> Lb9
            if (r0 == 0) goto Lb7
            java.lang.Object r1 = r12.LIZIZ     // Catch: java.lang.Throwable -> Lb9
            boolean r0 = r1 instanceof org.json.JSONObject     // Catch: java.lang.Throwable -> Lb9
            if (r0 == 0) goto Lb7
            org.json.JSONObject r1 = (org.json.JSONObject) r1     // Catch: java.lang.Throwable -> Lb9
            boolean r0 = r1.has(r8)     // Catch: java.lang.Throwable -> Lb9
            if (r0 == 0) goto Lb7
            java.lang.Object r0 = r12.LIZIZ     // Catch: java.lang.Throwable -> Lb9
            org.json.JSONObject r0 = (org.json.JSONObject) r0     // Catch: java.lang.Throwable -> Lb9
            java.lang.Object r1 = r0.opt(r8)     // Catch: java.lang.Throwable -> Lb9
            boolean r0 = r1 instanceof byte[]     // Catch: java.lang.Throwable -> Lb9
            if (r0 == 0) goto Lb7
            byte[] r1 = (byte[]) r1     // Catch: java.lang.Throwable -> Lb9
            java.lang.Object r3 = r1.clone()     // Catch: java.lang.Throwable -> Lb9
            byte[] r3 = (byte[]) r3     // Catch: java.lang.Throwable -> Lb9
        L75:
            java.util.Iterator r10 = r2.iterator()     // Catch: java.lang.Throwable -> Lb9
        L79:
            boolean r0 = r10.hasNext()     // Catch: java.lang.Throwable -> Lb9
            if (r0 == 0) goto Lc2
            java.lang.Object r2 = r10.next()     // Catch: java.lang.Throwable -> Lb9
            X.0H2I r2 = (X.C0H2I) r2     // Catch: java.lang.Throwable -> Lb9
            java.lang.Object r0 = r12.LIZIZ     // Catch: java.lang.Throwable -> Lb9
            boolean r0 = r0 instanceof org.json.JSONObject     // Catch: java.lang.Throwable -> Lb9
            if (r0 == 0) goto Lb3
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> La8 java.lang.Throwable -> Lb9
            java.lang.Object r0 = r12.LIZIZ     // Catch: org.json.JSONException -> La8 java.lang.Throwable -> Lb9
            java.lang.String r0 = r0.toString()     // Catch: org.json.JSONException -> La8 java.lang.Throwable -> Lb9
            r1.<init>(r0)     // Catch: org.json.JSONException -> La8 java.lang.Throwable -> Lb9
            boolean r0 = r9.isEmpty()     // Catch: org.json.JSONException -> La8 java.lang.Throwable -> Lb9
            if (r0 != 0) goto L9f
            r1.put(r4, r9)     // Catch: org.json.JSONException -> La8 java.lang.Throwable -> Lb9
        L9f:
            if (r3 == 0) goto La4
            r1.put(r8, r3)     // Catch: org.json.JSONException -> La8 java.lang.Throwable -> Lb9
        La4:
            r2.LJIIJ()     // Catch: org.json.JSONException -> La8 java.lang.Throwable -> Lb9
            goto L79
        La8:
            r1 = move-exception
            java.lang.String r0 = "org/json/JSONException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r6, r0, r7)     // Catch: java.lang.Throwable -> Lb9
            r2.LJIIJ()     // Catch: java.lang.Throwable -> Lb9
            goto L79
        Lb3:
            r2.LJIIJ()     // Catch: java.lang.Throwable -> Lb9
            goto L79
        Lb7:
            r3 = 0
            goto L75
        Lb9:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Throwable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r6, r0, r7)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
        Lc2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0H2F.LJFF(X.0H2G):void");
    }

    public final void LIZLLL(Object obj, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C0H2G c0h2g = new C0H2G(str, obj);
        if (!((ConcurrentHashMap) this.u).containsKey(str)) {
            synchronized (this.w) {
                if (this.w.size() >= this.v) {
                    this.w.poll();
                }
                this.w.add(c0h2g);
            }
            return;
        }
        TransmitHandler transmitHandler = this.x;
        if (transmitHandler != null) {
            transmitHandler.sendMessage(transmitHandler.obtainMessage(1, c0h2g));
        } else {
            LJFF(c0h2g);
        }
    }

    public final void LJ(String str, C0H2H c0h2h) {
        if (!TextUtils.isEmpty(str)) {
            C0H2G c0h2g = new C0H2G(str, c0h2h.fetch());
            if (!((ConcurrentHashMap) this.u).containsKey(str)) {
                synchronized (this.w) {
                    if (this.w.size() >= this.v) {
                        this.w.poll();
                    }
                    this.w.add(c0h2g);
                }
                return;
            }
            TransmitHandler transmitHandler = this.x;
            if (transmitHandler != null) {
                transmitHandler.sendMessage(transmitHandler.obtainMessage(1, c0h2g));
            } else {
                LJFF(c0h2g);
            }
        }
    }
}
