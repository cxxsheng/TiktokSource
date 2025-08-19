package X;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.interceptor.ForestMonitor;
import com.bytedance.forest.interceptor.GlobalInterceptor;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.model.Scene;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.lynx.webview.TTWebSdk;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;

/* renamed from: X.0iaq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1252650iaq {
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);

    public static void LIZ() {
        Object objCreateFailure;
        if (LIZ.compareAndSet(false, true)) {
            try {
                objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.lynx.webview.TTWebSdk");
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ttw.ttw4", "inres4pre", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1873isSuccessimpl(objCreateFailure)) {
                ForestMonitor forestMonitor = new ForestMonitor() { // from class: X.0plc
                    @Override // com.bytedance.forest.interceptor.ForestMonitor
                    public final void onLoadStart(String url, RequestParams requestParams) {
                        Intrinsics.checkNotNullParameter(url, "url");
                        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
                    }

                    @Override // com.bytedance.forest.interceptor.ForestMonitor
                    public final void onLoadFinished(Response response) {
                        Intrinsics.checkNotNullParameter(response, "response");
                        if (!response.LJIILLIIL.isWebRequest()) {
                            return;
                        }
                        try {
                            if (!TTWebSdk.isTTWebView()) {
                                GlobalInterceptor.INSTANCE.getClass();
                                GlobalInterceptor.LIZLLL(this);
                                HybridLogger.INSTANCE.e("TTWebPredictor", "[PREDICTOR_DEBUG] ttwebview  not init or use sys webview, unregister ttWebInterceptor from forest", null, null);
                                return;
                            }
                            boolean z = false;
                            if (!TTWebSdk.isFeatureSupport("predictor", 0)) {
                                GlobalInterceptor.INSTANCE.getClass();
                                GlobalInterceptor.LIZLLL(this);
                                HybridLogger hybridLogger = HybridLogger.INSTANCE;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("[PREDICTOR_DEBUG] ttwebview not support ");
                                sb.append("predictor");
                                sb.append(" for version ");
                                sb.append(0);
                                sb.append(", unregister ttWebInterceptor from forest");
                                hybridLogger.e("TTWebPredictor", StringBuilderCache.release(sb), null, null);
                                return;
                            }
                            if (response.LJIILLIIL.isPreload() && response.isSucceed() && response.getVersion() != 0) {
                                String url = response.LJIILLIIL.getUrl();
                                byte[] bArrProvideBytes = response.provideBytes();
                                if (bArrProvideBytes == null) {
                                    HybridLogger hybridLogger2 = HybridLogger.INSTANCE;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("[PREDICTOR_DEBUG] ttwebview preload failed for no bytes from preload response ");
                                    sb2.append(url);
                                    hybridLogger2.e("TTWebPredictor", StringBuilderCache.release(sb2), null, null);
                                    return;
                                }
                                if (response.LJIILLIIL.getScene() == Scene.WEB_MAIN_DOCUMENT) {
                                    z = true;
                                }
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("{\"x-ttwebview-response-update-time\":\"");
                                sb3.append(response.getVersion());
                                sb3.append("\",\"isMainResource\":");
                                sb3.append(z);
                                sb3.append('}');
                                if (!TTWebSdk.preloadResource(url, bArrProvideBytes, StringBuilderCache.release(sb3))) {
                                    HybridLogger hybridLogger3 = HybridLogger.INSTANCE;
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("[PREDICTOR_DEBUG] ttwebview preload failed for size: ");
                                    sb4.append(bArrProvideBytes.length);
                                    sb4.append(',');
                                    sb4.append(url);
                                    hybridLogger3.e("TTWebPredictor", StringBuilderCache.release(sb4), null, null);
                                }
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.ttw.TTWebPredictor$initResPreload$2$ttWebInterceptor$1", "onLoadFinished", "java/lang/Exception", ProfileManager.VERSION);
                            HybridLogger hybridLogger4 = HybridLogger.INSTANCE;
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("onLoadFinished and try ttweb preload but error with ");
                            sb5.append(e.getMessage());
                            hybridLogger4.e("TTWebPredictor", StringBuilderCache.release(sb5), null, null);
                        }
                    }
                };
                HybridLogger.INSTANCE.i("TTWebPredictor", "GlobalInterceptor.registerMonitor(ttWebInterceptor)", null, null);
                GlobalInterceptor.INSTANCE.registerMonitor(forestMonitor);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                HybridLogger.INSTANCE.e("TTWebPredictor", "no ttwebview sdk loaded into app", null, null);
            }
        }
    }

    public static void LIZIZ(Uri schemaUri) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(schemaUri, "schemaUri");
        try {
            objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.lynx.webview.TTWebSdk");
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ttw.ttw4", "pre17", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1873isSuccessimpl(objCreateFailure)) {
            try {
                Uri urlInSchema = Uri.parse(schemaUri.getQueryParameter("url"));
                Intrinsics.checkNotNullExpressionValue(urlInSchema, "urlInSchema");
                String scheme = urlInSchema.getScheme();
                if (scheme != null && StringsKt__StringsJVMKt.startsWith$default(scheme, "http", false, 2, null)) {
                    LIZJ(urlInSchema);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ttw.ttw4", "pre17", "java/lang/Exception", ProfileManager.VERSION);
                HybridLogger hybridLogger = HybridLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ttweb preconnect error ");
                sb.append(e.getMessage());
                hybridLogger.e("TTWebPredictor", StringBuilderCache.release(sb), null, null);
            }
        }
    }

    public static void LIZJ(Uri uri) {
        ArrayList arrayList = new ArrayList();
        String path = uri.getPath();
        if (path != null && uri.getScheme() != null && uri.getHost() != null && StringsKt__StringsJVMKt.startsWith$default(path, "/magic/eco/runtime/release", false, 2, null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(uri.getScheme());
            sb.append("://");
            sb.append(uri.getHost());
            arrayList.add(StringBuilderCache.release(sb));
        }
        try {
            String queryParameter = uri.getQueryParameter("ttweb_preconnect_hosts");
            if (queryParameter != null) {
                JSONArray jSONArray = new JSONArray(queryParameter);
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    String string = JSONArrayProtectorUtils.getString(jSONArray, i);
                    Intrinsics.checkNotNullExpressionValue(string, "it.getString(i)");
                    arrayList.add(string);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ttw.ttw4", "pre17int26", "java/lang/Exception", ProfileManager.VERSION);
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("parse query error, ");
            sb2.append(e.getMessage());
            hybridLogger.e("TTWebPredictor", StringBuilderCache.release(sb2), null, null);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            TTWebSdk.preconnectUrl(str, 1);
            HybridLogger hybridLogger2 = HybridLogger.INSTANCE;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("ttweb preconnect ");
            sb3.append(str);
            hybridLogger2.i("TTWebPredictor", StringBuilderCache.release(sb3), null, null);
        }
    }
}
