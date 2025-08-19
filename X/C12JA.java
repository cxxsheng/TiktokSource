package X;

import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.IMetricsCollect;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.socialbase.downloader.exception.DownloadTTNetException;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.HttpHeader;
import com.ss.android.socialbase.downloader.network.IDownloadHttpConnection;
import com.ss.android.socialbase.downloader.network.IDownloadHttpService;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;

/* renamed from: X.12JA, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12JA implements IDownloadHttpService {
    public final C12JD LIZ;

    public C12JA(C12JD c12jd) {
        this.LIZ = c12jd;
    }

    public static void LJI(Call call) {
        if (call != null) {
            try {
                if (!call.isCanceled()) {
                    call.cancel();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.ttn.ttn14", "releaseCall", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    public static void LIZ(C12JC c12jc, Exception exc) {
        if (exc != null) {
            int i = c12jc.LJIIIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Exception:");
            sb.append(exc.toString());
            Logger.taskError("TTNetDownloadHttpService", i, "afterDownload", StringBuilderCache.release(sb));
            if (TTNetInit.getTTNetDepend().isCronetPluginInstalled() && (exc instanceof CronetIOException)) {
                String requestLog = ((CronetIOException) exc).getRequestLog();
                if (!TextUtils.isEmpty(requestLog)) {
                    c12jc.LIZLLL = requestLog;
                    return;
                }
            }
        }
        if (c12jc.LIZIZ == null) {
            Logger.taskError("TTNetDownloadHttpService", c12jc.LJIIIZ, "afterDownload", "DownloadCall is null");
            return;
        }
        SsResponse ssResponse = c12jc.LIZJ;
        if (ssResponse != null && ssResponse.raw() != null) {
            try {
                Call call = c12jc.LIZIZ;
                if (call instanceof IMetricsCollect) {
                    ((IMetricsCollect) call).doCollect();
                    Object extraInfo = c12jc.LIZJ.raw().getExtraInfo();
                    if (extraInfo instanceof BaseHttpRequestInfo) {
                        String str = ((BaseHttpRequestInfo) extraInfo).requestLog;
                        if (!TextUtils.isEmpty(str)) {
                            c12jc.LIZLLL = str;
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.ttn.ttn14", "afterDownload", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                int i2 = c12jc.LJIIIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Exception2:");
                sb2.append(th.toString());
                Logger.taskError("TTNetDownloadHttpService", i2, "afterDownload", StringBuilderCache.release(sb2));
                return;
            }
        }
        Logger.taskError("TTNetDownloadHttpService", c12jc.LJIIIZ, "afterDownload", "Response or raw response is null");
    }

    public static void LJFF(C12JC c12jc, String str) throws DownloadTTNetException {
        try {
            c12jc.LIZIZ.cancel();
            if (c12jc.LJI) {
                c12jc.LJIIIIZZ = str;
                return;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Pair<String, String> url = UrlUtils.parseUrl(str, linkedHashMap);
            StringBuilder sb = new StringBuilder();
            if (c12jc.LJFF) {
                sb.append((String) url.second);
            }
            String[] strArr = c12jc.LJII;
            if (strArr != null) {
                boolean z = true;
                for (String str2 : strArr) {
                    String str3 = (String) linkedHashMap.get(str2);
                    if (str3 != null) {
                        if (z) {
                            if (c12jc.LJFF) {
                                sb.append("?");
                            }
                            z = false;
                        } else {
                            sb.append("&");
                        }
                        sb.append(str2);
                        sb.append("=");
                        sb.append(str3);
                    }
                }
            }
            c12jc.LJIIIIZZ = sb.toString();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.ttn.ttn14", "handleRedirect", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("handleRedirect Error:");
            sb2.append(th.toString());
            throw new DownloadTTNetException(1086, StringBuilderCache.release(sb2));
        }
    }

    public static void LIZIZ(C12JC c12jc, String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        URL url = new URL(str);
        c12jc.LJIIJ = new URL(url.getProtocol(), str2, url.getFile()).toString();
        if (Logger.debug()) {
            int i = c12jc.LJIIIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Host: ");
            sb.append(str2);
            Logger.taskDebug("TTNetDownloadHttpService", i, "changeHost", StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.socialbase.downloader.network.IDownloadHttpService
    public final IDownloadHttpConnection downloadWithConnection(int i, String str, List<HttpHeader> list) throws IOException {
        C12JC c12jc = new C12JC();
        try {
            return LJ(str, list, c12jc);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.ttn.ttn14", "downloadWithConnectionImpl", "java/lang/Exception", ProfileManager.VERSION);
            LJI(c12jc.LIZIZ);
            LIZ(c12jc, e);
            DownloadTTNetException downloadTTNetExceptionTranslateTTNetException = this.LIZ.translateTTNetException(e, c12jc.LIZLLL);
            if (downloadTTNetExceptionTranslateTTNetException == null) {
                downloadTTNetExceptionTranslateTTNetException = new DownloadTTNetException(1079, e);
                downloadTTNetExceptionTranslateTTNetException.setRequestLog(c12jc.LIZLLL);
            }
            if (!TextUtils.isEmpty(c12jc.LIZ.remoteIp)) {
                downloadTTNetExceptionTranslateTTNetException.setRemoteIp(c12jc.LIZ.remoteIp);
            }
            downloadTTNetExceptionTranslateTTNetException.parseRemoteIp();
            throw new IOException(downloadTTNetExceptionTranslateTTNetException);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(5:116|(3:120|143|(1:300)(2:149|(2:151|(5:237|153|(1:155)|156|(3:158|306|304)(3:303|195|196))(3:302|200|201))(3:301|202|203)))|241|131|(1:295)(3:135|305|304)) */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x036a, code lost:
    
        throw new com.ss.android.socialbase.downloader.exception.DownloadTTNetException(1086, "handleRedirect Error: redirect location empty");
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0375, code lost:
    
        r2 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x050b, code lost:
    
        r0 = r24.LIZ.status;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x050f, code lost:
    
        if (r0 <= 0) goto L210;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x0511, code lost:
    
        if (r0 < 200) goto L208;
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x0513, code lost:
    
        if (r0 < 300) goto L210;
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x0524, code lost:
    
        throw new com.ss.android.socialbase.downloader.exception.DownloadTTNetException(r24.LIZ.status + 3000, r2.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x0525, code lost:
    
        throw r2;
     */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01f2 A[Catch: all -> 0x0212, TryCatch #10 {all -> 0x0212, blocks: (B:70:0x01d3, B:76:0x01ea, B:78:0x01f2, B:79:0x0200), top: B:233:0x01d3 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x020b  */
    /* JADX WARN: Type inference failed for: r1v9, types: [X.12Ke] */
    /* JADX WARN: Type inference failed for: r9v1, types: [X.12JB] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C12JB LJ(java.lang.String r22, java.util.List r23, final X.C12JC r24) throws com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException, com.ss.android.socialbase.downloader.exception.DownloadTTNetException {
        /*
            Method dump skipped, instructions count: 1340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C12JA.LJ(java.lang.String, java.util.List, X.12JC):X.12JB");
    }

    public static void LIZJ(C12JC c12jc, String str, String str2, List list) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        URL url = new URL(str);
        c12jc.LJIIJ = new URL(url.getProtocol(), str2, url.getFile()).toString();
        if (Logger.debug()) {
            int i = c12jc.LJIIIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Host: ");
            sb.append(str2);
            Logger.taskDebug("TTNetDownloadHttpService", i, "changeHostAndIp", StringBuilderCache.release(sb));
        }
        ((ArrayList) list).add(new Header("Host", url.getHost()));
    }

    public static void LIZLLL(C12JC c12jc, String str, String str2, List list) {
        List<String> list2;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        String[] strArrSplit = str2.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
        if (strArrSplit != null && strArrSplit.length > 0) {
            URL url = new URL(str);
            String host = url.getHost();
            if (TextUtils.isEmpty(host)) {
                if (Logger.debug()) {
                    int i = c12jc.LJIIIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Host Error:");
                    sb.append(host);
                    Logger.taskDebug("TTNetDownloadHttpService", i, "changeIP", StringBuilderCache.release(sb));
                    return;
                }
                return;
            }
            C437100GyH c437100GyHTTDnsResolve = TTNetInit.TTDnsResolve(host, -1);
            if (c437100GyHTTDnsResolve != null && (list2 = c437100GyHTTDnsResolve.LIZIZ) != null && !list2.isEmpty()) {
                HashSet hashSet = new HashSet();
                for (String str3 : strArrSplit) {
                    hashSet.add(str3);
                }
                Collections.shuffle(c437100GyHTTDnsResolve.LIZIZ);
                if (Logger.debug()) {
                    int i2 = c12jc.LJIIIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Dns Result: ");
                    sb2.append(c437100GyHTTDnsResolve.LIZIZ.toString());
                    Logger.taskDebug("TTNetDownloadHttpService", i2, "changeIP", StringBuilderCache.release(sb2));
                }
                for (String str4 : c437100GyHTTDnsResolve.LIZIZ) {
                    if (!hashSet.contains(str4)) {
                        c12jc.LJIIJ = new URL(url.getProtocol(), str4, url.getFile()).toString();
                        ((ArrayList) list).add(new Header("Host", host));
                        if (Logger.debug()) {
                            int i3 = c12jc.LJIIIZ;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("Set Host: ");
                            sb3.append(host);
                            sb3.append(" Ip:");
                            sb3.append(str4);
                            Logger.taskDebug("TTNetDownloadHttpService", i3, "changeIP", StringBuilderCache.release(sb3));
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            if (Logger.debug()) {
                int i4 = c12jc.LJIIIZ;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("TTDnsResolve Error:");
                sb4.append(c437100GyHTTDnsResolve);
                Logger.taskDebug("TTNetDownloadHttpService", i4, "changeIP", StringBuilderCache.release(sb4));
                return;
            }
            return;
        }
        if (Logger.debug()) {
            int i5 = c12jc.LJIIIZ;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("Ips Error:");
            sb5.append(strArrSplit);
            Logger.taskDebug("TTNetDownloadHttpService", i5, "changeIP", StringBuilderCache.release(sb5));
        }
    }
}
