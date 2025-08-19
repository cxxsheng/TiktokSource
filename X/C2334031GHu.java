package X;

import android.content.Context;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.ies.android.loki_base.LokiLogger;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.CacheControl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.ResponseBody;

/* renamed from: X.1GHu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2334031GHu extends AbstractC1574610qy8 {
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

    @Override // X.AbstractC1574610qy8
    public final byte[] LIZIZ() {
        String str;
        Object objCreateFailure;
        Context applicationContext;
        ResponseBody responseBodyBody;
        String boeChannel;
        String pPEChannel;
        C1574880qyZ c1574880qyZLIZ = C12ZD.LIZLLL.LIZ();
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
        Map<String, String> cDNMultiVersionCommonParams = GeckoXAdapter.Companion.getCDNMultiVersionCommonParams();
        OkHttpClient okHttpClientCom_bytedance_oscar_channel_OscarOkhttpLancet_build = GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(new OkHttpClient.Builder());
        try {
            Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
            Iterator<T> it = cDNMultiVersionCommonParams.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
            IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
            if (iHostContextDepend != null && iHostContextDepend.isPPEEnable()) {
                builderBuildUpon.appendQueryParameter("x-use-ppe", ProfileManager.VERSION);
                IHostContextDepend iHostContextDepend2 = C1544500qBZ.LIZLLL;
                if (iHostContextDepend2 != null) {
                    pPEChannel = iHostContextDepend2.getPPEChannel();
                } else {
                    pPEChannel = null;
                }
                builderBuildUpon.appendQueryParameter("x-tt-env", pPEChannel);
            }
            IHostContextDepend iHostContextDepend3 = C1544500qBZ.LIZLLL;
            if (iHostContextDepend3 != null && iHostContextDepend3.isBoeEnable()) {
                builderBuildUpon.appendQueryParameter("x-use-boe", ProfileManager.VERSION);
                IHostContextDepend iHostContextDepend4 = C1544500qBZ.LIZLLL;
                if (iHostContextDepend4 != null) {
                    boeChannel = iHostContextDepend4.getBoeChannel();
                } else {
                    boeChannel = null;
                }
                builderBuildUpon.appendQueryParameter("x-tt-env", boeChannel);
            }
            String string = builderBuildUpon.build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "uriBuilder.build().toString()");
            Request.Builder builder = new Request.Builder();
            builder.get();
            builder.url(string);
            builder.cacheControl(CacheControl.FORCE_NETWORK);
            Request requestBuild = builder.build();
            Intrinsics.checkNotNullExpressionValue(requestBuild, "Request.Builder()\n      …\n                .build()");
            responseBodyBody = okHttpClientCom_bytedance_oscar_channel_OscarOkhttpLancet_build.newCall(requestBuild).execute().body();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.a.loki_lynx.co.dy.TemplateDataFetcher", "fetchWithCDNMultiParams", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (responseBodyBody != null) {
            return responseBodyBody.bytes();
        }
        objCreateFailure = Unit.INSTANCE;
        Result.m1866constructorimpl(objCreateFailure);
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl == null) {
            return null;
        }
        IHostContextDepend iHostContextDepend5 = C1544500qBZ.LIZLLL;
        if (iHostContextDepend5 != null && (applicationContext = iHostContextDepend5.getApplicationContext()) != null) {
            C1519420pX7 c1519420pX7 = new C1519420pX7("loki_template_fetch_fail", applicationContext);
            String message = thM1869exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = "";
            }
            c1519420pX7.LIZ(message, "msg");
            c1519420pX7.LIZJ();
        }
        Lazy lazy = LokiLogger.LIZ;
        LokiLogger.LIZIZ("TemplateDataFetcher", String.valueOf(thM1869exceptionOrNullimpl.getMessage()), null);
        return null;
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
