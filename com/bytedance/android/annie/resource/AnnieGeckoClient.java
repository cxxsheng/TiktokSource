package com.bytedance.android.annie.resource;

import X.C1482780oa1;
import X.C1482800oa3;
import X.C1484260ocP;
import X.C1536950pzO;
import X.C1540290q4m;
import X.C1540570q5E;
import X.C1540590q5G;
import X.C1540650q5M;
import X.C1554810qSC;
import X.InterfaceC1429010nBI;
import android.net.Uri;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.service.network.AnnieResponse;
import com.bytedance.android.annie.service.network.IAnnieNetworkService;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoConfig;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.geckox.buffer.stream.BufferOutputStream;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.net.INetWork;
import com.bytedance.geckox.net.Response;
import io.reactivex.Single;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* loaded from: classes26.dex */
public final class AnnieGeckoClient {
    public final C1540290q4m LIZ;
    public final File LIZIZ;
    public final GeckoClient LIZJ;
    public final C1540650q5M LIZLLL;
    public final String LJ;
    public final String LJFF;

    /* loaded from: classes25.dex */
    public static final class NetWorkImpl implements INetWork {
        public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(5));

        @Override // com.bytedance.geckox.net.INetWork
        public final Response doGet(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            AnnieResponse annieResponseExecute = ((IAnnieNetworkService) this.LIZ.getValue()).get(url, CollectionsKt__CollectionsKt.emptyList()).execute();
            Intrinsics.checkNotNullExpressionValue(annieResponseExecute, "hostNetwork.get(url, listOf()).execute()");
            return LIZIZ(annieResponseExecute);
        }

