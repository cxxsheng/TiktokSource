package com.amap.api.mapcore2d;

import com.GlobalProxyLancet;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;

/* loaded from: classes41.dex */
public class er {
    public static int a = 0;
    public static String b = "";
    public static er c;

    public interface a {
        URLConnection a(Proxy proxy, URL url);
    }

    public static er a() {
        if (c == null) {
            c = new er();
        }
        return c;
    }

    public byte[] a(ew ewVar) throws cp {
        try {
            ey eyVarA = a(ewVar, true);
            if (eyVarA != null) {
                return eyVarA.a;
            }
            return null;
        } catch (cp e) {
            throw e;
        }
    }

    public byte[] b(ew ewVar) throws cp {
        try {
            ey eyVarA = a(ewVar, false);
            if (eyVarA != null) {
                return eyVarA.a;
            }
            return null;
        } catch (cp e) {
            throw e;
        } catch (Throwable th) {
            dl.a(th, "bm", "msp");
            throw new cp("未知的错误");
        }
    }

    public void c(ew ewVar) throws cp {
        if (ewVar != null) {
            if (ewVar.h() != null && !"".equals(ewVar.h())) {
                return;
            } else {
                throw new cp("request url is empty");
            }
        }
        throw new cp("requeust is null");
    }

    public ey a(ew ewVar, boolean z) throws cp {
        try {
            c(ewVar);
            Proxy proxy = ewVar.e;
            if (proxy == null) {
                proxy = null;
            }
            return new eu(ewVar.c, ewVar.d, proxy, z).a(ewVar.l(), ewVar.n(), ewVar.m(), ewVar.f(), ewVar.p(), ewVar.o());
        } catch (cp e) {
            throw e;
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            throw new cp("未知的错误");
        }
    }
}
