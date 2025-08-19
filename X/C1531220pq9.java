package X;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.download.WebResourceDownloader;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import java.io.File;
import java.lang.reflect.Method;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pq9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1531220pq9 extends BridgeMethod implements StatefulMethod {
    public IBridgeMethod.Access a;
    public final String b;
    public boolean c;

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod
    public final boolean canRunInBackground() {
        return true;
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final IBridgeMethod.Access getAccess() {
        return this.a;
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.b;
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final boolean getNeedCallback() {
        return this.c;
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod
    public final void setNeedCallback(boolean z) {
        this.c = z;
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod
    public final void setAccess(IBridgeMethod.Access access) {
        Intrinsics.checkNotNullParameter(access, "<set-?>");
        this.a = access;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1531220pq9(ContextProviderFactory providerFactory) {
        super(providerFactory);
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        this.a = IBridgeMethod.Access.PRIVATE;
        this.b = "bullet.downloadWebContent";
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
    public final void handle(JSONObject params, IBridgeMethod.ICallback callback) throws JSONException {
        String strLIZIZ;
        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JSONArray jSONArrayOptJSONArray = params.optJSONArray("urls");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                final String url = JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i);
                BulletLogger bulletLogger = BulletLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.b);
                sb.append(" start download ");
                sb.append(url);
                bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "XPreload");
                final WebResourceDownloader value = WebResourceDownloader.LIZLLL.getValue();
                Intrinsics.checkNotNullExpressionValue(url, "url");
                value.getClass();
                File file = value.LIZIZ;
                if (file != null && (strLIZIZ = WebResourceDownloader.LIZIZ(url)) != null) {
                    File file2 = new File(file, strLIZIZ);
                    if (file2.exists()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                    }
                    AbsDownloadListener absDownloadListener = new AbsDownloadListener() { // from class: X.0pqC
                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                        public final void onSuccessed(DownloadInfo entity) {
                            Intrinsics.checkNotNullParameter(entity, "entity");
                            BulletLogger bulletLogger2 = BulletLogger.INSTANCE;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("WebResourceDownloader: download success ");
                            sb2.append(entity.getUrl());
                            bulletLogger2.printLog(StringBuilderCache.release(sb2), LogLevel.I, "XPreload");
                            Downloader.getInstance(value.LIZ).removeMainThreadListener(entity.getId(), this);
                        }

                        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                        public final void onFailed(DownloadInfo entity, BaseException e) {
                            Intrinsics.checkNotNullParameter(entity, "entity");
                            Intrinsics.checkNotNullParameter(e, "e");
                            BulletLogger bulletLogger2 = BulletLogger.INSTANCE;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("WebResourceDownloader: download failed url=");
                            sb2.append(url);
                            sb2.append(",errorCode=");
                            sb2.append(e.getErrorCode());
                            sb2.append(",errorMsg=");
                            sb2.append(e.getErrorMessage());
                            bulletLogger2.printLog(StringBuilderCache.release(sb2), LogLevel.I, "XPreload");
                            Downloader.getInstance(value.LIZ).removeMainThreadListener(entity.getId(), this);
                        }
                    };
                    boolean zAreEqual = Intrinsics.areEqual(Uri.parse(url).getQueryParameter("cdn_negotiate"), ProfileManager.VERSION);
                    boolean zAreEqual2 = Intrinsics.areEqual(Uri.parse(url).getQueryParameter("need_common_params"), ProfileManager.VERSION);
                    DownloadTask downloadTaskWith = BaseDownloader.with(value.LIZ);
                    downloadTaskWith.url(url);
                    downloadTaskWith.name(strLIZIZ);
                    downloadTaskWith.savePath(file.getPath());
                    downloadTaskWith.addListenerToSameTask(true);
                    downloadTaskWith.addTTNetCommonParam(zAreEqual2);
                    downloadTaskWith.deleteCacheIfCheckFailed(true);
                    downloadTaskWith.retryCount(0);
                    downloadTaskWith.autoSetHashCodeForSameTask(true);
                    downloadTaskWith.ttnetProtectTimeout(20000L);
                    downloadTaskWith.expiredRedownload(true);
                    downloadTaskWith.expiredHttpCheck(zAreEqual);
                    downloadTaskWith.mainThreadListener(absDownloadListener);
                    downloadTaskWith.monitorScene("XWeb");
                    try {
                        Method method = WebResourceDownloader.LIZJ;
                        if (method != null) {
                            objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, downloadTaskWith, new Object[]{1209600L});
                        } else {
                            objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = null;
                        }
                        Result.m1866constructorimpl(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.bul.ki.web.do.web27", "dowres2", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                    downloadTaskWith.asyncDownload(null);
                }
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", 1);
            callback.onComplete(jSONObject);
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("code", 0);
        callback.onComplete(jSONObject2);
    }
}
