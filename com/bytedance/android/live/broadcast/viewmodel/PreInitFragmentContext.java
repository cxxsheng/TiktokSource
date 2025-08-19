package com.bytedance.android.live.broadcast.viewmodel;

import X.AbstractC1446550nda;
import X.C1421070myU;
import X.C1441520nVT;
import X.C1446560ndb;
import X.C1606420rnR;
import X.C1627510sLS;
import X.C183P;
import X.C183Q;
import X.C2359291HGy;
import X.C639100OvJ;
import X.C911510Zic;
import X.C944660aa5;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.ai.api.IAiService;
import com.bytedance.android.live.ai.api.anchor.IBroadcastPreviewLifecycleListener;
import com.bytedance.android.live.broadcast.api.model.PermissionResult;
import com.bytedance.android.live.broadcast.api.model.PreCreateInfoResponse;
import com.bytedance.android.live.broadcast.api.model.PreviewSourceParam;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.api.scope.global.IBroadcastInitService;
import com.bytedance.android.live.broadcast.model.PreInitState;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.preview.api.StartLiveApi;
import com.bytedance.android.live.broadcast.utils.LiveBroadcastBaseClient;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.setting.NewShellFragmentConfig;
import com.bytedance.android.livesdk.config.setting.NewStartLiveFragmentConfig;
import com.bytedance.android.livesdk.config.setting.StartPageAbConfig;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS253S0300000_30;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.ALambdaS99S0110000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes25.dex */
public final class PreInitFragmentContext extends AbstractC1446550nda {
    public static final Companion r;
    public static final /* synthetic */ KProperty<Object>[] s;
    public final List<C1446560ndb> f;
    public PreviewWidgetContext g;
    public boolean h;
    public PreviewSourceParam i;
    public final C951570alE j;
    public final C951570alE k;
    public final C951570alE l;

    /* renamed from: m, reason: collision with root package name */
    public final C951570alE f5664m;
    public final C951570alE n;
    public final C951570alE o;
    public final Map<String, C1446560ndb> p;
    public long q;

    public final InterfaceC1162204Zt<PreCreateInfoResponse> jl1() {
        return (InterfaceC1162204Zt) this.o.LIZ(this, s[5]);
    }

    public final InterfaceC1162204Zt<PreInitState> kl1() {
        return (InterfaceC1162204Zt) this.n.LIZ(this, s[4]);
    }

    public final InterfaceC1162204Zt<PreInitState> ll1() {
        return (InterfaceC1162204Zt) this.j.LIZ(this, s[0]);
    }

    public final InterfaceC1162204Zt<PermissionResult> ml1() {
        return (InterfaceC1162204Zt) this.f5664m.LIZ(this, s[3]);
    }

    public final InterfaceC1162204Zt<PreInitState> nl1() {
        return (InterfaceC1162204Zt) this.l.LIZ(this, s[2]);
    }

    @Override // X.AbstractC1446550nda
    public final void cl1() {
        PreInitState value = ll1().getValue();
        if (value == PreInitState.DISABLE || value == PreInitState.ERROR) {
            hl1(true);
        }
    }

    @Override // X.AbstractC1446550nda
    public final void fl1() {
        PreInitState value = nl1().getValue();
        if (value == PreInitState.DISABLE || value == PreInitState.ERROR) {
            il1(true);
        }
    }

