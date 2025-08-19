package com.bytedance.android.ec.core.gecko;

import android.app.Application;
import android.content.Context;
import com.bytedance.android.ec.sdk.helper.ECBaseHostService;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.ForestConfig;
import com.bytedance.forest.model.GeckoConfig;
import com.bytedance.forest.model.RequestOperation;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.Response;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class ECForestLoader {
    public static final ECForestLoader INSTANCE = new ECForestLoader();
    public static final Forest forest;
    public static final Lazy liveForest$delegate;

    public final Forest getForest() {
        return forest;
    }

    public final Forest getLiveForest() {
        return (Forest) liveForest$delegate.getValue();
    }

    static {
        ECForestLoader eCForestLoader = INSTANCE;
        String accessKey = eCForestLoader.getAccessKey("11f41d655db1c7dd83e5c59c5122ca5e", null);
        String strLIZ = ECGeckoRegister.LIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZ, "getEcomVersion(...)");
        forest = eCForestLoader.createEcForestByKey(accessKey, strLIZ);
        liveForest$delegate = LazyKt__LazyJVMKt.lazy((ECForestLoader$liveForest$2) new Function0<Forest>() { // from class: com.bytedance.android.ec.core.gecko.ECForestLoader$liveForest$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Forest invoke() {
                ECForestLoader eCForestLoader2 = ECForestLoader.INSTANCE;
                String accessKey2 = eCForestLoader2.getAccessKey("5fb33cde3ebff01c8433ddc22aac0816", "36723dc3e85a23e701d1697d57de07ed");
                String appVersion = ECBaseHostService.INSTANCE.getIECHostAppInfo().getAppVersion();
                if (appVersion == null) {
                    appVersion = "";
                }
                return eCForestLoader2.createEcForestByKey(accessKey2, appVersion);
            }
        });
    }

    public final RequestOperation fetchSync(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return forest.createSyncRequest(url, getRequestParams(false));
    }

    private final RequestParams getRequestParams(boolean z) {
        RequestParams requestParams = new RequestParams(null, 1, null);
        Boolean bool = Boolean.TRUE;
        requestParams.setEnableCDNCache(bool);
        requestParams.setAccessKey(INSTANCE.getAccessKey("11f41d655db1c7dd83e5c59c5122ca5e", null));
        requestParams.LIZLLL = z;
        requestParams.LJFF = false;
        requestParams.setLoadRetryTimes(5);
        requestParams.setEnableMemoryCache(bool);
        return requestParams;
    }

    public final void fetchAsync(String url, final Function1<? super Response, Unit> callback) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(callback, "callback");
        forest.fetchResourceAsync(url, getRequestParams(true), new Function1<Response, Unit>() { // from class: com.bytedance.android.ec.core.gecko.ECForestLoader.fetchAsync.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Response response) {
                Response it = response;
                Intrinsics.checkNotNullParameter(it, "it");
                callback.invoke(it);
                return Unit.INSTANCE;
            }
        });
    }

    public final void fetchResource(String resourcePath, Function1<? super byte[], Unit> bytesCB) {
        Intrinsics.checkNotNullParameter(resourcePath, "resourcePath");
        Intrinsics.checkNotNullParameter(bytesCB, "bytesCB");
        forest.fetchResourceAsync(resourcePath, new RequestParams(null, 1, null), new ALambdaS898S0100000_14(bytesCB, (Function1<? super byte[], Unit>) 0));
    }

    public final String getAccessKey(String str, String str2) {
        if (str2 != null) {
            ECBaseHostService eCBaseHostService = ECBaseHostService.INSTANCE;
            if (eCBaseHostService.getIECHostAppInfo().isDebug() || eCBaseHostService.getIECHostAppInfo().isLocalTest()) {
                return str2;
            }
        }
        return str;
    }

    public final Forest createEcForestByKey(String str, String str2) throws NumberFormatException {
        long j;
        ECBaseHostService eCBaseHostService = ECBaseHostService.INSTANCE;
        Context applicationContext = eCBaseHostService.getIECHostAppInfo().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        Application application = (Application) applicationContext;
        String appId = eCBaseHostService.getIECHostAppInfo().getAppId();
        if (appId != null) {
            j = Long.parseLong(appId);
        } else {
            j = 0;
        }
        String serverDeviceId = eCBaseHostService.getIECHostAppInfo().getServerDeviceId();
        if (serverDeviceId == null) {
            serverDeviceId = "";
        }
        return new Forest(application, new ForestConfig("gecko.zijieapi.com", new GeckoConfig(j, str, "offlineX", str2, serverDeviceId, "cn", true), null, 4, null));
    }
}
