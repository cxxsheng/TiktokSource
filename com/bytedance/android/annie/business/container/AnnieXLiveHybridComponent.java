package com.bytedance.android.annie.business.container;

import X.C02G3;
import X.C1422160n0F;
import X.C1423070n1i;
import X.C1482800oa3;
import X.C1538050q1A;
import X.C1538060q1B;
import X.C1538300q1Z;
import X.C1538500q1t;
import X.C1538980q2f;
import X.C1539540q3Z;
import X.ComponentCallbacks2C1483200oah;
import X.InterfaceC1418980mv7;
import X.InterfaceC1422200n0J;
import X.InterfaceC1423080n1j;
import X.InterfaceC1482660oZp;
import X.InterfaceC1483710obW;
import X.InterfaceC1538090q1E;
import X.InterfaceC1538470q1q;
import X.InterfaceC1538840q2R;
import X.InterfaceC1923607Yp;
import X.InterfaceC406220FpZ;
import X.InterfaceC646602Xl;
import X.InterfaceC712802jb;
import X.InterfaceC937980aPJ;
import Y.AActionS115S1100000_31;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.android.annie.api.bridge.ShareInfo;
import com.bytedance.android.annie.api.card.CardCustomMonitorKey;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.data.subscribe.GsonUtil;
import com.bytedance.android.annie.bridge.JSBridgeManager;
import com.bytedance.android.annie.business.ability.schema.model.AnnieXLiveCardModel;
import com.bytedance.android.annie.business.container.AnnieXLiveHybridComponent;
import com.bytedance.android.annie.card.ContainerInitialPropsManager;
import com.bytedance.android.annie.card.ExternalAddJsEventHelper;
import com.bytedance.android.annie.card.base.BaseHybridComponent;
import com.bytedance.android.annie.param.AnnieXLiveContext;
import com.bytedance.android.annie.param.JsGsonMap;
import com.bytedance.android.annie.param.UtilsKt;
import com.bytedance.android.annie.scheme.vo.refactor.PageType;
import com.bytedance.android.annie.service.business.latch.IAnnieBusinessLatchService;
import com.bytedance.android.annie.service.data.DataProviderService;
import com.bytedance.android.annie.service.latch.ILatchService;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.android.annie.websocket.SocketManager;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.BuiltinFetcher;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.webkit.InjectData;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class AnnieXLiveHybridComponent extends BaseHybridComponent implements ViewTreeObserver.OnPreDrawListener, InterfaceC1423080n1j {
    public static final /* synthetic */ int r = 0;
    public final Context a;
    public final IContainer b;
    public final AnnieXLiveCardModel c;
    public final AnnieXLiveContext d;
    public InterfaceC406220FpZ e;
    public final DataProviderService f;
    public JSBridgeManager g;
    public final Map<String, Map<String, String>> h;
    public long i;
    public String j;
    public final List<InterfaceC1418980mv7> k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public Map<String, ? extends Object> f5259m;
    public Map<String, Object> n;
    public Disposable o;
    public final CopyOnWriteArrayList<C1538060q1B> p;
    public final CopyOnWriteArrayList<C1538050q1A> q;

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent
    public final boolean isAnnieXComponent() {
        return true;
    }

    @Override // X.InterfaceC1423080n1j
    public final void onInjectShareInfo(ShareInfo shareInfo) {
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent
    public final void onPause() {
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent
    public final void onResume() {
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent, X.InterfaceC1430870nEI
    public final C1538300q1Z getAnnieContext() {
        return this.d;
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent
    public final JSBridgeManager getJSBridgeManger() {
        return this.g;
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent, com.bytedance.android.annie.api.card.IHybridComponent
    public final boolean canGoBack() {
        return this.b.canGoBack();
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public final void close() {
        this.b.close();
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent, com.bytedance.android.annie.api.card.IHybridComponent
    public final String containerId() {
        return this.b.getContainerId();
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public final String getBizKey() {
        return this.d.getBizKey();
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent, com.bytedance.android.annie.api.card.IHybridComponent
    public final Map<String, Long> getExtraPerfInfo() {
        return this.b.getPerfMap();
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent, com.bytedance.android.annie.api.card.IHybridComponent
    public final View getHybridView() {
        return this.b.getKitView();
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent
    public final View getView() {
        return this.b.getKitView();
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent, com.bytedance.android.annie.api.card.IHybridComponent
    public final void goBack() {
        this.b.goBack();
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent, com.bytedance.android.annie.api.card.IHybridComponent
    public final void hide() {
        this.b.enterBackground();
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent, com.bytedance.android.annie.api.card.IHybridComponent
    public final void show() {
        this.b.enterForeground();
    }

    @Override // X.InterfaceC1423080n1j
    public final void onRefresh() {
        HybridLogger.INSTANCE.i("AnnieXLiveHybridComponent", "===onRefresh===", null, null);
        load(null, null);
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent, com.bytedance.android.annie.api.card.IHybridComponent
    public final void addOnPreDrawListener() {
        LynxView lynxView;
        View kitView = this.b.getKitView();
        if ((kitView instanceof LynxView) && (lynxView = (LynxView) kitView) != null) {
            realAddOnPreDrawListener(lynxView);
        }
    }

    public final InjectData LIZ() {
        String strLIZIZ;
        Map<String, Object> mapObserveWith = observeWith(this.c.LIZIZ(), this.c.LIZ());
        GsonUtil gsonUtil = GsonUtil.LIZ;
        gsonUtil.getClass();
        Pair pair = new Pair(GsonUtil.LIZIZ(mapObserveWith), mapObserveWith);
        String str = (String) pair.getFirst();
        pair.getSecond();
        Map<String, Object> map = this.n;
        if (map == null) {
            strLIZIZ = "{}";
        } else {
            Intrinsics.checkNotNull(map);
            gsonUtil.getClass();
            strLIZIZ = GsonUtil.LIZIZ(map);
        }
        return new InjectData("{}", str, strLIZIZ);
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public final IHybridComponent.HybridType hybridType() {
        Object objCreateFailure;
        AnnieXLiveCardModel annieXLiveCardModel = this.c;
        annieXLiveCardModel.getClass();
        try {
            objCreateFailure = Uri.parse(annieXLiveCardModel.LIZ()).getHost();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann.bu.abi.sc.mo.ann50", "gorihos", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure) || objCreateFailure == null) {
            objCreateFailure = "";
        }
        if (Intrinsics.areEqual(objCreateFailure, "webcast_webview")) {
            return IHybridComponent.HybridType.H5;
        }
        if (Intrinsics.areEqual(objCreateFailure, "webcast_lynxview")) {
            return IHybridComponent.HybridType.LYNX;
        }
        return IHybridComponent.HybridType.LYNX;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        LynxView lynxView;
        View kitView = this.b.getKitView();
        if ((kitView instanceof LynxView) && (lynxView = (LynxView) kitView) != null && (lynxView.getWidth() != 0 || lynxView.getHeight() != 0)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(lynxView.getViewTreeObserver(), this);
            Boolean boolLIZ = AnnieConfigSettingKeys.ANNIE_OPEN_PRE_DRAW_FOR_LYNX.LIZ();
            Intrinsics.checkNotNullExpressionValue(boolLIZ, "ANNIE_OPEN_PRE_DRAW_FOR_LYNX.value");
            if (boolLIZ.booleanValue()) {
                lynxView.updateScreenMetrics(C1539540q3Z.LJI(), C1539540q3Z.LJFF());
            } else {
                lynxView.updateScreenMetrics(lynxView.getWidth(), lynxView.getHeight());
            }
            lynxView.requestLayout();
        }
        OnPreDrawLancet.cancelCount = 0;
        return true;
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent, com.bytedance.android.annie.api.card.IHybridComponent
    public final void release() {
        if (!this.h.isEmpty()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (Map.Entry entry : ((LinkedHashMap) this.h).entrySet()) {
                String str = (String) entry.getKey();
                Map<String, String> map = (Map) entry.getValue();
                if (!map.containsKey("duration")) {
                    map.put("duration", String.valueOf(jCurrentTimeMillis - this.i));
                }
                ((InterfaceC937980aPJ) getService(InterfaceC937980aPJ.class)).logV3(str, map);
            }
            ((LinkedHashMap) this.h).clear();
        }
        if (IConditionCallKt.enableAnnieXLiveLatchFix()) {
            InterfaceC1483710obW latchProcess = this.d.getLatchProcess();
            if (latchProcess != null) {
                latchProcess.dispose();
            }
            IAnnieBusinessLatchService iAnnieBusinessLatchService = (IAnnieBusinessLatchService) Annie.LJIIIZ(IAnnieBusinessLatchService.class, "host");
            Uri EMPTY = this.c.LIZJ;
            if (EMPTY == null) {
                EMPTY = Uri.EMPTY;
                Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
            }
            iAnnieBusinessLatchService.LJJJJZ(EMPTY);
        }
        String str2 = this.j;
        if (str2 != null) {
            Lazy lazy = ContainerInitialPropsManager.LIZ;
            ((HashMap) ContainerInitialPropsManager.LIZ.getValue()).remove(str2);
        }
        ((ArrayList) this.k).clear();
        ExternalAddJsEventHelper.LIZ();
        InterfaceC406220FpZ interfaceC406220FpZ = this.e;
        if (interfaceC406220FpZ != null) {
            interfaceC406220FpZ.release();
        }
        this.f.LIZ();
        this.d.release();
        JSBridgeManager jSBridgeManager = this.g;
        if (jSBridgeManager != null) {
            jSBridgeManager.LJFF();
        }
        this.g = null;
        HashMap<String, HashMap<String, ? super InterfaceC1422200n0J>> map2 = SocketManager.LIZ;
        SocketManager socketManagerLIZ = C1422160n0F.LIZ();
        String strContainerId = containerId();
        socketManagerLIZ.getClass();
        SocketManager.LIZ(strContainerId, null);
        this.j = null;
        this.c.getClass();
        ComponentCallbacks2C1483200oah.a.LIZ(this.a);
        this.b.release();
        Boolean boolLIZ = AnnieConfigSettingKeys.ENABLE_ANNIEX_LIFECYCLE_RELEASE.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "ENABLE_ANNIEX_LIFECYCLE_RELEASE.value");
        if (boolLIZ.booleanValue()) {
            Iterator<C1538060q1B> it = this.p.iterator();
            while (it.hasNext()) {
                it.next().getClass();
            }
            Iterator<C1538050q1A> it2 = this.q.iterator();
            while (it2.hasNext()) {
                it2.next().onRelease();
            }
            this.p.clear();
            this.q.clear();
        } else {
            this.p.clear();
            this.q.clear();
        }
        Disposable disposable = this.o;
        if (disposable != null) {
            disposable.dispose();
        }
        this.o = null;
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public final void reloadTemplate(Map<String, ? extends Object> map) {
        this.b.reloadTemplate(map);
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent
    public final <T extends InterfaceC646602Xl> T getService(Class<? extends T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T) Annie.LJIIIZ(clazz, getBizKey());
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public final void updateGlobalProps(Map<String, ? extends Object> map) {
        if (map != null) {
            this.b.updateGlobalProps(C02G3.LIZ(map));
        }
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent
    public final void registerLifecycleCallback(InterfaceC1538090q1E lifecycleCallback) {
        Intrinsics.checkNotNullParameter(lifecycleCallback, "lifecycleCallback");
        if (lifecycleCallback instanceof C1538060q1B) {
            this.p.add(lifecycleCallback);
        } else {
            if (!(lifecycleCallback instanceof C1538050q1A)) {
                return;
            }
            this.q.add(lifecycleCallback);
        }
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent, com.bytedance.android.annie.api.card.IHybridComponent
    public final void setJSBridgeListener(InterfaceC1418980mv7 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.k.add(listener);
        JSBridgeManager jSBridgeManager = this.g;
        if (jSBridgeManager != null) {
            listener.onJSBridgeCreated(jSBridgeManager);
        }
    }

    public final void LIZLLL(String str) {
        if (str != null) {
            if (!AnnieConfigSettingKeys.ANNIEX_FIX_LOAD_SCHEMA.LIZ().booleanValue()) {
                AnnieXLiveContext annieXLiveContext = this.d;
                Uri uri = Uri.parse(str);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(it)");
                annieXLiveContext.reload(uri);
            }
            this.b.loadSchema(str, this.n);
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        this.b.reload(this.n);
    }

    public final void LJ(List<? extends InterfaceC1418980mv7> list) {
        JSBridgeManager jSBridgeManager = this.g;
        if (jSBridgeManager != null) {
            Iterator<T> it = this.k.iterator();
            while (it.hasNext()) {
                ((InterfaceC1418980mv7) it.next()).onJSBridgeCreated(jSBridgeManager);
            }
            if (list != null) {
                Iterator<T> it2 = list.iterator();
                while (it2.hasNext()) {
                    ((InterfaceC1418980mv7) it2.next()).onJSBridgeCreated(jSBridgeManager);
                }
            }
        }
    }

    public final void realAddOnPreDrawListener(LynxView lynxView) {
        boolean zBooleanValue;
        ViewTreeObserver viewTreeObserver;
        Boolean value;
        BooleanParam booleanParam = this.c.LIZLLL;
        if (booleanParam != null && (value = booleanParam.getValue()) != null) {
            zBooleanValue = value.booleanValue();
        } else {
            zBooleanValue = false;
        }
        Boolean boolLIZ = AnnieConfigSettingKeys.ANNIE_OPEN_PRE_DRAW_FOR_LYNX.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "ANNIE_OPEN_PRE_DRAW_FOR_LYNX.value");
        if ((boolLIZ.booleanValue() || zBooleanValue) && LynxEnv.inst().isNativeLibraryLoaded() && (viewTreeObserver = lynxView.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserver, this);
        }
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public final void updateData(Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Boolean boolLIZ = AnnieConfigSettingKeys.BUGFIX_WEBCAST_UPDATE_DATA.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "BUGFIX_WEBCAST_UPDATE_DATA.value");
        if (boolLIZ.booleanValue()) {
            this.b.updateData(C02G3.LIZ(data));
        } else {
            this.b.updateGlobalProps(C02G3.LIZ(data));
        }
    }

    public final InjectData LIZIZ(Map<String, ? extends Object> map) {
        Map<String, ? extends Object> mapObserveWith;
        String strLIZIZ;
        Boolean boolLIZ = AnnieConfigSettingKeys.ENABLE_ANNIEX_WEBCAST_JSON_OPT.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "ENABLE_ANNIEX_WEBCAST_JSON_OPT.value");
        if (boolLIZ.booleanValue()) {
            String strLIZIZ2 = this.c.LIZIZ();
            String strLIZ = this.c.LIZ();
            mapObserveWith = this.f5259m;
            if (mapObserveWith != null) {
                Intrinsics.checkNotNull(mapObserveWith);
            } else {
                mapObserveWith = observeWith(strLIZIZ2, strLIZ);
                this.f5259m = mapObserveWith;
                Intrinsics.checkNotNull(mapObserveWith);
            }
        } else {
            mapObserveWith = observeWith(this.c.LIZIZ(), this.c.LIZ());
        }
        GsonUtil gsonUtil = GsonUtil.LIZ;
        gsonUtil.getClass();
        String strLIZIZ3 = GsonUtil.LIZIZ(mapObserveWith);
        Map<String, Object> map2 = this.n;
        if (map2 == null) {
            strLIZIZ = "{}";
        } else if (map == null && this.j == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("{\"initialProps\":");
            sb.append(strLIZIZ3);
            sb.append('}');
            strLIZIZ = StringBuilderCache.release(sb);
        } else {
            Intrinsics.checkNotNull(map2);
            gsonUtil.getClass();
            strLIZIZ = GsonUtil.LIZIZ(map2);
        }
        return new InjectData("{}", strLIZIZ3, strLIZIZ);
    }

    public final Map<String, Object> LIZJ(Map<String, ? extends Object> map) {
        Map<String, ? extends Object> mapObserveWith;
        String str = this.j;
        if (str != null) {
            Lazy lazy = ContainerInitialPropsManager.LIZ;
            JsonObject jsonObject = (JsonObject) ((HashMap) ContainerInitialPropsManager.LIZ.getValue()).get(str);
            if (jsonObject != null) {
                Lazy lazy2 = UtilsKt.LIZ;
                map = new JsGsonMap(jsonObject);
            }
        }
        ((ILatchService) getService(ILatchService.class)).LLF(this.c.LIZIZ());
        Boolean boolLIZ = AnnieConfigSettingKeys.ENABLE_ANNIEX_WEBCAST_JSON_OPT.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "ENABLE_ANNIEX_WEBCAST_JSON_OPT.value");
        if (boolLIZ.booleanValue()) {
            String strLIZIZ = this.c.LIZIZ();
            String strLIZ = this.c.LIZ();
            mapObserveWith = this.f5259m;
            if (mapObserveWith != null) {
                Intrinsics.checkNotNull(mapObserveWith);
            } else {
                mapObserveWith = observeWith(strLIZIZ, strLIZ);
                this.f5259m = mapObserveWith;
                Intrinsics.checkNotNull(mapObserveWith);
            }
        } else {
            mapObserveWith = observeWith(this.c.LIZIZ(), this.c.LIZ());
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!mapObserveWith.isEmpty()) {
            linkedHashMap.put("initialProps", mapObserveWith);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (map != null) {
            for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                Object value = entry.getValue();
                if (value != null) {
                    linkedHashMap2.put(entry.getKey(), value);
                }
            }
        }
        if (!linkedHashMap2.isEmpty()) {
            linkedHashMap.putAll(linkedHashMap2);
        }
        if (linkedHashMap.isEmpty()) {
            return null;
        }
        return linkedHashMap;
    }

    public final void LJFF(String schema) {
        final String str;
        String strLIZIZ;
        Comparable comparable;
        LynxView lynxView;
        Intrinsics.checkNotNullParameter(schema, "schema");
        IHybridComponent.HybridType hybridType = hybridType();
        final String strLIZ = this.c.LIZ();
        final String str2 = (String) this.c.LJ.getValue();
        IHybridComponent.HybridType hybridType2 = IHybridComponent.HybridType.LYNX;
        if (hybridType == hybridType2) {
            str = "lynx";
        } else {
            str = "web";
        }
        Boolean boolLIZ = AnnieConfigSettingKeys.SEND_LOG_IN_CHILD_THREAD.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "SEND_LOG_IN_CHILD_THREAD.value");
        if (boolLIZ.booleanValue()) {
            Schedulers.computation().scheduleDirect(new Runnable() { // from class: X.0q1o
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AnnieXLiveHybridComponent annieXLiveHybridComponent = this.a;
                    annieXLiveHybridComponent.LJI(annieXLiveHybridComponent.c.LIZ(), str, strLIZ, str2);
                }
            });
        } else {
            LJI(this.c.LIZ(), str, strLIZ, str2);
        }
        IContainer iContainer = this.b;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("containerID", containerId());
        linkedHashMap.put("forestSessionId", containerId());
        if (hybridType() == hybridType2) {
            String strLIZIZ2 = this.c.LIZIZ();
            HybridLogger.INSTANCE.i("AnnieXLiveHybridComponent", "===AnnieXLiveHybridComponent 拼接公共参数===", null, null);
            Uri uri = Uri.parse(strLIZIZ2);
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            Uri.Builder builderBuildUpon = uri.buildUpon();
            Iterator<T> it = ((InterfaceC1923607Yp) Annie.LJIIIZ(InterfaceC1923607Yp.class, "host")).LJJLIIIJLJLI().entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if ((!StringsKt__StringsKt.isBlank((CharSequence) entry.getValue())) && !queryParameterNames.contains(entry.getKey())) {
                    builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                }
            }
            strLIZIZ = builderBuildUpon.build().toString();
            Intrinsics.checkNotNullExpressionValue(strLIZIZ, "uriBuilder.build().toString()");
        } else {
            strLIZIZ = this.c.LIZIZ();
        }
        linkedHashMap.put("location", strLIZIZ);
        if (hybridType() == IHybridComponent.HybridType.LYNX) {
            comparable = 0;
        } else {
            comparable = Boolean.FALSE;
        }
        linkedHashMap.put(BuiltinFetcher.BUILTIN_DIR, comparable);
        iContainer.updateGlobalProps(linkedHashMap);
        View kitView = this.b.getKitView();
        if ((kitView instanceof LynxView) && (lynxView = (LynxView) kitView) != null) {
            InterfaceC1483710obW latchProcess = this.d.getLatchProcess();
            if (latchProcess != null) {
                latchProcess.iV(this);
            }
            realAddOnPreDrawListener(lynxView);
        }
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent
    public final void updateScreenMetrics(int i, int i2) {
        this.b.updateScreenMetrics(i, i2);
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent, com.bytedance.android.annie.api.card.IHybridComponent
    public final void registerMethod(String name, BaseStatefulMethod.Provider method) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(method, "method");
        JSBridgeManager jSBridgeManager = this.g;
        if (jSBridgeManager != null) {
            jSBridgeManager.registerMethod(name, method);
        }
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent
    public final <T extends InterfaceC646602Xl> void registerService(Class<? extends InterfaceC646602Xl> clazz, T obj) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(obj, "obj");
        Annie.LJIIL(clazz, obj, getBizKey());
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent, com.bytedance.android.annie.api.card.IHybridComponent
    public final <T> void sendJsEvent(final String name, final T data) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(data, "data");
        this.b.sendEvent(new IEvent(name, data) { // from class: X.0q1p
            public final String LIZ;
            public final Object LIZIZ;

            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
            public final String getName() {
                return this.LIZ;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
            public final Object getParams() {
                return this.LIZIZ;
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.LIZ = name;
                this.LIZIZ = data instanceof String ? new JSONObject((String) data) : data;
            }
        });
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent, com.bytedance.android.annie.api.card.IHybridComponent
    public final <P, R> void registerMethod(String name, BaseStatelessMethod<P, R> method) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(method, "method");
        JSBridgeManager jSBridgeManager = this.g;
        if (jSBridgeManager != null) {
            jSBridgeManager.registerMethod(name, method);
        }
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public final void load(String str, final Map<String, ? extends Object> map) {
        InjectData injectDataLIZ;
        if (IConditionCallKt.enableAnnieXWebcastInitDataThreadOpt() && !Intrinsics.areEqual(this.b.getViewType(), "card")) {
            this.o = Observable.create(new ObservableOnSubscribe() { // from class: X.0q1m
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter<Map<String, Object>> _emitter) {
                    InjectData injectDataLIZ2;
                    Intrinsics.checkNotNullParameter(_emitter, "_emitter");
                    AnnieXLiveHybridComponent annieXLiveHybridComponent = this.LIZ;
                    annieXLiveHybridComponent.n = annieXLiveHybridComponent.LIZJ(map);
                    Boolean boolLIZ = AnnieConfigSettingKeys.ENABLE_ANNIEX_WEBCAST_JSON_OPT.LIZ();
                    Intrinsics.checkNotNullExpressionValue(boolLIZ, "ENABLE_ANNIEX_WEBCAST_JSON_OPT.value");
                    if (boolLIZ.booleanValue()) {
                        injectDataLIZ2 = this.LIZ.LIZIZ(map);
                    } else {
                        injectDataLIZ2 = this.LIZ.LIZ();
                    }
                    this.LIZ.b.registerWeakHolder(InjectData.class, injectDataLIZ2);
                    _emitter.onComplete();
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnComplete(new AActionS115S1100000_31(this, str, 0)).subscribe();
            return;
        }
        this.n = LIZJ(map);
        Boolean boolLIZ = AnnieConfigSettingKeys.ENABLE_ANNIEX_WEBCAST_JSON_OPT.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "ENABLE_ANNIEX_WEBCAST_JSON_OPT.value");
        if (boolLIZ.booleanValue()) {
            injectDataLIZ = LIZIZ(map);
        } else {
            injectDataLIZ = LIZ();
        }
        this.b.registerWeakHolder(InjectData.class, injectDataLIZ);
        LIZLLL(str);
    }

    public final void LJII(CardCustomMonitorKey key, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        String strContainerId = containerId();
        if (strContainerId == null) {
        }
        InterfaceC1538470q1q interfaceC1538470q1qLJJJLIIL = ((InterfaceC1482660oZp) getService(InterfaceC1482660oZp.class)).LJJJLIIL();
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setCustomMonitorKey ");
        sb.append(key);
        sb.append(", value: ");
        sb.append(value);
        sb.append(", monitorId: ");
        sb.append(strContainerId);
        hybridLogger.i("AnnieXLiveHybridComponent", StringBuilderCache.release(sb), null, null);
        switch (C1538980q2f.LIZ[key.ordinal()]) {
            case 1:
                if (!this.l) {
                    this.l = true;
                    if (value instanceof Long) {
                        Number number = (Number) value;
                        interfaceC1538470q1qLJJJLIIL.LIZ(strContainerId, "open_time", number.longValue());
                        Bundle bundle = this.d.getBundle();
                        if (bundle != null) {
                            bundle.putString("has_reload", value.toString());
                        }
                        Bundle bundle2 = this.d.getBundle();
                        if (bundle2 != null) {
                            bundle2.putLong("real_open_time", number.longValue());
                            break;
                        }
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("setCustomMonitorKey ");
                        sb2.append(key);
                        sb2.append(", typeof value is not Long, do nothing");
                        hybridLogger.i("AnnieXLiveHybridComponent", StringBuilderCache.release(sb2), null, null);
                        break;
                    }
                }
                break;
            case 2:
                if (value instanceof Long) {
                    interfaceC1538470q1qLJJJLIIL.LIZ(strContainerId, "user_open_time", ((Number) value).longValue());
                    Bundle bundle3 = this.d.getBundle();
                    if (bundle3 != null) {
                        bundle3.putString("user_open_time", value.toString());
                        break;
                    }
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("setCustomMonitorKey ");
                    sb3.append(key);
                    sb3.append(", typeof value is not Long, do nothing");
                    hybridLogger.i("AnnieXLiveHybridComponent", StringBuilderCache.release(sb3), null, null);
                    break;
                }
                break;
            case 3:
                if (value instanceof Integer) {
                    interfaceC1538470q1qLJJJLIIL.LIZLLL(strContainerId, ((Number) value).intValue());
                    break;
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("setCustomMonitorKey ");
                    sb4.append(key);
                    sb4.append(", typeof value is not Int, do nothing");
                    hybridLogger.i("AnnieXLiveHybridComponent", StringBuilderCache.release(sb4), null, null);
                    break;
                }
            case 4:
                interfaceC1538470q1qLJJJLIIL.LIZIZ(strContainerId, "is_container_preload", value.toString());
                Bundle bundle4 = this.d.getBundle();
                if (bundle4 != null) {
                    bundle4.putString("is_container_preload", value.toString());
                    break;
                }
                break;
            case 5:
                interfaceC1538470q1qLJJJLIIL.LIZIZ(strContainerId, "is_user_open", value.toString());
                Bundle bundle5 = this.d.getBundle();
                if (bundle5 != null) {
                    bundle5.putString("is_user_open", value.toString());
                    break;
                }
                break;
            case 6:
                interfaceC1538470q1qLJJJLIIL.LIZIZ(strContainerId, "is_prerender", value.toString());
                Bundle bundle6 = this.d.getBundle();
                if (bundle6 != null) {
                    bundle6.putString("is_prerender", value.toString());
                    break;
                }
                break;
            case 7:
                interfaceC1538470q1qLJJJLIIL.LIZIZ(strContainerId, "has_reload", value.toString());
                Bundle bundle7 = this.d.getBundle();
                if (bundle7 != null) {
                    bundle7.putString("has_reload", value.toString());
                    break;
                }
                break;
            case 8:
                interfaceC1538470q1qLJJJLIIL.LIZIZ(strContainerId, "hint_seclink", value.toString());
                Bundle bundle8 = this.d.getBundle();
                if (bundle8 != null) {
                    bundle8.putString("hint_seclink", value.toString());
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01fb A[Catch: all -> 0x0229, TryCatch #5 {all -> 0x0229, blocks: (B:110:0x01b4, B:114:0x01bd, B:118:0x01c5, B:123:0x01e3, B:126:0x01ea, B:128:0x01ee, B:145:0x0225, B:122:0x01d9, B:135:0x01fb, B:140:0x0219, B:144:0x0223, B:139:0x020f, B:120:0x01cf, B:137:0x0205), top: B:163:0x01b4, inners: #3, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0135 A[Catch: all -> 0x0163, TryCatch #1 {all -> 0x0163, blocks: (B:53:0x00ee, B:57:0x00f7, B:61:0x00ff, B:66:0x011d, B:69:0x0124, B:71:0x0128, B:88:0x015f, B:65:0x0113, B:78:0x0135, B:83:0x0153, B:87:0x015d, B:82:0x0149, B:63:0x0109, B:80:0x013f), top: B:155:0x00ee, inners: #0, #4 }] */
    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.Object> observeWith(java.lang.String r19, java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 588
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.business.container.AnnieXLiveHybridComponent.observeWith(java.lang.String, java.lang.String):java.util.Map");
    }

    public final void LJI(String str, String str2, String str3, String str4) {
        ((InterfaceC937980aPJ) getService(InterfaceC937980aPJ.class)).logV3("livesdk_live_container_load", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("scheme", str), TuplesKt.to("container_type", str2), TuplesKt.to("original_url", str3), TuplesKt.to("url", str4), TuplesKt.to("page_type", PageType.CARD.getPageType())));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnnieXLiveHybridComponent(Context _context, IContainer _container, AnnieXLiveCardModel _annieXLiveCardModel, AnnieXLiveContext _annieXLiveContext) {
        C1423070n1i c1423070n1i;
        super(_annieXLiveContext);
        Intrinsics.checkNotNullParameter(_context, "_context");
        Intrinsics.checkNotNullParameter(_container, "_container");
        Intrinsics.checkNotNullParameter(_annieXLiveCardModel, "_annieXLiveCardModel");
        Intrinsics.checkNotNullParameter(_annieXLiveContext, "_annieXLiveContext");
        this.a = _context;
        this.b = _container;
        this.c = _annieXLiveCardModel;
        this.d = _annieXLiveContext;
        this.f = new DataProviderService(_annieXLiveContext.getBizKey());
        this.h = new LinkedHashMap();
        this.k = new ArrayList();
        if (C1482800oa3.LJI && C1482800oa3.LIZIZ().LIZ.LIZ && !Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            throw new RuntimeException("不能在子线程创建Annie组件");
        }
        ComponentCallbacks2C1483200oah componentCallbacks2C1483200oah = ComponentCallbacks2C1483200oah.a;
        synchronized (ComponentCallbacks2C1483200oah.c) {
            if (ComponentCallbacks2C1483200oah.b == 0) {
                _context.registerComponentCallbacks(componentCallbacks2C1483200oah);
            }
            ComponentCallbacks2C1483200oah.b++;
        }
        ExternalAddJsEventHelper.LIZIZ();
        if (this.j == null) {
            this.j = _annieXLiveContext.getUri().getQueryParameter("__initialProps_data_key");
        }
        Resources resources = C1539540q3Z.LJ();
        Intrinsics.checkNotNullParameter(resources, "resources");
        C1538500q1t.LIZ = resources.getConfiguration().screenWidthDp;
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initScreenSizeAndOrientation, screenWidthDp:");
        sb.append(C1538500q1t.LIZ);
        sb.append(", screenHeightDp:");
        sb.append(resources.getConfiguration().screenHeightDp);
        hybridLogger.i("AnnieXLiveMultiWindowHelper", StringBuilderCache.release(sb), null, null);
        _container.bindContainerId(_annieXLiveContext.getUuid());
        InterfaceC1538840q2R commonLifecycle = _annieXLiveContext.getCommonLifecycle();
        if (commonLifecycle != null) {
            commonLifecycle.onBeforeJsbRegister();
        }
        JSBridgeManager jSBridgeManager = new JSBridgeManager(this.d, this, this.a);
        this.g = jSBridgeManager;
        jSBridgeManager.LIZ();
        JSBridgeManager jSBridgeManager2 = this.g;
        if (jSBridgeManager2 != null && (c1423070n1i = jSBridgeManager2.LJIJI) != null) {
            c1423070n1i.LIZ(this);
        }
        registerMethod("lynxReleaseSendLog", new BaseStatelessMethod<JsonObject, Object>() { // from class: X.0PnG
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
            public final Object invoke(JsonObject jsonObject, CallContext context) {
                String eventName;
                JsonObject params = jsonObject;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(context, "context");
                JsonElement jsonElement = params.get("eventName");
                if (jsonElement != null && jsonElement.isJsonPrimitive() && !TextUtils.isEmpty(jsonElement.getAsJsonPrimitive().getAsString())) {
                    JsonElement jsonElement2 = params.get("noLivePrefix");
                    if (jsonElement2 != null && jsonElement2.isJsonPrimitive() && jsonElement2.getAsJsonPrimitive().getAsBoolean()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("noLivePrefix");
                        sb2.append(jsonElement.getAsString());
                        eventName = StringBuilderCache.release(sb2);
                    } else {
                        eventName = jsonElement.getAsString();
                    }
                    JsonElement jsonElement3 = params.get("params");
                    Map<String, Map<String, String>> map = this.a.h;
                    Intrinsics.checkNotNullExpressionValue(eventName, "eventName");
                    Object objFromJson = GsonProtectorUtils.fromJson(new Gson(), jsonElement3, new TypeToken<Map<String, ? extends String>>() { // from class: X.01ia
                    }.getType());
                    Intrinsics.checkNotNullExpressionValue(objFromJson, "Gson().fromJson(\n       …ype\n                    )");
                    map.put(eventName, objFromJson);
                    return null;
                }
                return null;
            }
        });
        InterfaceC1538840q2R commonLifecycle2 = _annieXLiveContext.getCommonLifecycle();
        if (commonLifecycle2 != null) {
            commonLifecycle2.onJsbRegistered();
        }
        _container.registerWeakHolder(AnnieXLiveContext.class, _annieXLiveContext);
        _container.registerWeakHolder(IHybridComponent.class, this);
        JSBridgeManager jSBridgeManager3 = this.g;
        if (jSBridgeManager3 != null) {
            _container.registerWeakHolder(JSBridgeManager.class, jSBridgeManager3);
            _container.registerWeakHolder(IJSBridgeManager.class, jSBridgeManager3);
        }
        ((InterfaceC712802jb) getService(InterfaceC712802jb.class)).LJLLI(this);
        this.p = new CopyOnWriteArrayList<>();
        this.q = new CopyOnWriteArrayList<>();
    }
}
