package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.frameworks.baselib.network.http.NetworkParams;
import com.bytedance.frameworks.baselib.network.http.ok3.impl.SsOkHttp3Client;
import com.bytedance.frameworks.baselib.network.queryfilter.QueryFilterEngine;
import com.bytedance.frameworks.core.encrypt.RequestEncryptUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.TTNetInit;
import com.bytedance.ttnet.config.AppConfig;
import com.bytedance.ttnet.retrofit.SsInterceptor;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1A4c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C2177591A4c implements InterfaceC1280520jJn, RequestEncryptUtils.IEncryptConfig, C1A4R, InterfaceC2177731A4q, InterfaceC2177721A4p {
    public static volatile C2177591A4c g;
    public String a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;

    public C2177591A4c() {
        LIZ();
    }

    @Override // com.bytedance.frameworks.core.encrypt.RequestEncryptUtils.IEncryptConfig
    public final boolean isSsQueriesHeaderOpen() {
        if (this.c > 0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.frameworks.core.encrypt.RequestEncryptUtils.IEncryptConfig
    public final boolean isSsQueriesOpen() {
        if (this.b > 0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.frameworks.core.encrypt.RequestEncryptUtils.IEncryptConfig
    public final boolean isSsQueriesPlaintextOpen() {
        if (this.d > 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2177731A4q
    public final boolean LIZIZ() {
        if (AppConfig.f8121J || this.e <= 0) {
            return false;
        }
        return true;
    }

    public static C2177591A4c LJI() {
        if (g == null) {
            synchronized (C2177591A4c.class) {
                if (g == null) {
                    g = new C2177591A4c();
                }
            }
        }
        return g;
    }

    @Override // X.InterfaceC2177721A4p
    public final boolean isCronetBootFailureExpected() {
        if (TTNetInit.getTTNetDepend().getProviderInt(TTNetInit.getTTNetDepend().getContext(), "chromium_boot_failures", 0) > 5) {
            return false;
        }
        return true;
    }

    @Override // X.C1A4R
    public final boolean LJ() {
        if (AppConfig.f8121J) {
            SsOkHttp3Client.LIZIZ = 0;
            return false;
        }
        if (AppConfig.L) {
            SsOkHttp3Client.LIZIZ = 8;
            return false;
        }
        if (this.f > 5) {
            SsOkHttp3Client.LIZIZ = 3;
            return false;
        }
        if (!TTNetInit.getTTNetDepend().isCronetPluginInstalled()) {
            SsOkHttp3Client.LIZIZ = 6;
            return false;
        }
        return true;
    }

    public final void LIZ() {
        boolean z;
        boolean z2;
        try {
            TTNetInit.getTTNetDepend();
            this.a = TTNetInit.getTTNetDepend().getProviderString(TTNetInit.getTTNetDepend().getContext(), "share_cookie_host_list", "");
            TTNetInit.getTTNetDepend().onShareCookieConfigUpdated(this.a);
            boolean z3 = false;
            this.b = TTNetInit.getTTNetDepend().getProviderInt(TTNetInit.getTTNetDepend().getContext(), "add_ss_queries_open", 0);
            int providerInt = TTNetInit.getTTNetDepend().getProviderInt(TTNetInit.getTTNetDepend().getContext(), "add_ss_queries_header_open", 0);
            this.c = providerInt;
            if (this.b > 0 || providerInt > 0) {
                SsInterceptor.EnableEncryptQuery(true);
            }
            this.d = TTNetInit.getTTNetDepend().getProviderInt(TTNetInit.getTTNetDepend().getContext(), "add_ss_queries_plaintext_open", 1);
            this.e = TTNetInit.getTTNetDepend().getProviderInt(TTNetInit.getTTNetDepend().getContext(), "http_dns_enabled", 0);
            this.f = TTNetInit.getTTNetDepend().getProviderInt(TTNetInit.getTTNetDepend().getContext(), "chromium_boot_failures", 0);
            int providerInt2 = TTNetInit.getTTNetDepend().getProviderInt(TTNetInit.getTTNetDepend().getContext(), "query_filter_enabled", Integer.MIN_VALUE);
            String providerString = TTNetInit.getTTNetDepend().getProviderString(TTNetInit.getTTNetDepend().getContext(), "query_filter_actions", "");
            QueryFilterEngine.inst().parseL0ParamsString(TTNetInit.getTTNetDepend().getProviderString(TTNetInit.getTTNetDepend().getContext(), "L0_params", ""));
            if (providerInt2 != Integer.MIN_VALUE) {
                QueryFilterEngine queryFilterEngineInst = QueryFilterEngine.inst();
                if (providerInt2 > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                queryFilterEngineInst.enableQueryFilterEngine(z2);
                QueryFilterEngine.inst().onNetConfigChanged(providerString);
            }
            if (TTNetInit.getTTNetDepend().getProviderInt(TTNetInit.getTTNetDepend().getContext(), "private_protocol_enabled", 1) >= 1) {
                z = true;
            } else {
                z = false;
            }
            NetworkParams.setPrivateProtocolEnabled(z);
            if (TTNetInit.getTTNetDepend().getProviderInt(TTNetInit.getTTNetDepend().getContext(), "disable_rotating_host_path_retry", -1) >= 1) {
                z3 = true;
            }
            NetworkParams.setDisableRotationHostRetryByTnc(z3);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ttn.con1.SyncMultiProcessConfig", "SyncMainProcessConfig", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC1280520jJn
    public final List<String> LIZJ(String str) {
        String[] strArrSplit;
        ArrayList arrayList = new ArrayList();
        if (!StringUtils.isEmpty(this.a)) {
            try {
                strArrSplit = this.a.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ttn.con1.SyncMultiProcessConfig", "getShareCookieHostList", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            strArrSplit = null;
        }
        if (strArrSplit != null) {
            for (String str2 : strArrSplit) {
                if (!StringUtils.isEmpty(str2)) {
                    arrayList.add(str2);
                }
            }
        }
        String shareCookieMainDomain = TTNetInit.getTTNetDepend().getShareCookieMainDomain();
        if (!StringUtils.isEmpty(shareCookieMainDomain) && !LJFF(shareCookieMainDomain, arrayList)) {
            arrayList.add(shareCookieMainDomain);
        }
        if (!LJFF(str, arrayList)) {
            return null;
        }
        return arrayList;
    }

    public static boolean LJFF(String str, List list) {
        if (!StringUtils.isEmpty(str) && !Lists.isEmpty(list)) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                if (str.endsWith((String) it.next())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0065 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0066  */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.List<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r6v4 */
    @Override // X.InterfaceC1280520jJn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<java.lang.String> LIZLLL(android.webkit.CookieManager r13, X.C1280570jJs r14, java.net.URI r15) {
        /*
            r12 = this;
            java.lang.String r5 = "1"
            java.lang.String r4 = "getShareCookie"
            java.lang.String r3 = "c.b.ttn.con1.SyncMultiProcessConfig"
            r6 = 0
            if (r15 == 0) goto Ld
            if (r13 != 0) goto Le
            if (r14 != 0) goto Le
        Ld:
            return r6
        Le:
            java.lang.String r10 = r15.getHost()     // Catch: java.lang.Exception -> L13
            goto L1a
        L13:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r4, r0, r5)
            r10 = r6
        L1a:
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.lang.String r0 = r12.a
            boolean r0 = com.bytedance.common.utility.StringUtils.isEmpty(r0)
            java.lang.String r2 = "java/lang/Throwable"
            if (r0 != 0) goto L36
            java.lang.String r1 = r12.a     // Catch: java.lang.Throwable -> L32
            java.lang.String r0 = ","
            java.lang.String[] r11 = r1.split(r0)     // Catch: java.lang.Throwable -> L32
            goto L37
        L32:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r2, r5)
        L36:
            r11 = r6
        L37:
            if (r11 == 0) goto L4b
            int r8 = r11.length
            r7 = 0
        L3b:
            if (r7 >= r8) goto L4b
            r1 = r11[r7]
            boolean r0 = com.bytedance.common.utility.StringUtils.isEmpty(r1)
            if (r0 != 0) goto L48
            r9.add(r1)
        L48:
            int r7 = r7 + 1
            goto L3b
        L4b:
            boolean r0 = com.bytedance.common.utility.StringUtils.isEmpty(r10)
            if (r0 != 0) goto Ld
            boolean r0 = LJFF(r10, r9)
            if (r0 == 0) goto Ld
            com.bytedance.ttnet.ITTNetDepend r0 = com.bytedance.ttnet.TTNetInit.getTTNetDepend()
            java.lang.String r0 = r0.getShareCookieMainDomain()
            boolean r0 = com.bytedance.common.utility.StringUtils.isEmpty(r0)
            if (r0 == 0) goto L66
            return r6
        L66:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            if (r13 == 0) goto L82
            com.bytedance.ttnet.ITTNetDepend r0 = com.bytedance.ttnet.TTNetInit.getTTNetDepend()
            java.lang.String r0 = r0.getShareCookieMainDomain()
            java.lang.String r1 = r13.getCookie(r0)
            boolean r0 = com.bytedance.common.utility.StringUtils.isEmpty(r1)
            if (r0 != 0) goto L82
            r6.add(r1)
        L82:
            boolean r0 = com.bytedance.common.utility.Lists.isEmpty(r6)
            if (r0 == 0) goto Ld
            if (r14 == 0) goto Ld
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lc7
            r0.<init>()     // Catch: java.lang.Throwable -> Lc7
            java.lang.String r7 = r15.getScheme()     // Catch: java.lang.Throwable -> Lc7
            java.lang.String r1 = "://"
            com.bytedance.ttnet.ITTNetDepend r0 = com.bytedance.ttnet.TTNetInit.getTTNetDepend()     // Catch: java.lang.Throwable -> Lc7
            java.lang.String r0 = r0.getShareCookieMainDomain()     // Catch: java.lang.Throwable -> Lc7
            java.lang.String r0 = O.O.C(r7, r1, r0)     // Catch: java.lang.Throwable -> Lc7
            java.net.URI r1 = java.net.URI.create(r0)     // Catch: java.lang.Throwable -> Lc7
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap     // Catch: java.lang.Throwable -> Lc7
            r0.<init>()     // Catch: java.lang.Throwable -> Lc7
            java.util.Map r1 = r14.get(r1, r0)     // Catch: java.lang.Throwable -> Lc7
            if (r1 == 0) goto Ld
            boolean r0 = r1.isEmpty()     // Catch: java.lang.Throwable -> Lc7
            if (r0 != 0) goto Ld
            java.lang.String r0 = "Cookie"
            java.lang.Object r1 = r1.get(r0)     // Catch: java.lang.Throwable -> Lc7
            java.util.List r1 = (java.util.List) r1     // Catch: java.lang.Throwable -> Lc7
            if (r1 == 0) goto Lc6
            java.lang.String r0 = "x-tt-cookie-backup-source=1"
            r1.add(r0)     // Catch: java.lang.Throwable -> Lc9
            return r1
        Lc6:
            return r1
        Lc7:
            r0 = move-exception
            goto Lcb
        Lc9:
            r0 = move-exception
            r6 = r1
        Lcb:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r2, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2177591A4c.LIZLLL(android.webkit.CookieManager, X.0jJs, java.net.URI):java.util.List");
    }
}
