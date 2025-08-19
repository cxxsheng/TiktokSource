package com.bytedance.android.live.browser.service;

import X.C1421750mza;
import X.C1425580n5l;
import X.C1426760n7f;
import X.C1452930nns;
import X.C1748406mF;
import X.C1873907Fm;
import X.C20675715oe;
import X.C313670CBe;
import X.C634960Ood;
import X.C902440ZLr;
import X.InterfaceC1426560n7L;
import X.InterfaceC1426920n7v;
import X.InterfaceC1429040nBL;
import X.InterfaceC1481650oYC;
import X.InterfaceC1481660oYD;
import X.InterfaceC1539260q37;
import X.InterfaceC1539430q3O;
import X.InterfaceC1591810rPs;
import X.InterfaceC406220FpZ;
import X.InterfaceC439020H3h;
import Y.AConsumerS117S0100000_30;
import android.app.Activity;
import android.util.Pair;
import android.view.View;
import android.webkit.WebView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.annie.api.bridge.FragmentStateFulProvider;
import com.bytedance.android.annie.api.bridge.RegisterPolicy;
import com.bytedance.android.annie.api.bridge.ShareInfo;
import com.bytedance.android.annie.api.container.HybridFragment;
import com.bytedance.android.annie.bridge.JSBridgeManager;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.browser.UtilsKt;
import com.bytedance.android.live.browser.jsbridge.base.IResultCode;
import com.bytedance.android.live.browser.jsbridge.base.IResultModel;
import com.bytedance.android.live.browser.jsbridge.base.ResultCodeEnumSerializer;
import com.bytedance.android.live.room.api.share.ILiveMiddlewareShareService;
import com.bytedance.android.live.room.api.share.model.LiveShareType;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.jsb.ExternalJsBridgeMethodInjector;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.IDataConverter;
import com.bytedance.ies.web.jsbridge2.JsBridge2;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.operators.flowable.FlowableOnBackpressureLatest;
import io.reactivex.subjects.PublishSubject;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.ALambdaS959S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;

/* loaded from: classes25.dex */
public final class AnnieAbilityProviderImpl extends C1426760n7f {
    public final InterfaceC1426560n7L LIZ;
    public final InterfaceC1481660oYD LIZIZ;
    public final InterfaceC1481650oYC LIZJ;
    public final Lazy LIZLLL;

    @Override // X.C1426760n7f, X.InterfaceC1426770n7g
    public final IDataConverter LJJLIIIJJIZ() {
        return new IDataConverter() { // from class: X.0n9g
            @Override // com.bytedance.ies.web.jsbridge2.IDataConverter
            public final <T> String toRawData(T value) {
                String json;
                Intrinsics.checkNotNullParameter(value, "value");
                Class<?> cls = value.getClass();
                if (!Intrinsics.areEqual(cls, JsonObject.class) && !Intrinsics.areEqual(cls, JsonArray.class)) {
                    if (Intrinsics.areEqual(cls, String.class)) {
                        return value.toString();
                    }
                    if (value instanceof IResultModel) {
                        if (new SSettingKey<Boolean>() { // from class: X.0Oke
                            {
                                Boolean bool = Boolean.TRUE;
                            }
                        }.getValue().booleanValue()) {
                            json = GsonProtectorUtils.toJson((Gson) this.LIZ.LIZLLL.getValue(), value);
                        } else {
                            GsonBuilder gsonBuilder = C0E5W.LIZ;
                            gsonBuilder.registerTypeHierarchyAdapter(IResultCode.class, new ResultCodeEnumSerializer());
                            json = GsonProtectorUtils.toJson(gsonBuilder.create(), value);
                        }
                    } else {
                        json = GsonProtectorUtils.toJson(GsonHelper.get(), value);
                    }
                    Intrinsics.checkNotNull(json);
                    return json;
                }
                return value.toString();
            }

            @Override // com.bytedance.ies.web.jsbridge2.IDataConverter
            public final <T> T fromRawData(String data, Type type) {
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(type, "type");
                T t2 = (T) GsonProtectorUtils.fromJson(GsonHelper.get(), data, type);
                Intrinsics.checkNotNullExpressionValue(t2, "fromJson(...)");
                return t2;
            }
        };
    }

