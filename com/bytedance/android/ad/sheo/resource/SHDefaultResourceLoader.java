package com.bytedance.android.ad.sheo.resource;

import X.C1544500qBZ;
import X.C1561110qcM;
import X.InterfaceC1561080qcJ;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.util.Pair;
import com.bytedance.android.ad.sdk.api.IAppContextDepend;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.ForestConfig;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.Scene;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoConfig;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.bytedance.geckox.model.LocalPackageModel;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.ALambdaS109S0400000_31;
import kotlin.jvm.internal.ALambdaS347S0300000_31;
import kotlin.jvm.internal.ALambdaS504S0200000_31;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class SHDefaultResourceLoader {
    public static final Companion Companion = new Companion();
    public final Lazy mGeckoAgent$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(14));
    public final Lazy mAccessKey$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(13));

    public static final class Companion {
    }

    public static final class LynxResourceConfig {
        public final String bundle;
        public final String cdnUrl;
        public final String channel;
        public final int dynamic;

        public final String getBundle() {
            return this.bundle;
        }

        public final String getCdnUrl() {
            return this.cdnUrl;
        }

        public final String getChannel() {
            return this.channel;
        }

        public final int getDynamic() {
            return this.dynamic;
        }

        public LynxResourceConfig() {
            this(null, null, null, 0);
        }

        public LynxResourceConfig(String str, String str2, String str3, int i) {
            this.channel = str;
            this.bundle = str2;
            this.cdnUrl = str3;
            this.dynamic = i;
        }
    }

    private final String getMAccessKey() {
        return (String) this.mAccessKey$delegate.getValue();
    }

    private final InterfaceC1561080qcJ getMGeckoAgent() {
        return (InterfaceC1561080qcJ) this.mGeckoAgent$delegate.getValue();
    }

    /* loaded from: classes.dex */
    public static final class CheckUpdateListener extends GeckoUpdateListener {
        public final String ak;
        public final String channel;
        public final Function2<Boolean, String, Unit> listener;

        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
        public void onLocalNewestVersion(LocalPackageModel localPackageModel) {
            super.onLocalNewestVersion(localPackageModel);
            this.listener.invoke(Boolean.TRUE, null);
        }

        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
        public void onActivateFail(UpdatePackage updatePackage, Throwable th) {
            String message;
            Function2<Boolean, String, Unit> function2 = this.listener;
            Boolean bool = Boolean.FALSE;
            if (th != null) {
                message = th.getMessage();
            } else {
                message = null;
            }
            function2.invoke(bool, message);
        }

        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
        public void onCheckServerVersionFail(Map<String, List<Pair<String, Long>>> map, Throwable th) {
            String message;
            Function2<Boolean, String, Unit> function2 = this.listener;
            Boolean bool = Boolean.FALSE;
            if (th != null) {
                message = th.getMessage();
            } else {
                message = null;
            }
            function2.invoke(bool, message);
        }

        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
        public void onDownloadFail(UpdatePackage updatePackage, Throwable th) {
            String message;
            Function2<Boolean, String, Unit> function2 = this.listener;
            Boolean bool = Boolean.FALSE;
            if (th != null) {
                message = th.getMessage();
            } else {
                message = null;
            }
            function2.invoke(bool, message);
        }

        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
        public void onUpdateFailed(String str, Throwable th) {
            String message;
            Function2<Boolean, String, Unit> function2 = this.listener;
            Boolean bool = Boolean.FALSE;
            if (th != null) {
                message = th.getMessage();
            } else {
                message = null;
            }
            function2.invoke(bool, message);
        }

        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
        public void onUpdateSuccess(String channel, long j) {
            Intrinsics.checkNotNullParameter(channel, "channel");
            this.listener.invoke(Boolean.TRUE, null);
        }

        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
        public void onCheckServerVersionSuccess(Map<String, List<Pair<String, Long>>> map, Map<String, List<UpdatePackage>> map2) {
            List<UpdatePackage> list;
            List<Pair<String, Long>> list2;
            if (this.channel != null) {
                if (map != null && (list2 = map.get(this.ak)) != null) {
                    Iterator<T> it = list2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (Intrinsics.areEqual(((Pair) next).first, this.channel)) {
                            if (next != null) {
                                return;
                            }
                        }
                    }
                }
                if (map2 != null && (list = map2.get(this.ak)) != null) {
                    Iterator<T> it2 = list.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next2 = it2.next();
                        if (Intrinsics.areEqual(((UpdatePackage) next2).getChannel(), this.channel)) {
                            if (next2 != null) {
                                return;
                            }
                        }
                    }
                }
            }
            this.listener.invoke(Boolean.FALSE, "check server version error");
        }

        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
        public void onCheckRequestIntercept(int i, Map<String, List<Pair<String, Long>>> map, Throwable th) {
            String message;
            Function2<Boolean, String, Unit> function2 = this.listener;
            Boolean bool = Boolean.FALSE;
            if (th != null) {
                message = th.getMessage();
            } else {
                message = null;
            }
            function2.invoke(bool, message);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public CheckUpdateListener(String ak, String str, Function2<? super Boolean, ? super String, Unit> listener) {
            Intrinsics.checkNotNullParameter(ak, "ak");
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.ak = ak;
            this.channel = str;
            this.listener = listener;
        }
    }

    public final InputStream loadGeckoFileStream(LynxResourceConfig lynxResourceConfig) {
        String bundle;
        InterfaceC1561080qcJ mGeckoAgent;
        String channel = lynxResourceConfig.getChannel();
        if (channel == null || (bundle = lynxResourceConfig.getBundle()) == null || (mGeckoAgent = getMGeckoAgent()) == null) {
            return null;
        }
        return mGeckoAgent.getInputStream(channel, bundle);
    }

    private final String getSourceUrl(Uri uri) {
        if (uri.isHierarchical()) {
            String queryParameter = uri.getQueryParameter("surl");
            if (queryParameter != null && queryParameter.length() > 0) {
                return queryParameter;
            }
            String queryParameter2 = uri.getQueryParameter("url");
            if (queryParameter2 != null && queryParameter2.length() > 0) {
                return queryParameter2;
            }
            return null;
        }
        return null;
    }

    private final LynxResourceConfig urlToResourceConfig(Uri uri) {
        Integer intOrNull;
        if (!Intrinsics.areEqual(uri.getScheme(), "http") && !Intrinsics.areEqual(uri.getScheme(), "https")) {
            if (!uri.isHierarchical()) {
                return new LynxResourceConfig(null, null, null, 0);
            }
            String sourceUrl = getSourceUrl(uri);
            String queryParameter = uri.getQueryParameter("channel");
            String queryParameter2 = uri.getQueryParameter("bundle");
            int iIntValue = 1;
            if (queryParameter == null || queryParameter.length() == 0 || queryParameter2 == null || queryParameter2.length() == 0) {
                kotlin.Pair<String, String> channelBundleFromSUrl = getChannelBundleFromSUrl(sourceUrl);
                queryParameter2 = null;
                if (channelBundleFromSUrl != null) {
                    queryParameter = channelBundleFromSUrl.getFirst();
                    queryParameter2 = channelBundleFromSUrl.getSecond();
                } else {
                    queryParameter = null;
                }
            }
            String queryParameter3 = uri.getQueryParameter("dynamic");
            if (queryParameter3 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter3)) != null) {
                iIntValue = intOrNull.intValue();
            }
            return new LynxResourceConfig(queryParameter, queryParameter2, sourceUrl, iIntValue);
        }
        return new LynxResourceConfig(null, null, uri.toString(), 0);
    }

    private final kotlin.Pair<String, String> getChannelBundleFromSUrl(String str) {
        Object objCreateFailure;
        Uri uri;
        if (str == null) {
            return null;
        }
        try {
            uri = Uri.parse(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ad.sheo.res2.SHDefaultResourceLoader", "getChannelBundleFromSUrl", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!uri.isHierarchical()) {
            return null;
        }
        List<String> pathSegments = uri.getPathSegments();
        int size = pathSegments.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            if (Intrinsics.areEqual(pathSegments.get(i), "gecko") && Intrinsics.areEqual(pathSegments.get(i + 1), "resource")) {
                String str2 = pathSegments.get(i + 2);
                if (str2 != null && str2.length() != 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("/gecko/resource/");
                    sb.append(str2);
                    sb.append('/');
                    String strRelease = StringBuilderCache.release(sb);
                    String strSubstring = str.substring(StringsKt__StringsKt.indexOf$default((CharSequence) str, strRelease, 0, false, 6, (Object) null) + strRelease.length());
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
                    return TuplesKt.to(str2, strSubstring);
                }
            } else {
                i++;
            }
        }
        objCreateFailure = Unit.INSTANCE;
        Result.m1866constructorimpl(objCreateFailure);
        Result.m1869exceptionOrNullimpl(objCreateFailure);
        return null;
    }

    public final ResourceResult toResult(InputStream inputStream, Throwable th) {
        return new ResourceResult(inputStream, null, th);
    }

    public final void loadResource(String str, ResourceLoadCallback callback) {
        String bundle;
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(callback, "callback");
        InterfaceC1561080qcJ mGeckoAgent = getMGeckoAgent();
        if (str != null && mGeckoAgent != null) {
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(templateUrl)");
            LynxResourceConfig lynxResourceConfigUrlToResourceConfig = urlToResourceConfig(uri);
            callback.onStartGetResultFromGecko();
            String channel = lynxResourceConfigUrlToResourceConfig.getChannel();
            if (channel != null && channel.length() != 0 && (bundle = lynxResourceConfigUrlToResourceConfig.getBundle()) != null && bundle.length() != 0) {
                try {
                    fromGecko(mGeckoAgent, lynxResourceConfigUrlToResourceConfig, new ALambdaS109S0400000_31(callback, this, mGeckoAgent, lynxResourceConfigUrlToResourceConfig, 0));
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.ad.sheo.res2.SHDefaultResourceLoader", "lores2", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    String message = thM1869exceptionOrNullimpl.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    callback.onFailGetResultFromGecko(message);
                    callback.onResult(toResult(loadGeckoFileStream(lynxResourceConfigUrlToResourceConfig), thM1869exceptionOrNullimpl));
                    return;
                }
                return;
            }
            fromCDN(mGeckoAgent, lynxResourceConfigUrlToResourceConfig, callback);
            return;
        }
        callback.onResult(toResult(null, null));
    }

    private final void checkUpdate(InterfaceC1561080qcJ interfaceC1561080qcJ, String str, Function2<? super Boolean, ? super String, Unit> function2) {
        HashMap map = new HashMap();
        map.put(getMAccessKey(), CollectionsKt__CollectionsKt.arrayListOf(new CheckRequestBodyModel.TargetChannel(str)));
        GeckoClient geckoClientLIZLLL = interfaceC1561080qcJ.LIZLLL();
        if (geckoClientLIZLLL != null) {
            geckoClientLIZLLL.checkUpdateMulti(map, new CheckUpdateListener(getMAccessKey(), str, function2));
        }
    }

    public final void fromCDN(InterfaceC1561080qcJ interfaceC1561080qcJ, LynxResourceConfig lynxResourceConfig, ResourceLoadCallback resourceLoadCallback) {
        Object objCreateFailure;
        resourceLoadCallback.onStartGetResultFromCdn();
        try {
            loadWithForest(interfaceC1561080qcJ, lynxResourceConfig, new ALambdaS504S0200000_31(resourceLoadCallback, lynxResourceConfig, 1), new ALambdaS915S0100000_31(resourceLoadCallback, 9));
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ad.sheo.res2.SHDefaultResourceLoader", "fromCDN", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            resourceLoadCallback.onFailGetResultFromCdn(thM1869exceptionOrNullimpl.getMessage());
            resourceLoadCallback.onResult(new ResourceResult(null, null, thM1869exceptionOrNullimpl));
        }
    }

    private final void fromGecko(InterfaceC1561080qcJ interfaceC1561080qcJ, LynxResourceConfig lynxResourceConfig, Function1<? super ResourceResult, Unit> function1) {
        String channel = lynxResourceConfig.getChannel();
        String bundle = lynxResourceConfig.getBundle();
        if (channel != null && bundle != null) {
            int dynamic = lynxResourceConfig.getDynamic();
            if (dynamic != 1) {
                if (dynamic != 2) {
                    if (dynamic != 3) {
                        function1.invoke(toResult(loadGeckoFileStream(lynxResourceConfig), null));
                        return;
                    }
                } else {
                    checkUpdate(interfaceC1561080qcJ, channel, new ALambdaS347S0300000_31(this, (SHDefaultResourceLoader) lynxResourceConfig, (LynxResourceConfig) function1, (Function1<? super ResourceResult, Unit>) 1));
                    return;
                }
            }
            if (interfaceC1561080qcJ.LIZIZ(channel, bundle)) {
                function1.invoke(toResult(loadGeckoFileStream(lynxResourceConfig), null));
                interfaceC1561080qcJ.LJ(CollectionsKt__CollectionsKt.arrayListOf(channel));
                return;
            } else {
                if (lynxResourceConfig.getDynamic() == 3) {
                    function1.invoke(toResult(null, new Exception("file not exist, dynamic=CHECK_UPDATE_ASYNC")));
                    interfaceC1561080qcJ.LJ(CollectionsKt__CollectionsKt.arrayListOf(channel));
                    return;
                }
                String cdnUrl = lynxResourceConfig.getCdnUrl();
                if (cdnUrl != null && cdnUrl.length() != 0) {
                    function1.invoke(toResult(null, new Exception("gecko resource hasn't downloaded")));
                }
                checkUpdate(interfaceC1561080qcJ, channel, new ALambdaS347S0300000_31(lynxResourceConfig, (LynxResourceConfig) function1, (Function1<? super ResourceResult, Unit>) this, (SHDefaultResourceLoader) 0));
                return;
            }
        }
        function1.invoke(toResult(null, null));
    }

    private final void loadWithForest(InterfaceC1561080qcJ interfaceC1561080qcJ, LynxResourceConfig lynxResourceConfig, Function1<? super C1561110qcM, Unit> function1, Function1<? super Throwable, Unit> function12) {
        Application application;
        GeckoConfig config;
        String cdnUrl = lynxResourceConfig.getCdnUrl();
        if (cdnUrl == null) {
            function12.invoke(new Throwable("cdnurl is null"));
            return;
        }
        RequestParams requestParams = new RequestParams(Scene.LYNX_TEMPLATE);
        requestParams.LIZLLL = true;
        requestParams.setEnableMemoryCache(Boolean.TRUE);
        requestParams.setAccessKey(getMAccessKey());
        IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
        if (iHostContextDepend != null && iHostContextDepend.isDebuggable()) {
            requestParams.setOnlyOnline(true);
            Boolean bool = Boolean.FALSE;
            requestParams.setEnableMemoryCache(bool);
            requestParams.setEnableCDNCache(bool);
        }
        String strHandleSchemaCase = ResourceWrapper.INSTANCE.handleSchemaCase(cdnUrl, requestParams, null);
        if (!Intrinsics.areEqual(strHandleSchemaCase, cdnUrl)) {
            requestParams.LIZIZ().put("resource_url", cdnUrl);
        }
        Context applicationContext = null;
        IAppContextDepend iAppContextDepend = (IAppContextDepend) BDASdkServiceManager.Companion.getService(IAppContextDepend.class, null);
        if (iAppContextDepend != null) {
            applicationContext = iAppContextDepend.getApplicationContext();
        }
        if ((applicationContext instanceof Application) && (application = (Application) applicationContext) != null) {
            GeckoClient geckoClientLIZLLL = interfaceC1561080qcJ.LIZLLL();
            if (geckoClientLIZLLL != null && (config = geckoClientLIZLLL.getConfig()) != null) {
                String accessKey = config.getAccessKey();
                Intrinsics.checkNotNullExpressionValue(accessKey, "it.accessKey");
                String absolutePath = config.getResRootDir().getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "it.resRootDir.absolutePath");
                long appId = config.getAppId();
                String appVersion = config.getAppVersion();
                Intrinsics.checkNotNullExpressionValue(appVersion, "it.appVersion");
                String deviceId = config.getDeviceId();
                Intrinsics.checkNotNullExpressionValue(deviceId, "it.deviceId");
                String region = config.getRegion();
                if (region == null) {
                    region = "cn";
                }
                com.bytedance.forest.model.GeckoConfig geckoConfig = new com.bytedance.forest.model.GeckoConfig(appId, accessKey, absolutePath, appVersion, deviceId, region, false);
                String host = config.getHost();
                Intrinsics.checkNotNullExpressionValue(host, "it.host");
                ForestConfig forestConfig = new ForestConfig(host, geckoConfig, MapsKt__MapsKt.mutableMapOf(TuplesKt.to(getMAccessKey(), geckoConfig)));
                forestConfig.setEnableNegotiation(true);
                new Forest(application, forestConfig).fetchResourceAsync(strHandleSchemaCase, requestParams, new ALambdaS504S0200000_31((Function1) function12, (Function1<? super Throwable, Unit>) function1, (Function1<? super C1561110qcM, Unit>) 2));
                return;
            }
            function12.invoke(new Throwable("build forestConfig failed"));
            return;
        }
        function12.invoke(new Throwable("application is null"));
    }
}
