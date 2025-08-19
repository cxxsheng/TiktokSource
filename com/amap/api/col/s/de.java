package com.amap.api.col.s;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.amap.api.col.s.df;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* loaded from: classes41.dex */
public final class de extends cz {
    public static de f;
    public Handler g;

    public static de b() {
        return c();
    }

    /* loaded from: classes3.dex */
    public static class a extends TransmitHandler {
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            try {
                StackCarrier.replay(message);
                com_amap_api_col_s_de$a_fork_by_async_handleMessage(message);
            } finally {
                StackCarrier.restore();
            }
        }

        public a() {
        }

        public a(Looper looper) {
            super(looper);
        }

        public final void com_amap_api_col_s_de$a_fork_by_async_handleMessage(Message message) {
        }

        public /* synthetic */ a(Looper looper, byte b) {
            this(looper);
        }
    }

    public static synchronized de c() {
        try {
        } finally {
            return f;
        }
        if (f == null) {
            f = new de();
        }
        return f;
    }

    public de() {
        try {
            if (Looper.myLooper() == null) {
                a aVar = new a(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), (byte) 0);
                QmiHandler.setName2(aVar, "de_<init>_g");
                this.g = aVar;
            } else {
                a aVar2 = new a();
                QmiHandler.setName2(aVar2, "de_<init>_g");
                this.g = aVar2;
            }
        } catch (Throwable th) {
            cl.c(th, "NetManger", "NetManger1");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static dg e(df dfVar) {
        return d(dfVar, dfVar.r());
    }

    public static dg d(df dfVar, boolean z) throws bj {
        df.c cVar;
        byte[] bArr;
        cz.d(dfVar);
        if (z) {
            cVar = df.c.HTTPS;
        } else {
            cVar = df.c.HTTP;
        }
        dfVar.a(cVar);
        long jElapsedRealtime = 0;
        boolean z2 = false;
        if (cz.b(dfVar)) {
            boolean zC = cz.c(dfVar);
            try {
                jElapsedRealtime = SystemClock.elapsedRealtime();
                dg dgVarA = a(dfVar, cz.a(dfVar, zC), cz.c(dfVar, zC));
                if (dgVarA != null && (bArr = dgVarA.a) != null && bArr.length > 0) {
                    return dgVarA;
                }
            } catch (bj e) {
                if ((e.f() != 21 || dfVar.o() != df.a.INTERRUPT_IO) && zC) {
                    z2 = true;
                } else {
                    throw e;
                }
            }
        }
        try {
            return a(dfVar, cz.b(dfVar, z2), cz.a(dfVar, jElapsedRealtime));
        } catch (bj e2) {
            throw e2;
        }
    }

    public static dg a(df dfVar, df.b bVar, int i) throws bj {
        try {
            cz.d(dfVar);
            dfVar.a(bVar);
            dfVar.c(i);
            return new dc().a(dfVar);
        } catch (bj e) {
            throw e;
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            throw new bj("未知的错误");
        }
    }
}