    @Override // X.C1426760n7f, X.InterfaceC1426770n7g
    public final BaseStatefulMethod.Provider LJIJ(final View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return new BaseStatefulMethod.Provider() { // from class: X.0n7t
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return this.a.LIZ.provideClipMethod(view);
            }
        };
    }

    @Override // X.C1426760n7f, X.InterfaceC1426770n7g
    @Deprecated(message = "see more in LiveHybridMethodManager")
    public final Map<String, FragmentStateFulProvider<? extends BaseStatefulMethod<?, ?>>> provideStateFulFragmentMethods(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return this.LIZ.provideStateFulFragmentMethods(fragment);
    }

    @Override // X.C1426760n7f, X.InterfaceC1426770n7g
    public final void LJJLIIIJJI(JsBridge2 jsBridge2) {
        Intrinsics.checkNotNullParameter(jsBridge2, "jsBridge2");
        if (C1425580n5l.LIZ.getValue().booleanValue() && jsBridge2.LIZIZ != null) {
            InterfaceC1429040nBL interfaceC1429040nBL = (InterfaceC1429040nBL) ServiceManager.LJIIJ(InterfaceC1429040nBL.class);
            WebView webView = jsBridge2.LIZIZ;
            Intrinsics.checkNotNull(webView);
            JsBridge2 jsBridge22 = (JsBridge2) interfaceC1429040nBL.LJJIJIIJI(webView.getContext(), jsBridge2);
            if (jsBridge22 != null) {
                jsBridge2.LIZLLL(jsBridge22);
            }
        }
    }

    @Override // X.C1426760n7f, X.InterfaceC1426770n7g
    @Deprecated(message = "see more in LiveHybridMethodManager")
    public final Map LJJIII(RegisterPolicy registerPolicy) {
        Intrinsics.checkNotNullParameter(registerPolicy, "registerPolicy");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ExternalJsBridgeMethodInjector.LIZ.getClass();
        Iterator it = ((CopyOnWriteArrayList) ExternalJsBridgeMethodInjector.LJ).iterator();
        while (it.hasNext()) {
            for (Map.Entry entry : ((Map) ((Function0) it.next()).invoke()).entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    @Override // X.C1426760n7f, X.InterfaceC1426770n7g
    public final List<Disposable> LJLJJI(Function2<? super String, Object, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        FlowableOnBackpressureLatest flowableOnBackpressureLatestLJJI = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().currentUserStateChange().LJJI();
        final AFLambdaS388S0000000_30 aFLambdaS388S0000000_30 = AFLambdaS388S0000000_30.get$arr$(176);
        return CollectionsKt__CollectionsKt.mutableListOf(flowableOnBackpressureLatestLJJI.LJIILJJIL(new Predicate(aFLambdaS388S0000000_30) { // from class: X.0n7u
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS388S0000000_30, "function");
                this.a = aFLambdaS388S0000000_30;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS886S0100000_2(action, (Function2<? super String, Object, Unit>) 31), 349), new AConsumerS117S0100000_30((Function1) AFLambdaS383S0000000_25.get$arr$(77), 349)), ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().followStateChanged().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS887S0100000_3(action, (Function2<? super String, Object, Unit>) 43), 349), new AConsumerS117S0100000_30((Function1) AFLambdaS383S0000000_25.get$arr$(78), 349)));
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, io.reactivex.subjects.PublishSubject, java.lang.Object] */
    @Override // X.C1426760n7f, X.InterfaceC1426770n7g
    @Deprecated(message = "see more in LiveHybridMethodManager")
    public final InterfaceC1539260q37 LJJIJ(final FragmentActivity context, final Fragment fragment) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? Create = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(Create, "create(...)");
        objectRef.element = Create;
        return new InterfaceC1539260q37() { // from class: X.0n7w
            @Override // X.InterfaceC1539260q37
            public final BaseStatefulMethod.Provider provide() {
                return this.LIZ.LIZIZ.LJIIIIZZ(context, objectRef.element, fragment);
            }

            @Override // X.InterfaceC1539260q37
            public final void onRequestPermissionsResult(int i, String[] permissions, int[] grantResults) {
                Intrinsics.checkNotNullParameter(permissions, "permissions");
                Intrinsics.checkNotNullParameter(grantResults, "grantResults");
                objectRef.element.onNext(Pair.create(Integer.valueOf(i), grantResults));
            }
        };
    }

    @Override // X.C1426760n7f, X.InterfaceC1426770n7g
    public final InterfaceC406220FpZ LJJJIL(final JSBridgeManager jsBridgeManager, String url) {
        Intrinsics.checkNotNullParameter(jsBridgeManager, "jsBridgeManager");
        Intrinsics.checkNotNullParameter(url, "url");
        final InterfaceC1426920n7v interfaceC1426920n7vLIZ = this.LIZ.LIZ(url, jsBridgeManager);
        return new InterfaceC406220FpZ() { // from class: com.bytedance.android.live.browser.service.AnnieAbilityProviderImpl$createStatusDataProvider$1
            @Override // X.InterfaceC406220FpZ
            public final void release() {
                interfaceC1426920n7vLIZ.release();
            }

            @Override // X.InterfaceC406220FpZ
            public final Map<String, Object> LIZ() {
                return UtilsKt.LIZLLL(interfaceC1426920n7vLIZ.LIZ());
            }

            @Override // X.InterfaceC406220FpZ
            public final void LIZIZ(String url2, JSONArray jSONArray, Function1<? super String, Unit> stateSubscriber) {
                Intrinsics.checkNotNullParameter(url2, "url");
                Intrinsics.checkNotNullParameter(stateSubscriber, "stateSubscriber");
                interfaceC1426920n7vLIZ.LIZIZ(url2, jSONArray, new ALambdaS959S0100000_22(jsBridgeManager, 8), stateSubscriber);
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, X.0lHT] */
    @Override // X.C1426760n7f, X.InterfaceC1426770n7g
    public final InterfaceC1539430q3O LJJLL(IContainer container, final FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(container, "container");
        if (C634960Ood.LIZ.getValue().booleanValue()) {
            return null;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new InterfaceC439020H3h() { // from class: X.0lHT
            @Override // X.InterfaceC439020H3h
            public final void onChange(String filePath) {
                Intrinsics.checkNotNullParameter(filePath, "filePath");
                EventCenter.enqueueEvent(new Event("H5_screenShot", System.currentTimeMillis(), null));
            }
        };
        return new InterfaceC1539430q3O() { // from class: X.0HNd
            @Override // X.InterfaceC1539430q3O
            public final void LIZ(boolean z) {
                Activity activity = fragmentActivity;
                if (activity != null) {
                    Ref.ObjectRef<InterfaceC439020H3h> objectRef2 = objectRef;
                    if (z) {
                        C0HDV.LIZIZ.put(activity, objectRef2.element);
                        C0HDV.LIZJ(activity);
                    } else {
                        C0HDV.LIZIZ.put(activity, null);
                        C0HDV.LIZLLL(activity);
                    }
                }
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [T, X.0lHS] */
    @Override // X.C1426760n7f, X.InterfaceC1426770n7g
    public final InterfaceC1539430q3O LLIIJLIL(final FragmentActivity fragmentActivity, HybridFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (C634960Ood.LIZ.getValue().booleanValue()) {
            return null;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new InterfaceC439020H3h() { // from class: X.0lHS
            @Override // X.InterfaceC439020H3h
            public final void onChange(String filePath) {
                Intrinsics.checkNotNullParameter(filePath, "filePath");
                EventCenter.enqueueEvent(new Event("H5_screenShot", System.currentTimeMillis(), null));
            }
        };
        return new InterfaceC1539430q3O() { // from class: X.0HNc
            @Override // X.InterfaceC1539430q3O
            public final void LIZ(boolean z) {
                Activity activity = fragmentActivity;
                if (activity != null) {
                    Ref.ObjectRef<InterfaceC439020H3h> objectRef2 = objectRef;
                    if (z) {
                        C0HDV.LIZIZ.put(activity, objectRef2.element);
                        C0HDV.LIZJ(activity);
                    } else {
                        C0HDV.LIZIZ.put(activity, null);
                        C0HDV.LIZLLL(activity);
                    }
                }
            }
        };
    }

    @Override // X.C1426760n7f, X.InterfaceC1426770n7g
    public final void LJJJJIZL(ShareInfo shareInfo, FragmentActivity activity) {
        Boolean value;
        Intrinsics.checkNotNullParameter(shareInfo, "shareInfo");
        Intrinsics.checkNotNullParameter(activity, "activity");
        IRoom iRoomLIZ = C902440ZLr.LIZ();
        C20675715oe c20675715oeBuilder = ShareParams.builder();
        c20675715oeBuilder.LJIILJJIL = shareInfo.getUrl();
        c20675715oeBuilder.LJIIZILJ = shareInfo.getDescription();
        c20675715oeBuilder.LJIJ = shareInfo.getImage();
        if (iRoomLIZ != null && iRoomLIZ.getStreamType() == LiveMode.MEDIA) {
            value = C1748406mF.LIZ.getValue();
        } else {
            value = Boolean.TRUE;
        }
        Intrinsics.checkNotNull(value);
        c20675715oeBuilder.LJJIJIL = value.booleanValue();
        if (iRoomLIZ != null) {
            InterfaceC1591810rPs interfaceC1591810rPsLJI = C313670CBe.LJI(Long.valueOf(iRoomLIZ.getRoomId()), null);
            Intrinsics.checkNotNull(c20675715oeBuilder);
            C1452930nns.LIZ(interfaceC1591810rPsLJI, c20675715oeBuilder);
        }
        ILiveMiddlewareShareService iLiveMiddlewareShareService = (ILiveMiddlewareShareService) ServiceManager.LJIIJ(ILiveMiddlewareShareService.class);
        C1873907Fm c1873907Fm = new C1873907Fm(null);
        c1873907Fm.LIZLLL = c20675715oeBuilder.LIZ();
        c1873907Fm.LIZIZ = activity;
        iLiveMiddlewareShareService.share(c1873907Fm.LIZ(), "AnnieNGInitHelper", LiveShareType.SHARE_DIALOG, null);
    }

    @Override // X.C1426760n7f, X.InterfaceC1426770n7g
    public final Map<String, BaseStatefulMethod.Provider> provideDefaultStatefulMethods(JsBridge2 jsBridge2, RegisterPolicy registerPolicy) {
        Intrinsics.checkNotNullParameter(registerPolicy, "registerPolicy");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(this.LIZ.provideDefaultStatefulMethods(jsBridge2, RegisterPolicy.DEFAULT));
        ExternalJsBridgeMethodInjector.LIZ.getClass();
        Iterator<Function0<Map<String, BaseStatefulMethod.Provider>>> it = ExternalJsBridgeMethodInjector.LIZJ.iterator();
        while (it.hasNext()) {
            for (Map.Entry<String, BaseStatefulMethod.Provider> entry : it.next().invoke().entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        C1421750mza.a.provideStatefulMethods(linkedHashMap);
        return linkedHashMap;
    }

    @Override // X.C1426760n7f, X.InterfaceC1426770n7g
    @Deprecated(message = "see more in LiveHybridMethodManager")
    public final Map<String, BaseStatelessMethod<?, ?>> provideDefaultStatelessMethods(JsBridge2 jsBridge2, RegisterPolicy registerPolicy) {
        Intrinsics.checkNotNullParameter(registerPolicy, "registerPolicy");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(this.LIZ.provideDefaultStatelessMethods(jsBridge2, registerPolicy));
        ExternalJsBridgeMethodInjector.LIZ.getClass();
        Iterator<Function0<Map<String, BaseStatelessMethod<?, ?>>>> it = ExternalJsBridgeMethodInjector.LIZIZ.iterator();
        while (it.hasNext()) {
            for (Map.Entry<String, BaseStatelessMethod<?, ?>> entry : it.next().invoke().entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    public AnnieAbilityProviderImpl(InterfaceC1481660oYD h5Service, InterfaceC1426560n7L jsBridgeService, InterfaceC1481650oYC interfaceC1481650oYC) {
        Intrinsics.checkNotNullParameter(jsBridgeService, "jsBridgeService");
        Intrinsics.checkNotNullParameter(h5Service, "h5Service");
        this.LIZ = jsBridgeService;
        this.LIZIZ = h5Service;
        this.LIZJ = interfaceC1481650oYC;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(262));
    }
}
