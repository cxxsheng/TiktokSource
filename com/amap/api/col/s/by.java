package com.amap.api.col.s;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.provider.Settings;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.ref.WeakReference;
import java.util.List;

/* loaded from: classes41.dex */
public final class by {
    public static final String a = bw.c("SU2hhcmVkUHJlZmVyZW5jZUFkaXU");
    public static by f;
    public List<String> b;
    public String c;
    public final Context d;
    public final Handler e;

    public final void a(String str) {
        this.c = str;
    }

    /* loaded from: classes52.dex */
    public static final class a extends TransmitHandler {
        public final WeakReference<by> a;

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            try {
                StackCarrier.replay(message);
                com_amap_api_col_s_by$a_fork_by_async_handleMessage(message);
            } finally {
                StackCarrier.restore();
            }
        }

        public a(by byVar) {
            this.a = new WeakReference<>(byVar);
        }

        public final void com_amap_api_col_s_by$a_fork_by_async_handleMessage(Message message) {
            Object obj;
            by byVar = this.a.get();
            if (byVar == null || message == null || (obj = message.obj) == null) {
                return;
            }
            byVar.a((String) obj, message.what);
        }

        public a(Looper looper, by byVar) {
            super(looper);
            this.a = new WeakReference<>(byVar);
        }
    }

    public static by a(Context context) {
        if (f == null) {
            synchronized (by.class) {
                if (f == null) {
                    f = new by(context);
                }
            }
        }
        return f;
    }

    public final void b(String str) {
        List<String> list = this.b;
        if (list != null) {
            list.clear();
            this.b.add(str);
        }
        a(str, 273);
    }

    public by(Context context) {
        this.d = context.getApplicationContext();
        if (Looper.myLooper() == null) {
            a aVar = new a(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
            QmiHandler.setName2(aVar, "by_<init>_e");
            this.e = aVar;
        } else {
            a aVar2 = new a(this);
            QmiHandler.setName2(aVar2, "by_<init>_e");
            this.e = aVar2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(final String str, final int i) {
        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            ThreadMethodProxy.start(new TransmitThread() { // from class: com.amap.api.col.s.by.1
                public CallbackRunnable _d_p;

                @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
                public final void run() {
                    try {
                        StackCarrier.replay((IContextGetter) this);
                        com_amap_api_col_s_by$1_fork_by_async_run();
                    } finally {
                        StackCarrier.restore((IContextGetter) this);
                    }
                }

                public final void com_amap_api_col_s_by$1_fork_by_async_run() {
                    String strB = ce.b(str);
                    if (!TextUtils.isEmpty(strB)) {
                        if ((i & 1) > 0) {
                            try {
                                if (Settings.System.canWrite(by.this.d)) {
                                    Settings.System.putString(by.this.d.getContentResolver(), by.this.c, strB);
                                }
                            } catch (Exception unused) {
                            }
                        }
                        if ((i & 16) > 0) {
                            ca.a(by.this.d, by.this.c, strB);
                        }
                        if ((i & 256) > 0) {
                            SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(by.this.d, by.a, 0).edit();
                            editorEdit.putString(by.this.c, strB);
                            editorEdit.apply();
                        }
                    }
                }
            });
            return;
        }
        String strB = ce.b(str);
        if (!TextUtils.isEmpty(strB)) {
            if ((i & 1) > 0) {
                try {
                    Settings.System.putString(this.d.getContentResolver(), this.c, strB);
                } catch (Exception unused) {
                }
            }
            if ((i & 16) > 0) {
                ca.a(this.d, this.c, strB);
            }
            if ((i & 256) > 0) {
                SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(this.d, a, 0).edit();
                editorEdit.putString(this.c, strB);
                editorEdit.apply();
            }
        }
    }
}
