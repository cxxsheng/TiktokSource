package cn.com.chinatelecom.account.api.d;

import android.content.Context;
import android.text.TextUtils;
import cn.com.chinatelecom.account.api.e.j;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.helios.mark.proxy.DeviceInfoProxy;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.net.InetAddress;

/* loaded from: classes49.dex */
public class c {
    public static final String a = "c";
    public static String b = null;
    public static long c = 0;
    public static long d = 1800000;

    public static synchronized String a() {
        if (System.currentTimeMillis() >= c || !cn.com.chinatelecom.account.api.e.d.a(b)) {
            return null;
        }
        return b;
    }

    public static void a(final Context context) {
        if (b == null && cn.com.chinatelecom.account.api.e.g.a() == null) {
            new cn.com.chinatelecom.account.api.c.d().a(new cn.com.chinatelecom.account.api.c.e() { // from class: cn.com.chinatelecom.account.api.d.c.1
                public CallbackRunnable _d_p;

                @Override // cn.com.chinatelecom.account.api.c.e
                public void a() {
                    cn.com.chinatelecom.account.api.e.e eVarA;
                    String strA;
                    try {
                        String strA2 = cn.com.chinatelecom.account.api.e.d.a();
                        String strA3 = cn.com.chinatelecom.account.api.e.d.a(context);
                        cn.com.chinatelecom.account.api.e.e eVarA2 = cn.com.chinatelecom.account.api.e.f.a(strA2);
                        eVarA2.a(strA3);
                        eVarA2.c("dns");
                        eVarA2.b(cn.com.chinatelecom.account.api.e.g.f(context));
                        String strA4 = cn.com.chinatelecom.account.api.a.d.a(cn.com.chinatelecom.account.api.e.b.f);
                        String strB = c.b(strA4, strA2, 0);
                        if (TextUtils.isEmpty(strB)) {
                            strB = c.b(strA4, strA2, 1);
                        }
                        synchronized (c.class) {
                            if (TextUtils.isEmpty(strB)) {
                                eVarA = cn.com.chinatelecom.account.api.e.f.a(strA2);
                                eVarA.a(80011);
                                strA = cn.com.chinatelecom.account.api.a.d.a(j.q);
                            } else {
                                String unused = c.b = strB;
                                long unused2 = c.c = System.currentTimeMillis() + c.d;
                                eVarA = cn.com.chinatelecom.account.api.e.f.a(strA2);
                                eVarA.a(0);
                                strA = "success";
                            }
                            eVarA.e(strA);
                        }
                        cn.com.chinatelecom.account.api.e.f.b(strA2);
                    } catch (Throwable th) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                }
            });
        }
    }

    public static String b(String str, String str2, int i) {
        StringBuilder sb;
        String str3;
        try {
            cn.com.chinatelecom.account.api.e.f.a(str2).b(i);
            return DeviceInfoProxy.getHostAddress(InetAddress.getByName(str), TokenCert.with("bpea-auto_create_cn_com_chinatelecom_account_api_d_c_b_java_net_InetAddress_getHostAddress"));
        } catch (Exception e) {
            if (i == 0) {
                sb = StringBuilderCache.get();
                str3 = "first exception: ";
            } else {
                sb = StringBuilderCache.get();
                str3 = "retry exception: ";
            }
            sb.append(str3);
            sb.append(e.getMessage());
            cn.com.chinatelecom.account.api.e.f.a(str2).g(StringBuilderCache.release(sb));
            return null;
        }
    }
}
