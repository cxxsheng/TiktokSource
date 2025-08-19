package com.bytedance.android.live.revenue.platform.network.dynamic;

import X.C07VH;
import X.C0AA8;
import X.C0C3B;
import X.C1633160sUZ;
import X.C1643140skf;
import X.C21093317Zo;
import X.C315230CHe;
import X.C658270Pl8;
import X.C670730QCm;
import X.C926190a6I;
import X.InterfaceC1430390nDW;
import X.InterfaceC1530005s7;
import X.InterfaceC1610706Cg;
import X.InterfaceC1628400sMt;
import X.InterfaceC1633170sUa;
import X.InterfaceC1633180sUb;
import Y.AActionS592S0100000_32;
import Y.AActionS73S1200000_32;
import Y.AActionS80S0400000_32;
import Y.AConsumerS119S0100000_32;
import Y.AFunctionS464S0100000_32;
import Y.AObjectS125S0000000_32;
import Y.AObjectS178S0300000_32;
import Y.AObjectS323S0100000_32;
import Y.AObjectS511S0100000_32;
import Y.AObjectS63S1100000_32;
import com.bytedance.android.live.base.annotation.SkipLivePBCheck;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.message.ILiveMessage;
import com.bytedance.android.live.base.model.message.ILiveMessageDelegate;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.android.live.revenue.platform.network.api.IDynamicHostNetworkService;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.platform.aio.context.AioCallContext;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.HeaderMap;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonParser;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage;
import com.ss.ugc.live.sdk.message.wrsc.OnRoomDataSyncListener;
import com.ss.ugc.live.sdk.message.wrsc.data.RoomDataSync;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.processors.PublishProcessor;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import io.reactivex.subjects.PublishSubject;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes27.dex */
public final class DynamicHostNetworkServiceImpl implements IDynamicHostNetworkService, InterfaceC1610706Cg, C07VH {
    public final InterfaceC1430390nDW a;
    public final Lazy b;
    public final C315230CHe c;

    public interface NetworkApi {
        @SkipLivePBCheck
        @GET
        Single<SsResponse<TypedInput>> get(@Url String str, @QueryMap Map<String, String> map, @HeaderMap Map<String, String> map2);

        @FormUrlEncoded
        @POST
        @SkipLivePBCheck
        Single<SsResponse<TypedInput>> postForm(@Url String str, @QueryMap Map<String, String> map, @HeaderMap Map<String, String> map2, @FieldMap Map<String, String> map3);

        @POST
        @SkipLivePBCheck
        Single<SsResponse<TypedInput>> postJson(@Url String str, @QueryMap Map<String, String> map, @HeaderMap Map<String, String> map2, @Body JsonElement jsonElement);
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public DynamicHostNetworkServiceImpl(InterfaceC1430390nDW hostNetworkService) {
        Intrinsics.checkNotNullParameter(hostNetworkService, "hostNetworkService");
        this.a = hostNetworkService;
        this.b = LazyKt__LazyJVMKt.lazy(new AObjectS511S0100000_32(this, 8));
        this.c = C0C3B.LIZ.getValue();
    }

