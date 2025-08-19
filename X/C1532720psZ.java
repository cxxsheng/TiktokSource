package X;

import android.util.AndroidRuntimeException;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.ReportInfo;
import com.bytedance.ies.bullet.service.base.api.IServiceToken;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.utils.UGLogger;
import com.lynx.tasm.base.AbsLogDelegate;
import com.lynx.tasm.base.LogSource;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0psZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1532720psZ extends AbsLogDelegate {
    public static long LIZJ;
    public final IServiceToken LIZ;
    public final IMonitorReportService LIZIZ;

    @Override // com.lynx.tasm.base.AbsLogDelegate, com.lynx.tasm.base.ILogDelegate
    public final int getMinimumLoggingLevel() {
        return 2;
    }

    @Override // com.lynx.tasm.base.AbsLogDelegate, com.lynx.tasm.base.ILogDelegate
    public final void log(int i, String str, String str2) {
    }

    @Override // com.lynx.tasm.base.AbsLogDelegate, com.lynx.tasm.base.ILogDelegate
    public final int type() {
        return 1;
    }

    public C1532720psZ(IServiceToken serviceToken) {
        Intrinsics.checkNotNullParameter(serviceToken, "serviceToken");
        this.LIZ = serviceToken;
        this.LIZIZ = (IMonitorReportService) serviceToken.getService(IMonitorReportService.class);
        try {
            UGLogger.INSTANCE.getClass();
            LIZJ = UGLogger.LIZ.getALogSimpleWriteFuncAddr();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.ly.ini.lyn67", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(new AndroidRuntimeException("Just warning log, No ALog dependency found"));
        }
    }

    @Override // com.lynx.tasm.base.AbsLogDelegate, com.lynx.tasm.base.ILogDelegate
    public final void d(String str, String str2) {
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(str2);
        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.D, "Lynx");
    }

    @Override // com.lynx.tasm.base.AbsLogDelegate, com.lynx.tasm.base.ILogDelegate
    public final void e(String str, String str2) {
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(str2);
        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.E, "Lynx");
    }

    @Override // com.lynx.tasm.base.AbsLogDelegate, com.lynx.tasm.base.ILogDelegate
    public final void i(String str, String str2) {
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(str2);
        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "Lynx");
    }

    @Override // com.lynx.tasm.base.AbsLogDelegate, com.lynx.tasm.base.ILogDelegate
    public final boolean isLoggable(LogSource source, int i) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (source != LogSource.JAVA || i < this.mMinimumLoggingLevel) {
            if (source == LogSource.Native && i == 8) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // com.lynx.tasm.base.AbsLogDelegate, com.lynx.tasm.base.ILogDelegate
    public final void k(String str, String str2) throws JSONException {
        IMonitorReportService iMonitorReportService = this.LIZIZ;
        if (iMonitorReportService != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("message", str2);
            iMonitorReportService.report(new ReportInfo("LynxLog", null, null, jSONObject, null, Boolean.FALSE, null, null));
        }
    }

    @Override // com.lynx.tasm.base.AbsLogDelegate, com.lynx.tasm.base.ILogDelegate
    public final void v(String str, String str2) {
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(str2);
        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.V, "Lynx");
    }

    @Override // com.lynx.tasm.base.AbsLogDelegate, com.lynx.tasm.base.ILogDelegate
    public final void w(String str, String str2) {
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(str2);
        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.W, "Lynx");
    }
}
