package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.toutiao.proxyserver.Proxy;

/* renamed from: X.13UW, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13UW implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    @Override // java.lang.Runnable
    public final void run() {
        if (Proxy.LJFF != null) {
            try {
                InterfaceC20059713Ua interfaceC20059713Ua = Proxy.LJFF;
                String str = this.a;
                int i = this.b;
                long j = this.c;
                long j2 = this.d;
                TransmitHandler transmitHandler = C20146313lS.LIZ;
                C13UV c13uv = new C13UV();
                c13uv.LIZ = str;
                c13uv.LIZIZ = i;
                c13uv.LIZJ = (int) j;
                c13uv.LIZLLL = j2;
                ((C13UT) interfaceC20059713Ua).LIZJ(c13uv);
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public C13UW(String str, String str2, int i, long j, long j2) {
        this.a = str;
        this.b = i;
        this.c = j;
        this.d = j2;
    }
}