    /* JADX WARN: Type inference failed for: r11v0, types: [X.0QCm, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v6, types: [X.0s6J, java.lang.Object] */
    @Override // com.bytedance.android.live.revenue.platform.network.api.IDynamicHostNetworkService
    public final Observable<C1633160sUZ> registerMessage(AioCallContext aioCallContext, final String method, Boolean bool, final String str) {
        Disposable disposableLIZ;
        Intrinsics.checkNotNullParameter(aioCallContext, "aioCallContext");
        Intrinsics.checkNotNullParameter(method, "method");
        ((InterfaceC1633170sUa) C658270Pl8.LIZ(InterfaceC1633170sUa.class)).wi(method);
        InterfaceC1530005s7 interfaceC1530005s7 = (InterfaceC1530005s7) aioCallContext.get(C21093317Zo.LIZ.LIZIZ());
        BehaviorSubject behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        final AObjectS323S0100000_32 aObjectS323S0100000_32 = new AObjectS323S0100000_32(behaviorSubjectCreate, 36);
        if (interfaceC1530005s7 != null) {
            ScopeManager.LIZ.getClass();
            InterfaceC1628400sMt interfaceC1628400sMt = (InterfaceC1628400sMt) ((C07VH) ScopeManager.LJFF(interfaceC1530005s7, InterfaceC1628400sMt.class));
            if (interfaceC1628400sMt != null) {
                if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                    if (StringsKt__StringsJVMKt.endsWith$default(method, "SyncData", false, 2, null)) {
                        CompositeDisposable compositeDisposable = new CompositeDisposable();
                        final PublishProcessor publishProcessor = new PublishProcessor();
                        DisposableKt.bind(publishProcessor.LJJI().LJIJI(new AFunctionS464S0100000_32((Object) new AObjectS125S0000000_32(8), 60)).LJIILL(new AFunctionS464S0100000_32((Object) new AObjectS323S0100000_32(this, 37), 61)).LJJIJ(new AConsumerS119S0100000_32((Object) new AObjectS323S0100000_32(aObjectS323S0100000_32, 38), 447)), compositeDisposable);
                        final PublishSubject publishSubjectCreate = PublishSubject.create();
                        DisposableKt.bind(publishSubjectCreate.subscribe(new AConsumerS119S0100000_32((Object) new AObjectS323S0100000_32(aObjectS323S0100000_32, 39), 448)), compositeDisposable);
                        C926190a6I c926190a6I = new C926190a6I(method);
                        ?? r11 = new OnRoomDataSyncListener() { // from class: X.0QCm
                            @Override // com.ss.ugc.live.sdk.message.wrsc.OnRoomDataSyncListener
                            public final void onClear() {
                            }

                            @Override // com.ss.ugc.live.sdk.message.wrsc.OnRoomDataSyncListener
                            public final void onRoomDataSync(RoomDataSync roomDataSync) {
                                Intrinsics.checkNotNullParameter(roomDataSync, "roomDataSync");
                                if (this.LIZ.c.LIZLLL() && this.LIZ.c.LJ().contains(roomDataSync.getKey())) {
                                    publishProcessor.onNext(roomDataSync);
                                } else {
                                    publishSubjectCreate.onNext(roomDataSync);
                                }
                            }
                        };
                        interfaceC1628400sMt.VS(new AObjectS178S0300000_32(c926190a6I, (C670730QCm) r11, aObjectS323S0100000_32, 0));
                        disposableLIZ = Disposables.LIZ(new AActionS80S0400000_32(interfaceC1628400sMt, compositeDisposable, c926190a6I, r11, 1));
                        Intrinsics.checkNotNullExpressionValue(disposableLIZ, "fromAction(...)");
                    } else {
                        final ?? r2 = new OnMessageListener() { // from class: X.0s6J
                            @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
                            public final void onMessage(IMessage iMessage) {
                                String str2 = str;
                                Function1 function1 = aObjectS323S0100000_32;
                                if (LoaderUtil.INSTANCE.isNotNullOrEmpty(str2)) {
                                    if ((iMessage instanceof IWRDSSupportMessage) && Intrinsics.areEqual(((IWRDSSupportMessage) iMessage).getWRDSSubKey(), str2) && iMessage != null) {
                                        function1.invoke(iMessage);
                                        return;
                                    }
                                    return;
                                }
                                if (iMessage == null) {
                                    return;
                                }
                                function1.invoke(iMessage);
                            }
                        };
                        interfaceC1628400sMt.EH(new Function1() { // from class: X.0sMY
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                String str2 = method;
                                OnMessageListener onMessageListener = r2;
                                String str3 = str;
                                InterfaceC1628180sMX it = (InterfaceC1628180sMX) obj;
                                Intrinsics.checkNotNullParameter(it, "it");
                                it.addWRDSMessageListener(str2, onMessageListener, str3);
                                return Unit.INSTANCE;
                            }
                        });
                        disposableLIZ = Disposables.LIZ(new AActionS73S1200000_32(interfaceC1628400sMt, r2, method, 1));
                        Intrinsics.checkNotNullExpressionValue(disposableLIZ, "fromAction(...)");
                    }
                } else {
                    OnMessageListener onMessageListener = new OnMessageListener() { // from class: X.0sMd
                        @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
                        public final void onMessage(IMessage iMessage) {
                            Function1 function1 = aObjectS323S0100000_32;
                            if (iMessage != null) {
                                function1.invoke(iMessage);
                            }
                        }
                    };
                    interfaceC1628400sMt.EH(new AObjectS63S1100000_32(method, onMessageListener, 2));
                    disposableLIZ = Disposables.LIZ(new AActionS73S1200000_32(interfaceC1628400sMt, onMessageListener, method, 2));
                    Intrinsics.checkNotNullExpressionValue(disposableLIZ, "fromAction(...)");
                }
                Observable<R> map = behaviorSubjectCreate.map(new Function() { // from class: X.0rhw
                    @Override // io.reactivex.functions.Function
                    public final Object apply(Object msg) {
                        byte[] bArrM1038getRawValue;
                        String str2 = method;
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        C1633160sUZ c1633160sUZ = new C1633160sUZ();
                        if (msg instanceof ILiveMessage) {
                            bArrM1038getRawValue = ((ILiveMessageDelegate) msg).getRawPayload();
                        } else if (msg instanceof IBaseLiveMessage) {
                            bArrM1038getRawValue = ((IBaseLiveMessage) msg).getRawPayload();
                        } else if (msg instanceof RoomDataSync) {
                            bArrM1038getRawValue = ((RoomDataSync) msg).m1038getRawValue();
                        } else {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("unsupported msg: ");
                            sb.append(msg);
                            sb.append(", ");
                            sb.append(str2);
                            String strRelease = StringBuilderCache.release(sb);
                            strRelease.toString();
                            throw new IllegalStateException(strRelease);
                        }
                        c1633160sUZ.LIZIZ(bArrM1038getRawValue);
                        return c1633160sUZ;
                    }
                });
                final AObjectS125S0000000_32 aObjectS125S0000000_32 = new AObjectS125S0000000_32(11);
                Observable<C1633160sUZ> observableDoAfterTerminate = map.filter(new Predicate() { // from class: X.0sUY
                    @Override // io.reactivex.functions.Predicate
                    public final boolean test(Object p0) {
                        Function1 function1 = aObjectS125S0000000_32;
                        Intrinsics.checkNotNullParameter(p0, "p0");
                        return ((Boolean) function1.invoke(p0)).booleanValue();
                    }
                }).doAfterTerminate(new AActionS592S0100000_32(disposableLIZ, 47));
                Intrinsics.checkNotNullExpressionValue(observableDoAfterTerminate, "doAfterTerminate(...)");
                return observableDoAfterTerminate;
            }
        }
        Observable<C1633160sUZ> observableError = Observable.error(new IllegalStateException("IMessageManagerUsable not found"));
        Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
        return observableError;
    }

    @Override // com.bytedance.android.live.revenue.platform.network.api.IDynamicHostNetworkService
    public final Single<C1643140skf> requestHttp(String path, String method, Map<String, String> map, Map<String, String> map2, int i, InterfaceC1633180sUb interfaceC1633180sUb, C0AA8 c0aa8) {
        JsonElement jsonElement;
        Single<SsResponse<TypedInput>> singlePostJson;
        String content;
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(method, "method");
        if (map == null) {
            map = MapsKt__MapsKt.emptyMap();
        }
        if (map2 == null) {
            map2 = MapsKt__MapsKt.emptyMap();
        }
        if (i == IDynamicHostNetworkService.ContentType.PROTOBUF.ordinal()) {
            map2 = MapsKt__MapsKt.toMutableMap(map2);
            map2.put("response-format", "protobuf");
        }
        String lowerCase = method.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (Intrinsics.areEqual(lowerCase, FetchV3Method.METHOD_GET)) {
            singlePostJson = ((NetworkApi) this.b.getValue()).get(path, map, map2);
        } else if (Intrinsics.areEqual(lowerCase, "post")) {
            if (c0aa8 != null) {
                singlePostJson = ((NetworkApi) this.b.getValue()).postForm(path, map, map2, c0aa8.getContent());
            } else {
                NetworkApi networkApi = (NetworkApi) this.b.getValue();
                if (interfaceC1633180sUb == null || (content = interfaceC1633180sUb.getContent()) == null || (jsonElement = GsonProtectorUtils.parse(new JsonParser(), content)) == null) {
                    jsonElement = JsonNull.INSTANCE;
                }
                Intrinsics.checkNotNull(jsonElement);
                singlePostJson = networkApi.postJson(path, map, map2, jsonElement);
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unsupported http method: ");
            sb.append(method);
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalStateException(strRelease);
        }
        Single<C1643140skf> singleOnErrorResumeNext = singlePostJson.subscribeOn(Schedulers.io()).map(new AFunctionS464S0100000_32((Object) new AObjectS125S0000000_32(9), 58)).onErrorResumeNext(new AFunctionS464S0100000_32((Object) new AObjectS125S0000000_32(10), 59));
        Intrinsics.checkNotNullExpressionValue(singleOnErrorResumeNext, "onErrorResumeNext(...)");
        return singleOnErrorResumeNext;
    }
}
