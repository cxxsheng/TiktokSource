package com.bytedance.android.livesdk.gecko;

import X.C1482060oYr;
import X.C1540570q5E;
import X.C1540650q5M;
import X.C1554810qSC;
import X.C1554880qSJ;
import X.C1554900qSL;
import X.C21203017rV;
import X.C442650HHg;
import X.InterfaceC1540550q5C;
import Y.AConsumerS106S0100000_19;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.NameValuePair;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.foundation.IHostNetwork;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.gecko.ILiveGeckoClient;
import com.bytedance.android.livesdk.gecko.LiveGeckoClientImpl;
import com.bytedance.android.livesdk.gecko.LiveGeckoConfig;
import com.bytedance.android.livesdk.gecko.offline.OfflineResourceClient;
import com.bytedance.android.livesdk.gecko.offline.ResourceLoaderHelper;
import com.bytedance.android.livesdkapi.model.HttpResponse;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoConfig;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.buffer.stream.BufferOutputStream;
import com.bytedance.geckox.debugtool.GeckoDebugTool;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.bytedance.geckox.net.INetWork;
import com.bytedance.geckox.net.Response;
import com.bytedance.geckox.statistic.IStatisticMonitor;
import com.bytedance.geckox.utils.ResLoadUtils;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class LiveGeckoClientImpl implements ILiveGeckoClient {
    public static final Lazy<LiveGeckoClientImpl> LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(72));
    public final GeckoClient LIZ;
    public final C1554810qSC LIZIZ;
    public final C1540650q5M LIZJ;
    public final File LIZLLL;
    public final Map<String, C1554810qSC> LJ;

    @Override // com.bytedance.android.livesdk.gecko.ILiveGeckoClient
    public final void update(GeckoUpdateListenerWrapper geckoUpdateListenerWrapper) {
        Intrinsics.checkNotNullParameter(geckoUpdateListenerWrapper, "geckoUpdateListenerWrapper");
    }

    @Override // com.bytedance.android.livesdk.gecko.ILiveGeckoClient
    public final String getWebcastAccessKey() {
        if (((IMiddleWareHostContext) ServiceManager.LJIIJ(IHostContext.class)).isBoe()) {
            return "68f927652a5370ec9f4ae1dbaf56fd85";
        }
        return "5fb33cde3ebff01c8433ddc22aac0816";
    }

    @Override // com.bytedance.android.livesdk.gecko.ILiveGeckoClient
    public final List<String> allLocalChannels() {
        List<Pair<String, Long>> allLocalChannels = ResLoadUtils.getAllLocalChannels(this.LIZLLL, LiveGeckoConfig.getGeckoAccessKey());
        Intrinsics.checkNotNullExpressionValue(allLocalChannels, "getAllLocalChannels(...)");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(allLocalChannels, 10));
        Iterator<T> it = allLocalChannels.iterator();
        while (it.hasNext()) {
            arrayList.add(((Pair) it.next()).first);
        }
        return arrayList;
    }

    public final C1554810qSC LIZIZ() {
        String geckoAccessKey = LiveGeckoConfig.getGeckoAccessKey();
        ArrayList arrayList = new ArrayList();
        List<Pattern> listLIZ = C1482060oYr.LIZ();
        Intrinsics.checkNotNullExpressionValue(listLIZ, "getGroupTypePattern(...)");
        arrayList.addAll(listLIZ);
        Context context = ((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).context();
        Intrinsics.checkNotNullExpressionValue(context, "context(...)");
        C1540570q5E c1540570q5E = new C1540570q5E(context);
        c1540570q5E.LIZIZ = geckoAccessKey;
        c1540570q5E.LJI = arrayList;
        c1540570q5E.LJII = CollectionsKt__CollectionsKt.mutableListOf(Uri.fromFile(this.LIZLLL));
        c1540570q5E.LJIIIZ = "gecko.zijieapi.com";
        String serverDeviceId = ((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).getServerDeviceId();
        if (serverDeviceId == null || StringsKt__StringsKt.isBlank(serverDeviceId)) {
            serverDeviceId = "test";
        }
        c1540570q5E.LJIIIIZZ = serverDeviceId;
        c1540570q5E.LJIIJ = "CN";
        return new C1554810qSC(c1540570q5E.LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.List] */
    public LiveGeckoClientImpl() {
        List<String> listEmptyList;
        ?? arrayList;
        File file = new File(LiveGeckoConfig.getGeckoSaveDir());
        this.LIZLLL = file;
        ALogger.i("LiveGeckoClientImpl", "LiveGeckoClientImpl init start");
        GeckoGlobalManager.inst().registerGecko(new LiveGeckoRegister());
        String geckoAccessKey = LiveGeckoConfig.getGeckoAccessKey();
        Context context = ((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).context();
        Intrinsics.checkNotNullExpressionValue(context, "context(...)");
        GeckoConfig.Builder builder = new GeckoConfig.Builder(context);
        builder.accessKey(geckoAccessKey);
        builder.allLocalAccessKeys(geckoAccessKey);
        String versionName = ((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).getVersionName();
        Intrinsics.checkNotNullExpressionValue(versionName, "getVersionName(...)");
        builder.appVersion(versionName);
        builder.appId(((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).appId());
        builder.host("gecko.zijieapi.com");
        String serverDeviceId = ((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).getServerDeviceId();
        builder.deviceId((serverDeviceId == null || StringsKt__StringsKt.isBlank(serverDeviceId)) ? "test" : serverDeviceId);
        builder.resRootDir(file);
        builder.netStack((INetWork) new NetWorkImpl());
        RxExecutor rxExecutor = new RxExecutor();
        builder.checkUpdateExecutor((Executor) rxExecutor);
        builder.updateExecutor((Executor) rxExecutor);
        builder.statisticMonitor(new IStatisticMonitor() { // from class: X.0q4z
            @Override // com.bytedance.geckox.statistic.IStatisticMonitor
            public final void LIZ(String str, JSONObject jSONObject) {
                if (!TextUtils.isEmpty(str) && jSONObject != null) {
                    TrackerAttributionWrapper.appLogNewUtilsOnEventV3(str, jSONObject, "com.bytedance.android.livesdk.gecko.LiveGeckoMonitor", "com.bytedance.android.livesdk.gecko.LiveGeckoMonitor", "upload", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
                }
            }
        });
        GeckoClient geckoClientCreate = GeckoClient.create(builder.build());
        Intrinsics.checkNotNullExpressionValue(geckoClientCreate, "let(...)");
        this.LIZ = geckoClientCreate;
        this.LIZIZ = LIZIZ();
        Context context2 = ((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).context();
        Intrinsics.checkNotNullExpressionValue(context2, "context(...)");
        this.LIZJ = new C1540650q5M(context2, file, geckoAccessKey);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (C21203017rV.LIZ.getValue().booleanValue()) {
            ALogger.i("LiveGeckoClientImpl", "Normal: 直播gecko分组下载方式，渠道为空");
            arrayList = CollectionsKt__CollectionsKt.emptyList();
        } else {
            if (LiveFlavorUtils.isDouyin) {
                listEmptyList = C1482060oYr.LIZ;
            } else {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            Intrinsics.checkNotNull(listEmptyList);
            HashSet hashSet = CollectionsKt___CollectionsKt.toHashSet(listEmptyList);
            hashSet.addAll(new SSettingKey<List<? extends String>>() { // from class: X.0Osc
                {
                    new ArrayList();
                    new ArrayList();
                }
            }.getValue());
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(hashSet, 10));
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                arrayList.add(new CheckRequestBodyModel.TargetChannel((String) it.next()));
            }
        }
        linkedHashMap.put(geckoAccessKey, arrayList);
        OfflineResourceClient offlineResourceClient = OfflineResourceClient.INSTANCE;
        Application applicationLIZ = C442650HHg.LIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZ, "getApplication(...)");
        offlineResourceClient.init(applicationLIZ);
        ALogger.i("LiveGeckoClientImpl", "LiveGeckoClientImpl init end");
        this.LJ = new HashMap();
    }

    @Override // com.bytedance.android.livesdk.gecko.ILiveGeckoClient
    public final boolean deleteChannel(String channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        return ResLoadUtils.deleteChannel(this.LIZLLL, LiveGeckoConfig.getGeckoAccessKey(), channel);
    }

    @Override // com.bytedance.android.livesdk.gecko.ILiveGeckoClient
    public final String getChannelPath(String channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        return ResLoadUtils.getChannelPath(this.LIZLLL, LiveGeckoConfig.getGeckoAccessKey(), channel);
    }

    @Override // com.bytedance.android.livesdk.gecko.ILiveGeckoClient
    public final boolean resourceExist(String channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        return ResLoadUtils.checkExist(this.LIZLLL, LiveGeckoConfig.getGeckoAccessKey(), channel);
    }

    /* loaded from: classes25.dex */
    public static final class NetWorkImpl implements INetWork {
        public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(390));

        @Override // com.bytedance.geckox.net.INetWork
        public final Response doGet(String str) {
            HttpResponse httpResponseLIZ = ((IHostNetwork) this.LIZ.getValue()).get(str, CollectionsKt__CollectionsKt.emptyList()).LIZ();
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
            IHostNetwork iHostNetwork = (IHostNetwork) this.LIZ.getValue();
            List<NameValuePair> listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            if (str2 != null) {
                bytes = str2.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            } else {
                bytes = new byte[0];
            }
            HttpResponse httpResponseLIZ = iHostNetwork.post(str, listEmptyList, "application/json; charset=UTF-8", bytes).LIZ();
            Intrinsics.checkNotNullExpressionValue(httpResponseLIZ, "execute(...)");
            return LIZIZ(httpResponseLIZ);
        }

        @Override // com.bytedance.geckox.net.INetWork
        public final Response doPost(String str, List<Pair<String, String>> list) throws IOException {
            IHostNetwork iHostNetwork = (IHostNetwork) this.LIZ.getValue();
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
            HttpResponse httpResponseLIZ = iHostNetwork.post(str, listEmptyList, "application/x-www-form-urlencoded; charset=UTF-8", byteArrayOutputStream.toByteArray()).LIZ();
            Intrinsics.checkNotNullExpressionValue(httpResponseLIZ, "execute(...)");
            return LIZIZ(httpResponseLIZ);
        }

        @Override // com.bytedance.geckox.net.INetWork
        public final void downloadFile(String str, long j, BufferOutputStream bufferOutputStream) {
            if (bufferOutputStream == null) {
                return;
            }
            InputStream inputStream = ((IHostNetwork) this.LIZ.getValue()).downloadFileStreaming(false, (int) j, str, CollectionsKt__CollectionsKt.emptyList(), null).LIZ().LJFF;
            if (inputStream != null) {
                Throwable th = null;
                try {
                    ByteStreamsKt.copyTo(inputStream, bufferOutputStream, 2048);
                    CloseableKt.closeFinally(inputStream, null);
                } finally {
                }
            } else {
                ALogger.e("LiveGeckoClientImpl", "null stream!");
            }
        }
    }

    @Override // com.bytedance.android.livesdk.gecko.ILiveGeckoClient
    public final Long getChannelVersion(String channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        return (Long) ((HashMap) this.LIZJ.getChannelVersion()).get(channel);
    }

    /* loaded from: classes13.dex */
    public static final class RxExecutor implements Executor {
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            Single.just(runnable).subscribeOn(Schedulers.io()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(runnable, 46), 17), new AConsumerS106S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(80), 17));
        }
    }

    @Override // com.bytedance.android.livesdk.gecko.ILiveGeckoClient
    public final Long LIZ(String channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        String webcastAccessKey = LiveResourcesDistribution.INSTANCE.getWebcastAccessKey();
        String str = GeckoGlobalManager.inst().getAccessKeyDirs().get(webcastAccessKey);
        if (str != null) {
            return ResLoadUtils.getLatestChannelVersion(new File(str), webcastAccessKey, channel);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.gecko.ILiveGeckoClient
    public final boolean fileExists(String relativePath) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(relativePath, "relativePath");
        try {
            objCreateFailure = Boolean.valueOf(this.LIZJ.LIZ.LIZ(relativePath));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.ge.liv85", "fiexi2", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = bool;
        }
        return ((Boolean) objCreateFailure).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.gecko.ILiveGeckoClient
    public final void downloadGeckoSourceByUrl(String url) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            objCreateFailure = GeckoDebugTool.class.getMethod("handleScanResult", Uri.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.ge.liv85", "dowgecsobur", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            try {
                objCreateFailure = GeckoDebugTool.class.getMethod("downloadTargetChannelResourceUsingScan", Uri.class);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.li.ge.liv85", "dowgecsobur", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure);
            }
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Method method = (Method) objCreateFailure;
        if (method != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[]{Uri.parse(url)});
        }
    }

    @Override // com.bytedance.android.livesdk.gecko.ILiveGeckoClient
    public final void releaseOfflineResource(String url) {
        C1554810qSC c1554810qSC;
        Intrinsics.checkNotNullParameter(url, "url");
        if (!((HashMap) this.LJ).isEmpty() && (c1554810qSC = (C1554810qSC) ((HashMap) this.LJ).remove(url)) != null) {
            Iterator it = ((ArrayList) c1554810qSC.LIZJ.LIZIZ).iterator();
            while (it.hasNext()) {
                ((InterfaceC1540550q5C) it.next()).release();
            }
            List<C1554900qSL> list = C1554880qSJ.LIZ;
            if (list != null) {
                ((ArrayList) list).clear();
                C1554880qSJ.LIZ = null;
                ((ArrayList) C1554880qSJ.LIZIZ).clear();
            }
        }
    }

    @Override // com.bytedance.android.livesdk.gecko.ILiveGeckoClient
    public final Observable<ILiveGeckoClient.DownloadEntry> downloadGeckoSource(final ILiveGeckoClient.GeckoArgs args, final boolean z) {
        Intrinsics.checkNotNullParameter(args, "args");
        Observable<ILiveGeckoClient.DownloadEntry> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0q4y
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<ILiveGeckoClient.DownloadEntry> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                LiveGeckoClientImpl liveGeckoClientImpl = this.LIZ;
                GeckoClient geckoClient = liveGeckoClientImpl.LIZ;
                boolean z2 = z;
                ILiveGeckoClient.GeckoArgs geckoArgs = args;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String str = "";
                if (!TextUtils.isEmpty(geckoArgs.getVersion())) {
                    kotlin.Pair[] pairArr = new kotlin.Pair[1];
                    String version = geckoArgs.getVersion();
                    if (version == null) {
                        version = "";
                    }
                    pairArr[0] = TuplesKt.to("business_version", version);
                    linkedHashMap.put(LiveGeckoConfig.getGeckoAccessKey(), MapsKt__MapsKt.mutableMapOf(pairArr));
                }
                Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to(LiveGeckoConfig.getGeckoAccessKey(), CollectionsKt__CollectionsKt.arrayListOf(new CheckRequestBodyModel.TargetChannel(geckoArgs.getChannel()))));
                String geckoAccessKey = LiveGeckoConfig.getGeckoAccessKey();
                String channel = geckoArgs.getChannel();
                if (channel == null) {
                    channel = "";
                }
                String version2 = geckoArgs.getVersion();
                if (version2 == null) {
                    version2 = "";
                }
                ILiveGeckoClient.Cache cache = new ILiveGeckoClient.Cache(geckoAccessKey, channel, version2);
                if (!z2) {
                    Set<ILiveGeckoClient.Cache> set = C1540500q57.LIZ;
                    if (C1540500q57.LIZ.contains(cache)) {
                        String channel2 = geckoArgs.getChannel();
                        if (channel2 != null) {
                            str = channel2;
                        }
                        String channelPath = liveGeckoClientImpl.getChannelPath(str);
                        if (!TextUtils.isEmpty(channelPath)) {
                            File file = new File(channelPath);
                            boolean zExists = file.exists();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("gecko cache, channel exist: ");
                            sb.append(zExists);
                            sb.append("  ");
                            sb.append(file);
                            ALogger.i("LiveGeckoClientImpl", StringBuilderCache.release(sb));
                            if (zExists) {
                                String absolutePath = file.getAbsolutePath();
                                Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                                it.onNext(new ILiveGeckoClient.DownloadResultEntry(true, absolutePath));
                                it.onComplete();
                                return;
                            }
                        }
                    }
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("start to update [");
                sb2.append(geckoArgs.getChannel());
                sb2.append("] ");
                sb2.append(geckoArgs.getVersion());
                ALogger.i("LiveGeckoClientImpl", StringBuilderCache.release(sb2));
                Set<ILiveGeckoClient.Cache> set2 = C1540500q57.LIZ;
                Lazy<LiveGeckoClientImpl> lazy = LiveGeckoClientImpl.LJFF;
                String str2 = "default";
                if (C21203017rV.LIZ.getValue().booleanValue()) {
                    if (ServiceManager.getService(IHostBusiness.class) != null && ((IHostBusiness) ServiceManager.getService(IHostBusiness.class)).isHotsoonR()) {
                        str2 = "hotsoon";
                    } else if (LiveFlavorUtils.isDouyin) {
                        str2 = "aweme";
                    } else if (LiveFlavorUtils.isDylite) {
                        str2 = "awemelite";
                    }
                }
                C1540500q57.LIZ(geckoClient, str2, cache, linkedHashMap, mapMapOf, it, geckoArgs, new ALambdaS906S0100000_22(liveGeckoClientImpl, 226));
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    public final WebResourceResponse LIZJ(WebView webView, String str) {
        IBrowserService iBrowserService = (IBrowserService) ServiceManager.LJIIJ(IBrowserService.class);
        Context context = ((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).context();
        Intrinsics.checkNotNullExpressionValue(context, "context(...)");
        if (iBrowserService.enableDynamicWebOffline(context)) {
            if (str == null || str.length() == 0) {
                return null;
            }
            C1554810qSC c1554810qSCLIZIZ = (C1554810qSC) ((HashMap) this.LJ).get(str);
            if (c1554810qSCLIZIZ == null) {
                c1554810qSCLIZIZ = LIZIZ();
                ((HashMap) this.LJ).put(str, c1554810qSCLIZIZ);
            }
            c1554810qSCLIZIZ.LIZ(webView, str);
            return c1554810qSCLIZIZ.LIZ(webView, str);
        }
        C1554810qSC c1554810qSC = this.LIZIZ;
        if (c1554810qSC == null) {
            return null;
        }
        return c1554810qSC.LIZ(webView, str);
    }

    @Override // com.bytedance.android.livesdk.gecko.ILiveGeckoClient
    public final InputStream getInputStream(String relativePath, String channel) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(relativePath, "relativePath");
        Intrinsics.checkNotNullParameter(channel, "channel");
        try {
            objCreateFailure = this.LIZJ.LIZ(channel + '/' + relativePath);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.ge.liv85", "ginpstr1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (InputStream) objCreateFailure;
    }

    @Override // com.bytedance.android.livesdk.gecko.ILiveGeckoClient
    public final WebResourceResponse interceptRequest(WebView webView, String str) {
        if (new SSettingKey<Boolean>() { // from class: X.0rHC
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            return GlobalContainerOffline.INSTANCE.interceptRequest(webView, str);
        }
        if (ResourceLoaderHelper.INSTANCE.isNeedUseXResource(str)) {
            WebResourceResponse webResourceResponseLIZJ = null;
            if (str != null) {
                ResourceInfo resourceInfoLoadSyncOnlyGecko = OfflineResourceClient.INSTANCE.loadSyncOnlyGecko(str);
                if (resourceInfoLoadSyncOnlyGecko == null || (webResourceResponseLIZJ = resourceInfoLoadSyncOnlyGecko.getWebResourceResponse()) == null) {
                    webResourceResponseLIZJ = LIZJ(webView, str);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LiveGeckoClientImpl->XResource interceptRequest, url=");
                sb.append(str);
                sb.append(", response = ");
                sb.append(webResourceResponseLIZJ);
                ALogger.i("LiveGeckoClientImpl", StringBuilderCache.release(sb));
            }
            return webResourceResponseLIZJ;
        }
        WebResourceResponse webResourceResponseLIZJ2 = LIZJ(webView, str);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("LiveGeckoClientImpl->Falcon interceptRequest, url=");
        sb2.append(str);
        sb2.append(", response = ");
        sb2.append(webResourceResponseLIZJ2);
        ALogger.i("LiveGeckoClientImpl", StringBuilderCache.release(sb2));
        return webResourceResponseLIZJ2;
    }
}