        public static Response LIZIZ(AnnieResponse annieResponse) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            List<Pair<String, String>> headers = annieResponse.getHeaders();
            Intrinsics.checkNotNullExpressionValue(headers, "headers");
            Iterator<T> it = headers.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                Object obj = pair.first;
                Intrinsics.checkNotNullExpressionValue(obj, "it.first");
                Object obj2 = pair.second;
                Intrinsics.checkNotNullExpressionValue(obj2, "it.second");
                linkedHashMap.put(obj, obj2);
            }
            byte[] body = annieResponse.getBody();
            Intrinsics.checkNotNullExpressionValue(body, "body");
            return new Response(linkedHashMap, new String(body, Charsets.UTF_8), annieResponse.getStatusCode(), annieResponse.getReason());
        }

        @Override // com.bytedance.geckox.net.INetWork
        public final Response doPost(String url, String str) {
            byte[] bytes;
            Intrinsics.checkNotNullParameter(url, "url");
            IAnnieNetworkService iAnnieNetworkService = (IAnnieNetworkService) this.LIZ.getValue();
            List<Pair<String, String>> listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            if (str != null) {
                bytes = str.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            } else {
                bytes = new byte[0];
            }
            AnnieResponse annieResponseExecute = iAnnieNetworkService.post(url, listEmptyList, "application/json; charset=UTF-8", bytes).execute();
            Intrinsics.checkNotNullExpressionValue(annieResponseExecute, "hostNetwork.post(\n      …)\n            ).execute()");
            return LIZIZ(annieResponseExecute);
        }

        @Override // com.bytedance.geckox.net.INetWork
        public final Response doPost(String url, List<Pair<String, String>> list) throws IOException {
            Intrinsics.checkNotNullParameter(url, "url");
            IAnnieNetworkService iAnnieNetworkService = (IAnnieNetworkService) this.LIZ.getValue();
            List<Pair<String, String>> listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    if (byteArrayOutputStream.size() > 0) {
                        byteArrayOutputStream.write(38);
                    }
                    String name = URLEncoder.encode((String) pair.first, "UTF-8");
                    String str = (String) pair.second;
                    if (str == null) {
                        str = "";
                    }
                    String value = URLEncoder.encode(str, "UTF-8");
                    Intrinsics.checkNotNullExpressionValue(name, "name");
                    Charset charsetForName = Charset.forName("UTF-8");
                    Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(\"UTF-8\")");
                    byte[] bytes = name.getBytes(charsetForName);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    byteArrayOutputStream.write(bytes);
                    byteArrayOutputStream.write(61);
                    Intrinsics.checkNotNullExpressionValue(value, "value");
                    Charset charsetForName2 = Charset.forName("UTF-8");
                    Intrinsics.checkNotNullExpressionValue(charsetForName2, "forName(\"UTF-8\")");
                    byte[] bytes2 = value.getBytes(charsetForName2);
                    Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                    byteArrayOutputStream.write(bytes2);
                }
            }
            AnnieResponse annieResponseExecute = iAnnieNetworkService.post(url, listEmptyList, "application/x-www-form-urlencoded; charset=UTF-8", byteArrayOutputStream.toByteArray()).execute();
            Intrinsics.checkNotNullExpressionValue(annieResponseExecute, "hostNetwork.post(\n      …)\n            ).execute()");
            return LIZIZ(annieResponseExecute);
        }

        @Override // com.bytedance.geckox.net.INetWork
        public final void downloadFile(String url, long j, BufferOutputStream bufferOutputStream) {
            Intrinsics.checkNotNullParameter(url, "url");
            if (bufferOutputStream == null) {
                return;
            }
            InputStream stream = ((IAnnieNetworkService) this.LIZ.getValue()).downloadFileStreaming(false, (int) j, url, CollectionsKt__CollectionsKt.emptyList(), null).execute().getStream();
            if (stream != null) {
                Throwable th = null;
                try {
                    ByteStreamsKt.copyTo(stream, bufferOutputStream, 2048);
                    CloseableKt.closeFinally(stream, null);
                } finally {
                }
            } else {
                C1484260ocP.LIZIZ("AnnieGeckoClientImpl", "null stream!", false);
            }
        }
    }

    public AnnieGeckoClient(C1540290q4m mGeckoConfig) {
        LinkedHashMap linkedHashMap;
        Intrinsics.checkNotNullParameter(mGeckoConfig, "mGeckoConfig");
        this.LIZ = mGeckoConfig;
        C1484260ocP.LIZLLL("AnnieGeckoClientImpl", "init start", false);
        String strLIZIZ = C1536950pzO.LIZIZ();
        this.LJ = strLIZIZ;
        File file = new File(C1536950pzO.LIZJ());
        this.LIZIZ = file;
        String strLIZ = C1536950pzO.LIZ(mGeckoConfig);
        this.LJFF = strLIZ;
        if (C1482800oa3.LIZIZ().LIZ.LIZ) {
            GeckoLogger.enable();
        }
        GeckoConfig.Builder builder = new GeckoConfig.Builder(C1482800oa3.LIZ());
        builder.accessKey(strLIZ);
        builder.allLocalAccessKeys(strLIZ);
        C1482800oa3.LIZIZ().getClass();
        builder.appVersion(C1482780oa1.LIZ.LIZLLL);
        C1482800oa3.LIZIZ().getClass();
        builder.appId(r1.LIZ);
        builder.host("gecko.zijieapi.com");
        builder.deviceId(strLIZIZ);
        builder.resRootDir(file);
        builder.netStack((INetWork) new NetWorkImpl());
        Executor executor = new Executor() { // from class: X.02Gt
            @Override // java.util.concurrent.Executor
            public final void execute(final Runnable runnable) {
                Single.just(runnable).subscribeOn(Schedulers.io()).subscribe(new Consumer() { // from class: X.01ce
                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj) {
                        Runnable runnable2 = runnable;
                        if (runnable2 != null) {
                            runnable2.run();
                        }
                    }
                }, new Consumer() { // from class: X.02Gu
                    @Override // io.reactivex.functions.Consumer
                    public final /* bridge */ /* synthetic */ void accept(Object obj) {
                    }
                });
            }
        };
        builder.checkUpdateExecutor(executor);
        builder.updateExecutor(executor);
        GeckoClient geckoClientCreate = GeckoClient.create(builder.build());
        Intrinsics.checkNotNullExpressionValue(geckoClientCreate, "Builder(AnnieManager.mAp…ient.create(it)\n        }");
        this.LIZJ = geckoClientCreate;
        ArrayList arrayList = new ArrayList();
        List<String> listLIZ = AnnieConfigSettingKeys.LIVE_OFFLINE_PATTERNS.LIZ();
        Intrinsics.checkNotNullExpressionValue(listLIZ, "LIVE_OFFLINE_PATTERNS.value");
        Iterator<T> it = listLIZ.iterator();
        while (it.hasNext()) {
            Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile((String) it.next());
            Intrinsics.checkNotNullExpressionValue(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile, "compile(it)");
            arrayList.add(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile);
        }
        C1540570q5E c1540570q5E = new C1540570q5E(C1482800oa3.LIZ());
        c1540570q5E.LIZIZ = this.LJFF;
        c1540570q5E.LJI = arrayList;
        c1540570q5E.LJII = CollectionsKt__CollectionsKt.mutableListOf(Uri.fromFile(this.LIZIZ));
        c1540570q5E.LJIIIZ = "gecko.zijieapi.com";
        c1540570q5E.LJIIIIZZ = this.LJ;
        c1540570q5E.LJIIJ = "cn";
        new C1554810qSC(new C1540590q5G(c1540570q5E));
        this.LIZLLL = new C1540650q5M(C1482800oa3.LIZ(), this.LIZIZ, this.LJFF);
        if (this.LIZ.LIZLLL) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put(this.LJFF, CollectionsKt__CollectionsKt.emptyList());
            Map<String, ? extends Object> map = this.LIZ.LIZJ;
            if (map != null) {
                linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                    linkedHashMap3.put(entry.getKey(), entry.getValue());
                }
                linkedHashMap.put(this.LJFF, linkedHashMap3);
            } else {
                linkedHashMap = null;
            }
            C1540290q4m c1540290q4m = this.LIZ;
            if (c1540290q4m.LIZIZ) {
                OptionCheckUpdateParams optionCheckUpdateParams = new OptionCheckUpdateParams();
                optionCheckUpdateParams.setCustomParam(linkedHashMap);
                optionCheckUpdateParams.setEnableThrottle(false);
                GeckoClient geckoClient = this.LIZJ;
                String str = this.LIZ.LIZ;
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                linkedHashMap4.put(this.LJFF, CollectionsKt__CollectionsKt.emptyList());
                geckoClient.checkUpdateMulti(str, linkedHashMap4, optionCheckUpdateParams);
            } else {
                this.LIZJ.checkUpdateMulti(c1540290q4m.LIZ, linkedHashMap2);
            }
        }
        InterfaceC1429010nBI interfaceC1429010nBI = (InterfaceC1429010nBI) Annie.LJIIIZ(InterfaceC1429010nBI.class, "host");
        ArrayList arrayList2 = new ArrayList();
        List<String> listLIZ2 = AnnieConfigSettingKeys.LIVE_GURD_PATTERNS.LIZ();
        Intrinsics.checkNotNullExpressionValue(listLIZ2, "LIVE_GURD_PATTERNS.value");
        Iterator<T> it2 = listLIZ2.iterator();
        while (it2.hasNext()) {
            Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile((String) it2.next());
            Intrinsics.checkNotNullExpressionValue(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile2, "compile(it)");
            arrayList2.add(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile2);
        }
        interfaceC1429010nBI.O2(arrayList2);
        C1484260ocP.LIZLLL("AnnieGeckoClientImpl", "init end", false);
    }
}
