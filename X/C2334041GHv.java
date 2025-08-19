package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.ies.android.loki_base.LokiLogger;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.CacheControl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.ResponseBody;

/* renamed from: X.1GHv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2334041GHv extends AbstractC1574610qy8 {
    @Override // X.AbstractC1574610qy8
    public final boolean LIZ() {
        boolean z;
        String str;
        C1574520qxz c1574520qxz = this.LIZ;
        if (c1574520qxz != null && (str = c1574520qxz.LIZIZ) != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [byte[], java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v2, types: [byte[]] */
    @Override // X.AbstractC1574610qy8
    public final byte[] LIZIZ() {
        String str;
        Context applicationContext;
        C1574880qyZ c1574880qyZLIZ = C12ZD.LIZLLL.LIZ();
        ?? Bytes = 0;
        String str2 = null;
        if (c1574880qyZLIZ != null && c1574880qyZLIZ.LIZJ()) {
            C1574520qxz c1574520qxz = this.LIZ;
            if (c1574520qxz != null) {
                str2 = c1574520qxz.LIZIZ;
            }
            return C1571760qtX.LIZ(str2);
        }
        C1574520qxz c1574520qxz2 = this.LIZ;
        if (c1574520qxz2 != null) {
            str = c1574520qxz2.LIZIZ;
        } else {
            str = null;
        }
        if (str == null) {
            return null;
        }
        OkHttpClient okHttpClientCom_bytedance_oscar_channel_OscarOkhttpLancet_build = GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(new OkHttpClient.Builder());
        try {
            Request.Builder builder = new Request.Builder();
            builder.get();
            builder.url(str);
            builder.cacheControl(CacheControl.FORCE_NETWORK);
            Request requestBuild = builder.build();
            Intrinsics.checkNotNullExpressionValue(requestBuild, "Request.Builder()\n      …\n                .build()");
            ResponseBody responseBodyBody = okHttpClientCom_bytedance_oscar_channel_OscarOkhttpLancet_build.newCall(requestBuild).execute().body();
            if (responseBodyBody == null) {
                return null;
            }
            Bytes = responseBodyBody.bytes();
            return Bytes;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.a.loki_lynx.co.dy.TemplateDataFetcher", "fet", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl == null) {
                return Bytes;
            }
            IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
            if (iHostContextDepend != null && (applicationContext = iHostContextDepend.getApplicationContext()) != null) {
                C1519420pX7 c1519420pX7 = new C1519420pX7("loki_template_fetch_fail", applicationContext);
                String message = thM1869exceptionOrNullimpl.getMessage();
                if (message == null) {
                    message = "";
                }
                c1519420pX7.LIZ(message, "msg");
                c1519420pX7.LIZJ();
            }
            Lazy lazy = LokiLogger.LIZ;
            LokiLogger.LIZIZ("TemplateDataFetcher", String.valueOf(thM1869exceptionOrNullimpl.getMessage()), Bytes);
            return Bytes;
        }
    }

    @Override // X.AbstractC1574610qy8
    public final void LIZJ(byte[] bArr) {
        String str;
        C1791940wcf<String, byte[]> c1791940wcf = C1574590qy6.LIZ;
        C1574520qxz c1574520qxz = this.LIZ;
        if (c1574520qxz != null) {
            str = c1574520qxz.LIZIZ;
        } else {
            str = null;
        }
        C1574590qy6.LIZ(str, bArr);
    }
}
