package com.bytedance.android.ec.hybrid.list.holder;

import X.C0CX7;
import X.C0N0D;
import X.C587150Mti;
import X.C588390Mvi;
import X.C589590Mxe;
import X.C591970N3o;
import X.C592350N5a;
import X.C593800NAp;
import X.InterfaceC586830MtC;
import X.InterfaceC589880My7;
import X.InterfaceC590560MzD;
import X.InterfaceC593450N9g;
import X.InterfaceC593460N9h;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.ec.hybrid.ECHybridExtensionsKt;
import com.bytedance.android.ec.hybrid.ECHybridSettings;
import com.bytedance.android.ec.hybrid.anniex.ECLynxAnnieXCompat;
import com.bytedance.android.ec.hybrid.bridge.LynxAsyncStatefulBridgeProxy;
import com.bytedance.android.ec.hybrid.bridge.LynxStatefulBridgeProxy;
import com.bytedance.android.ec.hybrid.card.api.ECLynxCardErrorType;
import com.bytedance.android.ec.hybrid.card.api.ECLynxLoadParam;
import com.bytedance.android.ec.hybrid.card.api.ECLynxSsrParam;
import com.bytedance.android.ec.hybrid.card.api.ECLynxUpdateParam;
import com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxCard;
import com.bytedance.android.ec.hybrid.card.util.ECLynxBuildUtilKt;
import com.bytedance.android.ec.hybrid.card.util.ECLynxCardPerfSession;
import com.bytedance.android.ec.hybrid.list.ECHybridListItemType;
import com.bytedance.android.ec.hybrid.list.ability.AbilityManager;
import com.bytedance.android.ec.hybrid.list.ability.IDataResolver;
import com.bytedance.android.ec.hybrid.list.ability.IListDataAbility;
import com.bytedance.android.ec.hybrid.list.ability.ISendDynamicRequestAbility;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.entity.ECLynxCardPage;
import com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder;
import com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.hybrid.service.ECAppStateManager;
import com.bytedance.android.shopping.mall.homepage.card.common.ECLynxCardMonitorHolder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.hybrid.base.IKitView;
import com.bytedance.lynx.service.model.LynxServiceError;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.tasm.LynxGetDataCallback;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Timer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS190S1100000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public class ECLynxCardHolder extends BaseViewHolder implements IECLynxCardLifeCycle {
    public Map<String, ? extends Object> A;
    public Map<String, Object> B;
    public Boolean C;
    public ECLynxCard D;
    public Function1<? super Map<String, ? extends Object>, Unit> E;
    public boolean F;
    public Function0<Unit> G;
    public final List<Function1<Boolean, Unit>> H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public final C587150Mti f5310J;
    public Function0<Unit> K;
    public Function0<Unit> L;
    public final Lazy M;
    public final Lazy N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f5311O;
    public boolean P;
    public BindType Q;
    public final ViewGroup p;
    public final String q;
    public final String r;
    public final Lifecycle s;

    /* renamed from: t, reason: collision with root package name */
    public final BuiltinResourceMatchParams f5312t;
    public final Map<String, String> u;
    public final String v;
    public final ECAppStateManager w;
    public final boolean x;
    public LoadState y;
    public final C588390Mvi z;

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public void lifeCycleOnPause() {
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void lifeCycleOnResume() {
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void lifeCycleOnStart() {
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public void lifeCycleOnStop() {
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public boolean needScrollEvent() {
        return this instanceof ECLynxCardMonitorHolder;
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onRealSuccess() {
    }

    public Integer p2() {
        return null;
    }

    public Map<String, IDLXBridgeMethod> u2() {
        return null;
    }

    public final ECLynxCard getLynxCard() {
        return this.D;
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onDestroy() {
        IECLynxCardLifeCycle.DefaultImpls.onDestroy(this);
    }

    static {
        new Object() { // from class: X.0MzC
        };
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class BindType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ BindType[] $VALUES;
        public static final BindType DEFAULT;
        public static final BindType DELAY_UPDATE;
        public static final BindType PRE_CREATE;
        public static final BindType PRE_LOAD;
        public static final BindType UNKNOWN;
        public static final BindType UPDATE;

        public static EnumEntries<BindType> getEntries() {
            return $ENTRIES;
        }

        public static BindType[] values() {
            return (BindType[]) $VALUES.clone();
        }

        static {
            BindType bindType = new BindType("UNKNOWN", 0);
            UNKNOWN = bindType;
            BindType bindType2 = new BindType("DEFAULT", 1);
            DEFAULT = bindType2;
            BindType bindType3 = new BindType("PRE_CREATE", 2);
            PRE_CREATE = bindType3;
            BindType bindType4 = new BindType("PRE_LOAD", 3);
            PRE_LOAD = bindType4;
            BindType bindType5 = new BindType("UPDATE", 4);
            UPDATE = bindType5;
            BindType bindType6 = new BindType("DELAY_UPDATE", 5);
            DELAY_UPDATE = bindType6;
            BindType[] bindTypeArr = {bindType, bindType2, bindType3, bindType4, bindType5, bindType6};
            $VALUES = bindTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(bindTypeArr);
        }

        public static BindType valueOf(String str) {
            return (BindType) Enum.valueOf(BindType.class, str);
        }

        public BindType(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LoadState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LoadState[] $VALUES;
        public static final LoadState FAILED;
        public static final LoadState IDLE;
        public static final LoadState LOADING;
        public static final LoadState SUCCESS;

        public static EnumEntries<LoadState> getEntries() {
            return $ENTRIES;
        }

        public static LoadState[] values() {
            return (LoadState[]) $VALUES.clone();
        }

        static {
            LoadState loadState = new LoadState("IDLE", 0);
            IDLE = loadState;
            LoadState loadState2 = new LoadState("LOADING", 1);
            LOADING = loadState2;
            LoadState loadState3 = new LoadState("FAILED", 2);
            FAILED = loadState3;
            LoadState loadState4 = new LoadState("SUCCESS", 3);
            SUCCESS = loadState4;
            LoadState[] loadStateArr = {loadState, loadState2, loadState3, loadState4};
            $VALUES = loadStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(loadStateArr);
        }

        public static LoadState valueOf(String str) {
            return (LoadState) Enum.valueOf(LoadState.class, str);
        }

        public LoadState(String str, int i) {
        }
    }

    public final Map<String, Timer> o2() {
        return (Map) this.N.getValue();
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onLoadStart() {
        IECLynxCardLifeCycle.DefaultImpls.onLoadStart(this);
        t2(LoadState.LOADING);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public void onUnbind() {
        super.onUnbind();
        m2();
        this.K = null;
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public void onHide() {
        s2("list", "other", false);
        if (getPlayState() == IHybridListViewHolder.ECCardPlayState.PLAYING) {
            setPlayState(IHybridListViewHolder.ECCardPlayState.IDLE);
        }
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onRuntimeReady() {
        this.I = true;
        Function0<Unit> function0 = this.L;
        if (function0 != null) {
            function0.invoke();
            this.L = null;
        }
        IECLynxCardLifeCycle.DefaultImpls.onRuntimeReady(this);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void stopVideo() {
        super.stopVideo();
        ECLynxCard eCLynxCard = this.D;
        if (eCLynxCard != null) {
            eCLynxCard.sendEventByMap("ec_lynx_player_event", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("playOrPause", Boolean.FALSE)));
        }
    }

    private final void m2() {
        Iterator<Map.Entry<String, Timer>> it = o2().entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().cancel();
        }
        o2().clear();
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onFirstScreen() {
        AbilityManager abilityManager;
        InterfaceC590560MzD interfaceC590560MzD;
        IECLynxCardLifeCycle.DefaultImpls.onFirstScreen(this);
        ECHybridListItemVO itemData = getItemData();
        if (itemData != null) {
            Integer itemType = itemData.getItemType();
            int type = ECHybridListItemType.LYNX_CHIP_AREA_CARD.getType();
            if (itemType != null && itemType.intValue() == type) {
                View childAt = this.p.getChildAt(0);
                if ((childAt instanceof LynxView) && childAt != null && (abilityManager = getAbilityManager()) != null && (interfaceC590560MzD = (InterfaceC590560MzD) abilityManager.getAbility(InterfaceC590560MzD.class)) != null) {
                    interfaceC590560MzD.rO();
                }
            }
        }
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public void onRelease() {
        ViewGroup viewGroup;
        ECLynxCard eCLynxCard = this.D;
        if (eCLynxCard != null) {
            eCLynxCard.release();
        }
        this.D = null;
        this.E = null;
        if (ECHybridSettings.LIZIZ()) {
            View view = this.itemView;
            if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
            }
        }
        m2();
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public void onLoadSuccess() {
        this.z.LJ.put("card_load_end_time", Long.valueOf(System.currentTimeMillis()));
        t2(LoadState.SUCCESS);
        Function0<Unit> function0 = this.G;
        if (function0 != null) {
            function0.invoke();
        }
        this.G = null;
        if (this.F && getItemData() != null) {
            if (this.C == null) {
                this.C = Boolean.TRUE;
            }
            ECLynxCard eCLynxCard = this.D;
            if (eCLynxCard != null) {
                ECHybridListItemVO itemData = getItemData();
                Intrinsics.checkNotNull(itemData);
                eCLynxCard.LJIIIIZZ(String.valueOf(itemData.getItemData()), getItemData(), this.p);
            }
        }
        this.F = false;
        Iterator<Function1<Boolean, Unit>> it = this.H.iterator();
        while (it.hasNext()) {
            it.next().invoke(Boolean.TRUE);
        }
        Function0<Unit> function02 = this.K;
        if (function02 != null) {
            function02.invoke();
            this.K = null;
        }
        ECLynxCard eCLynxCard2 = this.D;
        if (eCLynxCard2 != null) {
            eCLynxCard2.onLoadSuccess();
        }
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onShow() {
        ECLynxCard eCLynxCard = this.D;
        if (eCLynxCard != null) {
            C593800NAp c593800NAp = eCLynxCard.a;
            if (!c593800NAp.LJIIIIZZ && !c593800NAp.LJIIIZ) {
                if (this.I) {
                    TimonTransmit.android_view_View_post(this.p, new Runnable() { // from class: X.0MzA
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.s2("list", "other", true);
                        }
                    });
                    return;
                } else {
                    this.L = new ALambdaS845S0100000_14(this, 30);
                    return;
                }
            }
            if (this.y == LoadState.SUCCESS) {
                TimonTransmit.android_view_View_post(this.p, new Runnable() { // from class: X.0Mz9
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.s2("list", "other", true);
                    }
                });
            } else {
                this.K = new ALambdaS845S0100000_14(this, 29);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder$makeJsBridgeMap$1] */
    private final Map<String, IDLXBridgeMethod> r2() {
        Map<String, IDLXBridgeMethod> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("ec.saveCardStateExtra", new C0N0D(new Function1<Map<String, ? extends Object>, Map<String, ? extends Object>>() { // from class: com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder$makeJsBridgeMap$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Map<String, ? extends Object> invoke(Map<String, ? extends Object> map) {
                Map<String, ? extends Object> params = map;
                Intrinsics.checkNotNullParameter(params, "params");
                ECLynxCardHolder eCLynxCardHolder = this.this$0;
                if (eCLynxCardHolder.getItemData() != null) {
                    for (Map.Entry<String, ? extends Object> entry : params.entrySet()) {
                        String key = entry.getKey();
                        Object value = entry.getValue();
                        ECHybridListItemVO itemData = eCLynxCardHolder.getItemData();
                        Intrinsics.checkNotNull(itemData);
                        Object map2 = itemData.LJFF().get(key);
                        if (map2 == null) {
                            map2 = new HashMap();
                        }
                        if (value instanceof Map) {
                            for (Map.Entry entry2 : ((Map) value).entrySet()) {
                                ((HashMap) map2).put(entry2.getKey(), entry2.getValue());
                            }
                        }
                        ECHybridListItemVO itemData2 = eCLynxCardHolder.getItemData();
                        Intrinsics.checkNotNull(itemData2);
                        itemData2.LJFF().put(key, map2);
                    }
                    ECHybridListItemVO itemData3 = eCLynxCardHolder.getItemData();
                    if (itemData3 != null) {
                        itemData3.E = Boolean.TRUE;
                    }
                    return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("code", 1), TuplesKt.to("msg", "success"));
                }
                return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("code", 0), TuplesKt.to("msg", "fail:view holder has been unbind."));
            }
        })), TuplesKt.to("ec.setPlayComplete", new LynxStatefulBridgeProxy(new Function1<Map<String, ? extends Object>, Map<String, ? extends Object>>() { // from class: com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder$makeJsBridgeMap$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Map<String, ? extends Object> invoke(Map<String, ? extends Object> map) {
                Map<String, ? extends Object> it = map;
                Intrinsics.checkNotNullParameter(it, "it");
                this.this$0.onVideoComplete();
                return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("code", 1), TuplesKt.to("msg", "success"));
            }
        }, "ec.setPlayComplete")), TuplesKt.to("ec.sendGlobalCardEvent", new LynxStatefulBridgeProxy(new Function1<Map<String, ? extends Object>, Map<String, ? extends Object>>() { // from class: com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder$makeJsBridgeMap$3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Map<String, ? extends Object> invoke(Map<String, ? extends Object> map) {
                Map<String, ? extends Object> it = map;
                Intrinsics.checkNotNullParameter(it, "it");
                ECLynxCardHolder eCLynxCardHolder = this.this$0;
                eCLynxCardHolder.getClass();
                Object obj = it.get("eventName");
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                eCLynxCardHolder.sendGlobalCardEvent((String) obj, it);
                return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("code", 1), TuplesKt.to("msg", "success"));
            }
        }, "ec.sendGlobalCardEvent")), TuplesKt.to("ec.removeSelf", new LynxStatefulBridgeProxy(new Function1<Map<String, ? extends Object>, Map<String, ? extends Object>>() { // from class: com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder$makeJsBridgeMap$4
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Map<String, ? extends Object> invoke(Map<String, ? extends Object> map) {
                IDataResolver iDataResolver;
                Map<String, ? extends Object> it = map;
                Intrinsics.checkNotNullParameter(it, "it");
                ECLynxCardHolder eCLynxCardHolder = this.this$0;
                AbilityManager abilityManager = eCLynxCardHolder.getAbilityManager();
                if (abilityManager != null && (iDataResolver = (IDataResolver) abilityManager.getAbility(IDataResolver.class)) != null) {
                    iDataResolver.removeItemAtPosition(eCLynxCardHolder.getAdapterPosition());
                }
                return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("code", 1), TuplesKt.to("msg", "success"));
            }
        }, "ec.removeSelf")), TuplesKt.to("ec.getCachedApiResponse", new LynxStatefulBridgeProxy(new Function1<Map<String, ? extends Object>, Map<String, ? extends Object>>() { // from class: com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder$makeJsBridgeMap$5
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Map<String, ? extends Object> invoke(Map<String, ? extends Object> map) {
                Object cachedApiResponse;
                Map<String, ? extends Object> it = map;
                Intrinsics.checkNotNullParameter(it, "it");
                ECLynxCardHolder eCLynxCardHolder = this.this$0;
                eCLynxCardHolder.getClass();
                Object obj = it.get("apiKey");
                if (obj != null && (cachedApiResponse = eCLynxCardHolder.getCachedApiResponse(obj.toString(), (String) it.get("majorKey"), (String) it.get("subKey"), (String) it.get("subSubKey"))) != null) {
                    return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("code", 1), TuplesKt.to("result", cachedApiResponse));
                }
                return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("code", 0), TuplesKt.to("result", ""));
            }
        }, "ec.getCachedApiResponse")), TuplesKt.to("ec.lynxCardSetData", new LynxStatefulBridgeProxy(new Function1<Map<String, ? extends Object>, Map<String, ? extends Object>>() { // from class: com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder$makeJsBridgeMap$6
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Map<String, ? extends Object> invoke(Map<String, ? extends Object> map) {
                HashMap<String, Object> mapLJFF;
                Map<String, ? extends Object> it = map;
                Intrinsics.checkNotNullParameter(it, "it");
                ECLynxCardHolder eCLynxCardHolder = this.this$0;
                eCLynxCardHolder.getClass();
                Object obj = it.get("data");
                if (obj != null && (obj instanceof Map)) {
                    ECLynxCard eCLynxCard = eCLynxCardHolder.D;
                    if (eCLynxCard != null) {
                        eCLynxCard.updateData(ECLynxUpdateParam.Companion.fromStringAndAppendMap("", (Map) obj), false);
                    }
                    ECHybridListItemVO itemData = eCLynxCardHolder.getItemData();
                    if (itemData != null && (mapLJFF = itemData.LJFF()) != null) {
                        mapLJFF.putAll((Map) obj);
                    }
                }
                return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("code", 1), TuplesKt.to("msg", "success"));
            }
        }, "ec.lynxCardSetData")), TuplesKt.to("ec.lynxCardStartTimer", new LynxStatefulBridgeProxy(new Function1<Map<String, ? extends Object>, Map<String, ? extends Object>>() { // from class: com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder$makeJsBridgeMap$7
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Map<String, ? extends Object> invoke(Map<String, ? extends Object> map) {
                Long lValueOf;
                Map<String, ? extends Object> it = map;
                Intrinsics.checkNotNullParameter(it, "it");
                final ECLynxCardHolder eCLynxCardHolder = this.this$0;
                eCLynxCardHolder.getClass();
                Object obj = it.get("key");
                Object obj2 = it.get("duration");
                if (obj2 instanceof Number) {
                    lValueOf = Long.valueOf(((Number) obj2).longValue());
                } else {
                    lValueOf = 0L;
                }
                Object obj3 = it.get("repeat");
                if (obj3 == null) {
                    obj3 = 0;
                }
                if (obj != null) {
                    final String string = obj.toString();
                    if (Intrinsics.areEqual(obj3, (Object) 0)) {
                        Map<String, Timer> mapO2 = eCLynxCardHolder.o2();
                        PthreadTimer pthreadTimer = new PthreadTimer("ECLynxCardHolder");
                        pthreadTimer.schedule(new TransmitTimerTask() { // from class: X.0IFG
                            public CallbackRunnable _d_p;

                            @Override // java.util.TimerTask, java.lang.Runnable
                            public final void run() {
                                try {
                                    StackCarrier.replay(this);
                                    Handler handler = (Handler) eCLynxCardHolder.M.getValue();
                                    final ECLynxCardHolder eCLynxCardHolder2 = eCLynxCardHolder;
                                    final String str = string;
                                    handler.post(new Runnable() { // from class: X.0MmI
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            ECLynxCard lynxCard = eCLynxCardHolder2.getLynxCard();
                                            if (lynxCard != null) {
                                                lynxCard.sendEventByMap(str, null);
                                            }
                                        }
                                    });
                                } finally {
                                    StackCarrier.restore(this);
                                }
                            }
                        }, lValueOf.longValue());
                        mapO2.put(string, pthreadTimer);
                    } else {
                        Map<String, Timer> mapO22 = eCLynxCardHolder.o2();
                        PthreadTimer pthreadTimer2 = new PthreadTimer("ECLynxCardHolder");
                        pthreadTimer2.schedule(new TransmitTimerTask() { // from class: X.0IFH
                            public CallbackRunnable _d_p;

                            @Override // java.util.TimerTask, java.lang.Runnable
                            public final void run() {
                                try {
                                    StackCarrier.replay(this);
                                    Handler handler = (Handler) eCLynxCardHolder.M.getValue();
                                    final ECLynxCardHolder eCLynxCardHolder2 = eCLynxCardHolder;
                                    final String str = string;
                                    handler.post(new Runnable() { // from class: X.0MmJ
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            ECLynxCard lynxCard = eCLynxCardHolder2.getLynxCard();
                                            if (lynxCard != null) {
                                                lynxCard.sendEventByMap(str, null);
                                            }
                                        }
                                    });
                                } finally {
                                    StackCarrier.restore(this);
                                }
                            }
                        }, 0L, lValueOf.longValue());
                        mapO22.put(string, pthreadTimer2);
                    }
                }
                return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("code", 1), TuplesKt.to("msg", "success"));
            }
        }, "ec.lynxCardStartTimer")), TuplesKt.to("ec.lynxCardFreeTimer", new LynxStatefulBridgeProxy(new Function1<Map<String, ? extends Object>, Map<String, ? extends Object>>() { // from class: com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder$makeJsBridgeMap$8
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Map<String, ? extends Object> invoke(Map<String, ? extends Object> map) {
                Map<String, ? extends Object> it = map;
                Intrinsics.checkNotNullParameter(it, "it");
                ECLynxCardHolder eCLynxCardHolder = this.this$0;
                eCLynxCardHolder.getClass();
                Object obj = it.get("key");
                if (obj != null) {
                    Timer timer = eCLynxCardHolder.o2().get(obj.toString());
                    if (timer != null) {
                        timer.cancel();
                    }
                    TypeIntrinsics.asMutableMap(eCLynxCardHolder.o2()).remove(obj);
                }
                return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("code", 1), TuplesKt.to("msg", "success"));
            }
        }, "ec.lynxCardFreeTimer")), TuplesKt.to("ec.lynxCardGetData", new LynxAsyncStatefulBridgeProxy(new Function2<Map<String, ? extends Object>, IDLXBridgeMethod.Callback, Unit>() { // from class: com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder$makeJsBridgeMap$9
            {
                super(2);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v6, types: [X.0N9f] */
            /* JADX WARN: Type inference failed for: r2v0, types: [X.0MzS] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Map<String, ? extends Object> map, IDLXBridgeMethod.Callback callback) {
                final Map<String, ? extends Object> params = map;
                final IDLXBridgeMethod.Callback callback2 = callback;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback2, "callback");
                ECLynxCard eCLynxCard = this.this$0.D;
                if (eCLynxCard != null) {
                    final ?? r2 = new InterfaceC593450N9g() { // from class: X.0MzS
                        @Override // X.InterfaceC593450N9g
                        public final void onFail(String str) {
                            callback2.invoke(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("code", 0), TuplesKt.to("message", str)));
                        }

                        @Override // X.InterfaceC593450N9g
                        public final void LIZ(HashMap<String, Object> map2) {
                            Map<String, ? extends Object> mapMutableMapOf2;
                            if (map2 != null) {
                                Object obj = params.get("key");
                                Object obj2 = params.get("subKey");
                                Object obj3 = params.get("subSubKey");
                                if (obj == null) {
                                    mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("code", 1), TuplesKt.to("data", map2));
                                } else {
                                    Object obj4 = map2.get(obj);
                                    if (obj4 == null) {
                                        mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("code", 1), TuplesKt.to("data", map2));
                                    } else if (obj2 == null) {
                                        mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("code", 1), TuplesKt.to("data", obj4));
                                    } else if (obj4 instanceof Map) {
                                        Object obj5 = ((Map) obj4).get(obj2);
                                        if (obj5 == null) {
                                            mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("code", 1), TuplesKt.to("data", obj4));
                                        } else if (obj3 == null) {
                                            mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("code", 1), TuplesKt.to("data", obj5));
                                        } else if (obj5 instanceof Map) {
                                            Object obj6 = ((Map) obj5).get(obj3);
                                            if (obj6 == null) {
                                                mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("code", 1), TuplesKt.to("data", obj5));
                                            } else {
                                                mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("code", 1), TuplesKt.to("data", obj6));
                                            }
                                        } else {
                                            mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("code", 1), TuplesKt.to("data", obj5));
                                        }
                                    } else {
                                        mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("code", 1), TuplesKt.to("data", obj4));
                                    }
                                }
                            } else {
                                mapMutableMapOf2 = null;
                            }
                            IDLXBridgeMethod.Callback callback3 = callback2;
                            if (mapMutableMapOf2 == null) {
                                mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("code", 0), TuplesKt.to("message", "Item data is null"));
                            }
                            callback3.invoke(mapMutableMapOf2);
                        }
                    };
                    if (eCLynxCard.h) {
                        Lazy lazy = ECLynxAnnieXCompat.LIZ;
                        C593800NAp processParam = eCLynxCard.a;
                        Intrinsics.checkNotNullParameter(processParam, "processParam");
                        AnnieXLynxView annieXLynxView = processParam.LIZJ;
                        if (annieXLynxView != null) {
                            annieXLynxView.getCurrentData(new LynxGetDataCallback() { // from class: X.0N9e
                                @Override // com.lynx.tasm.LynxGetDataCallback
                                public final void onFail(String str) {
                                    r2.onFail(str);
                                }

                                @Override // com.lynx.tasm.LynxGetDataCallback
                                public final void onSuccess(JavaOnlyMap javaOnlyMap) {
                                    r2.LIZ(javaOnlyMap);
                                }
                            });
                        }
                    } else {
                        IKitView iKitView = eCLynxCard.a.LIZIZ;
                        if (iKitView != 0) {
                            iKitView.LIZ(new InterfaceC593460N9h() { // from class: X.0N9f
                                @Override // X.InterfaceC593460N9h
                                public final void LIZ(HashMap<String, Object> map2) {
                                    r2.LIZ(map2);
                                }

                                @Override // X.InterfaceC593460N9h
                                public final void onFail(String str) {
                                    r2.onFail(str);
                                }
                            });
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        }, "ec.lynxCardGetData")), TuplesKt.to("ec.lynxCardSetListData", new LynxStatefulBridgeProxy(new Function1<Map<String, ? extends Object>, Map<String, ? extends Object>>() { // from class: com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder$makeJsBridgeMap$10
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Map<String, ? extends Object> invoke(Map<String, ? extends Object> map) {
                IListDataAbility iListDataAbility;
                Map<String, ? extends Object> it = map;
                Intrinsics.checkNotNullParameter(it, "it");
                ECLynxCardHolder eCLynxCardHolder = this.this$0;
                eCLynxCardHolder.getClass();
                Object obj = it.get("key");
                Object obj2 = it.get("value");
                if (eCLynxCardHolder.getAbilityManager() != null && obj != null) {
                    AbilityManager abilityManager = eCLynxCardHolder.getAbilityManager();
                    if (abilityManager != null && (iListDataAbility = (IListDataAbility) abilityManager.getAbility(IListDataAbility.class)) != null) {
                        iListDataAbility.setData(obj.toString(), obj2);
                        Map<String, ? extends Object> mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("code", 1), TuplesKt.to("msg", "success"));
                        if (mapMutableMapOf2 != null) {
                            return mapMutableMapOf2;
                        }
                    }
                    return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("code", 0), TuplesKt.to("msg", "ability is null"));
                }
                return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("code", 0), TuplesKt.to("msg", "abilityManager or key is null"));
            }
        }, "ec.lynxCardSetListData")), TuplesKt.to("ec.lynxCardGetListData", new LynxStatefulBridgeProxy(new Function1<Map<String, ? extends Object>, Map<String, ? extends Object>>() { // from class: com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder$makeJsBridgeMap$11
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Map<String, ? extends Object> invoke(Map<String, ? extends Object> map) {
                IListDataAbility iListDataAbility;
                Map<String, ? extends Object> mapMutableMapOf2;
                Map<String, ? extends Object> it = map;
                Intrinsics.checkNotNullParameter(it, "it");
                ECLynxCardHolder eCLynxCardHolder = this.this$0;
                eCLynxCardHolder.getClass();
                Object obj = it.get("key");
                if (eCLynxCardHolder.getAbilityManager() != null && obj != null) {
                    AbilityManager abilityManager = eCLynxCardHolder.getAbilityManager();
                    if (abilityManager != null && (iListDataAbility = (IListDataAbility) abilityManager.getAbility(IListDataAbility.class)) != null) {
                        Object data = iListDataAbility.getData(obj.toString());
                        if (data == null || (mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("code", 1), TuplesKt.to("value", data))) == null) {
                            return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("code", 1), TuplesKt.to("msg", "value is null"));
                        }
                        return mapMutableMapOf2;
                    }
                    return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("code", 0), TuplesKt.to("msg", "ability is null"));
                }
                return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("code", 0), TuplesKt.to("msg", "abilityManager or key is null"));
            }
        }, "ec.lynxCardGetListData")), TuplesKt.to("ec.lynxCardGetDynamicData", new LynxStatefulBridgeProxy(new Function1<Map<String, ? extends Object>, Map<String, ? extends Object>>() { // from class: com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder$makeJsBridgeMap$12
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Map<String, ? extends Object> invoke(Map<String, ? extends Object> map) {
                Integer numValueOf;
                IDataResolver iDataResolver;
                IDataResolver iDataResolver2;
                Map<String, ? extends Object> it = map;
                Intrinsics.checkNotNullParameter(it, "it");
                ECLynxCardHolder eCLynxCardHolder = this.this$0;
                eCLynxCardHolder.getClass();
                Pair[] pairArr = new Pair[2];
                pairArr[0] = TuplesKt.to("code", 1);
                Pair[] pairArr2 = new Pair[2];
                AbilityManager abilityManager = eCLynxCardHolder.getAbilityManager();
                Integer numValueOf2 = null;
                if (abilityManager != null && (iDataResolver2 = (IDataResolver) abilityManager.getAbility(IDataResolver.class)) != null) {
                    numValueOf = Integer.valueOf(iDataResolver2.getIndexInSectionByPosition(eCLynxCardHolder.getAdapterPosition()));
                } else {
                    numValueOf = null;
                }
                pairArr2[0] = TuplesKt.to("index", numValueOf);
                AbilityManager abilityManager2 = eCLynxCardHolder.getAbilityManager();
                if (abilityManager2 != null && (iDataResolver = (IDataResolver) abilityManager2.getAbility(IDataResolver.class)) != null) {
                    numValueOf2 = Integer.valueOf(iDataResolver.getSectionIndexByPosition(eCLynxCardHolder.getAdapterPosition()));
                }
                pairArr2[1] = TuplesKt.to("section", numValueOf2);
                pairArr[1] = TuplesKt.to("data", MapsKt__MapsKt.mutableMapOf(pairArr2));
                return MapsKt__MapsKt.mutableMapOf(pairArr);
            }
        }, "ec.lynxCardGetDynamicData")), TuplesKt.to("ec.sendDynamicRequest", new LynxAsyncStatefulBridgeProxy(new Function2<Map<String, ? extends Object>, IDLXBridgeMethod.Callback, Unit>() { // from class: com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder$makeJsBridgeMap$13
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Map<String, ? extends Object> map, IDLXBridgeMethod.Callback callback) {
                ISendDynamicRequestAbility iSendDynamicRequestAbility;
                Map<String, ? extends Object> map2;
                Map<String, ? extends Object> params = map;
                final IDLXBridgeMethod.Callback callback2 = callback;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback2, "callback");
                AbilityManager abilityManager = this.this$0.getAbilityManager();
                if (abilityManager != null && (iSendDynamicRequestAbility = (ISendDynamicRequestAbility) abilityManager.getAbility(ISendDynamicRequestAbility.class)) != null) {
                    String strValueOf = String.valueOf(params.get("apiKey"));
                    Object obj = params.get("params");
                    Map<String, String> map3 = null;
                    if (obj != null && (obj instanceof Map)) {
                        map2 = (Map) obj;
                    } else {
                        map2 = null;
                    }
                    Object obj2 = params.get("headers");
                    if (obj2 != null && (obj2 instanceof Map)) {
                        map3 = (Map) obj2;
                    }
                    iSendDynamicRequestAbility.sendDynamicRequest(strValueOf, map2, map3, new Function1<Map<String, ? extends Object>, Unit>() { // from class: com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder$sendDynamicRequest$3
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Map<String, ? extends Object> map4) {
                            Map<String, ? extends Object> it = map4;
                            Intrinsics.checkNotNullParameter(it, "it");
                            callback2.invoke(it);
                            return Unit.INSTANCE;
                        }
                    });
                }
                return Unit.INSTANCE;
            }
        }, "ec.sendDynamicRequest")), TuplesKt.to("ec.lynxCardGetPosition", new LynxStatefulBridgeProxy(new ALambdaS888S0100000_4(this, 13), "ec.lynxCardGetPosition")));
        Map<String, IDLXBridgeMethod> mapU2 = u2();
        if (mapU2 != null) {
            mapMutableMapOf.putAll(mapU2);
        }
        return mapMutableMapOf;
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public void onCreateKitViewEnd(long j) {
        IECLynxCardLifeCycle.DefaultImpls.onCreateKitViewEnd(this, j);
    }

    public void onPreCreateView(boolean z) {
        IECLynxCardLifeCycle.DefaultImpls.onPreCreateView(this, z);
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public void onReceivedError(LynxServiceError lynxServiceError) {
        IECLynxCardLifeCycle.DefaultImpls.onReceivedError(this, lynxServiceError);
    }

    public void onTimingSetupPref(ECLynxCardPerfSession eCLynxCardPerfSession) {
        IECLynxCardLifeCycle.DefaultImpls.onTimingSetupPref(this, eCLynxCardPerfSession);
    }

    public void onTimingUpdatePref(ECLynxCardPerfSession eCLynxCardPerfSession) {
        IECLynxCardLifeCycle.DefaultImpls.onTimingUpdatePref(this, eCLynxCardPerfSession);
    }

    public final void setGlobalProps(Map<String, ? extends Object> map) {
        this.A = map;
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void createViewDuration(long j) {
        this.z.LJ.put("card_create_view_time", Long.valueOf(j));
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder
    public final void i2(Map map) {
        ECLynxCard eCLynxCard = this.D;
        if (eCLynxCard != null) {
            eCLynxCard.sendEventByMap("ec.switchTabFromNative", map);
        }
    }

    public final void t2(LoadState loadState) {
        this.y = loadState;
        C588390Mvi c588390Mvi = this.z;
        c588390Mvi.getClass();
        Intrinsics.checkNotNullParameter(loadState, "<set-?>");
        c588390Mvi.LIZ = loadState;
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder
    public View tryFindElementByName(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        ECLynxCard eCLynxCard = this.D;
        if (eCLynxCard != null) {
            return eCLynxCard.tryFindElementByName(name);
        }
        return null;
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void LLLILZLLLI(Long l) {
        this.a = IHybridListViewHolder.ECCardPlayState.PLAYING;
        ECLynxCard eCLynxCard = this.D;
        if (eCLynxCard != null) {
            eCLynxCard.sendEventByMap("ec_lynx_player_event", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("playOrPause", Boolean.TRUE)));
        }
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public void onTimingSetup(Map<String, ? extends Object> map) {
        Object obj;
        Object obj2;
        System.currentTimeMillis();
        if (map != null && (obj = map.get("setup_timing")) != null && (obj instanceof HashMap) && (obj2 = ((Map) obj).get("draw_end")) != null) {
            boolean z = obj2 instanceof Long;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void useCache(String cache) {
        Intrinsics.checkNotNullParameter(cache, "cache");
        switch (cache.hashCode()) {
            case -1673922063:
                if (cache.equals("decode_cache")) {
                    this.f5310J.LIZLLL++;
                    break;
                }
                break;
            case -1655491983:
                if (cache.equals("kit_view_cache")) {
                    this.f5310J.LIZ++;
                    break;
                }
                break;
            case -1574764756:
                if (cache.equals("gecko_cache")) {
                    this.f5310J.LIZJ++;
                    break;
                }
                break;
            case 1069173657:
                if (cache.equals("render_cache")) {
                    this.f5310J.LIZIZ++;
                    break;
                }
                break;
        }
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder
    public final void k2(C0CX7 extraData) {
        HashMap<String, Object> mapLJFF;
        Object itemData;
        String str;
        Map linkedHashMap;
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        try {
            ECHybridListItemVO itemData2 = getItemData();
            if (itemData2 != null) {
                mapLJFF = itemData2.LJFF();
            } else {
                mapLJFF = null;
            }
            ECHybridListItemVO itemData3 = getItemData();
            if (itemData3 != null) {
                itemData = itemData3.getItemData();
            } else {
                itemData = null;
            }
            if (itemData instanceof String) {
                str = (String) itemData;
            } else {
                str = null;
            }
            if (mapLJFF != null && str != null) {
                Object obj = mapLJFF.get("ec_lynx_props_extra");
                if (!TypeIntrinsics.isMutableMap(obj) || (linkedHashMap = (Map) obj) == null) {
                    linkedHashMap = new LinkedHashMap();
                }
                Map<String, Object> map = extraData.LIZIZ;
                if (map != null) {
                    linkedHashMap.put("track_common_data", map);
                }
                String str2 = extraData.LIZJ;
                if (str2 != null) {
                    linkedHashMap.put("track_data_key", str2);
                }
                String str3 = extraData.LIZ;
                if (str3 != null) {
                    linkedHashMap.put("recommend_info", str3);
                }
                ECLynxUpdateParam eCLynxUpdateParamFromStringAndAppendMap = ECLynxUpdateParam.Companion.fromStringAndAppendMap("", mapLJFF);
                ECLynxCard eCLynxCard = this.D;
                if (eCLynxCard != null) {
                    eCLynxCard.updateData(eCLynxUpdateParamFromStringAndAppendMap, false);
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.hy.lis.hol.ecl12", "uexd", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void v2(com.bytedance.android.ec.hybrid.list.entity.dto.ChipViewConfig r9) {
        /*
            r8 = this;
            r5 = 0
            if (r9 != 0) goto L16
            com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO r0 = r8.getItemData()
            if (r0 == 0) goto L15
            com.bytedance.android.ec.hybrid.list.entity.dto.ECNAMallCardExtra r0 = r0.LIZJ()
            if (r0 == 0) goto L15
            com.bytedance.android.ec.hybrid.list.entity.dto.ChipViewConfig r9 = r0.getChipViewConfig()
            if (r9 != 0) goto L16
        L15:
            return
        L16:
            com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO r0 = r8.getItemData()
            if (r0 == 0) goto Lb8
            X.0Mxz r0 = r0.f5305J
            if (r0 == 0) goto Lb8
            java.lang.Integer r7 = r0.c
        L22:
            com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO r0 = r8.getItemData()
            if (r0 == 0) goto L2e
            X.0Mxz r0 = r0.f5305J
            if (r0 == 0) goto L2e
            java.util.List<java.lang.Float> r5 = r0.b
        L2e:
            r3 = 1
            r6 = 0
            r4 = 0
            if (r7 == 0) goto L89
            if (r5 == 0) goto L89
            int r1 = r5.size()
            r0 = 4
            if (r1 != r0) goto L89
            com.bytedance.android.ec.hybrid.list.ability.AbilityManager r1 = r8.getAbilityManager()
            r2 = -1
            if (r1 == 0) goto Lb6
            java.lang.Class<com.bytedance.android.ec.hybrid.list.ability.IDataResolver> r0 = com.bytedance.android.ec.hybrid.list.ability.IDataResolver.class
            java.lang.Object r1 = r1.getAbility(r0)
            com.bytedance.android.ec.hybrid.list.ability.IDataResolver r1 = (com.bytedance.android.ec.hybrid.list.ability.IDataResolver) r1
            if (r1 == 0) goto Lb6
            int r0 = r8.getAdapterPosition()
            int r1 = r1.getIndexInSectionByPosition(r0)
        L55:
            int r0 = r7.intValue()
            if (r0 == r2) goto L69
            int r0 = r7.intValue()
            if (r0 <= 0) goto L89
            if (r1 < 0) goto L89
            int r0 = r7.intValue()
            if (r1 >= r0) goto L89
        L69:
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r5, r6)
            java.lang.Float r0 = (java.lang.Float) r0
            if (r0 == 0) goto Lb4
            float r1 = r0.floatValue()
        L75:
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r5, r3)
            java.lang.Float r0 = (java.lang.Float) r0
            if (r0 == 0) goto Lb2
            float r3 = r0.floatValue()
        L81:
            int r0 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r0 != 0) goto L9d
            int r0 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r0 != 0) goto L9d
        L89:
            com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO r0 = r8.getItemData()
            if (r0 == 0) goto La6
            X.0Mxz r0 = r0.f5305J
            if (r0 == 0) goto La6
            java.lang.Double r0 = r0.a
            if (r0 == 0) goto La6
            double r0 = r0.doubleValue()
            float r3 = (float) r0
        L9c:
            r1 = r3
        L9d:
            int r0 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r0 != 0) goto Lbb
            int r0 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r0 != 0) goto Lbb
        La5:
            return
        La6:
            java.lang.Integer r0 = r9.getTopRadius()
            if (r0 == 0) goto La5
            int r0 = r0.intValue()
            float r3 = (float) r0
            goto L9c
        Lb2:
            r3 = 0
            goto L81
        Lb4:
            r1 = 0
            goto L75
        Lb6:
            r1 = -1
            goto L55
        Lb8:
            r7 = r5
            goto L22
        Lbb:
            com.bytedance.android.ec.hybrid.list.util.ECDensityUtil r2 = com.bytedance.android.ec.hybrid.list.util.ECDensityUtil.INSTANCE
            java.lang.Float r0 = java.lang.Float.valueOf(r1)
            int r0 = r2.getDp(r0)
            float r1 = (float) r0
            java.lang.Float r0 = java.lang.Float.valueOf(r3)
            int r0 = r2.getDp(r0)
            float r0 = (float) r0
            com.facebook.drawee.generic.RoundingParams r2 = com.facebook.drawee.generic.RoundingParams.fromCornersRadii(r1, r0, r4, r4)
            android.view.ViewGroup r1 = r8.p
            r0 = 2131384557(0x7f0a58ed, float:1.838952E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            com.facebook.drawee.view.DraweeView r0 = (com.facebook.drawee.view.DraweeView) r0
            if (r0 == 0) goto Leb
            com.facebook.drawee.interfaces.DraweeHierarchy r0 = r0.getHierarchy()
            com.facebook.drawee.generic.GenericDraweeHierarchy r0 = (com.facebook.drawee.generic.GenericDraweeHierarchy) r0
            if (r0 == 0) goto Leb
            r0.setRoundingParams(r2)
        Leb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder.v2(com.bytedance.android.ec.hybrid.list.entity.dto.ChipViewConfig):void");
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public void onTransDataTime(long j, long j2) {
        IECLynxCardLifeCycle.DefaultImpls.onTransDataTime(this, j, j2);
    }

    public static final class BuiltinResourceMatchParams {
        public final String LIZ;
        public final String LIZIZ;

        public final Object[] LIZ() {
            return new Object[]{this.LIZ, this.LIZIZ};
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof BuiltinResourceMatchParams) {
                return CheckNpe.checkEqual(((BuiltinResourceMatchParams) obj).LIZ(), LIZ());
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(LIZ());
        }

        public final String toString() {
            return CheckNpe.toStringFormat("ECLynxCardHolder$BuiltinResourceMatchParams:%s,%s", LIZ());
        }

        public BuiltinResourceMatchParams(String accessKey, String channel) {
            Intrinsics.checkNotNullParameter(accessKey, "accessKey");
            Intrinsics.checkNotNullParameter(channel, "channel");
            this.LIZ = accessKey;
            this.LIZIZ = channel;
        }
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public void onReceiveCustomCardEvent(String eventName, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        ECLynxCard eCLynxCard = this.D;
        Map<String, ? extends Object> map2 = map;
        if (eCLynxCard != null) {
            if (map == null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("eventName", eventName);
                map2 = linkedHashMap;
            }
            eCLynxCard.sendEventByMap(eventName, map2);
        }
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public void onReceiveGlobalCardEvent(String eventName, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        ECLynxCard eCLynxCard = this.D;
        Map<String, ? extends Object> map2 = map;
        if (eCLynxCard != null) {
            if (map == null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("eventName", eventName);
                map2 = linkedHashMap;
            }
            eCLynxCard.sendEventByMap("ec_receive_global_card_event", map2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void q2(java.lang.Object r9, com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO.ECHybridListItemConfig r10) {
        /*
            Method dump skipped, instructions count: 883
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder.q2(java.lang.Object, com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO$ECHybridListItemConfig):void");
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public void onPageVisibleChange(boolean z, String source, String pageSource) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(pageSource, "pageSource");
        s2(source, pageSource, z);
        super.onPageVisibleChange(z, source, pageSource);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public void onBind(final Object obj, String itemId, final ECHybridListVO.ECHybridListItemConfig eCHybridListItemConfig) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        this.z.LJ.put("card_load_start_time", Long.valueOf(System.currentTimeMillis()));
        if (this.P && this.D == null) {
            TimonTransmit.android_view_View_post(this.p, new Runnable() { // from class: X.0MzB
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.q2(obj, eCHybridListItemConfig);
                }
            });
        } else {
            q2(obj, eCHybridListItemConfig);
        }
        this.z.LJ.put("card_load_end_time", Long.valueOf(System.currentTimeMillis()));
        super.onBind(obj, itemId, eCHybridListItemConfig);
    }

    public final void s2(String str, String str2, boolean z) {
        boolean firstBind;
        int iW9;
        String strXt;
        boolean z2;
        ECHybridListItemVO itemData;
        InterfaceC589880My7 interfaceC589880My7;
        IDataResolver iDataResolver;
        IDataResolver iDataResolver2;
        ECHybridListItemVO itemData2;
        if (z && (itemData2 = getItemData()) != null) {
            firstBind = itemData2.getFirstBind();
        } else {
            firstBind = false;
        }
        AbilityManager abilityManager = getAbilityManager();
        if (abilityManager != null && (iDataResolver2 = (IDataResolver) abilityManager.getAbility(IDataResolver.class)) != null) {
            iW9 = iDataResolver2.W9();
        } else {
            iW9 = 0;
        }
        AbilityManager abilityManager2 = getAbilityManager();
        if (abilityManager2 != null && (iDataResolver = (IDataResolver) abilityManager2.getAbility(IDataResolver.class)) != null) {
            strXt = iDataResolver.Xt();
        } else {
            strXt = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(strXt, "cache");
        AbilityManager abilityManager3 = getAbilityManager();
        if (abilityManager3 != null && (interfaceC589880My7 = (InterfaceC589880My7) abilityManager3.getAbility(InterfaceC589880My7.class)) != null && interfaceC589880My7.LJII() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean z3 = !z2;
        ECLynxCard eCLynxCard = this.D;
        if (eCLynxCard != null) {
            ECLynxCard.LJII(eCLynxCard, z, str, str2, firstBind, z3, zAreEqual, iW9, false, 128);
        }
        if (firstBind && (itemData = getItemData()) != null) {
            itemData.I = false;
        }
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public void onLoadFailed(ECLynxCardErrorType type, Integer num, String str) {
        Intrinsics.checkNotNullParameter(type, "type");
        Lazy lazy = ECMallLogUtil.LIZ;
        C591970N3o c591970N3o = C591970N3o.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECLynxCardHolder#onLoadFailed(), schema = ");
        sb.append(this.z.LIZIZ);
        sb.append(", msg = ");
        sb.append(str);
        ECMallLogUtil.LIZIZ(c591970N3o, StringBuilderCache.release(sb));
        t2(LoadState.FAILED);
        C588390Mvi c588390Mvi = this.z;
        LoadState loadState = this.y;
        c588390Mvi.getClass();
        Intrinsics.checkNotNullParameter(loadState, "<set-?>");
        c588390Mvi.LIZ = loadState;
        c588390Mvi.LIZJ = num;
        c588390Mvi.LIZLLL = str;
        Iterator it = ((ArrayList) this.H).iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(Boolean.FALSE);
        }
        ECHybridExtensionsKt.LIZIZ(new ALambdaS190S1100000_14(this, str, 3));
        ECLynxCard eCLynxCard = this.D;
        if (eCLynxCard != null) {
            eCLynxCard.release();
        }
        this.D = null;
        this.z.LJ.put("card_load_end_time", Long.valueOf(System.currentTimeMillis()));
        ECLynxCard eCLynxCard2 = this.D;
        if (eCLynxCard2 != null) {
            eCLynxCard2.onLoadFailed(str);
        }
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public void preLoad(String scheme, Integer num, Function0<Unit> function0) {
        Integer numValueOf;
        ECLynxSsrParam eCLynxSsrParam;
        InterfaceC586830MtC interfaceC586830MtC;
        List<Object> listLIZ;
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        BuiltinResourceMatchParams builtinResourceMatchParams = this.f5312t;
        if (builtinResourceMatchParams != null) {
            C589590Mxe c589590Mxe = C589590Mxe.LIZ;
            String str = builtinResourceMatchParams.LIZ;
            String str2 = builtinResourceMatchParams.LIZIZ;
            c589590Mxe.getClass();
            scheme = C589590Mxe.LIZ(str, str2, scheme);
        }
        this.z.LIZIZ = scheme;
        this.G = function0;
        this.D = new ECLynxCard();
        Context context = this.p.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ECLynxLoadParam.Builder builder = new ECLynxLoadParam.Builder(context, this.s, this.p, scheme);
        builder.lifecycle(this);
        builder.pageName(this.r);
        Map<String, ? extends Object> linkedHashMap = this.A;
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        builder.ecGlobalProps(linkedHashMap);
        builder.LJJIIZI = this.x;
        builder.ecBridgeMap(r2());
        String str3 = builder.LIZJ;
        AbilityManager abilityManager = getAbilityManager();
        Map<String, ? extends Object> map = null;
        if (abilityManager != null && (interfaceC586830MtC = (InterfaceC586830MtC) abilityManager.getAbility(InterfaceC586830MtC.class)) != null && (listLIZ = interfaceC586830MtC.LIZ(str3)) != null) {
            builder.addConsumerBehavior(listLIZ);
        }
        if (num != null) {
            numValueOf = Integer.valueOf(View.MeasureSpec.makeMeasureSpec(num.intValue(), 1073741824));
        } else {
            numValueOf = null;
        }
        builder.LJIJJLI = numValueOf;
        builder.sceneID(this.q);
        builder.LJIJI = this.v;
        ECLynxBuildUtilKt.LIZ(builder, new C592350N5a(this.r, this.q));
        builder.LIZ(this.u);
        Map<String, Object> map2 = this.B;
        if (map2 != null) {
            map = MapsKt__MapsKt.toMap(map2);
        }
        builder.rootGlobalProps(map);
        builder.LJJIIJZLJL = this.w;
        ECHybridListItemVO itemData = getItemData();
        if (itemData != null && (eCLynxSsrParam = itemData.u) != null) {
            builder.intECLynxSsrParam(eCLynxSsrParam);
        }
        ECLynxCard eCLynxCard = this.D;
        Intrinsics.checkNotNull(eCLynxCard);
        eCLynxCard.load(builder.build());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void l2(com.bytedance.android.ec.hybrid.list.entity.dto.ChipViewConfig r20, int r21, X.C590110MyU r22) {
        /*
            Method dump skipped, instructions count: 686
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder.l2(com.bytedance.android.ec.hybrid.list.entity.dto.ChipViewConfig, int, X.0MyU):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECLynxCardHolder(ViewGroup viewGroup, String sceneID, ECLynxCardPage pageType, String str, Lifecycle lifecycle, BuiltinResourceMatchParams builtinResourceMatchParams, Map<String, String> lynxConsumerMonitor, String str2, ECAppStateManager eCAppStateManager, boolean z) {
        super(viewGroup);
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(sceneID, "sceneID");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(lynxConsumerMonitor, "lynxConsumerMonitor");
        this.p = viewGroup;
        this.q = sceneID;
        this.r = str;
        this.s = lifecycle;
        this.f5312t = builtinResourceMatchParams;
        this.u = lynxConsumerMonitor;
        this.v = str2;
        this.w = eCAppStateManager;
        this.x = z;
        LoadState loadState = LoadState.IDLE;
        this.y = loadState;
        C588390Mvi c588390Mvi = new C588390Mvi();
        Intrinsics.checkNotNullParameter(loadState, "<set-?>");
        c588390Mvi.LIZ = loadState;
        this.z = c588390Mvi;
        this.H = new ArrayList();
        this.f5310J = new C587150Mti(0);
        this.M = LazyKt__LazyJVMKt.lazy((ECLynxCardHolder$mainHandler$2) new Function0<Handler>() { // from class: com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "ECLynxCardHolder$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
        this.N = LazyKt__LazyJVMKt.lazy((ECLynxCardHolder$timerList$2) new Function0<Map<String, Timer>>() { // from class: com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder$timerList$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Map<String, Timer> invoke() {
                return new LinkedHashMap();
            }
        });
        this.Q = BindType.UNKNOWN;
    }
}
