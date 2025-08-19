package X;

import android.app.Application;
import com.GlobalProxyLancet;
import com.bytedance.forest.chain.fetchers.CDNFetcher;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.kit.web.download.WebResourceDownloader;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pgz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1525540pgz extends BridgeMethod implements StatefulMethod {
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
    public C1525540pgz(ContextProviderFactory providerFactory) {
        super(providerFactory);
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        this.a = IBridgeMethod.Access.PRIVATE;
        this.b = "bullet.cancelDownloadWeb";
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
    public final void handle(JSONObject params, IBridgeMethod.ICallback callback) throws JSONException {
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Application application = ResourceLoader.INSTANCE.getApplication();
        if (application != null) {
            if (!new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(application), CDNFetcher.DIR_NAME).exists()) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("code", 0);
                callback.onComplete(jSONObject);
                return;
            }
            JSONArray jSONArrayOptJSONArray = params.optJSONArray("urls");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    String url = JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i);
                    BulletLogger bulletLogger = BulletLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.b);
                    sb.append(" start cancel ");
                    sb.append(url);
                    bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "XPreload");
                    WebResourceDownloader value = WebResourceDownloader.LIZLLL.getValue();
                    Intrinsics.checkNotNullExpressionValue(url, "url");
                    value.getClass();
                    File file = value.LIZIZ;
                    if (file != null && (strLIZIZ = WebResourceDownloader.LIZIZ(url)) != null) {
                        File file2 = new File(file, strLIZIZ);
                        if (file2.exists()) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("WebResourceDownloader: delete cache of url=");
                            sb2.append(url);
                            sb2.append(" from destination=");
                            sb2.append(file2);
                            bulletLogger.printLog(StringBuilderCache.release(sb2), LogLevel.I, "XPreload");
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                        }
                    }
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", 1);
                callback.onComplete(jSONObject2);
                if (Unit.INSTANCE != null) {
                    return;
                }
            } else {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("code", 0);
                callback.onComplete(jSONObject3);
                return;
            }
        }
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("code", 0);
        callback.onComplete(jSONObject4);
    }
}
