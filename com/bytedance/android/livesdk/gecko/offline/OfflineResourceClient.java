package com.bytedance.android.livesdk.gecko.offline;

import android.app.Application;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.android.live.base.model.NameValuePair;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livehostapi.foundation.IMiddlewareHostNetwork;
import com.bytedance.android.livesdk.gecko.offline.OfflineResourceClient;
import com.bytedance.android.livesdkapi.model.HttpResponse;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.geckox.buffer.stream.BufferOutputStream;
import com.bytedance.geckox.net.INetWork;
import com.bytedance.geckox.net.Response;
import com.bytedance.ies.bullet.kit.resourceloader.DownloaderDepend;
import com.bytedance.ies.bullet.kit.resourceloader.GeckoXDepender;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.resourceloader.config.CustomLoaderConfig;
import com.bytedance.ies.bullet.service.base.resourceloader.config.GeckoConfig;
import com.bytedance.ies.bullet.service.base.resourceloader.config.LoaderType;
import com.bytedance.ies.bullet.service.base.resourceloader.config.ResourceLoaderConfig;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONException;

/* loaded from: classes26.dex */
public final class OfflineResourceClient implements IResourceService {
    public static boolean LIZ;
    public static final OfflineResourceClient INSTANCE = new OfflineResourceClient();
    public static final String LIZIZ = OnlineConfig.INSTANCE.getAccessKey();

    public interface LiveOfflineResourceCallback {
        void onError(Throwable th);

        void onSuccess(String str);
    }

    public interface LiveResourceCallback {
        void onError(Throwable th);

        void onSuccess(ResourceInfo resourceInfo);
    }

    @Override // com.bytedance.android.livesdk.gecko.offline.IResourceService
    public final boolean isNeedUseXResource(String str) {
        return ResourceLoaderHelper.INSTANCE.isNeedUseXResource(str);
    }

    /* loaded from: classes25.dex */
    public static final class NetWorkImpl implements INetWork {
        public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(392));

        @Override // com.bytedance.geckox.net.INetWork
        public final Response doGet(String str) {
            HttpResponse httpResponseLIZ = ((IMiddlewareHostNetwork) this.LIZ.getValue()).get(str, CollectionsKt__CollectionsKt.emptyList()).LIZ();
            Intrinsics.checkNotNullExpressionValue(httpResponseLIZ, "execute(...)");
            return LIZIZ(httpResponseLIZ);
        }

        public final Response LIZIZ(HttpResponse httpResponse) {
            HashMap map = new HashMap();
            List<NameValuePair> list = httpResponse.LIZJ;
            Intrinsics.checkNotNullExpressionValue(list, "getHeaders(...)");
            for (NameValuePair nameValuePair : list) {
                map.put(nameValuePair.getName(), nameValuePair.getValue());
            }
            byte[] bArr = httpResponse.LJ;
            Intrinsics.checkNotNullExpressionValue(bArr, "getBody(...)");
            return new Response(map, new String(bArr, Charsets.UTF_8), httpResponse.LIZIZ, httpResponse.LJI);
        }

        @Override // com.bytedance.geckox.net.INetWork
        public final Response doPost(String str, String str2) {
            byte[] bytes;
            IMiddlewareHostNetwork iMiddlewareHostNetwork = (IMiddlewareHostNetwork) this.LIZ.getValue();
            List<NameValuePair> listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            if (str2 != null) {
                bytes = str2.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            } else {
                bytes = new byte[0];
            }
            HttpResponse httpResponseLIZ = iMiddlewareHostNetwork.post(str, listEmptyList, "application/json; charset=UTF-8", bytes).LIZ();
            Intrinsics.checkNotNullExpressionValue(httpResponseLIZ, "execute(...)");
            return LIZIZ(httpResponseLIZ);
        }

