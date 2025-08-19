package com.bytedance.android.ec.core.address;

import X.C1175440gaJ;
import X.C155P;
import X.C1F71;
import X.C1F72;
import X.C1F75;
import X.C2305121F4p;
import X.C2339441Gb5;
import X.C2339501GbB;
import X.C2339531GbE;
import X.C2339571GbI;
import X.C2339601GbL;
import X.C5804027z;
import X.C786650Umi;
import Y.AConsumerS128S0100000_41;
import Y.AFunctionS482S0100000_51;
import android.net.Uri;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.address.AddressSDK;
import com.bytedance.android.ec.core.address.AddressSDKLightLocateAB;
import com.bytedance.android.ec.core.address.AddressSDKLog;
import com.bytedance.android.ec.core.address.AddressSDKLog$e$1;
import com.bytedance.android.ec.core.address.api.AddressApi;
import com.bytedance.android.ec.core.address.api.AddressItemVO;
import com.bytedance.android.ec.core.address.api.GetAddressResponse;
import com.bytedance.android.ec.core.address.api.RecommendAddressConfig;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.core.utils.ThreadUtilKt;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.host.api.location.ECLocation;
import com.bytedance.android.ec.host.api.location.IECSubmitListener;
import com.bytedance.android.ec.host.api.location.IHostLocationService;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.sdk.helper.ECBaseHostService;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.shopping.api.address.AddressResult;
import com.bytedance.android.shopping.api.address.AddressResultItem;
import com.bytedance.android.shopping.api.address.IResultCallback;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS399S0000000_41;
import kotlin.jvm.internal.AFLambdaS411S0000000_51;
import kotlin.jvm.internal.ALambdaS166S1100000_41;
import kotlin.jvm.internal.ALambdaS175S1100000_51;
import kotlin.jvm.internal.ALambdaS196S1200000_51;
import kotlin.jvm.internal.ALambdaS225S1100000_51;
import kotlin.jvm.internal.ALambdaS29S1101000_41;
import kotlin.jvm.internal.ALambdaS32S1101000_51;
import kotlin.jvm.internal.ALambdaS92S1000000_41;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class AddressSDK {
    public static final AddressSDK LIZ = new AddressSDK();
    public static final C2339441Gb5 LIZIZ = new C2339441Gb5();
    public static final C786650Umi LIZJ = new C786650Umi();
    public static final C2305121F4p LIZLLL = new C2305121F4p();
    public static boolean LJ;
    public static final Lazy LJFF;
    public static final Lazy LJI;
    public static Boolean LJII;
    public static volatile Boolean LJIIIIZZ;
    public static ECLocation LJIIIZ;

    public static boolean LJIILJJIL() {
        return ((Boolean) LJI.getValue()).booleanValue();
    }

    public static IHostLocationService LJIIJ() {
        if (LIZIZ.LJI.LJI()) {
            return DefaultLocationHostService.a;
        }
        return ECBaseHostService.INSTANCE.getLocationService();
    }

    public static boolean LJIILL() {
        IHostLocationService iHostLocationServiceLJIIJ = LJIIJ();
        if (iHostLocationServiceLJIIJ != null) {
            boolean zIsLocationEnabled = iHostLocationServiceLJIIJ.isLocationEnabled();
            LJII = Boolean.valueOf(zIsLocationEnabled);
            return zIsLocationEnabled;
        }
        return false;
    }

    public static boolean LIZLLL() {
        ECLocation locationFromCache;
        IHostLocationService iHostLocationServiceLJIIJ = LJIIJ();
        if (iHostLocationServiceLJIIJ != null) {
            locationFromCache = iHostLocationServiceLJIIJ.getLocationFromCache("bpea-ecom_address_sdk_trylocate_only_cache", "auom");
        } else {
            locationFromCache = null;
        }
        if (locationFromCache == null) {
            return true;
        }
        ECLocation eCLocation = LJIIIZ;
        if (eCLocation == null) {
            LJIIIZ = locationFromCache;
            return true;
        }
        LJIIIZ = locationFromCache;
        if (C2339531GbE.LIZ(eCLocation, locationFromCache) > LIZIZ.LJI.LIZIZ().LIZIZ()) {
            return true;
        }
        return false;
    }

    public final synchronized void LJIL() {
        if (LJ) {
            C2339441Gb5 c2339441Gb5 = LIZIZ;
            if (!c2339441Gb5.LJIIIZ) {
                c2339441Gb5.LJIIIZ = true;
                Single.fromCallable(new Callable() { // from class: X.1Gb4
                    @Override // java.util.concurrent.Callable
                    public final Object call() throws JSONException {
                        boolean z;
                        int iIntValue;
                        IHostLocationService iHostLocationServiceLJIIJ;
                        AddressSDK addressSDK = AddressSDK.LIZ;
                        C2339441Gb5 c2339441Gb52 = AddressSDK.LIZIZ;
                        c2339441Gb52.getClass();
                        String address_sdk_config = ECSettingKeys.getADDRESS_SDK_CONFIG();
                        if (address_sdk_config != null && address_sdk_config.length() != 0) {
                            z = false;
                        } else {
                            z = true;
                        }
                        ECLocation locationFromCache = null;
                        if (z) {
                            C155P.LIZJ(null, true);
                            AddressSDKLog.LIZ("init setting empty", false);
                        } else {
                            try {
                                C2339481Gb9 c2339481Gb9 = (C2339481Gb9) GsonUtil.fromJson(address_sdk_config, C2339481Gb9.class);
                                if (c2339481Gb9 != null) {
                                    c2339441Gb52.LJI = c2339481Gb9;
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.e.co.add.add31", "pa", "java/lang/Throwable", ProfileManager.VERSION);
                                C155P.LIZJ(th.getMessage(), false);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("init setting exception ");
                                sb.append(th.getMessage());
                                String msg = StringBuilderCache.release(sb);
                                Intrinsics.checkNotNullParameter(msg, "msg");
                                ThreadUtilKt.LIZ(new AddressSDKLog$e$1(msg, System.currentTimeMillis(), th));
                            }
                        }
                        c2339441Gb52.LJFF = ECBaseHostService.INSTANCE.getIECSPService().getLong("ec_address_dialog_stat_timestamp", 0L);
                        c2339441Gb52.LIZ();
                        c2339441Gb52.LJII = true;
                        C2305121F4p c2305121F4p = AddressSDK.LIZLLL;
                        Integer numLJ = AddressSDK.LIZIZ.LJI.LIZ().LJ();
                        if (numLJ != null) {
                            iIntValue = numLJ.intValue();
                        } else {
                            iIntValue = 50;
                        }
                        c2305121F4p.LIZIZ = iIntValue;
                        if (AddressSDK.LJIILJJIL()) {
                            IHostLocationService iHostLocationServiceLJIIJ2 = AddressSDK.LJIIJ();
                            if (iHostLocationServiceLJIIJ2 != null) {
                                locationFromCache = iHostLocationServiceLJIIJ2.getLocationFromCache("bpea-ecom_address_sdk_trylocate_only_cache", "auom");
                            }
                            AddressSDK.LJIIIZ = locationFromCache;
                        }
                        IHostLocationService iHostLocationServiceLJIIJ3 = AddressSDK.LJIIJ();
                        if (iHostLocationServiceLJIIJ3 != null) {
                            iHostLocationServiceLJIIJ3.addSubmitNotification("bpea-ecom_address_sdk_listen_submit", "nclf", new IECSubmitListener() { // from class: X.1Gb3
                                @Override // com.bytedance.android.ec.host.api.location.IECSubmitListener
                                public final void onSubmit(ECLocation eCLocation) throws JSONException {
                                    AddressSDK addressSDK2 = AddressSDK.LIZ;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("on location change: coldStart=");
                                    C2339441Gb5 c2339441Gb53 = AddressSDK.LIZIZ;
                                    sb2.append(c2339441Gb53.LJII);
                                    sb2.append(" warmStart=");
                                    sb2.append(c2339441Gb53.LJIIIIZZ);
                                    AddressSDKLog.LIZ(StringBuilderCache.release(sb2), false);
                                    if (c2339441Gb53.LJII) {
                                        if (!AddressSDK.LJIILJJIL() || AddressSDK.LIZLLL()) {
                                            AddressSDK.LJFF(addressSDK2, "cool_start", "address_rec_cb2", false, null, 26);
                                        }
                                        c2339441Gb53.LJII = false;
                                        return;
                                    }
                                    if (!c2339441Gb53.LJIIIIZZ) {
                                        return;
                                    }
                                    if (!AddressSDK.LJIILJJIL() || AddressSDK.LIZLLL()) {
                                        AddressSDK.LJFF(addressSDK2, "front_change", null, false, null, 30);
                                    }
                                    c2339441Gb53.LJIIIIZZ = false;
                                }
                            });
                        }
                        Lazy<AddressSDKLightLocateAB> lazy = AddressSDKLightLocateAB.LJ;
                        if (lazy.getValue().LIZJ() && (iHostLocationServiceLJIIJ = AddressSDK.LJIIJ()) != null) {
                            iHostLocationServiceLJIIJ.addLightLocationSubmitNotification(new IECSubmitListener() { // from class: X.1Gb2
                                @Override // com.bytedance.android.ec.host.api.location.IECSubmitListener
                                public final void onSubmit(ECLocation eCLocation) throws JSONException {
                                    AddressSDK addressSDK2 = AddressSDK.LIZ;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("on light location change: coldStart=");
                                    C2339441Gb5 c2339441Gb53 = AddressSDK.LIZIZ;
                                    sb2.append(c2339441Gb53.LJII);
                                    AddressSDKLog.LIZ(StringBuilderCache.release(sb2), false);
                                    if ((!AddressSDK.LJIILJJIL() || AddressSDK.LIZLLL()) && c2339441Gb53.LJII) {
                                        AddressSDK.LJFF(addressSDK2, "cool_start", "address_rec_cb1", false, null, 26);
                                    }
                                }
                            });
                        }
                        ECLiveHybridUtil.registerJsEventSubscriber("updateAddress", new IECJsEventSubscriber() { // from class: X.1Gb6
                            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
                            public void onReceiveJsEvent(JSONObject params) throws JSONException {
                                Intrinsics.checkNotNullParameter(params, "params");
                                AddressSDK addressSDK2 = AddressSDK.LIZ;
                                AddressSDK.LJIIL("updateAddress", params);
                            }
                        });
                        ECLiveHybridUtil.registerJsEventSubscriber("deleteAddress", new IECJsEventSubscriber() { // from class: X.1Gb7
                            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
                            public void onReceiveJsEvent(JSONObject params) throws JSONException {
                                Intrinsics.checkNotNullParameter(params, "params");
                                AddressSDK addressSDK2 = AddressSDK.LIZ;
                                AddressSDK.LJIIL("deleteAddress", params);
                            }
                        });
                        int iLIZ = lazy.getValue().LIZ();
                        if (iLIZ > 0) {
                            try {
                                Thread.sleep(iLIZ);
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.b.a.e.co.add.add8", "inimp", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                        }
                        AddressSDK.LJFF(addressSDK, "cool_start", "address_rec_init", false, null, 26);
                        return Unit.INSTANCE;
                    }
                }).subscribeOn(Schedulers.io()).subscribe(new AConsumerS128S0100000_41((Function1) AFLambdaS411S0000000_51.get$arr$(6), 2), new AConsumerS128S0100000_41((Function1) AFLambdaS399S0000000_41.get$arr$(1), 2));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x002c  */
    static {
        /*
            com.bytedance.android.ec.core.address.AddressSDK r0 = new com.bytedance.android.ec.core.address.AddressSDK
            r0.<init>()
            com.bytedance.android.ec.core.address.AddressSDK.LIZ = r0
            X.1Gb5 r0 = new X.1Gb5
            r0.<init>()
            com.bytedance.android.ec.core.address.AddressSDK.LIZIZ = r0
            X.0Umi r0 = new X.0Umi
            r0.<init>()
            com.bytedance.android.ec.core.address.AddressSDK.LIZJ = r0
            X.1F4p r0 = new X.1F4p
            r0.<init>()
            com.bytedance.android.ec.core.address.AddressSDK.LIZLLL = r0
            com.bytedance.android.ec.sdk.helper.ECAppInfoService r0 = com.bytedance.android.ec.sdk.helper.ECAppInfoService.INSTANCE
            boolean r0 = r0.isAweme()
            r9 = 0
            r5 = 1
            if (r0 == 0) goto L4b
            int r0 = com.bytedance.android.ec.core.opt.ab.BusinessSample.LJIIIIZZ()
            if (r0 != r5) goto L2d
        L2c:
            r9 = 1
        L2d:
            com.bytedance.android.ec.core.address.AddressSDK.LJ = r9
            r0 = 137(0x89, float:1.92E-43)
            kotlin.jvm.internal.AFLambdaS303S0000000_7 r0 = kotlin.jvm.internal.AFLambdaS303S0000000_7.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS303S0000000_7 r0 = (kotlin.jvm.internal.AFLambdaS303S0000000_7) r0
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r0)
            com.bytedance.android.ec.core.address.AddressSDK.LJFF = r0
            r0 = 1
            kotlin.jvm.internal.AFLambdaS309S0000000_12 r0 = kotlin.jvm.internal.AFLambdaS309S0000000_12.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS309S0000000_12 r0 = (kotlin.jvm.internal.AFLambdaS309S0000000_12) r0
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r0)
            com.bytedance.android.ec.core.address.AddressSDK.LJI = r0
            return
        L4b:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r9)
            boolean r0 = X.C336040Czf.LIZ()
            java.lang.String r8 = "java/lang/Throwable"
            java.lang.String r4 = "1"
            java.lang.String r3 = "getIESEC_ADDRESS_SDK_AB"
            java.lang.String r2 = "c.b.a.e.co.ab.ece"
            java.lang.String r7 = "iesec_address_sdk_ab"
            if (r0 != 0) goto L92
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()     // Catch: java.lang.Throwable -> L8d
            if (r0 == 0) goto L7b
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> L8d
            java.lang.Class<java.lang.Integer> r1 = java.lang.Integer.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> L8d
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r7, r1, r6, r0)     // Catch: java.lang.Throwable -> L8d
            if (r0 != 0) goto L76
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> L8d
        L76:
            java.lang.Object r6 = com.bytedance.android.ec.ab.opt.OptSettingManager.getShopSetting(r7, r0, r6)     // Catch: java.lang.Throwable -> L8d
            goto Le0
        L7b:
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> L8d
            java.lang.Class<java.lang.Integer> r1 = java.lang.Integer.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> L8d
            java.lang.Object r1 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r7, r1, r6, r0)     // Catch: java.lang.Throwable -> L8d
            if (r1 != 0) goto Ldf
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> L8d
            goto Ldf
        L8d:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r8, r4)
            goto Le0
        L92:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> r0 = X.C336040Czf.LIZLLL     // Catch: java.lang.Exception -> Ld8
            java.lang.Object r1 = r0.get(r7)     // Catch: java.lang.Exception -> Ld8
            if (r1 == 0) goto L9f
            boolean r0 = r1 instanceof java.lang.Integer     // Catch: java.lang.Exception -> Ld8
            if (r0 == 0) goto L9f
            goto Ldf
        L9f:
            boolean r0 = com.bytedance.android.ec.ab.opt.OptSettingManager.autoAnalysisChangedConfig()     // Catch: java.lang.Throwable -> Lcd
            if (r0 == 0) goto Lbb
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> Lcd
            java.lang.Class<java.lang.Integer> r1 = java.lang.Integer.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> Lcd
            java.lang.Object r0 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r7, r1, r6, r0)     // Catch: java.lang.Throwable -> Lcd
            if (r0 != 0) goto Lb6
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> Lcd
        Lb6:
            java.lang.Object r1 = com.bytedance.android.ec.ab.opt.OptSettingManager.getShopSetting(r7, r0, r6)     // Catch: java.lang.Throwable -> Lcd
            goto Ld2
        Lbb:
            com.bytedance.dataplatform.config.Setting r0 = com.bytedance.dataplatform.config.Setting.INSTANCE     // Catch: java.lang.Throwable -> Lcd
            java.lang.Class<java.lang.Integer> r1 = java.lang.Integer.class
            boolean r0 = r0.isSticky()     // Catch: java.lang.Throwable -> Lcd
            java.lang.Object r1 = com.bytedance.dataplatform.config.ExperimentEntityUtiilKt.setting(r7, r1, r6, r0)     // Catch: java.lang.Throwable -> Lcd
            if (r1 != 0) goto Ld2
            kotlin.jvm.internal.Intrinsics.throwNpe()     // Catch: java.lang.Throwable -> Lcd
            goto Ld2
        Lcd:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r8, r4)     // Catch: java.lang.Exception -> Ld8
            r1 = r6
        Ld2:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> r0 = X.C336040Czf.LIZLLL     // Catch: java.lang.Exception -> Ld8
            r0.put(r7, r1)     // Catch: java.lang.Exception -> Ld8
            goto Ldf
        Ld8:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
            goto Le0
        Ldf:
            r6 = r1
        Le0:
            java.lang.Number r6 = (java.lang.Number) r6
            int r0 = r6.intValue()
            if (r0 != r5) goto L2d
            goto L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.address.AddressSDK.<clinit>():void");
    }

    public static String LJIIIZ(BcmRawChain.Item item) {
        if (BtmSDK.INSTANCE.removeBcmChainPageId()) {
            return BtmExtKt.getBtmABC0D0(item.getBtm());
        }
        return item.getPageId();
    }

    public static void LJIJJLI(String str) {
        Integer num;
        if (!LJ) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call showAddressUpdateDialog btm=");
        sb.append(str);
        int iIntValue = 0;
        AddressSDKLog.LIZ(StringBuilderCache.release(sb), false);
        if (str != null && str.length() != 0) {
            C2339441Gb5 c2339441Gb5 = LIZIZ;
            Map<String, Integer> map = c2339441Gb5.LJIILIIL;
            if (map != null && (num = map.get(str)) != null) {
                iIntValue = num.intValue();
            }
            if (c2339441Gb5.LJIILIIL == null) {
                c2339441Gb5.LJIILIIL = new LinkedHashMap();
            }
            Map<String, Integer> map2 = c2339441Gb5.LJIILIIL;
            if (map2 != null) {
                map2.put(str, Integer.valueOf(iIntValue + 1));
                return;
            }
            return;
        }
        C2339441Gb5 c2339441Gb52 = LIZIZ;
        c2339441Gb52.LIZ();
        c2339441Gb52.LJ++;
    }

    public final synchronized Pair<Map<String, String>, Uri> LJIILIIL(Uri uri) {
        Uri uri2;
        C2339501GbB c2339501GbB;
        Pair<Map<String, String>, Uri> pair = null;
        if (!LJ) {
            return null;
        }
        if (uri != null) {
            C2339441Gb5 c2339441Gb5 = LIZIZ;
            Map<String, C2339501GbB> mapLIZJ = c2339441Gb5.LJI.LIZJ();
            if (mapLIZJ != null && !mapLIZJ.isEmpty()) {
                try {
                    String scheme = uri.getScheme();
                    if (scheme != null && StringsKt__StringsJVMKt.startsWith$default(scheme, "http", false, 2, null)) {
                        uri2 = uri;
                    } else {
                        uri2 = Uri.parse(uri.getQueryParameter("url"));
                    }
                    String queryParameter = uri.getQueryParameter("source_btm_token");
                    Map<String, C2339501GbB> mapLIZJ2 = c2339441Gb5.LJI.LIZJ();
                    if (mapLIZJ2 != null && (c2339501GbB = mapLIZJ2.get(uri2.getPath())) != null) {
                        C2339601GbL c2339601GbLLJI = LJI(LIZ, null, c2339501GbB.LIZ(), queryParameter, "hook_schema", 9);
                        ThreadUtilKt.LIZ(new ALambdaS225S1100000_51(c2339601GbLLJI.LIZIZ, (String) new ALambdaS935S0100000_51(c2339601GbLLJI, 1), (Function1<? super ECLocation, Unit>) 0));
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c2339601GbLLJI.LIZ.toJSONObject(true, null, null));
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                        pair = new Pair<>(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("ec_address_data", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)), C5804027z.LIZJ(uri, "ec_address_data", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
                    }
                    return pair;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.e.co.add.add8", "hosc", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                    return null;
                }
            }
        }
        return null;
    }

    public static AddressResult LIZ(int i) {
        boolean z;
        if (i == 1) {
            z = true;
        } else {
            z = false;
        }
        AddressResultItem addressResultItem = new AddressResultItem(null, null, 0, z, "xiaodian.supermarket_pop", 7, null);
        if (i != 1) {
            if (i != 2) {
                C2339441Gb5 c2339441Gb5 = LIZIZ;
                addressResultItem.setAddress(c2339441Gb5.LIZIZ.LIZIZ);
                if (c2339441Gb5.LIZIZ.LIZ < C2339531GbE.LJIIIZ() && !C2339531GbE.LJIIIIZZ(addressResultItem.getAddress(), c2339441Gb5.LIZJ.LIZIZ)) {
                    addressResultItem.setLatestAddress(c2339441Gb5.LIZJ.LIZIZ);
                }
                addressResultItem.setAddressType(0);
            } else {
                C2339441Gb5 c2339441Gb52 = LIZIZ;
                if (c2339441Gb52.LIZLLL.LIZIZ != null) {
                    addressResultItem.setAddress(c2339441Gb52.LIZLLL.LIZIZ);
                    addressResultItem.setAddressType(2);
                } else {
                    addressResultItem.setAddress(c2339441Gb52.LIZIZ.LIZIZ);
                    addressResultItem.setAddressType(0);
                }
            }
        } else {
            C2339441Gb5 c2339441Gb53 = LIZIZ;
            if (c2339441Gb53.LIZJ.LIZIZ != null) {
                C2339571GbI c2339571GbI = c2339441Gb53.LIZIZ;
                C2339571GbI item = c2339441Gb53.LIZJ;
                c2339571GbI.getClass();
                Intrinsics.checkNotNullParameter(item, "item");
                c2339571GbI.LIZIZ = item.LIZIZ;
                c2339571GbI.LIZ = item.LIZ;
                c2339571GbI.LIZJ = item.LIZJ;
                c2339441Gb53.LIZJ.LIZ();
                addressResultItem.setAddressType(1);
            } else {
                addressResultItem.setAddressType(0);
            }
            addressResultItem.setAddress(c2339441Gb53.LIZIZ.LIZIZ);
        }
        ArrayList arrayList = new ArrayList();
        if (addressResultItem.getAddress() != null) {
            arrayList.add(addressResultItem);
        }
        Iterator it = ((LinkedHashMap) LIZIZ.LIZ).entrySet().iterator();
        while (true) {
            String bizCode = null;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (((AddressItemVO) entry.getValue()).getAddressVO() != null && ((AddressItemVO) entry.getValue()).getConfig() != null) {
                JSONObject addressVO = ((AddressItemVO) entry.getValue()).getAddressVO();
                RecommendAddressConfig config = ((AddressItemVO) entry.getValue()).getConfig();
                if (config != null) {
                    bizCode = config.getBizCode();
                }
                arrayList.add(new AddressResultItem(addressVO, null, 0, false, bizCode, 14, null));
            }
        }
        AddressResult addressResult = new AddressResult(arrayList, null, 2, null);
        if (arrayList.isEmpty()) {
            addressResult.setErrorCode(1);
            C155P.LIZ(3002, "GET_ADDRESS_RETURN_NULL", null);
        }
        return addressResult;
    }

    public static void LJIILLIIL(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject != null && jSONObject2 != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject(MiPushMessage.KEY_EXTRA)) != null) {
            JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject(MiPushMessage.KEY_EXTRA);
            if (jSONObjectOptJSONObject2 == null) {
                jSONObjectOptJSONObject2 = new JSONObject();
                jSONObject2.put(MiPushMessage.KEY_EXTRA, jSONObjectOptJSONObject2);
            }
            StringExtensionsKt.LIZIZ(jSONObjectOptJSONObject2, jSONObjectOptJSONObject);
        }
    }

    public static void LJIIL(String str, JSONObject jSONObject) throws JSONException {
        C2339441Gb5 c2339441Gb5 = LIZIZ;
        JSONObject jSONObject2 = c2339441Gb5.LIZIZ.LIZIZ;
        String strLIZIZ = null;
        if (jSONObject2 != null) {
            strLIZIZ = C2339531GbE.LIZIZ(jSONObject2);
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        if (jSONObjectOptJSONObject != null) {
            String strLIZIZ2 = C2339531GbE.LIZIZ(jSONObjectOptJSONObject);
            Integer numLJ = C2339531GbE.LJ(jSONObjectOptJSONObject);
            if (strLIZIZ2 != null && numLJ != null) {
                if (Intrinsics.areEqual(str, "updateAddress")) {
                    String strOptString = jSONObject.optString("action");
                    int iOptInt = jSONObject.optInt("source_type");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("recv ");
                    sb.append(str);
                    sb.append(": action=");
                    sb.append(strOptString);
                    sb.append(" sourceType=");
                    sb.append(iOptInt);
                    sb.append(" curId=");
                    sb.append(strLIZIZ);
                    sb.append(" recId=");
                    sb.append(strLIZIZ2);
                    sb.append(" recType=");
                    sb.append(numLJ);
                    AddressSDKLog.LIZ(StringBuilderCache.release(sb), false);
                    return;
                }
                if (!Intrinsics.areEqual(str, "deleteAddress")) {
                    return;
                }
                String strOptString2 = jSONObject.optString("type");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("recv ");
                sb2.append(str);
                sb2.append(": type=");
                sb2.append(strOptString2);
                sb2.append(" curId=");
                sb2.append(strLIZIZ);
                sb2.append(" recId=");
                sb2.append(strLIZIZ2);
                sb2.append(" recType=");
                sb2.append(numLJ);
                AddressSDKLog.LIZ(StringBuilderCache.release(sb2), false);
                if (!Intrinsics.areEqual(strOptString2, "delete_all")) {
                    return;
                }
                boolean zLJIIIIZZ = C2339531GbE.LJIIIIZZ(jSONObjectOptJSONObject, c2339441Gb5.LIZIZ.LIZIZ);
                if (zLJIIIIZZ) {
                    LJFF(LIZ, "refresh", null, true, null, 22);
                }
                C155P.LIZ(3005, "DELETE_ALL_ADDRESS", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_same", Boolean.valueOf(zLJIIIIZZ))));
            }
        }
    }

    public final void LIZJ(C2339601GbL c2339601GbL, ECLocation eCLocation) {
        AddressResultItem addressResultItem;
        ECLocation eCLocationLJI;
        Map<String, C2339501GbB> mapLIZ;
        List<AddressResultItem> addressList;
        String strLIZLLL = null;
        if (c2339601GbL != null) {
            final String str = c2339601GbL.LIZIZ;
            AddressResult addressResult = c2339601GbL.LIZ;
            if (addressResult != null && (addressList = addressResult.getAddressList()) != null && (addressResultItem = (AddressResultItem) CollectionsKt___CollectionsKt.firstOrNull((List) addressList)) != null && Intrinsics.areEqual(addressResultItem.getBizCode(), "xiaodian.supermarket_pop")) {
                JSONObject address = addressResultItem.getAddress();
                if (address != null) {
                    eCLocationLJI = C2339531GbE.LJI(address);
                }
                if (str == null && eCLocationLJI != null && eCLocation != null) {
                    if (addressResultItem.isMainPage()) {
                        C155P.LIZ(9001, "GET_ADDRESS_OFFSET", MapsKt__MapsKt.mapOf(TuplesKt.to("btm", c2339601GbL.LIZIZ), TuplesKt.to("offset_distance", Integer.valueOf((int) C2339531GbE.LIZ(eCLocationLJI, eCLocation)))));
                    }
                    C2339441Gb5 c2339441Gb5 = LIZIZ;
                    if (!c2339441Gb5.LJI.LJ().LIZJ()) {
                        JSONObject address2 = addressResultItem.getAddress();
                        if (address2 != null) {
                            strLIZLLL = C2339531GbE.LIZLLL(address2);
                        }
                        if (!Intrinsics.areEqual(strLIZLLL, "latest_selected_address") && (mapLIZ = c2339441Gb5.LJI.LJ().LIZ()) != null && mapLIZ.containsKey(c2339601GbL.LIZIZ)) {
                            Map<String, Integer> map = c2339441Gb5.LJIILIIL;
                            if ((map != null && map.containsKey(c2339601GbL.LIZIZ)) || C2339531GbE.LIZ(eCLocationLJI, eCLocation) <= c2339441Gb5.LJI.LJ().LIZIZ()) {
                                return;
                            }
                            LJFF(this, "fetch_poi", null, false, new Function2<Long, List<? extends AddressItemVO>, Boolean>() { // from class: com.bytedance.android.ec.core.address.AddressSDK$checkLocationChange$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Boolean invoke(Long l, List<? extends AddressItemVO> list) {
                                    l.longValue();
                                    List<? extends AddressItemVO> addressList2 = list;
                                    Intrinsics.checkNotNullParameter(addressList2, "addressList");
                                    AddressSDK addressSDK = AddressSDK.LIZ;
                                    ECLiveHybridUtil.enqueueEvent("ecToastAddress", ECHybridGsonUtilKt.toJSONObject(MapsKt__MapsKt.mapOf(TuplesKt.to("address_list", addressList2), TuplesKt.to("btm", str))));
                                    return Boolean.TRUE;
                                }
                            }, 12);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            addressResultItem = null;
            eCLocationLJI = null;
            if (str == null) {
            }
        }
    }

    public static void LJ(String msg, Throwable th, int i) {
        if ((i & 2) != 0) {
            th = null;
        }
        Intrinsics.checkNotNullParameter(msg, "msg");
        ThreadUtilKt.LIZ(new AddressSDKLog$e$1(msg, System.currentTimeMillis(), th));
    }

    public final synchronized void LJIIJJI(long j, String str, List list) {
        String bizCode;
        ECLocation eCLocationLJI;
        boolean z;
        String bizCode2;
        Iterator it = list.iterator();
        int i = -1;
        while (it.hasNext()) {
            AddressItemVO addressItemVO = (AddressItemVO) it.next();
            RecommendAddressConfig config = addressItemVO.getConfig();
            ECLocation eCLocationLJI2 = null;
            if (config != null) {
                bizCode = config.getBizCode();
            } else {
                bizCode = null;
            }
            if (Intrinsics.areEqual(bizCode, "xiaodian.supermarket_pop")) {
                addressItemVO.getConfig().adjustInvalidTime(j);
                if (addressItemVO.getAddressVO() == null) {
                    if (LIZIZ.LIZIZ.LIZIZ != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    C155P.LIZ(3004, "GET_ADDRESS_NET_EMPTY", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("has_address", Boolean.valueOf(z))));
                }
                C2339441Gb5 c2339441Gb5 = LIZIZ;
                if (c2339441Gb5.LIZIZ.LIZIZ == null) {
                    c2339441Gb5.LIZIZ.LIZJ(addressItemVO);
                    i = 0;
                } else if (addressItemVO.getAddressVO() == null) {
                    i = 1;
                } else if (LJIILL()) {
                    if (!C2339531GbE.LJIIIIZZ(addressItemVO.getAddressVO(), c2339441Gb5.LIZIZ.LIZIZ)) {
                        c2339441Gb5.LIZJ.LIZJ(addressItemVO);
                        i = 4;
                    } else {
                        i = 3;
                    }
                } else {
                    JSONObject jSONObject = c2339441Gb5.LIZIZ.LIZIZ;
                    if (jSONObject != null) {
                        eCLocationLJI = C2339531GbE.LJI(jSONObject);
                    } else {
                        eCLocationLJI = null;
                    }
                    JSONObject addressVO = addressItemVO.getAddressVO();
                    if (addressVO != null) {
                        eCLocationLJI2 = C2339531GbE.LJI(addressVO);
                    }
                    if (C2339531GbE.LIZ(eCLocationLJI, eCLocationLJI2) > c2339441Gb5.LJI.LIZIZ().LIZIZ()) {
                        c2339441Gb5.LIZJ.LIZJ(addressItemVO);
                        i = 6;
                    } else {
                        i = 5;
                    }
                }
            } else {
                RecommendAddressConfig config2 = addressItemVO.getConfig();
                if (config2 != null && (bizCode2 = config2.getBizCode()) != null) {
                    LIZIZ.LIZ.put(bizCode2, addressItemVO);
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleAddressList changeType=");
        sb.append(str);
        sb.append(" size=");
        sb.append(list.size());
        sb.append(" branch=");
        sb.append(i);
        AddressSDKLog.LIZ(StringBuilderCache.release(sb), false);
    }

    public static Disposable LJIJ(JSONObject jSONObject, int i, int i2, Function2 function2) throws JSONException {
        String str;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        if (i == 0) {
            str = "user_selected";
        } else {
            str = "system_selected";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start report, source=");
        sb.append(str);
        sb.append(" channelType=");
        sb.append(i2);
        sb.append(" address=");
        sb.append(C2339531GbE.LIZJ(jSONObject));
        AddressSDKLog.LIZ(StringBuilderCache.release(sb), false);
        AddressApi addressApi = AddressApi.LIZ;
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        JSONObject jSONObjectSimplifyAddress = AddressResultItem.Companion.simplifyAddress(jSONObject, true);
        if (jSONObjectSimplifyAddress != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectSimplifyAddress);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        Observable<R> map = addressApi.reportAddress(str, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, Integer.valueOf(i2)).map(new AFunctionS482S0100000_51((Function1) AFLambdaS411S0000000_51.get$arr$(5), 2));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        Disposable disposableSubscribe = SchedulerUtilKt.io2main(map).subscribe(new AConsumerS128S0100000_41((Function1) new ALambdaS175S1100000_51(function2, (Function2<? super AddressItemVO, ? super String, Unit>) str, (String) 0), 2), new AConsumerS128S0100000_41((Function1) new ALambdaS166S1100000_41(str, (String) function2, (Function2<? super AddressItemVO, ? super String, Unit>) 0), 2));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    public final synchronized AddressResult LJIIIIZZ(int i, Object obj, String str, String from) {
        AddressResult addressResultLIZ;
        String strReplace = str;
        synchronized (this) {
            Intrinsics.checkNotNullParameter(from, "from");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getAddress btmObj=");
            sb.append(obj);
            sb.append(" btm=");
            sb.append(strReplace);
            sb.append(" addrType=");
            sb.append(i);
            sb.append(" isEnableSDK=");
            sb.append(LJ);
            sb.append(" setting_null=");
            C2339441Gb5 c2339441Gb5 = LIZIZ;
            sb.append(c2339441Gb5.LJI.LIZ);
            AddressSDKLog.LIZ(StringBuilderCache.release(sb), false);
            if (!LJ) {
                return new AddressResult(null, 0, 1, null);
            }
            if (c2339441Gb5.LJI.LIZ) {
                return new AddressResult(null, 2, 1, null);
            }
            if (i != 0 && i != 1 && i != 2) {
                if (strReplace == null) {
                    strReplace = null;
                } else if (!StringsKt__StringsJVMKt.endsWith$default(strReplace, "c0.d0", false, 2, null)) {
                    strReplace = new Regex("c.*").replace(strReplace, "c0.d0");
                }
                C2339601GbL c2339601GbLLJI = LJI(this, obj, strReplace, null, from, 12);
                ThreadUtilKt.LIZ(new ALambdaS225S1100000_51(c2339601GbLLJI.LIZIZ, (String) new ALambdaS935S0100000_51(c2339601GbLLJI, 0), (Function1<? super ECLocation, Unit>) 0));
                addressResultLIZ = c2339601GbLLJI.LIZ;
            } else {
                ThreadUtilKt.LIZ(new ALambdaS225S1100000_51((String) null, (String) null, (Function1<? super ECLocation, Unit>) 0));
                addressResultLIZ = LIZ(i);
            }
            return addressResultLIZ;
        }
    }

    public final void LJIJJ(String str, int i, JSONObject jSONObject, IResultCallback iResultCallback) {
        C786650Umi c786650Umi = LIZJ;
        c786650Umi.getClass();
        Disposable disposableRemove = c786650Umi.LIZ.remove("fetch_single_address");
        if (disposableRemove != null && !disposableRemove.isDisposed()) {
            disposableRemove.dispose();
        }
        C2339441Gb5 c2339441Gb5 = LIZIZ;
        if (C2339531GbE.LJII(c2339441Gb5.LIZLLL.LIZIZ, Integer.valueOf(i), str)) {
            if (iResultCallback != null) {
                IResultCallback.DefaultImpls.onSuccess$default(iResultCallback, null, 1, null);
                return;
            }
            return;
        }
        synchronized (this) {
            c2339441Gb5.LIZLLL.LIZIZ = jSONObject;
        }
        ALambdaS196S1200000_51 aLambdaS196S1200000_51 = new ALambdaS196S1200000_51(str, jSONObject, iResultCallback, 0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start fetch address, id=");
        sb.append(str);
        sb.append(" type=");
        sb.append(i);
        AddressSDKLog.LIZ(StringBuilderCache.release(sb), false);
        AddressApi addressApi = AddressApi.LIZ;
        Observable<R> map = AddressApi.LIZ.getAddress("t=1", LJIILL(), "read_address", str, Integer.valueOf(i), null, null, ((Number) LJFF.getValue()).intValue()).map(new AFunctionS482S0100000_51((Function1) AFLambdaS411S0000000_51.get$arr$(4), 2));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        Disposable disposableSubscribe = SchedulerUtilKt.io2main(map).subscribe(new AConsumerS128S0100000_41((Function1) new ALambdaS32S1101000_51((Function2) aLambdaS196S1200000_51, (Function2<? super JSONObject, ? super String, Unit>) str, (String) i, 0), 2), new AConsumerS128S0100000_41((Function1) new ALambdaS29S1101000_41(str, (String) i, (int) aLambdaS196S1200000_51, (Function2<? super JSONObject, ? super String, Unit>) 0), 2));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        c786650Umi.LIZ(disposableSubscribe, "fetch_single_address");
    }

    public static void LJIIZILJ(final JSONObject jSONObject, final int i, final IResultCallback iResultCallback, final boolean z, int i2) throws JSONException {
        LIZJ.LIZ(LJIJ(jSONObject, i, i2, new Function2<AddressItemVO, String, Unit>() { // from class: com.bytedance.android.ec.core.address.AddressSDK$reportAddress$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(AddressItemVO addressItemVO, String str) throws JSONException {
                JSONObject addressVO;
                AddressItemVO addressItemVO2 = addressItemVO;
                String str2 = str;
                if (addressItemVO2 != null) {
                    addressVO = addressItemVO2.getAddressVO();
                } else {
                    addressVO = null;
                }
                if (addressVO != null) {
                    AddressSDK addressSDK = AddressSDK.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("reportAddress success: request=");
                    sb.append(C2339531GbE.LIZIZ(jSONObject));
                    sb.append(" return=");
                    sb.append(C2339531GbE.LIZIZ(addressVO));
                    AddressSDKLog.LIZ(StringBuilderCache.release(sb), false);
                    int i3 = i;
                    boolean z2 = z;
                    JSONObject jSONObject2 = jSONObject;
                    synchronized (addressSDK) {
                        if (i3 == 0) {
                            C2339441Gb5 c2339441Gb5 = AddressSDK.LIZIZ;
                            c2339441Gb5.LIZLLL.LIZ();
                            if (!z2) {
                                AddressEventReporter.LIZJ(addressVO);
                            } else if (!C2339531GbE.LJIIIIZZ(c2339441Gb5.LIZIZ.LIZIZ, jSONObject2)) {
                                AddressEventReporter.LIZ(jSONObject2);
                            }
                        }
                        AddressSDK.LJIILLIIL(jSONObject2, addressVO);
                        AddressSDK.LIZIZ.LIZIZ.LIZJ(addressItemVO2);
                    }
                    IResultCallback iResultCallback2 = iResultCallback;
                    if (iResultCallback2 != null) {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("address", addressVO);
                        iResultCallback2.onSuccess(jSONObject3);
                    }
                    if (!z) {
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("data", addressVO);
                        jSONObject4.put("action", "select");
                        jSONObject4.put("source_type", 1);
                        ECLiveHybridUtil.enqueueEvent("updateAddress", jSONObject4);
                    }
                } else {
                    IResultCallback iResultCallback3 = iResultCallback;
                    if (iResultCallback3 != null) {
                        iResultCallback3.onFailed(0, str2);
                    }
                }
                return Unit.INSTANCE;
            }
        }), "report_address");
    }

    public final void LJIJI(JSONObject jSONObject, int i, boolean z, IResultCallback iResultCallback, C1175440gaJ c1175440gaJ) throws JSONException {
        String strLIZIZ;
        Integer numLJ;
        if (!LJ) {
            if (iResultCallback != null) {
                iResultCallback.onFailed(0, "未命中实验");
                return;
            }
            return;
        }
        if (jSONObject != null) {
            strLIZIZ = C2339531GbE.LIZIZ(jSONObject);
            numLJ = C2339531GbE.LJ(jSONObject);
        } else {
            strLIZIZ = null;
            numLJ = null;
        }
        if (strLIZIZ != null && numLJ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setAddress address=");
            sb.append(C2339531GbE.LIZJ(jSONObject));
            sb.append(" source=");
            sb.append(i);
            sb.append(" session=");
            sb.append(z);
            AddressSDKLog.LIZ(StringBuilderCache.release(sb), false);
            if (z) {
                LJIJJ(strLIZIZ, numLJ.intValue(), jSONObject, iResultCallback);
                return;
            }
            C2339441Gb5 c2339441Gb5 = LIZIZ;
            if (C2339531GbE.LJIIIIZZ(c2339441Gb5.LIZIZ.LIZIZ, jSONObject)) {
                if (iResultCallback == null) {
                    return;
                }
                IResultCallback.DefaultImpls.onSuccess$default(iResultCallback, null, 1, null);
                return;
            }
            if (c1175440gaJ != null && Intrinsics.areEqual(c1175440gaJ.LIZ, Boolean.TRUE)) {
                synchronized (this) {
                    c2339441Gb5.LIZIZ.LIZ();
                    c2339441Gb5.LIZJ.LIZ();
                    c2339441Gb5.LIZIZ.LIZIZ = jSONObject;
                }
            }
            LJIIZILJ(jSONObject, i, iResultCallback, false, 3);
            return;
        }
        if (iResultCallback != null) {
            iResultCallback.onFailed(0, "传入的 address 不合法");
        }
        C155P.LIZ(3003, "SET_ADDRESS_FORMAT_ERROR", MapsKt__MapsKt.mapOf(TuplesKt.to("btm", C2339531GbE.LJFF()), TuplesKt.to("is_session", Boolean.valueOf(z)), TuplesKt.to("source_type", Integer.valueOf(i)), TuplesKt.to("address_id", strLIZIZ), TuplesKt.to("address_type", numLJ)));
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x012b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C2339601GbL LIZIZ(int r20, java.lang.Object r21, X.C1F71 r22, X.C1F71 r23, java.lang.String r24) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.address.AddressSDK.LIZIZ(int, java.lang.Object, X.1F71, X.1F71, java.lang.String):X.1GbL");
    }

    public static C2339601GbL LJII(int i, String str, String str2, Object obj, String str3) {
        String strJoinToString$default;
        int iLIZIZ;
        PageFinder pageFinderVia;
        BcmRawChain bcmChainByFinder;
        C1F71 c1f71LIZ;
        String strLJIIIZ;
        C1F71 c1f71;
        List<BcmRawChain.Item> list;
        int iLIZJ;
        int iLIZJ2;
        int iIntValue = 0;
        if (i != 0) {
            strJoinToString$default = "";
        } else {
            C2339441Gb5 c2339441Gb5 = LIZIZ;
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{C2339531GbE.LJIIJ("active", c2339441Gb5.LIZIZ.LIZIZ), C2339531GbE.LJIIJ("latest", c2339441Gb5.LIZJ.LIZIZ), C2339531GbE.LJIIJ("session", c2339441Gb5.LIZLLL.LIZIZ)}), " ", null, null, 0, null, null, 62, null);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("findViaBtmChain btm=");
        sb.append(str);
        sb.append(" from=");
        sb.append(str3);
        sb.append(" sourceToken=");
        sb.append(str2);
        sb.append(" retry=");
        sb.append(i);
        sb.append(' ');
        sb.append(strJoinToString$default);
        AddressSDKLog.LIZ(StringBuilderCache.release(sb), false);
        C2339441Gb5 c2339441Gb52 = LIZIZ;
        C1F75 c1f75LIZJ = c2339441Gb52.LJI.LIZ().LIZJ();
        if (i == 0) {
            if (c1f75LIZJ != null) {
                iLIZIZ = c1f75LIZJ.LIZ();
            } else {
                iLIZIZ = 20;
            }
        } else if (c1f75LIZJ != null) {
            iLIZIZ = c1f75LIZJ.LIZIZ();
        } else {
            iLIZIZ = 50;
        }
        if (StringUtilsKt.isNonNullOrEmpty(str2)) {
            bcmChainByFinder = BtmSDK.INSTANCE.getBcmChainByToken(str2, iLIZIZ, false);
        } else {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            if (obj instanceof Fragment) {
                pageFinderVia = PageFinder.via((Fragment) obj);
            } else if (obj instanceof View) {
                pageFinderVia = PageFinder.via((View) obj);
            } else {
                pageFinderVia = PageFinder.via(obj);
            }
            bcmChainByFinder = btmSDK.getBcmChainByFinder(pageFinderVia, iLIZIZ, false);
        }
        if (bcmChainByFinder != null && (list = bcmChainByFinder.getList()) != null) {
            C1F72 c1f72LIZ = c2339441Gb52.LJI.LIZ();
            int size = list.size();
            strLJIIIZ = str;
            c1f71 = null;
            String strLJIIIZ2 = str;
            for (int i2 = 0; i2 < size; i2++) {
                if (strLJIIIZ == null) {
                    strLJIIIZ = LJIIIZ(list.get(i2));
                    if (strLJIIIZ == null) {
                        strLJIIIZ = "";
                    }
                } else {
                    C1F71 c1f71LIZ2 = c1f72LIZ.LIZ(LJIIIZ(list.get(i2)));
                    if (c1f71LIZ2 != null && c1f71LIZ2.LIZIZ() != null) {
                        Iterator<T> it = c1f71LIZ2.LIZIZ().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            if (Intrinsics.areEqual(((C1F71) next).LIZ(), strLJIIIZ2)) {
                                if (next != null) {
                                }
                            }
                        }
                    } else {
                        c1f71 = c1f71LIZ2;
                    }
                }
                strLJIIIZ2 = LJIIIZ(list.get(i2));
                if (c1f71 != null) {
                    break;
                }
            }
            c1f71LIZ = c1f72LIZ.LIZ(strLJIIIZ);
            if (c1f71LIZ != null) {
                iLIZJ = c1f71LIZ.LIZJ();
            } else {
                iLIZJ = 0;
            }
            if (c1f71 != null) {
                iLIZJ2 = c1f71.LIZJ();
            } else {
                iLIZJ2 = 0;
            }
            if (c1f71LIZ != null && Intrinsics.areEqual(c1f71LIZ.LIZLLL(), Boolean.TRUE)) {
                iLIZJ2 = 0;
            } else if (c1f71 == null && list.size() == iLIZIZ) {
                if (i == 0) {
                    return LJII(1, str, str2, obj, str3);
                }
                C155P.LIZ(3001, "BTM_CHAIN_SEARCH_FAIL", null);
            }
            Integer numLIZIZ = c1f72LIZ.LIZIZ(iLIZJ, iLIZJ2);
            if (numLIZIZ != null) {
                iIntValue = numLIZIZ.intValue();
            } else {
                iIntValue = 0;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("findViaBtmChain preItem=[");
            sb2.append(c1f71);
            sb2.append("] curItem=[");
            sb2.append(c1f71LIZ);
            sb2.append("] preField=");
            sb2.append(iLIZJ2);
            sb2.append(" curField=");
            sb2.append(iLIZJ);
            sb2.append(" listSize=");
            sb2.append(list.size());
            sb2.append(" addrType=");
            sb2.append(iIntValue);
            AddressSDKLog.LIZ(StringBuilderCache.release(sb2), false);
        } else {
            c1f71LIZ = null;
            strLJIIIZ = str;
            c1f71 = null;
        }
        return LIZIZ(iIntValue, obj, c1f71, c1f71LIZ, strLJIIIZ);
    }

    public static void LJFF(AddressSDK addressSDK, final String str, String str2, boolean z, Function2 function2, int i) throws JSONException {
        JSONArray jSONArray;
        final Function2 function22 = function2;
        final boolean z2 = z;
        String string = null;
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            z2 = false;
        }
        if ((i & 16) != 0) {
            function22 = null;
        }
        addressSDK.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start fetch address list, changeType=");
        sb.append(str);
        sb.append(", isLogin=");
        ECUserService eCUserService = ECUserService.INSTANCE;
        sb.append(eCUserService.isLogin());
        sb.append(" fromDeleteAll=");
        sb.append(z2);
        AddressSDKLog.LIZ(StringBuilderCache.release(sb), false);
        if (eCUserService.isLogin()) {
            if (!LJIILL() && !Intrinsics.areEqual(str, "fetch_poi")) {
                long jLJIIIZ = C2339531GbE.LJIIIZ() / 60;
                C2339441Gb5 c2339441Gb5 = LIZIZ;
                if (jLJIIIZ - c2339441Gb5.LJIIJ >= c2339441Gb5.LJI.LIZIZ().LIZ()) {
                    c2339441Gb5.LJIIJ = jLJIIIZ;
                } else {
                    return;
                }
            }
            JSONObject jSONObject = LIZIZ.LIZIZ.LIZIZ;
            if (jSONObject != null) {
                jSONArray = new JSONArray();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("address", AddressResultItem.Companion.simplifyAddress(jSONObject, true));
                jSONObject2.put("biz_code", "xiaodian.supermarket_pop");
                jSONArray.put(jSONObject2);
            } else {
                jSONArray = null;
            }
            JSONObject jSONObject3 = new JSONObject();
            if (AddressSDKLightLocateAB.LJ.getValue().LIZLLL() && str2 != null) {
                jSONObject3.put("cool_start_type", str2);
            }
            AddressApi addressApi = AddressApi.LIZ;
            boolean zLJIILL = LJIILL();
            if (jSONArray != null) {
                string = jSONArray.toString();
            }
            Observable<R> map = AddressApi.LIZ.getAddress("t=1", zLJIILL, str, null, null, string, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3), ((Number) LJFF.getValue()).intValue()).map(new AFunctionS482S0100000_51((Function1) AFLambdaS411S0000000_51.get$arr$(3), 2));
            Intrinsics.checkNotNullExpressionValue(map, "map(...)");
            Disposable disposableSubscribe = SchedulerUtilKt.io2main(map).subscribe(new AConsumerS128S0100000_41((Function1) new Function1<GetAddressResponse, Unit>() { // from class: com.bytedance.android.ec.core.address.AddressSDK$fetchLatestAddress$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(GetAddressResponse getAddressResponse) {
                    boolean z3;
                    GetAddressResponse getAddressResponse2 = getAddressResponse;
                    if (getAddressResponse2 != null && getAddressResponse2.isValid()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        List<AddressItemVO> addressList = getAddressResponse2.getAddressList();
                        if (addressList != null && (!addressList.isEmpty())) {
                            Function2<Long, List<AddressItemVO>, Boolean> function23 = function22;
                            String str3 = str;
                            if (function23 == null || !function23.invoke(Long.valueOf(getAddressResponse2.getServerTime()), addressList).booleanValue()) {
                                AddressSDK.LIZ.LJIIJJI(getAddressResponse2.getServerTime(), str3, addressList);
                            }
                        }
                    } else {
                        if (getAddressResponse2.getStatusCode() == 0 && z2) {
                            AddressSDK addressSDK2 = AddressSDK.LIZ;
                            AddressSDKLog.LIZ("clear all address in SDK", false);
                            synchronized (addressSDK2) {
                                C2339441Gb5 c2339441Gb52 = AddressSDK.LIZIZ;
                                c2339441Gb52.LIZIZ.LIZ();
                                c2339441Gb52.LIZJ.LIZ();
                            }
                        }
                        C155P.LIZIZ(str, Integer.valueOf(getAddressResponse2.getStatusCode()), getAddressResponse2.getLogId(), true);
                        AddressSDK addressSDK3 = AddressSDK.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("fetch address list fail:");
                        sb2.append(Integer.valueOf(getAddressResponse2.getStatusCode()));
                        AddressSDK.LJ(StringBuilderCache.release(sb2), null, 6);
                    }
                    AddressSDK addressSDK4 = AddressSDK.LIZ;
                    AddressSDK.LJIIIIZZ = Boolean.TRUE;
                    return Unit.INSTANCE;
                }
            }, 2), new AConsumerS128S0100000_41((Function1) new ALambdaS92S1000000_41(str, 0), 2));
            LJIIIIZZ = Boolean.FALSE;
            C786650Umi c786650Umi = LIZJ;
            Intrinsics.checkNotNull(disposableSubscribe);
            c786650Umi.LIZ(disposableSubscribe, "fetch_address_list");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x00de, code lost:
    
        if (r9.LIZ.size() < r9.LIZIZ) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00e0, code lost:
    
        r9.LIZ.remove(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00e5, code lost:
    
        r9.LIZ.add(new X.C2305131F4q(r9, new java.lang.ref.WeakReference(r15), r11, r12, r13));
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0171 A[EDGE_INSN: B:139:0x0171->B:103:0x0171 BREAK  A[LOOP:2: B:77:0x010c->B:84:0x0122], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0122 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C2339601GbL LJI(com.bytedance.android.ec.core.address.AddressSDK r14, java.lang.Object r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, int r19) {
        /*
            Method dump skipped, instructions count: 433
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.address.AddressSDK.LJI(com.bytedance.android.ec.core.address.AddressSDK, java.lang.Object, java.lang.String, java.lang.String, java.lang.String, int):X.1GbL");
    }
}
