package com.bytedance.android.annie.service;

import O.O;
import X.AbstractC711902jS;
import X.C0WD9;
import X.C1407090mbw;
import X.C1426760n7f;
import X.C1482410oZQ;
import X.C1564510qhq;
import X.InterfaceC1421960mzv;
import X.InterfaceC1421980mzx;
import X.InterfaceC1422570n0u;
import X.InterfaceC1422860n1N;
import X.InterfaceC1423030n1e;
import X.InterfaceC1423890n32;
import X.InterfaceC1426770n7g;
import X.InterfaceC1426800n7j;
import X.InterfaceC1428880nB5;
import X.InterfaceC1429010nBI;
import X.InterfaceC1429160nBX;
import X.InterfaceC1429730nCS;
import X.InterfaceC1429950nCo;
import X.InterfaceC1430010nCu;
import X.InterfaceC1439980nSz;
import X.InterfaceC1482610oZk;
import X.InterfaceC1482620oZl;
import X.InterfaceC1482650oZo;
import X.InterfaceC1482660oZp;
import X.InterfaceC1482980oaL;
import X.InterfaceC1483300oar;
import X.InterfaceC1483320oat;
import X.InterfaceC1483340oav;
import X.InterfaceC1483350oaw;
import X.InterfaceC1483380oaz;
import X.InterfaceC1483400ob1;
import X.InterfaceC1483520obD;
import X.InterfaceC1483760obb;
import X.InterfaceC1484020oc1;
import X.InterfaceC1486210ofY;
import X.InterfaceC1518690pVw;
import X.InterfaceC1537190pzm;
import X.InterfaceC1537800q0l;
import X.InterfaceC1538370q1g;
import X.InterfaceC1539270q38;
import X.InterfaceC1539300q3B;
import X.InterfaceC1547170qFs;
import X.InterfaceC1923607Yp;
import X.InterfaceC20342514c0;
import X.InterfaceC672020QHl;
import X.InterfaceC712802jb;
import X.InterfaceC839010Woy;
import X.InterfaceC839050Wp2;
import X.InterfaceC937930aPE;
import X.InterfaceC937980aPJ;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.bridge.ShareInfo;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.annie.api.container.HybridFragment;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.annie.bridge.JSBridgeManager;
import com.bytedance.android.annie.card.AnnieCard;
import com.bytedance.android.annie.container.dialog.ILiveAnnieXDialog;
import com.bytedance.android.annie.container.fragment.AnnieFragment;
import com.bytedance.android.annie.service.bridge.JSBridgeService;
import com.bytedance.android.annie.service.business.latch.IAnnieBusinessLatchService;
import com.bytedance.android.annie.service.debug.DebugTatPosition;
import com.bytedance.android.annie.service.dialog.IAnnieDialogService;
import com.bytedance.android.annie.service.latch.ILatchService;
import com.bytedance.android.annie.service.live.IAnnieXLiveExtService;
import com.bytedance.android.annie.service.monitor.performance.DefaultAnniePerformanceService;
import com.bytedance.android.annie.service.network.DefaultAnnieNetworkService;
import com.bytedance.android.annie.service.network.IAnnieNetworkService;
import com.bytedance.android.annie.service.protobuf.IExternalProtobufDecoder;
import com.bytedance.android.annie.service.resource.RequestConfig;
import com.bytedance.android.annie.service.userinfo.IUserInfoService;
import com.bytedance.android.annie.xbridge.mix.IMixMethodProvider;
import com.bytedance.android.anniex.base.container.IPopupContainer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.Environment;
import com.bytedance.ies.web.jsbridge2.IMethodInvocationListener;
import com.bytedance.ies.web.jsbridge2.JsBridge2;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.lynx.tasm.LynxView;
import com.ss.android.agilelogger.ALog;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class AnnieNGServiceCenter {
    public static final AnnieNGServiceCenter LIZ = new AnnieNGServiceCenter();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(6));
    public static final Object LIZJ = new Object();

    public static ConcurrentHashMap LIZJ() {
        return (ConcurrentHashMap) LIZIZ.getValue();
    }

    public static void LIZLLL() {
        synchronized (LIZJ) {
            Map map = (Map) LIZJ().get("default");
            if (map != null) {
                for (Map.Entry entry : ((LinkedHashMap) LIZIZ()).entrySet()) {
                    map.put(entry.getKey(), entry.getValue());
                }
            }
            LIZ.LIZ();
        }
    }

    public final void LIZ() {
        Object objCreateFailure;
        LJ(InterfaceC1421980mzx.class, JSBridgeService.INSTANCE, "default");
        LJ(InterfaceC937930aPE.class, new C1564510qhq(), "default");
        LJ(InterfaceC1482620oZl.class, C1482410oZQ.LIZ, "default");
        try {
            Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.annie.business.AnnieMixGlueService").newInstance();
            Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type com.bytedance.android.annie.service.business.IAnnieBusinessGlueService");
            LIZ.LJ(InterfaceC1483320oat.class, (InterfaceC1483320oat) objNewInstance, "default");
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann.se.ann27", "covdefser", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            ALog.e("AnnieNGServiceCenter", O.C("register annieMixGlueService Failure: ", thM1869exceptionOrNullimpl.getMessage()));
        }
    }

    public static Map LIZIZ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(InterfaceC1483520obD.class, new InterfaceC1483520obD() { // from class: X.0oZS
            @Override // X.InterfaceC1483520obD
            public final void e(String str, Throwable th) {
                ALog.e(str, th);
            }

            @Override // X.InterfaceC1483520obD
            public final void e(String tag, String msg) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                ALog.e(tag, msg);
            }

            @Override // X.InterfaceC1483520obD
            public final void i(String tag, String msg) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                ALog.i(tag, msg);
            }
        });
        linkedHashMap.put(InterfaceC1537190pzm.class, new InterfaceC1537190pzm() { // from class: X.0oZP
            @Override // X.InterfaceC1537190pzm
            public final String LJJIJIIJI(String str) {
                return null;
            }

            @Override // X.InterfaceC1537190pzm
            public final WebResourceResponse loadResource(String url) {
                Intrinsics.checkNotNullParameter(url, "url");
                return null;
            }

            @Override // X.InterfaceC1537190pzm
            public final List<String> LJIIZILJ() {
                return CollectionsKt__CollectionsKt.emptyList();
            }
        });
        linkedHashMap.put(InterfaceC712802jb.class, new AbstractC711902jS() { // from class: X.02jY
            @Override // X.InterfaceC712802jb
            public final List<InterfaceC705002iL> LJIIL() {
                return CollectionsKt__CollectionsJVMKt.listOf(new C1537780q0j(0));
            }
        });
        linkedHashMap.put(ILatchService.class, new ILatchService() { // from class: X.0oak
            @Override // com.bytedance.android.annie.service.latch.ILatchService
            public final boolean LJI(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                return false;
            }

            @Override // com.bytedance.android.annie.service.latch.ILatchService
            public final void LJII(String url, boolean z) {
                Intrinsics.checkNotNullParameter(url, "url");
            }

            @Override // com.bytedance.android.annie.service.latch.ILatchService
            public final String LJIIJJI(Uri schema) {
                Intrinsics.checkNotNullParameter(schema, "schema");
                return null;
            }

            @Override // com.bytedance.android.annie.service.latch.ILatchService
            public final String LJJJJZI(View view) {
                return null;
            }

            @Override // com.bytedance.android.annie.service.latch.ILatchService
            public final int LJJL(Context context, String str, Uri schema, C1536700pyz latchProcessOptions) {
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(latchProcessOptions, "latchProcessOptions");
                return -1;
            }

            @Override // com.bytedance.android.annie.service.latch.ILatchService
            public final void LJJZ(Uri schema) {
                Intrinsics.checkNotNullParameter(schema, "schema");
            }

            @Override // com.bytedance.android.annie.service.latch.ILatchService
            public final boolean LL(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                return false;
            }

            @Override // com.bytedance.android.annie.service.latch.ILatchService
            public final void LLD(String url) {
                Intrinsics.checkNotNullParameter(url, "url");
            }

            @Override // com.bytedance.android.annie.service.latch.ILatchService
            public final void LLF(String url) {
                Intrinsics.checkNotNullParameter(url, "url");
            }

            @Override // com.bytedance.android.annie.service.latch.ILatchService
            public final void initPrefetch() {
            }

            @Override // com.bytedance.android.annie.service.latch.ILatchService
            public final Pair<ILatchService.PrefetchStrategy, String> LJFF(Uri uri, String url) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(url, "url");
                return new Pair<>(ILatchService.PrefetchStrategy.Nothing, "annie is not ready.");
            }

            @Override // com.bytedance.android.annie.service.latch.ILatchService
            public final C1536700pyz LIZLLL(long j, String display, String errMsg, String str) {
                Intrinsics.checkNotNullParameter(display, "display");
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                return new C1536700pyz();
            }

            @Override // com.bytedance.android.annie.service.latch.ILatchService
            public final InterfaceC1483720obX LJLLILLLL(Context context, String str, Uri schema, long j, C1536700pyz latchProcessOptions, boolean z) {
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(latchProcessOptions, "latchProcessOptions");
                return new InterfaceC1483720obX() { // from class: X.0oam
                    @Override // X.InterfaceC1483720obX
                    public final void Wf(JsBridge2 jsBridge2) {
                        Intrinsics.checkNotNullParameter(jsBridge2, "jsBridge2");
                    }

                    @Override // io.reactivex.disposables.Disposable
                    public final void dispose() {
                    }

                    @Override // io.reactivex.disposables.Disposable
                    public final boolean isDisposed() {
                        return true;
                    }
                };
            }
        });
        linkedHashMap.put(IAnnieBusinessLatchService.class, new IAnnieBusinessLatchService() { // from class: X.0oal
            @Override // com.bytedance.android.annie.service.business.latch.IAnnieBusinessLatchService
            public final void LJII(String url, boolean z) {
                Intrinsics.checkNotNullParameter(url, "url");
            }

            @Override // com.bytedance.android.annie.service.business.latch.IAnnieBusinessLatchService
            public final String LJIIJJI(Uri schema) {
                Intrinsics.checkNotNullParameter(schema, "schema");
                return null;
            }

            @Override // com.bytedance.android.annie.service.business.latch.IAnnieBusinessLatchService
            public final void LJJJJZ(Uri schema) {
                Intrinsics.checkNotNullParameter(schema, "schema");
            }

            @Override // com.bytedance.android.annie.service.business.latch.IAnnieBusinessLatchService
            public final int LLIIIJ(Context context, String str, Uri schema, C1536710pz0 latchProcessOptions) {
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(latchProcessOptions, "latchProcessOptions");
                return -1;
            }

            @Override // com.bytedance.android.annie.service.business.latch.IAnnieBusinessLatchService
            public final Pair<IAnnieBusinessLatchService.PrefetchStrategy, String> LJFF(Uri uri, String url) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(url, "url");
                return new Pair<>(IAnnieBusinessLatchService.PrefetchStrategy.Nothing, "annie is not ready.");
            }

            @Override // com.bytedance.android.annie.service.business.latch.IAnnieBusinessLatchService
            public final C1536710pz0 LIZLLL(long j, String display, String errMsg, String str) {
                Intrinsics.checkNotNullParameter(display, "display");
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                return new C1536710pz0();
            }

            @Override // com.bytedance.android.annie.service.business.latch.IAnnieBusinessLatchService
            public final InterfaceC1483710obW LJLLLL(Context context, String originUrl, String uuid, Uri schema, long j, C1536710pz0 latchProcessOptions, boolean z) {
                Intrinsics.checkNotNullParameter(originUrl, "originUrl");
                Intrinsics.checkNotNullParameter(uuid, "uuid");
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(latchProcessOptions, "latchProcessOptions");
                return new InterfaceC1483710obW() { // from class: X.0oan
                    @Override // io.reactivex.disposables.Disposable
                    public final void dispose() {
                    }

                    @Override // X.InterfaceC1483710obW
                    public final void iV(IHybridComponent iHybridComponent) {
                    }

                    @Override // io.reactivex.disposables.Disposable
                    public final boolean isDisposed() {
                        return true;
                    }
                };
            }
        });
        linkedHashMap.put(InterfaceC839050Wp2.class, new InterfaceC839050Wp2() { // from class: X.0WpF
            @Override // X.InterfaceC839050Wp2
            public final boolean LJLJL(Context context, Uri uri, View view, JSONObject jSONObject) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(uri, "uri");
                return false;
            }
        });
        linkedHashMap.put(InterfaceC937980aPJ.class, new InterfaceC937980aPJ() { // from class: X.0mmr
            @Override // X.InterfaceC937980aPJ
            public final void LJJZZI(String eventName, Map<String, String> map) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(map, "map");
            }

            @Override // X.InterfaceC937980aPJ
            public final void logV3(String eventName, Map<String, String> map) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(map, "map");
            }
        });
        linkedHashMap.put(IAnnieNetworkService.class, new DefaultAnnieNetworkService());
        linkedHashMap.put(InterfaceC1426800n7j.class, new InterfaceC1426800n7j() { // from class: X.0n7p
            @Override // X.InterfaceC1426800n7j
            public final void LJLIIL(JSBridgeManager jsBridgeManager, String xBridgeRegisterStrategy) {
                Intrinsics.checkNotNullParameter(jsBridgeManager, "jsBridgeManager");
                Intrinsics.checkNotNullParameter(xBridgeRegisterStrategy, "xBridgeRegisterStrategy");
            }
        });
        linkedHashMap.put(InterfaceC937930aPE.class, new InterfaceC937930aPE() { // from class: X.0oZV
            @Override // X.InterfaceC937930aPE
            public final void LJJJJLL(Context context, String json) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(json, "json");
            }

            @Override // X.InterfaceC937930aPE
            public final void LLIIIL(Context context, JsonObject jsonObject) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            }
        });
        linkedHashMap.put(C0WD9.class, new C0WD9() { // from class: X.0n4s
            @Override // X.C0WD9
            public final void LLIIJI(ShareInfo shareInfo, FragmentActivity activity) {
                Intrinsics.checkNotNullParameter(shareInfo, "shareInfo");
                Intrinsics.checkNotNullParameter(activity, "activity");
            }
        });
        linkedHashMap.put(InterfaceC1482660oZp.class, new InterfaceC1482660oZp() { // from class: X.0oZL
            @Override // X.InterfaceC1482660oZp
            public final InterfaceC1458630nx4 LJZ() {
                return new InterfaceC1458630nx4() { // from class: X.0nx5
                    @Override // X.InterfaceC1458630nx4
                    public final void LIZ(View view, String str, String str2, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, int i) {
                        Intrinsics.checkNotNullParameter(view, "view");
                    }

                    @Override // X.InterfaceC1458630nx4
                    public final void LIZIZ(View view, String str, String str2, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, int i, String str3) {
                    }
                };
            }

            @Override // X.InterfaceC1482660oZp
            public final List<CommonLifecycle> LJJIIZ() {
                return CollectionsKt__CollectionsKt.emptyList();
            }

            @Override // X.InterfaceC1482660oZp
            public final InterfaceC1538470q1q LJJJLIIL() {
                return new InterfaceC1538470q1q() { // from class: X.0oZj
                    @Override // X.InterfaceC1538470q1q
                    public final void LIZ(String monitorId, String field, long j) {
                        Intrinsics.checkNotNullParameter(monitorId, "monitorId");
                        Intrinsics.checkNotNullParameter(field, "field");
                    }

                    @Override // X.InterfaceC1538470q1q
                    public final void LIZIZ(String monitorId, String key, String value) {
                        Intrinsics.checkNotNullParameter(monitorId, "monitorId");
                        Intrinsics.checkNotNullParameter(key, "key");
                        Intrinsics.checkNotNullParameter(value, "value");
                    }

                    @Override // X.InterfaceC1538470q1q
                    public final void LIZJ(String monitorId, String key, int i) {
                        Intrinsics.checkNotNullParameter(monitorId, "monitorId");
                        Intrinsics.checkNotNullParameter(key, "key");
                    }

                    @Override // X.InterfaceC1538470q1q
                    public final void LIZLLL(String monitorId, int i) {
                        Intrinsics.checkNotNullParameter(monitorId, "monitorId");
                    }
                };
            }

            @Override // X.InterfaceC1482660oZp
            public final List<IMethodInvocationListener> LJJJLL() {
                return CollectionsKt__CollectionsKt.emptyList();
            }
        });
        linkedHashMap.put(InterfaceC1483400ob1.class, new InterfaceC1483400ob1() { // from class: X.0oZN
            @Override // X.InterfaceC1483400ob1
            public final void LJIIJ(View view, String str, String str2, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, int i) {
            }

            @Override // X.InterfaceC1483400ob1
            public final List<InterfaceC1538090q1E> LIZJ() {
                return CollectionsKt__CollectionsKt.emptyList();
            }

            @Override // X.InterfaceC1483400ob1
            public final List<IMethodInvocationListener> LIZIZ(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                return CollectionsKt__CollectionsKt.emptyList();
            }
        });
        linkedHashMap.put(InterfaceC1483380oaz.class, new InterfaceC1483380oaz() { // from class: X.0oZM
            @Override // X.InterfaceC1483380oaz
            public final void LJIIJ(View view, String str, String str2, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, int i) {
            }

            @Override // X.InterfaceC1483380oaz
            public final List<InterfaceC1538090q1E> LIZJ() {
                return CollectionsKt__CollectionsKt.emptyList();
            }

            @Override // X.InterfaceC1483380oaz
            public final List<IMethodInvocationListener> LIZIZ(View lynxView) {
                Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                return CollectionsKt__CollectionsKt.emptyList();
            }
        });
        linkedHashMap.put(InterfaceC1429010nBI.class, new InterfaceC1429010nBI() { // from class: X.0nBJ
            @Override // X.InterfaceC1429010nBI
            public final String N2() {
                return null;
            }

            @Override // X.InterfaceC1429010nBI
            public final void O2(List<Pattern> patterns) {
                Intrinsics.checkNotNullParameter(patterns, "patterns");
            }

            @Override // X.InterfaceC1429010nBI
            public final void P2() {
            }

            @Override // X.InterfaceC1429010nBI
            public final List<String> LJIIIZ() {
                return CollectionsKt__CollectionsKt.emptyList();
            }

            @Override // X.InterfaceC1429010nBI
            public final Map<String, String> M2(String url) {
                Intrinsics.checkNotNullParameter(url, "url");
                return MapsKt__MapsKt.emptyMap();
            }
        });
        linkedHashMap.put(InterfaceC1483350oaw.class, new InterfaceC1483350oaw() { // from class: X.0oZd
            @Override // X.InterfaceC1483350oaw
            public final void LJIILIIL(C2399231IpK params, Context context) {
                Intrinsics.checkNotNullParameter(params, "params");
            }
        });
        linkedHashMap.put(InterfaceC1426770n7g.class, new C1426760n7f());
        linkedHashMap.put(InterfaceC1538370q1g.class, new InterfaceC1538370q1g() { // from class: X.0oZb
            @Override // X.InterfaceC1538370q1g
            public final AnnieFragment LJIJJLI() {
                return null;
            }

            @Override // X.InterfaceC1538370q1g
            public final HybridFragment LLIFFJFJJ() {
                return null;
            }
        });
        linkedHashMap.put(InterfaceC1429730nCS.class, new InterfaceC1429730nCS() { // from class: X.0oZa
            @Override // X.InterfaceC1429730nCS
            public final Object LJ(String str, Map data) {
                Intrinsics.checkNotNullParameter(data, "data");
                return null;
            }

            @Override // X.InterfaceC1429730nCS
            public final void LJIIIIZZ(View lynxView, Object data, boolean z) {
                Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                Intrinsics.checkNotNullParameter(data, "data");
            }
        });
        linkedHashMap.put(InterfaceC1429160nBX.class, new InterfaceC1429160nBX() { // from class: X.0nDR
            @Override // X.InterfaceC1429160nBX
            public final boolean LJI(View view) {
                return false;
            }

            @Override // X.InterfaceC1429160nBX
            public final String LJIILJJIL(String url) {
                Intrinsics.checkNotNullParameter(url, "url");
                return url;
            }

            @Override // X.InterfaceC1429160nBX
            public final String LJJIIJ(View view) {
                return null;
            }

            @Override // X.InterfaceC1429160nBX
            public final C2399231IpK LJJIZ(Context context, String str, String url, C1538380q1h annieContext) {
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(annieContext, "annieContext");
                return null;
            }

            @Override // X.InterfaceC1429160nBX
            public final C2399231IpK LJLILLLLZI(Context context, String str, String url, Long l) {
                Intrinsics.checkNotNullParameter(url, "url");
                return null;
            }
        });
        linkedHashMap.put(InterfaceC1428880nB5.class, new InterfaceC1428880nB5() { // from class: X.0oZi
            @Override // X.InterfaceC1428880nB5
            public final void LLFZ(String str, JSONObject jSONObject) {
            }
        });
        linkedHashMap.put(InterfaceC672020QHl.class, new InterfaceC672020QHl() { // from class: X.0nQU
            @Override // X.InterfaceC672020QHl
            public final IExternalProtobufDecoder LJJJ(String str) {
                return null;
            }

            @Override // X.InterfaceC672020QHl
            public final IExternalProtobufDecoder LJJJJLI(JsonObject def) {
                Intrinsics.checkNotNullParameter(def, "def");
                return null;
            }
        });
        linkedHashMap.put(InterfaceC1430010nCu.class, new InterfaceC1430010nCu() { // from class: X.0nCw
            @Override // X.InterfaceC1430010nCu
            public final void LJJIJIIJIL(Context context, AnnieCard annieCard) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(annieCard, "annieCard");
            }

            @Override // X.InterfaceC1430010nCu
            public final void LJLLLLLL(DebugTatPosition position, C1430040nCx providerService) {
                Intrinsics.checkNotNullParameter(position, "position");
                Intrinsics.checkNotNullParameter(providerService, "providerService");
            }

            @Override // X.InterfaceC1430010nCu
            public final void registerMethod(String name, BaseStatefulMethod.Provider method) {
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(method, "method");
            }

            @Override // X.InterfaceC1430010nCu
            public final <P, R> void registerMethod(String name, BaseStatelessMethod<P, R> method) {
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(method, "method");
            }
        });
        linkedHashMap.put(InterfaceC1423030n1e.class, new C1407090mbw());
        linkedHashMap.put(InterfaceC1482650oZo.class, new InterfaceC1482650oZo() { // from class: X.0oZn
            @Override // X.InterfaceC1482650oZo
            public final void LJZL() {
            }
        });
        linkedHashMap.put(InterfaceC1483340oav.class, new InterfaceC1483340oav() { // from class: X.0oZc
            @Override // X.InterfaceC1483340oav
            public final void LJJLJ(C2399231IpK param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }
        });
        linkedHashMap.put(InterfaceC1429950nCo.class, new InterfaceC1429950nCo() { // from class: X.0nVi
            @Override // X.InterfaceC1429950nCo
            public final void LJJLIIIJ(Environment env, Function0<Unit> block) {
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(block, "block");
            }
        });
        linkedHashMap.put(InterfaceC1423890n32.class, new InterfaceC1423890n32() { // from class: X.0n9p
            @Override // X.InterfaceC1423890n32
            public final void LJJJJJ(JsBridge2 jsBridge2, Function2<? super String, ? super String, Unit> block) {
                Intrinsics.checkNotNullParameter(jsBridge2, "jsBridge2");
                Intrinsics.checkNotNullParameter(block, "block");
            }
        });
        linkedHashMap.put(InterfaceC1537800q0l.class, new InterfaceC1537800q0l() { // from class: X.0pv9
            @Override // X.InterfaceC1537800q0l
            public final AbstractC1534390pvG LJIJI(String url, RequestConfig requestConfig, Function1<? super C1531470pqY, Unit> resolve) {
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(requestConfig, "requestConfig");
                Intrinsics.checkNotNullParameter(resolve, "resolve");
                return null;
            }

            @Override // X.InterfaceC1537800q0l
            public final AbstractC1534390pvG LJJIL(String url, RequestConfig requestConfig) {
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(requestConfig, "requestConfig");
                return null;
            }

            @Override // X.InterfaceC1537800q0l
            public final boolean LJJJJI(String url) {
                Intrinsics.checkNotNullParameter(url, "url");
                return false;
            }

            @Override // X.InterfaceC1537800q0l
            public final int LJJLIIJ(IHybridComponent.HybridType type, String str, String source, String str2, String str3, String bizKey, JSONObject jSONObject, boolean z) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(bizKey, "bizKey");
                return -1;
            }

            @Override // X.InterfaceC1537800q0l
            public final int LJJLIL(String str, boolean z, String str2, String str3, IHybridComponent.HybridType type, boolean z2) {
                Intrinsics.checkNotNullParameter(type, "type");
                return -1;
            }

            @Override // X.InterfaceC1537800q0l
            public final boolean LJJLJLI(String url) {
                Intrinsics.checkNotNullParameter(url, "url");
                return false;
            }

            @Override // X.InterfaceC1537800q0l
            public final String LLIIIILZ(String url) {
                Intrinsics.checkNotNullParameter(url, "url");
                return url;
            }

            @Override // X.InterfaceC1537800q0l
            public final boolean LLIIL(String url) {
                Intrinsics.checkNotNullParameter(url, "url");
                return false;
            }

            @Override // X.InterfaceC1537800q0l
            public final void closeSession(String containerId) {
                Intrinsics.checkNotNullParameter(containerId, "containerId");
            }

            @Override // X.InterfaceC1537800q0l
            public final C1534330pvA LJJJZ(String url, String str) {
                Intrinsics.checkNotNullParameter(url, "url");
                return new C1534330pvA(0);
            }
        });
        linkedHashMap.put(InterfaceC1482980oaL.class, new InterfaceC1482980oaL() { // from class: X.0oZT
            @Override // X.InterfaceC1482980oaL
            public final Set<String> LJIL() {
                return SetsKt__SetsJVMKt.setOf("sendLogV3");
            }
        });
        linkedHashMap.put(InterfaceC1486210ofY.class, new InterfaceC1486210ofY() { // from class: X.0oZW
            @Override // X.InterfaceC1486210ofY
            public final JSONObject LJLJJLL(WebView webView) {
                Intrinsics.checkNotNullParameter(webView, "webView");
                return null;
            }

            @Override // X.InterfaceC1486210ofY
            public final void LLIIIZ(WebView webView) {
                Intrinsics.checkNotNullParameter(webView, "webView");
            }

            @Override // X.InterfaceC1486210ofY
            public final boolean isTTWebView() {
                return false;
            }
        });
        linkedHashMap.put(InterfaceC1484020oc1.class, new InterfaceC1484020oc1() { // from class: X.0oZm
            @Override // X.InterfaceC1484020oc1
            public final void LJIILL(String str, InterfaceC1483040oaR interfaceC1483040oaR) {
                if (interfaceC1483040oaR != null) {
                    interfaceC1483040oaR.onFail(0, "IOnShortSchemeRedirected has not implemented");
                }
            }
        });
        linkedHashMap.put(InterfaceC1439980nSz.class, new InterfaceC1439980nSz() { // from class: X.0oZf
            @Override // X.InterfaceC1439980nSz
            public final float LJLLJ() {
                return -1.0f;
            }

            @Override // X.InterfaceC1439980nSz
            public final int getEffectiveConnectionType() {
                return -1;
            }

            @Override // X.InterfaceC1439980nSz
            public final float getScreenFps() {
                return -1.0f;
            }
        });
        linkedHashMap.put(InterfaceC20342514c0.class, new DefaultAnniePerformanceService());
        linkedHashMap.put(InterfaceC1539270q38.class, new InterfaceC1539270q38() { // from class: X.0oZZ
            @Override // X.InterfaceC1539270q38
            public final void LJJIJIL(String str, String str2, String str3) {
            }

            @Override // X.InterfaceC1539270q38
            public final void LJJLIIIJILLIZJL(String url) {
                Intrinsics.checkNotNullParameter(url, "url");
            }

            @Override // X.InterfaceC1539270q38
            public final void LJLIIIL(AnnieCard view, String url, String str, String str2) {
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(view, "view");
            }
        });
        linkedHashMap.put(InterfaceC1518690pVw.class, new InterfaceC1518690pVw() { // from class: X.0pVz
            @Override // X.InterfaceC1518690pVw
            public final boolean isPermissionAllGranted(Context context, String... permission) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(permission, "permission");
                Map<String, InterfaceC1518640pVr> map = C1518730pW0.LIZ;
                String[] permissions = (String[]) Arrays.copyOf(permission, permission.length);
                Intrinsics.checkNotNullParameter(permissions, "permissions");
                android.util.Pair pairLJ = C1518730pW0.LJ(context, (String[]) Arrays.copyOf(permissions, permissions.length));
                List deniedPermissions = (List) pairLJ.second;
                Intrinsics.checkNotNullExpressionValue(deniedPermissions, "deniedPermissions");
                if (!(!deniedPermissions.isEmpty())) {
                    Iterator it = ((List) pairLJ.first).iterator();
                    while (it.hasNext()) {
                        if (ContextCompat.checkSelfPermission(context, (String) it.next()) == 0) {
                        }
                    }
                    return true;
                }
                return false;
            }

            /* JADX WARN: Removed duplicated region for block: B:83:0x0175  */
            @Override // X.InterfaceC1518690pVw
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJJIJL(android.app.Activity r11, com.bytedance.android.annie.container.fragment.IInnerHybridFragment r12, X.InterfaceC1518710pVy r13, java.lang.String... r14) {
                /*
                    Method dump skipped, instructions count: 375
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1518720pVz.LJJIJL(android.app.Activity, com.bytedance.android.annie.container.fragment.IInnerHybridFragment, X.0pVy, java.lang.String[]):void");
            }
        });
        linkedHashMap.put(InterfaceC1421960mzv.class, new InterfaceC1421960mzv() { // from class: X.0n04
            @Override // X.InterfaceC1421960mzv
            public final void LJJLI(Context context, C1422040n03 scanResultCallback) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(scanResultCallback, "scanResultCallback");
                scanResultCallback.LIZ();
            }
        });
        linkedHashMap.put(IUserInfoService.class, new IUserInfoService() { // from class: X.0mzm
            @Override // com.bytedance.android.annie.service.userinfo.IUserInfoService
            public final void getUserId() {
            }

            @Override // com.bytedance.android.annie.service.userinfo.IUserInfoService
            public final void hasLogin() {
            }

            @Override // com.bytedance.android.annie.service.userinfo.IUserInfoService
            public final void LJJLIIIJLLLLLLLZ(Activity activity, C1421850mzk loginStatusCallback) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(loginStatusCallback, "loginStatusCallback");
                loginStatusCallback.onFail();
            }

            @Override // com.bytedance.android.annie.service.userinfo.IUserInfoService
            public final void LJJZZIII(Activity activity, C1421900mzp logoutStatusCallback) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(logoutStatusCallback, "logoutStatusCallback");
                logoutStatusCallback.onFail("DefaultUserInfoService默认返回");
            }

            @Override // com.bytedance.android.annie.service.userinfo.IUserInfoService
            public final void LJJIIZI(Activity activity, C1421850mzk loginStatusCallback, IUserInfoService.LoginParamsExt params) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(loginStatusCallback, "loginStatusCallback");
                Intrinsics.checkNotNullParameter(params, "params");
                loginStatusCallback.onFail();
            }
        });
        linkedHashMap.put(InterfaceC1422860n1N.class, new InterfaceC1422860n1N() { // from class: X.0n1P
            @Override // X.InterfaceC1422860n1N
            public final void LLI(C1422870n1O params, Context context, C1422850n1M callback) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (params.LIZ() != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, new Intent("android.intent.action.DIAL", Uri.fromParts("tel", params.LIZ(), null)));
                    callback.LIZIZ();
                    if (Unit.INSTANCE != null) {
                        return;
                    }
                }
                callback.LIZ();
            }
        });
        linkedHashMap.put(InterfaceC1539300q3B.class, new InterfaceC1539300q3B() { // from class: X.0oZY
            @Override // X.InterfaceC1539300q3B
            public final void LJJIFFI(Context context, ViewGroup parent) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(parent, "parent");
            }

            @Override // X.InterfaceC1539300q3B
            public final void LJLL(Context context, ViewGroup parent) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(parent, "parent");
            }
        });
        linkedHashMap.put(InterfaceC1422570n0u.class, new InterfaceC1422570n0u() { // from class: X.0n0x
            @Override // X.InterfaceC1422570n0u
            public final void LJJJJ(C1422970n1Y modalBuilder) {
                Intrinsics.checkNotNullParameter(modalBuilder, "modalBuilder");
            }

            @Override // X.InterfaceC1422570n0u
            public final void LJL(Context context, AbstractC1432180nGP abstractC1432180nGP, JSONObject showLoadingMethodParams, C1422610n0y callback) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(showLoadingMethodParams, "showLoadingMethodParams");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (abstractC1432180nGP != null) {
                    abstractC1432180nGP.LIZJ();
                }
                callback.LIZ();
            }

            @Override // X.InterfaceC1422570n0u
            public final void LJIILLIIL(Context context, AbstractC1432180nGP abstractC1432180nGP, C1413320mlz showLoadingMethodParams, C1422620n0z callback) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(showLoadingMethodParams, "showLoadingMethodParams");
                Intrinsics.checkNotNullParameter(callback, "callback");
                String strLIZ = showLoadingMethodParams.LIZ();
                if (strLIZ == null) {
                    strLIZ = "";
                }
                if (abstractC1432180nGP != null) {
                    abstractC1432180nGP.LJ(strLIZ);
                    abstractC1432180nGP.LIZLLL();
                }
                callback.LIZ();
            }
        });
        linkedHashMap.put(InterfaceC839010Woy.class, new InterfaceC839010Woy() { // from class: X.0X03
            @Override // X.InterfaceC839010Woy
            public final void LJJIJLIJ(Activity activity, WebView webView, String str, String str2, String str3, String str4, long j) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(webView, "webView");
            }

            @Override // X.InterfaceC839010Woy
            public final boolean LLIILZL(ViewParent parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                return false;
            }
        });
        linkedHashMap.put(InterfaceC1923607Yp.class, new InterfaceC1923607Yp() { // from class: X.0lDd
            @Override // X.InterfaceC1923607Yp
            public final Map<String, String> LJJLIIIJLJLI() {
                return MapsKt__MapsKt.emptyMap();
            }
        });
        linkedHashMap.put(InterfaceC1547170qFs.class, new InterfaceC1547170qFs() { // from class: X.0oZX
            @Override // X.InterfaceC1547170qFs
            public final boolean LJJJJL(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                return false;
            }

            @Override // X.InterfaceC1547170qFs
            public final Object LJLZ(Type type, Object obj, String name) {
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(type, "type");
                return null;
            }
        });
        linkedHashMap.put(InterfaceC1483760obb.class, new InterfaceC1483760obb() { // from class: X.0oZU
            @Override // X.InterfaceC1483760obb
            public final void LJLIL(C2399231IpK params, Context context, String str, boolean z, String str2) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.InterfaceC1483760obb
            public final String LJLJLJ() {
                return null;
            }

            @Override // X.InterfaceC1483760obb
            public final void LLFF(LynxView view) {
                Intrinsics.checkNotNullParameter(view, "view");
            }
        });
        linkedHashMap.put(IAnnieXLiveExtService.class, new IAnnieXLiveExtService() { // from class: X.0oZR
            @Override // com.bytedance.android.annie.service.live.IAnnieXLiveExtService
            public final Map<String, Object> getCommonExtByContext(Context context) {
                return null;
            }

            @Override // com.bytedance.android.annie.service.live.IAnnieXLiveExtService
            public final Map<String, Object> getCommonExtProps() {
                return null;
            }
        });
        linkedHashMap.put(IAnnieDialogService.class, new IAnnieDialogService() { // from class: X.0oZD
            @Override // com.bytedance.android.annie.service.dialog.IAnnieDialogService
            public final Integer LJJLIIIIJ(Map<String, ? extends Object> map) {
                Intrinsics.checkNotNullParameter(map, "map");
                return null;
            }

            @Override // com.bytedance.android.annie.service.dialog.IAnnieDialogService
            public void onDismissDialogEvent() {
            }

            @Override // com.bytedance.android.annie.service.dialog.IAnnieDialogService
            public void onShowDialogEvent(float f) {
            }

            @Override // com.bytedance.android.annie.service.dialog.IAnnieDialogService
            public final ILiveAnnieXDialog getIAnnieXLiveDialog() {
                return new ILiveAnnieXDialog() { // from class: X.0oZC
                    @Override // com.bytedance.android.annie.container.dialog.ILiveAnnieXDialog
                    public final void attach(FrameLayout floatView, IPopupContainer container, ISchemaModel mAnnieXLiveFragmentModel, boolean z) {
                        Intrinsics.checkNotNullParameter(floatView, "floatView");
                        Intrinsics.checkNotNullParameter(container, "container");
                        Intrinsics.checkNotNullParameter(mAnnieXLiveFragmentModel, "mAnnieXLiveFragmentModel");
                    }

                    @Override // com.bytedance.android.annie.container.dialog.ILiveAnnieXDialog
                    public final boolean getModStatusBar() {
                        return false;
                    }

                    @Override // com.bytedance.android.annie.container.dialog.ILiveAnnieXDialog
                    public final void handlePullStateChange(int i) {
                    }

                    @Override // com.bytedance.android.annie.container.dialog.ILiveAnnieXDialog
                    public final boolean inIgnoreArea(MotionEvent event) {
                        Intrinsics.checkNotNullParameter(event, "event");
                        return false;
                    }

                    @Override // com.bytedance.android.annie.container.dialog.ILiveAnnieXDialog
                    public final boolean needAdapterStatusBarColor() {
                        return false;
                    }

                    @Override // com.bytedance.android.annie.container.dialog.ILiveAnnieXDialog
                    public final void onActivityCreatedProxy(Bundle bundle) {
                    }

                    @Override // com.bytedance.android.annie.container.dialog.ILiveAnnieXDialog
                    public final void onDestroyProxy() {
                    }

                    @Override // com.bytedance.android.annie.container.dialog.ILiveAnnieXDialog
                    public final void onDestroyViewProxy() {
                    }

                    @Override // com.bytedance.android.annie.container.dialog.ILiveAnnieXDialog
                    public final boolean pullUpAdapterStatusBar() {
                        return false;
                    }

                    @Override // com.bytedance.android.annie.container.dialog.ILiveAnnieXDialog
                    public final void setModStatusBar(boolean z) {
                    }
                };
            }
        });
        linkedHashMap.put(InterfaceC1482610oZk.class, new InterfaceC1482610oZk() { // from class: X.0oZg
            @Override // X.InterfaceC1482610oZk
            public final String[] LJLJLLL() {
                return new String[0];
            }
        });
        linkedHashMap.put(InterfaceC1483320oat.class, new InterfaceC1483320oat() { // from class: X.0oZO
            @Override // X.InterfaceC1483320oat
            public final HybridCard LJJ(Context context, Uri rawUri, InterfaceC1538840q2R interfaceC1538840q2R, Bundle bundle) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(rawUri, "rawUri");
                return null;
            }

            @Override // X.InterfaceC1483320oat
            public final HybridDialog LJJJJJL(Context context, Uri rawUri, InterfaceC1538840q2R interfaceC1538840q2R, Bundle bundle) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(rawUri, "rawUri");
                return null;
            }

            @Override // X.InterfaceC1483320oat
            public final HybridFragment LJJJLZIJ(Context context, Uri rawUri, InterfaceC1538840q2R interfaceC1538840q2R, Bundle bundle) {
                Intrinsics.checkNotNullParameter(rawUri, "rawUri");
                return null;
            }

            @Override // X.InterfaceC1483320oat
            public final boolean LJLJI(Context context, Uri rawUri, C1538790q2M c1538790q2M, Bundle bundle) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(rawUri, "rawUri");
                return false;
            }

            @Override // X.InterfaceC1483320oat
            public final void init() {
            }
        });
        linkedHashMap.put(IMixMethodProvider.class, new IMixMethodProvider() { // from class: X.0n8S
            @Override // com.bytedance.android.annie.xbridge.mix.IMixMethodProvider
            public final void registerMethod(JSBridgeManager jsBridgeManager, IHybridComponent hybridComponent) {
                Intrinsics.checkNotNullParameter(jsBridgeManager, "jsBridgeManager");
                Intrinsics.checkNotNullParameter(hybridComponent, "hybridComponent");
            }
        });
        linkedHashMap.put(InterfaceC1483300oar.class, new InterfaceC1483300oar() { // from class: X.0oZh
            @Override // X.InterfaceC1483300oar
            public final void LJLI(Context context, Uri uri) {
            }
        });
        return linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T extends X.InterfaceC646602Xl> void LJ(java.lang.Class<? extends X.InterfaceC646602Xl> r9, T r10, java.lang.String r11) {
        /*
            r8 = this;
            java.lang.String r7 = " service is: "
            java.lang.String r6 = "service type is: "
            java.lang.String r0 = "clazz"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "obj"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "bizKey"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.util.List<java.lang.String> r0 = X.C1482800oa3.LJFF
            boolean r0 = r0.contains(r11)
            java.lang.String r5 = "AnnieNGServiceCenter"
            if (r0 != 0) goto L23
            java.lang.String r0 = "未注册的bizKey"
            com.ss.android.agilelogger.ALog.e(r5, r0)
            return
        L23:
            java.util.concurrent.ConcurrentHashMap r0 = LIZJ()
            java.lang.String r1 = "default"
            java.lang.Object r0 = r0.get(r1)
            if (r0 == 0) goto L42
            java.util.concurrent.ConcurrentHashMap r0 = LIZJ()
            java.lang.Object r0 = r0.get(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.util.Map r0 = (java.util.Map) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L45
        L42:
            LIZLLL()
        L45:
            java.util.concurrent.ConcurrentHashMap r0 = LIZJ()     // Catch: java.lang.Throwable -> L9d
            java.lang.Object r0 = r0.get(r11)     // Catch: java.lang.Throwable -> L9d
            if (r0 != 0) goto L8d
            java.util.concurrent.ConcurrentHashMap r1 = LIZJ()     // Catch: java.lang.Throwable -> L9d
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap     // Catch: java.lang.Throwable -> L9d
            r0.<init>()     // Catch: java.lang.Throwable -> L9d
            r0.put(r9, r10)     // Catch: java.lang.Throwable -> L9d
            r1.put(r11, r0)     // Catch: java.lang.Throwable -> L9d
        L5e:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L9d
            r1.<init>(r6)     // Catch: java.lang.Throwable -> L9d
            r1.append(r9)     // Catch: java.lang.Throwable -> L9d
            r1.append(r7)     // Catch: java.lang.Throwable -> L9d
            r1.append(r10)     // Catch: java.lang.Throwable -> L9d
            java.lang.String r0 = "  has registered to '"
            r1.append(r0)     // Catch: java.lang.Throwable -> L9d
            r1.append(r11)     // Catch: java.lang.Throwable -> L9d
            java.lang.String r0 = "' group with AnnieNGServiceCenter@"
            r1.append(r0)     // Catch: java.lang.Throwable -> L9d
            int r0 = r8.hashCode()     // Catch: java.lang.Throwable -> L9d
            r1.append(r0)     // Catch: java.lang.Throwable -> L9d
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> L9d
            com.ss.android.agilelogger.ALog.i(r5, r0)     // Catch: java.lang.Throwable -> L9d
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L9d
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L9d
            goto Lb0
        L8d:
            java.util.concurrent.ConcurrentHashMap r0 = LIZJ()     // Catch: java.lang.Throwable -> L9d
            java.lang.Object r0 = r0.get(r11)     // Catch: java.lang.Throwable -> L9d
            java.util.Map r0 = (java.util.Map) r0     // Catch: java.lang.Throwable -> L9d
            if (r0 == 0) goto L5e
            r0.put(r9, r10)     // Catch: java.lang.Throwable -> L9d
            goto L5e
        L9d:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.ann.se.ann27"
            java.lang.String r2 = "regser"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        Lb0:
            java.lang.Throwable r2 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r2 == 0) goto Ldf
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r6)
            r1.append(r9)
            r1.append(r7)
            r1.append(r10)
            java.lang.String r0 = "  registered Failure to "
            r1.append(r0)
            r1.append(r11)
            java.lang.String r0 = " group with AnnieNGServiceCenter, message is "
            r1.append(r0)
            java.lang.String r0 = r2.getMessage()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            com.ss.android.agilelogger.ALog.e(r5, r0)
        Ldf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.service.AnnieNGServiceCenter.LJ(java.lang.Class, X.02Xl, java.lang.String):void");
    }
}
