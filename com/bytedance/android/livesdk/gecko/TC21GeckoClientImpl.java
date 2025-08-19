package com.bytedance.android.livesdk.gecko;

import O.O;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.gecko.ILiveGeckoClient;
import com.bytedance.android.livesdk.gecko.TC21GeckoClient;
import com.bytedance.android.livesdk.gecko.TC21GeckoClientImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoConfig;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.bytedance.geckox.utils.ResLoadUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS504S0200000_31;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class TC21GeckoClientImpl implements TC21GeckoClient {
    public GeckoClient LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(74));
    public String LIZJ = "";
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 71));

    @Override // com.bytedance.android.livesdk.gecko.TC21GeckoClient
    public final Observable<ILiveGeckoClient.DownloadEntry> downloadGeckoSource(final TC21GeckoClient.GeckoArgs args, final boolean z) {
        GeckoClient geckoClientCreate;
        Intrinsics.checkNotNullParameter(args, "args");
        if (Intrinsics.areEqual(args.getAccessKey(), "")) {
            Observable<ILiveGeckoClient.DownloadEntry> observableError = Observable.error(new RuntimeException("access key is empty"));
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
            return observableError;
        }
        if (!Intrinsics.areEqual(this.LIZJ, args.getAccessKey())) {
            String accessKey = args.getAccessKey();
            try {
                TC21GeckoClientImpl$createGeckoClient$executor$1 tC21GeckoClientImpl$createGeckoClient$executor$1 = new Executor() { // from class: com.bytedance.android.livesdk.gecko.TC21GeckoClientImpl$createGeckoClient$executor$1
                    @Override // java.util.concurrent.Executor
                    public final void execute(Runnable runnable) {
                        Observable.just(runnable).subscribeOn(Schedulers.io()).subscribe(new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(218), 336), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(219), 336));
                    }
                };
                GeckoConfig.Builder builder = new GeckoConfig.Builder((Context) this.LIZIZ.getValue());
                builder.host("gecko.zijieapi.com");
                builder.appId(((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).appId());
                String versionName = ((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).getVersionName();
                Intrinsics.checkNotNullExpressionValue(versionName, "getVersionName(...)");
                builder.appVersion(versionName);
                builder.allLocalAccessKeys(accessKey);
                builder.region("CN");
                builder.accessKey(accessKey);
                String serverDeviceId = ((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).getServerDeviceId();
                if (serverDeviceId == null || StringsKt__StringsKt.isBlank(serverDeviceId)) {
                    serverDeviceId = "test";
                }
                builder.deviceId(serverDeviceId);
                builder.resRootDir((File) this.LIZLLL.getValue());
                builder.updateExecutor((Executor) tC21GeckoClientImpl$createGeckoClient$executor$1);
                builder.checkUpdateExecutor((Executor) tC21GeckoClientImpl$createGeckoClient$executor$1);
                geckoClientCreate = GeckoClient.create(builder.build());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ge.tc2", "cgeccli", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("AAM.Source.TC21GeckoClientImpl", O.C("create gecko client failed with exception:", Log.getStackTraceString(e)));
                geckoClientCreate = null;
            }
            this.LIZ = geckoClientCreate;
            this.LIZJ = args.getAccessKey();
        }
        final GeckoClient geckoClient = this.LIZ;
        if (geckoClient == null) {
            Observable<ILiveGeckoClient.DownloadEntry> observableError2 = Observable.error(new RuntimeException("client is null"));
            Intrinsics.checkNotNullExpressionValue(observableError2, "error(...)");
            return observableError2;
        }
        if (TextUtils.isEmpty(args.getChannel())) {
            Observable<ILiveGeckoClient.DownloadEntry> observableError3 = Observable.error(new RuntimeException("channel is empty"));
            Intrinsics.checkNotNullExpressionValue(observableError3, "error(...)");
            return observableError3;
        }
        Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0q52
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<ILiveGeckoClient.DownloadEntry> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                TC21GeckoClientImpl tC21GeckoClientImpl = this.LIZ;
                GeckoClient geckoClient2 = geckoClient;
                TC21GeckoClient.GeckoArgs geckoArgs = args;
                boolean z2 = z;
                tC21GeckoClientImpl.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String str = "";
                if (!TextUtils.isEmpty(geckoArgs.getVersion())) {
                    Pair[] pairArr = new Pair[1];
                    String version = geckoArgs.getVersion();
                    if (version == null) {
                        version = "";
                    }
                    pairArr[0] = TuplesKt.to("business_version", version);
                    linkedHashMap.put(geckoArgs.getAccessKey(), MapsKt__MapsKt.mutableMapOf(pairArr));
                }
                Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to(geckoArgs.getAccessKey(), CollectionsKt__CollectionsKt.arrayListOf(new CheckRequestBodyModel.TargetChannel(geckoArgs.getChannel()))));
                String accessKey2 = geckoArgs.getAccessKey();
                String channel = geckoArgs.getChannel();
                if (channel == null) {
                    channel = "";
                }
                String version2 = geckoArgs.getVersion();
                if (version2 == null) {
                    version2 = "";
                }
                ILiveGeckoClient.Cache cache = new ILiveGeckoClient.Cache(accessKey2, channel, version2);
                Set<ILiveGeckoClient.Cache> set = C1540500q57.LIZ;
                if (C1540500q57.LIZ.contains(cache) && z2) {
                    String channelPath = ResLoadUtils.getChannelPath((File) tC21GeckoClientImpl.LIZLLL.getValue(), geckoArgs.getAccessKey(), geckoArgs.getChannel());
                    if (channelPath != null) {
                        str = channelPath;
                    }
                    File file = new File(str);
                    boolean zExists = file.exists();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("gecko cache, file exist: ");
                    sb.append(zExists);
                    sb.append("  ");
                    sb.append(file);
                    ALogger.i("AAM.Source.TC21GeckoClientImpl", StringBuilderCache.release(sb));
                    if (zExists) {
                        String absolutePath = file.getAbsolutePath();
                        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                        it.onNext(new ILiveGeckoClient.DownloadResultEntry(true, absolutePath));
                        it.onComplete();
                        return;
                    }
                }
                C1540500q57.LIZ(geckoClient2, "default", cache, linkedHashMap, mapMapOf, it, new ILiveGeckoClient.GeckoArgs(geckoArgs.getChannel(), geckoArgs.getVersion()), new ALambdaS504S0200000_31(tC21GeckoClientImpl, geckoArgs, 13));
            }
        });
        final ALambdaS915S0100000_31 aLambdaS915S0100000_31 = new ALambdaS915S0100000_31(args, 44);
        Observable<ILiveGeckoClient.DownloadEntry> observableFlatMap = observableCreate.flatMap(new Function(aLambdaS915S0100000_31) { // from class: X.0q53
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aLambdaS915S0100000_31, "function");
                this.a = aLambdaS915S0100000_31;
            }

            @Override // io.reactivex.functions.Function
            public final /* synthetic */ Object apply(Object obj) {
                return this.a.invoke(obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableFlatMap, "flatMap(...)");
        return observableFlatMap;
    }
}