        @Override // com.bytedance.geckox.net.INetWork
        public final Response doPost(String str, List<Pair<String, String>> list) throws IOException {
            IMiddlewareHostNetwork iMiddlewareHostNetwork = (IMiddlewareHostNetwork) this.LIZ.getValue();
            List<NameValuePair> listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    if (byteArrayOutputStream.size() > 0) {
                        byteArrayOutputStream.write(38);
                    }
                    String strEncode = URLEncoder.encode((String) pair.first, "UTF-8");
                    String str2 = (String) pair.second;
                    if (str2 == null) {
                        str2 = "";
                    }
                    String strEncode2 = URLEncoder.encode(str2, "UTF-8");
                    Intrinsics.checkNotNull(strEncode);
                    Charset charsetForName = Charset.forName("UTF-8");
                    Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
                    byte[] bytes = strEncode.getBytes(charsetForName);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    byteArrayOutputStream.write(bytes);
                    byteArrayOutputStream.write(61);
                    Intrinsics.checkNotNull(strEncode2);
                    Charset charsetForName2 = Charset.forName("UTF-8");
                    Intrinsics.checkNotNullExpressionValue(charsetForName2, "forName(...)");
                    byte[] bytes2 = strEncode2.getBytes(charsetForName2);
                    Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                    byteArrayOutputStream.write(bytes2);
                }
            }
            HttpResponse httpResponseLIZ = iMiddlewareHostNetwork.post(str, listEmptyList, "application/x-www-form-urlencoded; charset=UTF-8", byteArrayOutputStream.toByteArray()).LIZ();
            Intrinsics.checkNotNullExpressionValue(httpResponseLIZ, "execute(...)");
            return LIZIZ(httpResponseLIZ);
        }

        @Override // com.bytedance.geckox.net.INetWork
        public final void downloadFile(String str, long j, BufferOutputStream bufferOutputStream) {
            if (bufferOutputStream == null) {
                return;
            }
            InputStream inputStream = ((IMiddlewareHostNetwork) this.LIZ.getValue()).downloadFileStreaming(false, (int) j, str, CollectionsKt__CollectionsKt.emptyList(), null).LIZ().LJFF;
            if (inputStream != null) {
                Throwable th = null;
                try {
                    ByteStreamsKt.copyTo(inputStream, bufferOutputStream, 2048);
                    CloseableKt.closeFinally(inputStream, null);
                } finally {
                }
            } else {
                ALogger.e("ResourceLoaderService", "null stream!");
            }
        }
    }

    public ResourceInfo loadSyncOnlyGecko(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        TaskConfig taskConfig = new TaskConfig("");
        CustomLoaderConfig customLoaderConfig = new CustomLoaderConfig(false);
        customLoaderConfig.setLoaderSequence(CollectionsKt__CollectionsKt.mutableListOf(LoaderType.GECKO));
        taskConfig.setLoaderConfig(customLoaderConfig);
        return loadSync(url, taskConfig);
    }

    public final synchronized void init(Application context) {
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!LIZ) {
            ResourceLoader resourceLoader = ResourceLoader.INSTANCE;
            resourceLoader.init(context, false);
            String str = LIZIZ;
            OnlineConfig.INSTANCE.getClass();
            String strAppName = null;
            GeckoConfig geckoConfig = new GeckoConfig(str, OnlineConfig.LIZ(), new GeckoXDepender(), false, false);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dir = ");
            sb.append(OnlineConfig.LIZ());
            ALogger.i("OfflineResourceClient", StringBuilderCache.release(sb));
            IMiddleWareHostContext iMiddleWareHostContext = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
            String serverDeviceId = null;
            if (iMiddleWareHostContext != null) {
                string = Integer.valueOf(iMiddleWareHostContext.appId()).toString();
            } else {
                string = null;
            }
            String strValueOf = String.valueOf(string);
            IMiddleWareHostContext iMiddleWareHostContext2 = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
            if (iMiddleWareHostContext2 != null) {
                strAppName = iMiddleWareHostContext2.appName();
            }
            if (TextUtils.isEmpty(strAppName)) {
                strAppName = GeckoXAdapter.INVALID_BUCKET_ID;
            } else {
                Intrinsics.checkNotNull(strAppName);
            }
            List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("/obj/byte-gurd-source/10181/gecko/resource", "/obj/gecko-internal/10180/gecko/resource");
            IMiddleWareHostContext iMiddleWareHostContext3 = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
            if (iMiddleWareHostContext3 != null) {
                serverDeviceId = iMiddleWareHostContext3.getServerDeviceId();
            }
            if (TextUtils.isEmpty(serverDeviceId)) {
                serverDeviceId = "0";
            }
            Intrinsics.checkNotNull(serverDeviceId);
            ResourceLoaderConfig resourceLoaderConfig = new ResourceLoaderConfig("gecko.zijieapi.com", "CN", listMutableListOf, strValueOf, strAppName, serverDeviceId, geckoConfig, new LinkedHashMap(), new DownloaderDepend(), new NetWorkImpl(), new NetWorkImpl(), false);
            resourceLoaderConfig.setEnableMemCache(true);
            resourceLoaderConfig.setEnableRemoteConfig(true);
            resourceLoaderConfig.setMaxMem(300000);
            resourceLoader.register("live", resourceLoaderConfig);
            LIZ = true;
        }
    }

    public final void loadAsyncFromGeckoBuildInAndCDN(String url, LiveResourceCallback callback) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(callback, "callback");
        TaskConfig taskConfig = new TaskConfig("");
        CustomLoaderConfig customLoaderConfig = new CustomLoaderConfig(false);
        customLoaderConfig.setLoaderSequence(CollectionsKt__CollectionsKt.mutableListOf(LoaderType.GECKO, LoaderType.CDN));
        taskConfig.setLoaderConfig(customLoaderConfig);
        LIZ(url, taskConfig, callback);
    }

    public void loadAsyncGeckoAndCDN(String url, final LiveOfflineResourceCallback callback) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(callback, "callback");
        TaskConfig taskConfig = new TaskConfig("");
        CustomLoaderConfig customLoaderConfig = new CustomLoaderConfig(false);
        customLoaderConfig.setLoaderSequence(CollectionsKt__CollectionsKt.mutableListOf(LoaderType.GECKO, LoaderType.CDN));
        taskConfig.setLoaderConfig(customLoaderConfig);
        LIZ(url, taskConfig, new LiveResourceCallback() { // from class: X.0pov
            @Override // com.bytedance.android.livesdk.gecko.offline.OfflineResourceClient.LiveResourceCallback
            public final void onError(Throwable th) {
                callback.onError(th);
            }

            @Override // com.bytedance.android.livesdk.gecko.offline.OfflineResourceClient.LiveResourceCallback
            public final void onSuccess(ResourceInfo resourceInfo) {
                String filePath;
                OfflineResourceClient.LiveOfflineResourceCallback liveOfflineResourceCallback = callback;
                if (resourceInfo != null) {
                    filePath = resourceInfo.getFilePath();
                } else {
                    filePath = null;
                }
                liveOfflineResourceCallback.onSuccess(filePath);
            }
        });
    }

    public ResourceInfo loadSync(String url, TaskConfig config) throws JSONException {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(config, "config");
        config.setAccessKey(OnlineConfig.INSTANCE.getAccessKey());
        String string = null;
        ResourceInfo resourceInfoLoadSync = ResourceLoader.INSTANCE.with("live", "default_bid").loadSync(url, config);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("url= ");
        sb.append(url);
        sb.append(", resourceInfo = ");
        if (resourceInfoLoadSync != null) {
            string = resourceInfoLoadSync.toString();
        }
        sb.append(string);
        ALogger.i("OfflineResourceClient", StringBuilderCache.release(sb));
        return resourceInfoLoadSync;
    }

    public static void LIZ(String url, TaskConfig config, LiveResourceCallback callback) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(callback, "callback");
        config.setAccessKey(OnlineConfig.INSTANCE.getAccessKey());
        ResourceLoader.INSTANCE.with("live", "default_bid").loadAsync(url, config, new ALambdaS915S0100000_31(callback, 45), new ALambdaS915S0100000_31(callback, 46));
    }
}
