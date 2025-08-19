package com.bytedance.android.live.browser.jsbridge.widget;

import X.AbstractC1419370mvk;
import X.AbstractC1428510nAU;
import X.AbstractC1428550nAY;
import X.AbstractC1428570nAa;
import X.AbstractC1428590nAc;
import X.AbstractC1428660nAj;
import X.C1295704vQ;
import X.C1426870n7q;
import X.C1428430nAM;
import X.C1428530nAW;
import X.C1428600nAd;
import X.C1428610nAe;
import X.C1428620nAf;
import X.C1428820nAz;
import X.C1455140nrR;
import X.C308230Bvu;
import X.InterfaceC1426560n7L;
import X.InterfaceC1428520nAV;
import X.InterfaceC918970Zue;
import X.InterfaceC945780abt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.annie.api.data.subscribe.BaseDataObsProvider;
import com.bytedance.android.annie.api.data.subscribe.IDataProvider;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.browser.BrowserServiceImpl;
import com.bytedance.android.live.browser.jsbridge.IStateObservingService;
import com.bytedance.android.live.browser.jsbridge.newmethods.RegisterMessageMethod;
import com.bytedance.android.live.browser.jsbridge.state.StateObservingService;
import com.bytedance.android.live.browser.jsbridge.state.annieObservable.CurrentEpisodeState;
import com.bytedance.android.live.browser.jsbridge.state.observable.RoomMessageState;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.link.constants.UserListInviteType;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.revenue.ILiveRevenueService;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.scene.Scene;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsJvmKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class BridgeSupportWidget extends LiveRecyclableWidget {
    public InterfaceC1426560n7L a;
    public StateObservingService b;
    public Gson c;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a136";
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final InterfaceC1426560n7L Kg() {
        InterfaceC1426560n7L interfaceC1426560n7L = this.a;
        if (interfaceC1426560n7L != null) {
            return interfaceC1426560n7L;
        }
        Intrinsics.throwUninitializedPropertyAccessException("jsBridgeService");
        return null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        C1428600nAd c1428600nAd;
        C1428530nAW c1428530nAW;
        StateObservingService stateObservingService = this.b;
        if (stateObservingService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stateObservingService");
            stateObservingService = null;
        }
        Map<String, AbstractC1428660nAj<?>> map = stateObservingService.LIZ;
        IStateObservingService.ObservableState.CurrentUser currentUser = IStateObservingService.ObservableState.CurrentUser.LIZIZ;
        Object obj = ((ConcurrentHashMap) map).get(currentUser.getKeyString());
        if ((obj instanceof C1428530nAW) && (c1428530nAW = (C1428530nAW) obj) != null) {
            c1428530nAW.e = null;
        }
        IDataProvider iDataProviderLIZ = C1428430nAM.LIZ(currentUser.getKeyString());
        if ((iDataProviderLIZ instanceof C1428600nAd) && (c1428600nAd = (C1428600nAd) iDataProviderLIZ) != null) {
            c1428600nAd.b = null;
        }
        StateObservingService stateObservingService2 = this.b;
        if (stateObservingService2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stateObservingService");
            stateObservingService2 = null;
        }
        for (AbstractC1428660nAj abstractC1428660nAj : CollectionsKt___CollectionsJvmKt.filterIsInstance(((ConcurrentHashMap) stateObservingService2.LIZ).values(), AbstractC1428570nAa.class)) {
            StateObservingService stateObservingService3 = this.b;
            if (stateObservingService3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stateObservingService");
                stateObservingService3 = null;
            }
            stateObservingService3.LIZJ(abstractC1428660nAj);
        }
        Iterator it = CollectionsKt___CollectionsJvmKt.filterIsInstance(((ConcurrentHashMap) C1428430nAM.LIZIZ).values(), AbstractC1428590nAc.class).iterator();
        while (it.hasNext()) {
            C1428430nAM.LIZ.LIZLLL((BaseDataObsProvider) it.next());
        }
        InterfaceC1428520nAV hybridService = ((ILiveRevenueService) ServiceManager.LJIIJ(ILiveRevenueService.class)).getHybridService();
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        hybridService.P(dataCenter);
    }

    public final void Ig(BaseDataObsProvider baseDataObsProvider) {
        ((InterfaceC918970Zue) C1428430nAM.LIZ.LIZJ(baseDataObsProvider).as(autoDispose())).LIZIZ();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        BrowserServiceImpl.Companion.getClass();
        C1426870n7q c1426870n7qLIZ = ((C1455140nrR) BrowserServiceImpl.diComponent).LIZ();
        InterfaceC1426560n7L interfaceC1426560n7L = c1426870n7qLIZ.LIZ.LIZJ.get();
        Intrinsics.checkNotNullParameter(interfaceC1426560n7L, "<set-?>");
        this.a = interfaceC1426560n7L;
        StateObservingService stateObservingService = c1426870n7qLIZ.LIZ.LJII.get();
        Intrinsics.checkNotNullParameter(stateObservingService, "<set-?>");
        this.b = stateObservingService;
        Gson gson = c1426870n7qLIZ.LIZ.LJI.get();
        Intrinsics.checkNotNullParameter(gson, "<set-?>");
        this.c = gson;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        C1428600nAd c1428600nAd;
        C1428530nAW c1428530nAW;
        final DataCenter dataCenter = this.dataCenter;
        if (dataCenter == null) {
            return;
        }
        ((InterfaceC918970Zue) Kg().registerExternalMethodFactory(new AbstractC1419370mvk() { // from class: X.0Bvt
            @Override // X.AbstractC1419370mvk
            public final Map<String, BaseStatelessMethod<?, ?>> LJII(InterfaceC945780abt manager) {
                Intrinsics.checkNotNullParameter(manager, "manager");
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("gotoLive", new C308230Bvu(C1295704vQ.LIZ(this.LIZ.context), this.LIZ.dataCenter)));
            }
        }).as(autoDispose())).LIZIZ();
        ((InterfaceC918970Zue) Kg().registerExternalMethodFactory(new AbstractC1419370mvk() { // from class: com.bytedance.android.live.browser.jsbridge.widget.BridgeSupportWidget.onLoad.2
            @Override // X.AbstractC1419370mvk
            public final Map<String, BaseStatelessMethod<?, ?>> LJII(InterfaceC945780abt manager) {
                Intrinsics.checkNotNullParameter(manager, "manager");
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("gotoLive", new C308230Bvu(C1295704vQ.LIZ(BridgeSupportWidget.this.context), BridgeSupportWidget.this.dataCenter)));
            }

            @Override // X.AbstractC1419370mvk
            public final Map<String, BaseStatefulMethod.Provider> LJ(InterfaceC945780abt manager) {
                BaseStatefulMethod.Provider provider;
                BaseStatefulMethod.Provider provider2;
                Intrinsics.checkNotNullParameter(manager, "manager");
                Pair[] pairArr = new Pair[5];
                Boolean value = new SettingKey<Boolean>() { // from class: X.0823
                    {
                        Boolean bool = Boolean.TRUE;
                    }
                }.getValue();
                Boolean bool = Boolean.TRUE;
                if (Intrinsics.areEqual(value, bool)) {
                    final BridgeSupportWidget bridgeSupportWidget = BridgeSupportWidget.this;
                    provider = new BaseStatefulMethod.Provider() { // from class: X.0QFT
                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                        public final BaseStatefulMethod provideMethod() {
                            return new RegisterMessageMethod(bridgeSupportWidget.dataCenter, null);
                        }
                    };
                } else {
                    final BridgeSupportWidget bridgeSupportWidget2 = BridgeSupportWidget.this;
                    provider = new BaseStatefulMethod.Provider(bridgeSupportWidget2) { // from class: com.bytedance.android.live.browser.jsbridge.widget.BridgeSupportWidget$onLoad$2$provideStatefulMethods$2
                        public final Lazy a;

                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                        public final BaseStatefulMethod<?, ?> provideMethod() {
                            return (BaseStatefulMethod) this.a.getValue();
                        }

                        {
                            this.a = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS846S0100000_15(bridgeSupportWidget2, 52));
                        }
                    };
                }
                pairArr[0] = TuplesKt.to("registerMessage", provider);
                final BridgeSupportWidget bridgeSupportWidget3 = BridgeSupportWidget.this;
                pairArr[1] = TuplesKt.to("registerMessageLatch", new BaseStatefulMethod.Provider(bridgeSupportWidget3) { // from class: com.bytedance.android.live.browser.jsbridge.widget.BridgeSupportWidget$onLoad$2$provideStatefulMethods$3
                    public final Lazy a;

                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod<?, ?> provideMethod() {
                        return (BaseStatefulMethod) this.a.getValue();
                    }

                    {
                        this.a = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS846S0100000_15(bridgeSupportWidget3, 53));
                    }
                });
                if (Intrinsics.areEqual(new SettingKey<Boolean>() { // from class: X.0821
                    {
                        Boolean bool2 = Boolean.TRUE;
                    }
                }.getValue(), bool)) {
                    final BridgeSupportWidget bridgeSupportWidget4 = BridgeSupportWidget.this;
                    provider2 = new BaseStatefulMethod.Provider() { // from class: X.0QFU
                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                        public final BaseStatefulMethod provideMethod() {
                            DataCenter dataCenter2 = bridgeSupportWidget4.dataCenter;
                            Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
                            return new C1611630rvq(dataCenter2);
                        }
                    };
                } else {
                    final BridgeSupportWidget bridgeSupportWidget5 = BridgeSupportWidget.this;
                    provider2 = new BaseStatefulMethod.Provider(bridgeSupportWidget5) { // from class: com.bytedance.android.live.browser.jsbridge.widget.BridgeSupportWidget$onLoad$2$provideStatefulMethods$5
                        public final Lazy a;

                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                        public final BaseStatefulMethod<?, ?> provideMethod() {
                            return (BaseStatefulMethod) this.a.getValue();
                        }

                        {
                            this.a = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS846S0100000_15(bridgeSupportWidget5, 54));
                        }
                    };
                }
                pairArr[2] = TuplesKt.to("getLatestWRDSData", provider2);
                final BridgeSupportWidget bridgeSupportWidget6 = BridgeSupportWidget.this;
                pairArr[3] = TuplesKt.to("registerWrds", new BaseStatefulMethod.Provider(bridgeSupportWidget6) { // from class: com.bytedance.android.live.browser.jsbridge.widget.BridgeSupportWidget$onLoad$2$provideStatefulMethods$6
                    public final Lazy a;

                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod<?, ?> provideMethod() {
                        return (BaseStatefulMethod) this.a.getValue();
                    }

                    {
                        this.a = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS846S0100000_15(bridgeSupportWidget6, 55));
                    }
                });
                pairArr[4] = TuplesKt.to("getLiveNtpTime", new BaseStatefulMethod.Provider() { // from class: X.0QFS
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod<?, ?> provideMethod() {
                        return new C0QFR();
                    }
                });
                return MapsKt__MapsKt.mapOf(pairArr);
            }
        }).as(autoDispose())).LIZIZ();
        ((InterfaceC918970Zue) Kg().registerExternalMethodFactory(new AbstractC1419370mvk() { // from class: com.bytedance.android.live.browser.jsbridge.widget.BridgeSupportWidget.onLoad.3
            @Override // X.AbstractC1419370mvk
            public final Map<String, BaseStatefulMethod.Provider> LJ(InterfaceC945780abt manager) {
                Intrinsics.checkNotNullParameter(manager, "manager");
                final BridgeSupportWidget bridgeSupportWidget = BridgeSupportWidget.this;
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("getBackAnchor", new BaseStatefulMethod.Provider(bridgeSupportWidget) { // from class: com.bytedance.android.live.browser.jsbridge.widget.BridgeSupportWidget$onLoad$3$provideStatefulMethods$1
                    public final Lazy a;

                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod<?, ?> provideMethod() {
                        return (BaseStatefulMethod) this.a.getValue();
                    }

                    {
                        this.a = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS861S0100000_30(bridgeSupportWidget, 453));
                    }
                }));
            }
        }).as(autoDispose())).LIZIZ();
        ((InterfaceC918970Zue) Kg().registerExternalMethodFactory(new AbstractC1419370mvk() { // from class: com.bytedance.android.live.browser.jsbridge.widget.BridgeSupportWidget.onLoad.4
            @Override // X.AbstractC1419370mvk
            public final Map<String, BaseStatefulMethod.Provider> LJ(InterfaceC945780abt manager) {
                Intrinsics.checkNotNullParameter(manager, "manager");
                final BridgeSupportWidget bridgeSupportWidget = BridgeSupportWidget.this;
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("getDiscussions", new BaseStatefulMethod.Provider(bridgeSupportWidget) { // from class: com.bytedance.android.live.browser.jsbridge.widget.BridgeSupportWidget$onLoad$4$provideStatefulMethods$1
                    public final Lazy a;

                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod<?, ?> provideMethod() {
                        return (BaseStatefulMethod) this.a.getValue();
                    }

                    {
                        this.a = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS837S0100000_6(bridgeSupportWidget, 64));
                    }
                }));
            }
        }).as(autoDispose())).LIZIZ();
        ((InterfaceC918970Zue) Kg().registerExternalMethodFactory(new AbstractC1419370mvk() { // from class: com.bytedance.android.live.browser.jsbridge.widget.BridgeSupportWidget.onLoad.5
            @Override // X.AbstractC1419370mvk
            public final Map<String, BaseStatefulMethod.Provider> LJ(InterfaceC945780abt manager) {
                Intrinsics.checkNotNullParameter(manager, "manager");
                final BridgeSupportWidget bridgeSupportWidget = BridgeSupportWidget.this;
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("openCustomEmojiPreview", new BaseStatefulMethod.Provider(bridgeSupportWidget) { // from class: com.bytedance.android.live.browser.jsbridge.widget.BridgeSupportWidget$onLoad$5$provideStatefulMethods$1
                    public final Lazy a;

                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod<?, ?> provideMethod() {
                        return (BaseStatefulMethod) this.a.getValue();
                    }

                    {
                        this.a = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS861S0100000_30(bridgeSupportWidget, 454));
                    }
                }));
            }
        }).as(autoDispose())).LIZIZ();
        ((InterfaceC918970Zue) Kg().registerExternalMethodFactory(new AbstractC1419370mvk() { // from class: com.bytedance.android.live.browser.jsbridge.widget.BridgeSupportWidget.onLoad.6
            @Override // X.AbstractC1419370mvk
            public final Map<String, BaseStatefulMethod.Provider> LJ(InterfaceC945780abt manager) {
                Intrinsics.checkNotNullParameter(manager, "manager");
                final BridgeSupportWidget bridgeSupportWidget = BridgeSupportWidget.this;
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("recordVideoCommentReport", new BaseStatefulMethod.Provider(bridgeSupportWidget) { // from class: com.bytedance.android.live.browser.jsbridge.widget.BridgeSupportWidget$onLoad$6$provideStatefulMethods$1
                    public final Lazy a;

                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod<?, ?> provideMethod() {
                        return (BaseStatefulMethod) this.a.getValue();
                    }

                    {
                        this.a = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS834S0100000_3(bridgeSupportWidget, 17));
                    }
                }));
            }
        }).as(autoDispose())).LIZIZ();
        ((InterfaceC918970Zue) Kg().registerExternalMethodFactory(new AbstractC1419370mvk() { // from class: com.bytedance.android.live.browser.jsbridge.widget.BridgeSupportWidget.onLoad.7
            @Override // X.AbstractC1419370mvk
            public final Map<String, BaseStatefulMethod.Provider> LJ(InterfaceC945780abt manager) {
                Intrinsics.checkNotNullParameter(manager, "manager");
                final BridgeSupportWidget bridgeSupportWidget = BridgeSupportWidget.this;
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("live.switchVSMultiTab", new BaseStatefulMethod.Provider(bridgeSupportWidget) { // from class: com.bytedance.android.live.browser.jsbridge.widget.BridgeSupportWidget$onLoad$7$provideStatefulMethods$1
                    public final Lazy a;

                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod<?, ?> provideMethod() {
                        return (BaseStatefulMethod) this.a.getValue();
                    }

                    {
                        this.a = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS834S0100000_3(bridgeSupportWidget, 18));
                    }
                }));
            }
        }).as(autoDispose())).LIZIZ();
        ((InterfaceC918970Zue) Kg().registerExternalMethodFactory(new AbstractC1419370mvk() { // from class: com.bytedance.android.live.browser.jsbridge.widget.BridgeSupportWidget.onLoad.8
            @Override // X.AbstractC1419370mvk
            public final Map<String, BaseStatefulMethod.Provider> LJ(InterfaceC945780abt manager) {
                Intrinsics.checkNotNullParameter(manager, "manager");
                final DataCenter dataCenter2 = dataCenter;
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("getInteractGameLiveScene", new BaseStatefulMethod.Provider(dataCenter2) { // from class: com.bytedance.android.live.browser.jsbridge.widget.BridgeSupportWidget$onLoad$8$provideStatefulMethods$1
                    public final Lazy a;

                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod<?, ?> provideMethod() {
                        return (BaseStatefulMethod) this.a.getValue();
                    }

                    {
                        this.a = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS846S0100000_15(dataCenter2, 56));
                    }
                }));
            }
        }).as(autoDispose())).LIZIZ();
        ((InterfaceC918970Zue) Kg().registerExternalMethodFactory(new AbstractC1419370mvk() { // from class: com.bytedance.android.live.browser.jsbridge.widget.BridgeSupportWidget.onLoad.9
            @Override // X.AbstractC1419370mvk
            public final Map<String, BaseStatefulMethod.Provider> LJ(InterfaceC945780abt manager) {
                Intrinsics.checkNotNullParameter(manager, "manager");
                final DataCenter dataCenter2 = dataCenter;
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("live.updateDiggAnimStyle", new BaseStatefulMethod.Provider(dataCenter2) { // from class: com.bytedance.android.live.browser.jsbridge.widget.BridgeSupportWidget$onLoad$9$provideStatefulMethods$1
                    public final Lazy a;

                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod<?, ?> provideMethod() {
                        return (BaseStatefulMethod) this.a.getValue();
                    }

                    {
                        this.a = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS846S0100000_15(dataCenter2, 57));
                    }
                }));
            }
        }).as(autoDispose())).LIZIZ();
        StateObservingService stateObservingService = this.b;
        Gson gson = null;
        if (stateObservingService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stateObservingService");
            stateObservingService = null;
        }
        Jg(stateObservingService, new C1428620nAf(dataCenter));
        Jg(stateObservingService, new AbstractC1428510nAU<JsonObject>(dataCenter) { // from class: X.0nAo
            public final DataCenter c;

            @Override // X.AbstractC1428660nAj
            public final InterfaceC1428390nAI LJ() {
                return IStateObservingService.StaticState.DouPlus.LIZIZ;
            }

            @Override // X.AbstractC1428660nAj
            public final Object LIZIZ() {
                JsonObject jsonObject = new JsonObject();
                DataCenter dataCenter2 = this.c;
                Boolean bool = Boolean.FALSE;
                jsonObject.addProperty("enter_from_dou_plus", (Boolean) dataCenter2.get("enter_from_dou_plus", (String) bool));
                jsonObject.addProperty("enter_from_effect_ad", (Boolean) this.c.get("enter_from_effect_ad", (String) bool));
                Object map = this.c.get("live_douplus_log_extra", (String) new HashMap());
                if (map == null) {
                    map = new HashMap();
                }
                jsonObject.add("live_douplus_log_extra", GsonProtectorUtils.toJsonTree(LIZJ(), map).getAsJsonObject());
                Object map2 = this.c.get("live_effect_ad_log_extra_map", (String) new HashMap());
                if (map2 == null) {
                    map2 = new HashMap();
                }
                jsonObject.add("live_effect_ad_log_extra_map", GsonProtectorUtils.toJsonTree(LIZJ(), map2).getAsJsonObject());
                return jsonObject;
            }

            {
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                this.c = dataCenter;
            }
        });
        Jg(stateObservingService, new AbstractC1428510nAU<JsonObject>(dataCenter) { // from class: X.0nmL
            public final DataCenter c;

            @Override // X.AbstractC1428660nAj
            public final InterfaceC1428390nAI LJ() {
                return IStateObservingService.StaticState.Linkmic.LIZIZ;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC1428660nAj
            public final Object LIZIZ() {
                int i;
                boolean z;
                String strLJJL;
                int mixStreamType;
                boolean z2;
                String str;
                String str2;
                int iVK;
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("link_audience_state", (Number) C0C7H.LJIIJ().LIZIZ);
                boolean zIsRecording = ((IRoomService) ServiceManager.LJIIJ(IRoomService.class)).isRecording();
                int i2 = 1;
                if (zIsRecording) {
                    i = 1;
                } else if (!zIsRecording) {
                    i = 0;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                jsonObject.addProperty("is_recording", Integer.valueOf(i));
                InterfaceC316780CNd multiDataHolderExternal = ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getMultiDataHolderExternal();
                jsonObject.addProperty("channel_id", Long.valueOf(multiDataHolderExternal.getChannelId()));
                jsonObject.addProperty("pk_id", Long.valueOf(multiDataHolderExternal.LJJJJLL()));
                jsonObject.addProperty("pk_time", Long.valueOf(multiDataHolderExternal.getDuration()));
                jsonObject.addProperty("right_user_id", multiDataHolderExternal.LJJJJZ());
                jsonObject.addProperty("match_type", Integer.valueOf(multiDataHolderExternal.getMatchType()));
                int inviteType = multiDataHolderExternal.getInviteType();
                InterfaceC1460840o0d controlService = null;
                jsonObject.addProperty("invitee_list", UserListInviteType.LIZ(inviteType, null));
                jsonObject.addProperty("connection_type", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkConnectionType());
                jsonObject.addProperty("anchor_connect_status", ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getLinkAnchorCount());
                IService iServiceLJIIJ = ServiceManager.LJIIJ(IInteractService.class);
                Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
                jsonObject.addProperty("is_double_pk", Boolean.valueOf(C270180Abd.LIZ(((IInteractService) iServiceLJIIJ).getLinkMode(), 4)));
                ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
                if (iLinkServiceExternal != null && (controlService = iLinkServiceExternal.getControlService()) != null && controlService.LJ()) {
                    z = true;
                } else {
                    z = false;
                }
                jsonObject.addProperty("is_matching", Boolean.valueOf(z));
                if (controlService == null || (strLJJL = controlService.LJJL()) == null) {
                    strLJJL = "";
                }
                jsonObject.addProperty("rev_ui_layout", strLJJL);
                if (controlService != null) {
                    mixStreamType = controlService.getMixStreamType();
                } else {
                    mixStreamType = 0;
                }
                jsonObject.addProperty("rev_mix_type", Integer.valueOf(mixStreamType));
                InterfaceC304850BqS interfaceC304850BqSLJI = ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getMultiAnchorServiceExternal().LJI();
                if (interfaceC304850BqSLJI != null && interfaceC304850BqSLJI.E4()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    JsonObject jsonObject2 = new JsonObject();
                    if (interfaceC304850BqSLJI != null) {
                        iVK = interfaceC304850BqSLJI.VK();
                    } else {
                        iVK = 0;
                    }
                    jsonObject2.addProperty("battle_mode", Integer.valueOf(iVK));
                    jsonObject.add("multi_pk", jsonObject2);
                    jsonObject.addProperty("is_multi_pk", Boolean.TRUE);
                } else {
                    jsonObject.addProperty("is_multi_pk", Boolean.FALSE);
                }
                Boolean bool = (Boolean) this.c.get("data_is_anchor", (String) Boolean.FALSE);
                int curUILayout = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurUILayout();
                jsonObject.addProperty("link_mode", (Number) this.c.get("data_link_state", (String) 0));
                jsonObject.addProperty(Scene.SCENE_SERVICE, Integer.valueOf(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene()));
                jsonObject.addProperty("function_type", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentFunctionType());
                C0C3F videoTalkService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getVideoTalkService();
                Intrinsics.checkNotNull(bool);
                jsonObject.addProperty("self_in_video_talk", Integer.valueOf(videoTalkService.LJIIIZ(((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr(), bool.booleanValue()) ? 1 : 0));
                Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
                if (num != null && num.intValue() == 0) {
                    i2 = 0;
                }
                jsonObject.addProperty("is_ktv_guest", Integer.valueOf(i2));
                PluginProperty<Boolean> pluginProperty = C0C07.LLJJJIL;
                boolean zBooleanValue = pluginProperty.LIZ().booleanValue();
                String str3 = ProfileManager.VERSION;
                if (!zBooleanValue) {
                    str = "0";
                } else {
                    str = ProfileManager.VERSION;
                }
                jsonObject.addProperty("video_talk_admin_operate", str);
                if (!pluginProperty.LIZ().booleanValue()) {
                    str2 = "0";
                } else {
                    str2 = ProfileManager.VERSION;
                }
                jsonObject.addProperty("audio_chat_admin_operate", str2);
                if (!pluginProperty.LIZ().booleanValue()) {
                    str3 = "0";
                }
                jsonObject.addProperty("intimate_chat_admin_operate", str3);
                jsonObject.addProperty("ui_layout", Integer.valueOf(curUILayout));
                return jsonObject;
            }

            {
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                this.c = dataCenter;
            }
        });
        Gson gson2 = this.c;
        if (gson2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("jsGson");
            gson2 = null;
        }
        Jg(stateObservingService, new RoomMessageState(gson2, dataCenter));
        Object obj = ((ConcurrentHashMap) stateObservingService.LIZ).get(IStateObservingService.ObservableState.CurrentUser.LIZIZ.getKeyString());
        if ((obj instanceof C1428530nAW) && (c1428530nAW = (C1428530nAW) obj) != null) {
            c1428530nAW.e = dataCenter;
        }
        Iterator it = stateObservingService.LIZIZ.iterator();
        while (it.hasNext()) {
            final AbstractC1428550nAY abstractC1428550nAY = (AbstractC1428550nAY) ((Function1) it.next()).invoke(dataCenter);
            Jg(stateObservingService, new AbstractC1428660nAj<T>(abstractC1428550nAY) { // from class: X.0nAX
                public final AbstractC1428550nAY<T> c;

                @Override // X.AbstractC1428660nAj
                public final Object LIZIZ() {
                    return this.c.LIZIZ();
                }

                @Override // X.AbstractC1428660nAj
                public final InterfaceC1428390nAI<T> LJ() {
                    return this.c.LIZJ();
                }

                {
                    Intrinsics.checkNotNullParameter(abstractC1428550nAY, "original");
                    this.c = abstractC1428550nAY;
                }
            });
        }
        Ig(new C1428610nAe(dataCenter));
        Ig(new C1428820nAz());
        Gson gson3 = this.c;
        if (gson3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("jsGson");
            gson3 = null;
        }
        Ig(new com.bytedance.android.live.browser.jsbridge.state.annieObservable.RoomMessageState(gson3, dataCenter));
        final Gson gson4 = this.c;
        if (gson4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("jsGson");
            gson4 = null;
        }
        C1428430nAM.LIZIZ(new IDataProvider<JsonObject>(gson4, dataCenter) { // from class: X.0nAp
            public final Gson a;
            public final DataCenter b;

            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final /* synthetic */ JsonElement LIZ(String str) {
                return IDataProvider.CC.$default$getValueByKey(this, str);
            }

            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final /* synthetic */ JsonElement LIZIZ(String str, JsonElement jsonElement) {
                return IDataProvider.CC.$default$getValueByKeyParam(this, str, jsonElement);
            }

            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final /* synthetic */ JsonElement LIZLLL(List list, JsonElement jsonElement) {
                return IDataProvider.CC.$default$getValueByKeyParam(this, list, jsonElement);
            }

            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final /* synthetic */ IDataProvider<JsonObject> LJFF() {
                return IDataProvider.CC.$default$toFrozenState(this);
            }

            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final /* synthetic */ char LJI() {
                return IDataProvider.CC.$default$split(this);
            }

            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final /* synthetic */ JsonElement getValueByKey(String str, String str2) {
                return IDataProvider.CC.$default$getValueByKey(this, str, str2);
            }

            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final String key() {
                return IStateObservingService.StaticState.DouPlus.LIZIZ.getKeyString();
            }

            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final JsonObject LIZJ() {
                JsonObject jsonObject = new JsonObject();
                DataCenter dataCenter2 = this.b;
                Boolean bool = Boolean.FALSE;
                jsonObject.addProperty("enter_from_dou_plus", (Boolean) dataCenter2.get("enter_from_dou_plus", (String) bool));
                jsonObject.addProperty("enter_from_effect_ad", (Boolean) this.b.get("enter_from_effect_ad", (String) bool));
                Object map = this.b.get("live_douplus_log_extra", (String) new HashMap());
                if (map == null) {
                    map = new HashMap();
                }
                jsonObject.add("live_douplus_log_extra", GsonProtectorUtils.toJsonTree(this.a, map).getAsJsonObject());
                Object map2 = this.b.get("live_effect_ad_log_extra_map", (String) new HashMap());
                if (map2 == null) {
                    map2 = new HashMap();
                }
                jsonObject.add("live_effect_ad_log_extra_map", GsonProtectorUtils.toJsonTree(this.a, map2).getAsJsonObject());
                return jsonObject;
            }

            {
                Intrinsics.checkNotNullParameter(gson4, "gson");
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                this.a = gson4;
                this.b = dataCenter;
            }
        });
        C1428430nAM.LIZIZ(new IDataProvider<JsonObject>(dataCenter) { // from class: X.0nmK
            public final DataCenter a;

            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final /* synthetic */ JsonElement LIZ(String str) {
                return IDataProvider.CC.$default$getValueByKey(this, str);
            }

            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final /* synthetic */ JsonElement LIZIZ(String str, JsonElement jsonElement) {
                return IDataProvider.CC.$default$getValueByKeyParam(this, str, jsonElement);
            }

            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final /* synthetic */ JsonElement LIZLLL(List list, JsonElement jsonElement) {
                return IDataProvider.CC.$default$getValueByKeyParam(this, list, jsonElement);
            }

            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final /* synthetic */ IDataProvider<JsonObject> LJFF() {
                return IDataProvider.CC.$default$toFrozenState(this);
            }

            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final /* synthetic */ char LJI() {
                return IDataProvider.CC.$default$split(this);
            }

            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final /* synthetic */ JsonElement getValueByKey(String str, String str2) {
                return IDataProvider.CC.$default$getValueByKey(this, str, str2);
            }

            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final String key() {
                return IStateObservingService.StaticState.Linkmic.LIZIZ.getKeyString();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final JsonObject LIZJ() {
                int i;
                boolean z;
                String strLJJL;
                int mixStreamType;
                String str;
                String str2;
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("link_audience_state", (Number) C0C7H.LJIIJ().LIZIZ);
                boolean zIsRecording = ((IRoomService) ServiceManager.LJIIJ(IRoomService.class)).isRecording();
                int i2 = 1;
                if (zIsRecording) {
                    i = 1;
                } else if (!zIsRecording) {
                    i = 0;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                jsonObject.addProperty("is_recording", Integer.valueOf(i));
                InterfaceC316780CNd multiDataHolderExternal = ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getMultiDataHolderExternal();
                jsonObject.addProperty("channel_id", Long.valueOf(multiDataHolderExternal.getChannelId()));
                jsonObject.addProperty("pk_id", Long.valueOf(multiDataHolderExternal.LJJJJLL()));
                jsonObject.addProperty("pk_time", Long.valueOf(multiDataHolderExternal.getDuration()));
                jsonObject.addProperty("right_user_id", multiDataHolderExternal.LJJJJZ());
                jsonObject.addProperty("match_type", Integer.valueOf(multiDataHolderExternal.getMatchType()));
                int inviteType = multiDataHolderExternal.getInviteType();
                InterfaceC1460840o0d controlService = null;
                jsonObject.addProperty("invitee_list", UserListInviteType.LIZ(inviteType, null));
                jsonObject.addProperty("connection_type", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkConnectionType());
                jsonObject.addProperty("is_double_pk", Boolean.valueOf(C270180Abd.LIZ(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkMode(), 4)));
                ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
                if (iLinkServiceExternal != null && (controlService = iLinkServiceExternal.getControlService()) != null && controlService.LJ()) {
                    z = true;
                } else {
                    z = false;
                }
                jsonObject.addProperty("is_matching", Boolean.valueOf(z));
                if (controlService == null || (strLJJL = controlService.LJJL()) == null) {
                    strLJJL = "";
                }
                jsonObject.addProperty("rev_ui_layout", strLJJL);
                if (controlService != null) {
                    mixStreamType = controlService.getMixStreamType();
                } else {
                    mixStreamType = 0;
                }
                jsonObject.addProperty("rev_mix_type", Integer.valueOf(mixStreamType));
                Boolean bool = (Boolean) this.a.get("data_is_anchor", (String) Boolean.FALSE);
                jsonObject.addProperty("link_mode", (Number) this.a.get("data_link_state", (String) 0));
                jsonObject.addProperty(Scene.SCENE_SERVICE, Integer.valueOf(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene()));
                jsonObject.addProperty("function_type", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentFunctionType());
                C0C3F videoTalkService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getVideoTalkService();
                Intrinsics.checkNotNull(bool);
                jsonObject.addProperty("self_in_video_talk", Integer.valueOf(videoTalkService.LJIIIZ(((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr(), bool.booleanValue()) ? 1 : 0));
                Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
                if (num != null && num.intValue() == 0) {
                    i2 = 0;
                }
                jsonObject.addProperty("is_ktv_guest", Integer.valueOf(i2));
                PluginProperty<Boolean> pluginProperty = C0C07.LLJJJIL;
                boolean zBooleanValue = pluginProperty.LIZ().booleanValue();
                String str3 = ProfileManager.VERSION;
                if (!zBooleanValue) {
                    str = "0";
                } else {
                    str = ProfileManager.VERSION;
                }
                jsonObject.addProperty("video_talk_admin_operate", str);
                if (!pluginProperty.LIZ().booleanValue()) {
                    str2 = "0";
                } else {
                    str2 = ProfileManager.VERSION;
                }
                jsonObject.addProperty("audio_chat_admin_operate", str2);
                if (!pluginProperty.LIZ().booleanValue()) {
                    str3 = "0";
                }
                jsonObject.addProperty("intimate_chat_admin_operate", str3);
                return jsonObject;
            }

            {
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                this.a = dataCenter;
            }
        });
        C1428430nAM.LIZIZ(new IDataProvider<JsonObject>() { // from class: X.0nAm
            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final /* synthetic */ JsonElement LIZ(String str) {
                return IDataProvider.CC.$default$getValueByKey(this, str);
            }

            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final /* synthetic */ JsonElement LIZIZ(String str, JsonElement jsonElement) {
                return IDataProvider.CC.$default$getValueByKeyParam(this, str, jsonElement);
            }

            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final /* synthetic */ JsonElement LIZLLL(List list, JsonElement jsonElement) {
                return IDataProvider.CC.$default$getValueByKeyParam(this, list, jsonElement);
            }

            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final /* synthetic */ IDataProvider<JsonObject> LJFF() {
                return IDataProvider.CC.$default$toFrozenState(this);
            }

            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final /* synthetic */ char LJI() {
                return IDataProvider.CC.$default$split(this);
            }

            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final /* synthetic */ JsonElement getValueByKey(String str, String str2) {
                return IDataProvider.CC.$default$getValueByKey(this, str, str2);
            }

            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final String key() {
                return new IStateObservingService.StaticState<JsonObject>() { // from class: X.0nAn
                }.getKeyString();
            }

            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final JsonObject LIZJ() {
                JsonObject jsonObjectLJII;
                InterfaceC954680aqF giftWallPreRequestManager = ((InterfaceC1636390sZm) C1486650ogG.LIZJ(InterfaceC1636390sZm.class)).getGiftWallPreRequestManager();
                JsonElement jsonElement = null;
                if (giftWallPreRequestManager != null) {
                    jsonObjectLJII = giftWallPreRequestManager.LJII();
                } else {
                    jsonObjectLJII = null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("currentState uid=");
                if (jsonObjectLJII != null) {
                    jsonElement = jsonObjectLJII.get("user_id");
                }
                sb.append(jsonElement);
                ALogger.w("ttlive_gift_exhibition", StringBuilderCache.release(sb));
                return jsonObjectLJII;
            }
        });
        Ig(new CurrentEpisodeState(dataCenter));
        IDataProvider iDataProviderLIZ = C1428430nAM.LIZ(IStateObservingService.ObservableState.CurrentUser.LIZIZ.getKeyString());
        if ((iDataProviderLIZ instanceof C1428600nAd) && (c1428600nAd = (C1428600nAd) iDataProviderLIZ) != null) {
            c1428600nAd.b = dataCenter;
        }
        InterfaceC1428520nAV hybridService = ((ILiveRevenueService) ServiceManager.LJIIJ(ILiveRevenueService.class)).getHybridService();
        Gson gson5 = this.c;
        if (gson5 != null) {
            gson = gson5;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("jsGson");
        }
        DataCenter dataCenter2 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
        hybridService.t1(gson, dataCenter2, AFLambdaS388S0000000_30.get$arr$(175));
    }

    public final void Jg(StateObservingService stateObservingService, AbstractC1428660nAj<?> abstractC1428660nAj) {
        ((InterfaceC918970Zue) stateObservingService.LIZ(abstractC1428660nAj).as(autoDispose())).LIZIZ();
    }
}
