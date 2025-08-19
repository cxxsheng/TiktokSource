package com.bytedance.android.ad.sheo.dev.qrscan;

import O.O;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.api.IAdNetworkDepend;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import com.bytedance.android.ad.sheo.SHLogger;
import com.bytedance.android.ad.sheo.dev.net.IBaseRuntimeTTNetApi;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class SheoQRScanHelper {
    public static final SheoQRScanHelper INSTANCE = new SheoQRScanHelper();
    public static String scanTemplateUrl;

    public final String getScanTemplateUrl() {
        return scanTemplateUrl;
    }

    public final boolean setScanResult(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        try {
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(url)");
            if (!Intrinsics.areEqual(uri.getHost(), "sheoview")) {
                return false;
            }
            scanTemplateUrl = str;
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ad.sheo.dev.qrscan.SheoQRScanHelper", "setScanResult", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public final void loadScanTemplateUrl(final Function1<? super String, Unit> success) {
        IBaseRuntimeTTNetApi iBaseRuntimeTTNetApi;
        Call<String> urlContent;
        Intrinsics.checkNotNullParameter(success, "success");
        String queryParameter = scanTemplateUrl;
        if (queryParameter != null && queryParameter.length() != 0) {
            Uri uri = Uri.parse(queryParameter);
            if (!Intrinsics.areEqual(uri.getScheme(), "http") && !Intrinsics.areEqual(uri.getScheme(), "https") && (queryParameter = uri.getQueryParameter("surl")) == null) {
                queryParameter = "";
            }
            IAdNetworkDepend iAdNetworkDepend = (IAdNetworkDepend) BDASdkServiceManager.Companion.getService(IAdNetworkDepend.class, null);
            if (iAdNetworkDepend != null && (iBaseRuntimeTTNetApi = (IBaseRuntimeTTNetApi) iAdNetworkDepend.LIZIZ(IBaseRuntimeTTNetApi.class, iAdNetworkDepend.LIZJ())) != null && (urlContent = iBaseRuntimeTTNetApi.getUrlContent(queryParameter)) != null) {
                urlContent.enqueue(new Callback<String>() { // from class: com.bytedance.android.ad.sheo.dev.qrscan.SheoQRScanHelper.loadScanTemplateUrl.1
                    @Override // com.bytedance.retrofit2.Callback
                    public void onFailure(Call<String> call, Throwable throwable) {
                        Intrinsics.checkNotNullParameter(call, "call");
                        Intrinsics.checkNotNullParameter(throwable, "throwable");
                        SHLogger sHLogger = SHLogger.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("扫码模板下载失败：");
                        sb.append(throwable.getMessage());
                        sHLogger.alogI(StringBuilderCache.release(sb));
                    }

                    @Override // com.bytedance.retrofit2.Callback
                    public void onResponse(Call<String> call, SsResponse<String> ssResponse) {
                        Intrinsics.checkNotNullParameter(call, "call");
                        Intrinsics.checkNotNullParameter(ssResponse, "ssResponse");
                        try {
                            SHLogger.INSTANCE.alogI("扫码模板下载成功");
                            Function1<String, Unit> function1 = success;
                            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(ssResponse.body()));
                            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject(ssResponse.body()).toString()");
                            function1.invoke(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.ad.sheo.dev.qrscan.SheoQRScanHelper$loadScanTemplateUrl$1", "ores1", "java/lang/Exception", ProfileManager.VERSION);
                            SHLogger.INSTANCE.alogI(O.C("扫码模板下载失败：", e.getMessage()));
                        }
                    }
                });
            }
        }
    }
}
