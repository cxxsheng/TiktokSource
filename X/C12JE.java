package X;

import O.O;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.reflect.Reflect;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.socialbase.downloader.downloader.ITTNetHandler;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.exception.DownloadTTNetException;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.network.IDownloadHttpService;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Observable;
import java.util.Observer;
import org.json.JSONObject;

/* renamed from: X.12JE, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12JE implements ITTNetHandler, Observer {
    public static volatile boolean b;
    public static volatile boolean c;
    public static volatile C12JA d;
    public static volatile Class<?> e;
    public final C12JD a;

    @Override // com.ss.android.socialbase.downloader.downloader.ITTNetHandler
    public final boolean isTTNetEnable() {
        return b;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.ITTNetHandler
    public final void enableTTNetLogger() {
        if (c) {
            return;
        }
        c = true;
        C20341414bp.LIZ().addObserver(this);
    }

    static {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ttnet.TTNetInit");
            b = true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.ttn.TTNetHandlerImpl", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            Logger.globalError("TTNetHandlerImpl", "Init", O.C("Fail to get TTNetInit with: ", th.toString()));
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.ITTNetHandler
    public final IDownloadHttpService getTTNetDownloadHttpService() {
        if (!b) {
            return null;
        }
        if (d == null) {
            synchronized (C12JE.class) {
                if (d == null) {
                    d = new C12JA(this.a);
                }
            }
        }
        return d;
    }

    public C12JE(C12JD c12jd) {
        this.a = c12jd;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.ITTNetHandler
    public final int getResponseCode(Throwable th) {
        if (b && th != null && LIZ(th) <= 0) {
            return LIZ(th.getCause());
        }
        return -1;
    }

    public static int LIZ(Throwable th) {
        int errorCode;
        if (th == null) {
            return -1;
        }
        if (th instanceof HttpResponseException) {
            return ((HttpResponseException) th).getStatusCode();
        }
        if (!(th instanceof DownloadTTNetException) || (errorCode = ((BaseException) th).getErrorCode()) >= 4000 || errorCode <= 3000) {
            return -1;
        }
        return errorCode - 3000;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.ITTNetHandler
    public final void stopThrottle(String[] strArr) {
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hosts:");
            sb.append(strArr);
            Logger.globalDebug("TTNetHandlerImpl", "stopThrottle", StringBuilderCache.release(sb));
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ttnet.throttle.TTNetThrottle").getMethod("stop", String[].class, Integer.TYPE), null, new Object[]{strArr, 2});
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.ttn.TTNetHandlerImpl", "stopThrottle", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Error:");
            sb2.append(th);
            Logger.globalError("TTNetHandlerImpl", "stopThrottle", StringBuilderCache.release(sb2));
        }
    }

    @Override // java.util.Observer
    public final void update(Observable observable, Object obj) {
        if (observable != null && (observable instanceof C20341414bp) && obj != null && (obj instanceof HashMap)) {
            try {
                String str = (String) ((HashMap) obj).get("request_log");
                if (Logger.debug()) {
                    Logger.globalDebug("TTNetHandlerImpl", "update", O.C("RequestLog:", str));
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.ttn.TTNetHandlerImpl", "u", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.ITTNetHandler
    public final void startThrottle(String[] strArr, long j) {
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hosts:");
            sb.append(strArr);
            sb.append(" bytesPerSec:");
            sb.append(j);
            Logger.globalDebug("TTNetHandlerImpl", "startThrottle", StringBuilderCache.release(sb));
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ttnet.throttle.TTNetThrottle").getMethod("start", String[].class, Integer.TYPE, Long.TYPE), null, new Object[]{strArr, 2, Long.valueOf(j)});
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.ttn.TTNetHandlerImpl", "startThrottle", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Error:");
            sb2.append(th);
            Logger.globalError("TTNetHandlerImpl", "startThrottle", StringBuilderCache.release(sb2));
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.ITTNetHandler
    public final DownloadTTNetException translateTTNetException(Throwable th, String str) {
        int i;
        int iIntValue;
        if (b && th != null) {
            if (th instanceof DownloadTTNetException) {
                DownloadTTNetException downloadTTNetException = (DownloadTTNetException) th;
                if (!TextUtils.isEmpty(str)) {
                    downloadTTNetException.setRequestLog(str);
                }
                return downloadTTNetException;
            }
            if (th instanceof HttpResponseException) {
                HttpResponseException httpResponseException = (HttpResponseException) th;
                if (httpResponseException.getStatusCode() > 0) {
                    DownloadTTNetException downloadTTNetException2 = new DownloadTTNetException(httpResponseException.getStatusCode() + 3000, th);
                    downloadTTNetException2.setRequestLog(str);
                    return downloadTTNetException2;
                }
                DownloadTTNetException downloadTTNetException3 = new DownloadTTNetException(1082, th);
                downloadTTNetException3.setRequestLog(str);
                return downloadTTNetException3;
            }
            if (!TTNetInit.getTTNetDepend().isCronetPluginInstalled()) {
                Logger.globalDebug("TTNetHandlerImpl", "translateTTNetException", "Cronet plugin is not installed");
                return null;
            }
            if (e == null) {
                try {
                    e = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ttnet.org.chromium.net.impl.NetworkExceptionImpl");
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.soc26.ttn.TTNetHandlerImpl", "translateTTNetException", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                    if (Logger.debug()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Fail to get Cronet Class ");
                        sb.append(th2.toString());
                        Logger.globalDebug("TTNetHandlerImpl", "translateTTNetException", StringBuilderCache.release(sb));
                    }
                }
            }
            try {
                if (e != null && e.isInstance(th) && (iIntValue = ((Integer) Reflect.on(th).call("getCronetInternalErrorCode").get()).intValue()) < 0) {
                    DownloadTTNetException downloadTTNetException4 = new DownloadTTNetException(Math.abs(iIntValue) + Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, th);
                    downloadTTNetException4.setRequestLog(str);
                    return downloadTTNetException4;
                }
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.s.a.soc26.ttn.TTNetHandlerImpl", "translateTTNetException", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th3);
                if (Logger.debug()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Fail to call NetworkExceptionImpl function ");
                    sb2.append(th3.toString());
                    Logger.globalDebug("TTNetHandlerImpl", "translateTTNetException", StringBuilderCache.release(sb2));
                }
            }
            if (th instanceof CronetIOException) {
                try {
                    String requestLog = ((CronetIOException) th).getRequestLog();
                    if (!TextUtils.isEmpty(requestLog)) {
                        JSONObject jSONObject = new JSONObject(requestLog);
                        JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "base");
                        if (jSONObject2.has("net_error")) {
                            DownloadTTNetException downloadTTNetException5 = new DownloadTTNetException(Math.abs(JSONObjectProtectorUtils.getInt(jSONObject2, "net_error")) + Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, th);
                            downloadTTNetException5.setRequestLog(requestLog);
                            return downloadTTNetException5;
                        }
                        JSONObject jSONObject3 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "response");
                        if (jSONObject3.has("code") && (i = JSONObjectProtectorUtils.getInt(jSONObject3, "code")) > 0) {
                            DownloadTTNetException downloadTTNetException6 = new DownloadTTNetException(i + 3000, th);
                            downloadTTNetException6.setRequestLog(requestLog);
                            return downloadTTNetException6;
                        }
                    }
                } catch (Throwable th4) {
                    CatcherTrace.reportThrowable(th4, "c.s.a.soc26.ttn.TTNetHandlerImpl", "translateTTNetException", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th4);
                }
                DownloadTTNetException downloadTTNetException7 = new DownloadTTNetException(1078, th);
                downloadTTNetException7.setRequestLog(str);
                return downloadTTNetException7;
            }
        }
        return null;
    }
}