    public static final class Companion {
        public static PreInitFragmentContext LIZ() {
            C1627510sLS c1627510sLSLJFF = C183P.LJFF(PreInitFragmentContext.class);
            C1627510sLS c1627510sLS = null;
            if (!(c1627510sLSLJFF instanceof PreInitFragmentContext)) {
                c1627510sLSLJFF = null;
            }
            PreInitFragmentContext preInitFragmentContext = (PreInitFragmentContext) c1627510sLSLJFF;
            if (preInitFragmentContext != null) {
                return preInitFragmentContext;
            }
            C1627510sLS c1627510sLSLJFF2 = C183P.LJFF("PreInitFragmentContext");
            if (c1627510sLSLJFF2 instanceof PreInitFragmentContext) {
                c1627510sLS = c1627510sLSLJFF2;
            }
            PreInitFragmentContext preInitFragmentContext2 = (PreInitFragmentContext) c1627510sLS;
            if (preInitFragmentContext2 != null) {
                return preInitFragmentContext2;
            }
            Pair pairLIZ = C183P.LIZ(AFLambdaS328S0000000_30.get$arr$(179));
            ALogger.i("PreInitFragmentContext", "create PreInitFragmentContext");
            PreInitFragmentContext preInitFragmentContext3 = (PreInitFragmentContext) pairLIZ.getFirst();
            C183Q.LIZ(preInitFragmentContext3.getClass(), preInitFragmentContext3);
            C183Q.LIZ("PreInitFragmentContext", preInitFragmentContext3);
            preInitFragmentContext3.b.add((Disposable) pairLIZ.getSecond());
            return preInitFragmentContext3;
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PreInitFragmentContext.class, "roomCreateInfoInitFlag", "getRoomCreateInfoInitFlag()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(PreInitFragmentContext.class, "roomCreateInfo", "getRoomCreateInfo()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(PreInitFragmentContext.class, "userPermissionInitFlag", "getUserPermissionInitFlag()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(PreInitFragmentContext.class, "userPermission", "getUserPermission()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(PreInitFragmentContext.class, "preRoomCreateInfoInitFlag", "getPreRoomCreateInfoInitFlag()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(PreInitFragmentContext.class, "preRoomCreateInfo", "getPreRoomCreateInfo()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl6);
        s = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
        r = new Companion();
    }

    public final void ql1() {
        if (dl1().getValue() == PreInitState.DISABLE) {
            return;
        }
        PreInitState preInitStatePlus = PreInitState.COMPLETE;
        for (C1446560ndb c1446560ndb : this.f) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("refreshContextState:");
            sb.append(c1446560ndb.LIZ);
            sb.append(':');
            sb.append(c1446560ndb.LIZIZ.getValue().name());
            ALogger.d("PreInitFragmentContext", StringBuilderCache.release(sb));
            if (c1446560ndb.LIZIZ.getValue() == PreInitState.WAITING) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("start do fetchAction for ");
                sb2.append(c1446560ndb.LIZ);
                ALogger.d("PreInitFragmentContext", StringBuilderCache.release(sb2));
                c1446560ndb.LIZJ.invoke(Boolean.FALSE);
            }
            if (c1446560ndb.LIZIZ.getValue() == PreInitState.COMPLETE && this.g != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("start do syncAction for ");
                sb3.append(c1446560ndb.LIZ);
                ALogger.d("PreInitFragmentContext", StringBuilderCache.release(sb3));
                c1446560ndb.LIZLLL.invoke();
            }
            if (c1446560ndb.LIZIZ.getValue() == PreInitState.ERROR) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("----state ERROR for ");
                sb4.append(c1446560ndb.LIZ);
                sb4.append("----");
                ALogger.e("PreInitFragmentContext", StringBuilderCache.release(sb4));
            }
            preInitStatePlus = preInitStatePlus.plus(c1446560ndb.LIZIZ.getValue());
        }
        dl1().setValue(preInitStatePlus);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("refreshContextState,now global state:");
        sb5.append(dl1().getValue().name());
        ALogger.d("PreInitFragmentContext", StringBuilderCache.release(sb5));
    }

    public PreInitFragmentContext() {
        IBroadcastInitService iBroadcastInitService;
        IAiService iAiService;
        IBroadcastPreviewLifecycleListener iBroadcastPreviewLifecycleListenerBroadcastPreviewLifecycleListener;
        if (C911510Zic.LIZ.getValue().getEnableBroadcastPreviewListener() && (iAiService = (IAiService) ServiceManager.getService(IAiService.class)) != null && (iBroadcastPreviewLifecycleListenerBroadcastPreviewLifecycleListener = iAiService.broadcastPreviewLifecycleListener()) != null) {
            iBroadcastPreviewLifecycleListenerBroadcastPreviewLifecycleListener.LIZLLL();
        }
        if (NewShellFragmentConfig.LIZ() && (iBroadcastInitService = (IBroadcastInitService) ServiceManager.getService(IBroadcastInitService.class)) != null) {
            iBroadcastInitService.start("PreInit");
        }
        this.f = new ArrayList();
        PreInitState preInitState = PreInitState.DISABLE;
        this.j = C1606420rnR.LIZ(this, preInitState, AFLambdaS390S0000000_32.get$arr$(332));
        this.k = C1606420rnR.LIZ(this, new RoomCreateInfo(), AFLambdaS390S0000000_32.get$arr$(332));
        this.l = C1606420rnR.LIZ(this, preInitState, AFLambdaS390S0000000_32.get$arr$(332));
        this.f5664m = C1606420rnR.LIZ(this, new PermissionResult(), AFLambdaS390S0000000_32.get$arr$(332));
        this.n = C1606420rnR.LIZ(this, preInitState, AFLambdaS390S0000000_32.get$arr$(332));
        this.o = C1606420rnR.LIZ(this, new PreCreateInfoResponse(), AFLambdaS390S0000000_32.get$arr$(332));
        this.p = MapsKt__MapsKt.mapOf(TuplesKt.to("roomCreateInfo", new C1446560ndb("roomCreateInfo", ll1(), new PreInitFragmentContext$preInitDataMap$1(this), AFLambdaS328S0000000_30.get$arr$(180))), TuplesKt.to("userPermission", new C1446560ndb("userPermission", nl1(), new PreInitFragmentContext$preInitDataMap$3(this), new ALambdaS861S0100000_30(this, 241))), TuplesKt.to("preRoomCreateInfo", new C1446560ndb("preRoomCreateInfo", kl1(), new PreInitFragmentContext$preInitDataMap$5(this), new ALambdaS861S0100000_30(this, 242))));
    }

    @Override // X.AbstractC1446550nda
    public final void al1(PreviewWidgetContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ALogger.d("PreInitFragmentContext", "bindWidgetContext");
        this.g = context;
        ql1();
    }

    @Override // X.AbstractC1446550nda
    public final void bl1(PreviewSourceParam previewSourceParam) {
        PreInitState value = kl1().getValue();
        if (value == PreInitState.DISABLE || value == PreInitState.ERROR) {
            gl1(previewSourceParam, true);
        }
    }

    public final void il1(boolean z) {
        if (TTLiveSDKContext.getHostService() != null && LiveClient.getIsRetrofitProviderSet() && LiveClient.get().getRetrofit() != null) {
            ALogger.d("PreInitFragmentContext", "start calling userPermission function");
            nl1().setValue(PreInitState.LOADING);
            Disposable disposableSubscribe = ((StartLiveApi) LiveBroadcastBaseClient.LIZ(StartLiveApi.class)).getUserPermissionWithId(((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().getSecUid(), "open").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS99S0110000_30(this, z, 6), 165), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 306), 165));
            if (disposableSubscribe != null) {
                Zk1(disposableSubscribe);
                return;
            }
            return;
        }
        ml1().setValue(new PermissionResult());
        nl1().setValue(PreInitState.ERROR);
        C639100OvJ.LIZ(1, "网络请求库初始化失败");
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_FETCH_PREVIEW_USER_PERMISSION, "preview", null, null);
        c944660aa5LIZJ.LJIILIIL(-999);
        c944660aa5LIZJ.LIZ().LIZ();
    }

    public final void ol1(String[] strArr) {
        if (strArr.length == 0) {
            strArr[0] = "roomCreateInfo";
        }
        for (String str : strArr) {
            C1446560ndb c1446560ndb = this.p.get(str);
            if (c1446560ndb != null) {
                this.f.add(c1446560ndb);
                Lazy lazy = NewStartLiveFragmentConfig.LIZ;
                if (new SSettingKey<Boolean>() { // from class: X.0Oo3
                    {
                        Boolean bool = Boolean.FALSE;
                    }
                }.getValue().booleanValue()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(c1446560ndb.LIZ);
                    sb.append("  ");
                    sb.append(c1446560ndb.LIZIZ.getValue().name());
                    ALogger.d("PreInitFragmentContext", StringBuilderCache.release(sb));
                    if (c1446560ndb.LIZIZ.getValue() == PreInitState.DISABLE) {
                        c1446560ndb.LIZIZ.setValue(PreInitState.WAITING);
                    }
                } else {
                    c1446560ndb.LIZIZ.setValue(PreInitState.WAITING);
                }
                Disposable disposableSubscribe = c1446560ndb.LIZIZ.onValueChanged().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS503S0200000_30(c1446560ndb, this, 36), 165));
                if (disposableSubscribe != null) {
                    Zk1(disposableSubscribe);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void hl1(boolean r13) {
        /*
            Method dump skipped, instructions count: 435
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.viewmodel.PreInitFragmentContext.hl1(boolean):void");
    }

    public static void pl1(long j, String str) {
        C2359291HGy.LIZLLL().sendLog("livesdk_live_take_entrance_create_info", MapsKt__MapsKt.mapOf(TuplesKt.to("event_page", str), TuplesKt.to("duration", String.valueOf(System.currentTimeMillis() - j))), new Object[0]);
    }

    public final void gl1(PreviewSourceParam previewSourceParam, boolean z) {
        Object first;
        Object second;
        boolean z2 = false;
        if (!C1441520nVT.LJIIIIZZ(false, false)) {
            return;
        }
        kl1().setValue(PreInitState.LOADING);
        if (StartPageAbConfig.LIZLLL()) {
            if (previewSourceParam == null) {
                previewSourceParam = this.i;
            }
            Pair pairLIZIZ = C1421070myU.LIZIZ(previewSourceParam);
            first = pairLIZIZ.getFirst();
            second = pairLIZIZ.getSecond();
        } else {
            first = "";
            second = "";
        }
        if (StartPageAbConfig.LIZLLL() && new SSettingKey<Boolean>() { // from class: X.0Ols
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            z2 = true;
        }
        if (z2) {
            Disposable disposableSubscribe = ((StartLiveApi) LiveBroadcastBaseClient.LIZ(StartLiveApi.class)).getPrePreviewRoomCreateInfoPb((String) first, (String) second).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS99S0110000_30(this, z, 4), 165), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 303), 165));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            Zk1(disposableSubscribe);
        } else {
            Disposable disposableSubscribe2 = ((StartLiveApi) LiveBroadcastBaseClient.LIZ(StartLiveApi.class)).getPrePreviewRoomCreateInfo((String) first, (String) second).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS99S0110000_30(this, z, 5), 165), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 304), 165));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
            Zk1(disposableSubscribe2);
        }
    }

    @Override // X.AbstractC1446550nda
    public final void el1(Function1 onSuccess, String type, Function0 onError) {
        Pair pair;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        int iHashCode = type.hashCode();
        if (iHashCode != -2090605819) {
            if (iHashCode != 236882938) {
                if (iHashCode == 2021755016 && type.equals("preRoomCreateInfo")) {
                    pair = new Pair(kl1(), jl1());
                } else {
                    return;
                }
            } else if (type.equals("userPermission")) {
                pair = new Pair(nl1(), ml1());
            } else {
                return;
            }
        } else if (type.equals("roomCreateInfo")) {
            pair = new Pair(ll1(), this.k.LIZ(this, s[1]));
        } else {
            return;
        }
        InterfaceC1162204Zt interfaceC1162204Zt = (InterfaceC1162204Zt) pair.getFirst();
        Disposable disposableSubscribe = interfaceC1162204Zt.onValueChanged().startWith((Observable) interfaceC1162204Zt.getValue()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS253S0300000_30(onSuccess, (Function1<Object, Unit>) pair.getSecond(), (InterfaceC1162204Zt<? extends Object>) onError, (Function0<Unit>) 7), 165));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        Zk1(disposableSubscribe);
    }
}
