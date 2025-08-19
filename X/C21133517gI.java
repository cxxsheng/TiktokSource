package X;

import Y.AActionS80S0400000_32;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS506S0100000_27;
import Y.AObjectS521S0100000_43;
import android.view.View;
import com.bytedance.android.live.revenue.core.scope.RevenueInstanceScope;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.platform.aio.Severity;
import com.bytedance.platform.aio.channel.AbstractChannelClient;
import com.bytedance.platform.aio.channel.RpcException;
import com.bytedance.platform.aio.channel.js.JsBridgeChannelClient;
import com.bytedance.platform.aio.channel.js.model.BytesContentType;
import com.bytedance.platform.aio.context.AioCallContext;
import com.bytedance.revenue.platform.api.core.rx.Disposables;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.CharsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.17gI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21133517gI implements InterfaceC21124217en {
    public final InterfaceC21135617gd a;
    public final AioCallContext b;
    public final Function0<Pair<View, String>> c;
    public final Lazy d;
    public C21132317g6<Object, Object> e;
    public final C21132517g8 f;
    public final C21134817gV g;
    public final C21134817gV h;

    @Override // X.InterfaceC21124217en
    public final boolean LIZ(String interfaceId) {
        Intrinsics.checkNotNullParameter(interfaceId, "interfaceId");
        return false;
    }

    public final JsBridgeChannelClient LIZLLL() {
        return (JsBridgeChannelClient) this.d.getValue();
    }

    @Override // X.InterfaceC21124217en
    public final void LIZJ(final C21123917ek serviceHub) {
        Intrinsics.checkNotNullParameter(serviceHub, "serviceHub");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoad");
        sb.append(serviceHub);
        sb.append(", current url is: ");
        sb.append(this.c.invoke().getSecond());
        C21223317um.LIZLLL("RevenueJsDriver", StringBuilderCache.release(sb));
        JsBridgeChannelClient jsBridgeChannelClientLIZLLL = LIZLLL();
        jsBridgeChannelClientLIZLLL.getClass();
        C21133117gE c21133117gE = jsBridgeChannelClientLIZLLL.LIZ;
        c21133117gE.getClass();
        c21133117gE.LIZ.add("RevenueNativeJsDriver");
        C21132317g6<Object, Object> c21132317g6 = new C21132317g6<>(serviceHub, this.f, this.b, this.c);
        this.e = c21132317g6;
        jsBridgeChannelClientLIZLLL.LJ = c21132317g6;
        jsBridgeChannelClientLIZLLL.LJFF = new InterfaceC21136017gh() { // from class: X.17gH
            @Override // X.InterfaceC21136017gh
            public final void onRegister(String interfaceId) {
                Intrinsics.checkNotNullParameter(interfaceId, "interfaceId");
                serviceHub.LIZ(interfaceId, this);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onRegister");
                sb2.append(interfaceId);
                C21223317um.LIZLLL("RevenueJsDriver", StringBuilderCache.release(sb2));
            }
        };
    }

    @Override // X.InterfaceC21124217en
    public final void LJII(C21123917ek serviceHub) {
        Intrinsics.checkNotNullParameter(serviceHub, "serviceHub");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUnload");
        sb.append(serviceHub);
        sb.append(", current url is: ");
        sb.append(this.c.invoke().getSecond());
        C21223317um.LIZLLL("RevenueJsDriver", StringBuilderCache.release(sb));
        C21132317g6<Object, Object> c21132317g6 = this.e;
        if (c21132317g6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("handler");
            c21132317g6 = null;
        }
        c21132317g6.LJ.clear();
        JsBridgeChannelClient jsBridgeChannelClientLIZLLL = LIZLLL();
        jsBridgeChannelClientLIZLLL.LJI.LIZJ("rpcChannelMessage", jsBridgeChannelClientLIZLLL.LJII);
        jsBridgeChannelClientLIZLLL.LJI.LIZJ("rpcChannelMessageV2", jsBridgeChannelClientLIZLLL.LJIIIIZZ);
    }

    public C21133517gI(InterfaceC21135617gd jsBridge, C1634510sWk aioCallContext, AObjectS506S0100000_27 getMonitorParams) {
        Intrinsics.checkNotNullParameter(jsBridge, "jsBridge");
        Intrinsics.checkNotNullParameter(aioCallContext, "aioCallContext");
        Intrinsics.checkNotNullParameter(getMonitorParams, "getMonitorParams");
        this.a = jsBridge;
        this.b = aioCallContext;
        this.c = getMonitorParams;
        this.d = LazyKt__LazyJVMKt.lazy(new AObjectS521S0100000_43(this, 242));
        this.f = new C21132517g8();
        this.g = LIZLLL().LJII;
        this.h = LIZLLL().LJIIIIZZ;
    }

    @Override // X.InterfaceC21124217en
    public final C21124017el LIZIZ(final Object arguments, final String interfaceId, final String methodId) {
        Intrinsics.checkNotNullParameter(interfaceId, "interfaceId");
        Intrinsics.checkNotNullParameter(methodId, "methodId");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        System.currentTimeMillis();
        JsBridgeChannelClient jsBridgeChannelClientLIZLLL = LIZLLL();
        BytesContentType contentType = BytesContentType.PROTOBUF;
        jsBridgeChannelClientLIZLLL.getClass();
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        StringBuilder sb = StringBuilderCache.get();
        int iHashCode = jsBridgeChannelClientLIZLLL.hashCode();
        CharsKt.checkRadix(16);
        String string = Integer.toString(iHashCode, 16);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        sb.append(string);
        sb.append('.');
        int i = jsBridgeChannelClientLIZLLL.LIZLLL;
        jsBridgeChannelClientLIZLLL.LIZLLL = i + 1;
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        final AbstractChannelClient<Object, Object>.a aVarLIZIZ = jsBridgeChannelClientLIZLLL.LIZIZ(strRelease);
        jsBridgeChannelClientLIZLLL.LIZJ.put(strRelease, aVarLIZIZ);
        String str = jsBridgeChannelClientLIZLLL.LIZIZ;
        InterfaceC790310Usc.LIZ.getClass();
        InterfaceC790310Usc interfaceC790310Usc = C790290Usa.LIZIZ;
        Severity severity = Severity.DEBUG;
        if (interfaceC790310Usc.LIZIZ(severity, str)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("connect: interfaceId = ");
            sb2.append(interfaceId);
            sb2.append(", methodId = ");
            sb2.append(methodId);
            sb2.append(", channel = ");
            sb2.append(aVarLIZIZ);
            interfaceC790310Usc.LIZ(severity, str, StringBuilderCache.release(sb2));
        }
        jsBridgeChannelClientLIZLLL.LJ(interfaceId, methodId, strRelease);
        if (!aVarLIZIZ.LJFF) {
            ((ArrayList) aVarLIZIZ.LJIIIZ).add(new C21134317gQ(aVarLIZIZ.LIZIZ, interfaceId, methodId, contentType));
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(interfaceId);
        sb3.append('.');
        sb3.append(methodId);
        String tag = StringBuilderCache.release(sb3);
        Intrinsics.checkNotNullParameter(tag, "tag");
        C21133117gE c21133117gE = aVarLIZIZ.LIZ;
        c21133117gE.getClass();
        c21133117gE.LIZ.add(tag);
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Pair<View, String> pairInvoke = this.c.invoke();
        final View first = pairInvoke.getFirst();
        final String second = pairInvoke.getSecond();
        aVarLIZIZ.LJIIIIZZ = new InterfaceC21135717ge() { // from class: X.17g5
            @Override // X.InterfaceC21135717ge
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC21135717ge
            public final void LIZ(boolean z) {
                if (!z && !booleanRef.element) {
                    final View view = first;
                    final String str2 = second;
                    final String channelId = aVarLIZIZ.getChannelId();
                    final String interfaceId2 = interfaceId;
                    final String methodId2 = methodId;
                    final long jCurrentTimeMillis = System.currentTimeMillis() - ((C21130017fj) arguments).LIZIZ;
                    Intrinsics.checkNotNullParameter(channelId, "channelId");
                    Intrinsics.checkNotNullParameter(interfaceId2, "interfaceId");
                    Intrinsics.checkNotNullParameter(methodId2, "methodId");
                    Single.just(1).subscribeOn(Schedulers.computation()).subscribe(new AConsumerS130S0100000_43((Function1) new Function1<Integer, Unit>() { // from class: X.17h2
                        @Override // kotlin.jvm.functions.Function1
                        public final Unit invoke(Integer num) throws JSONException {
                            RevenueInstanceScope scope;
                            InterfaceC1605870rmY interfaceC1605870rmY;
                            InterfaceC21138417h5 interfaceC21138417h5 = (InterfaceC21138417h5) C658270Pl8.LIZ(InterfaceC21138417h5.class);
                            View view2 = view;
                            String str3 = str2;
                            JSONObject jSONObjectLIZIZ = C784530UjI.LIZIZ(TuplesKt.to("platform_type", "android"));
                            String str4 = interfaceId2;
                            String str5 = methodId2;
                            if (str4 != null) {
                                jSONObjectLIZIZ.put("interface_id", str4);
                            }
                            if (str5 != null) {
                                jSONObjectLIZIZ.put("method_id", str5);
                            }
                            jSONObjectLIZIZ.put("caller", "android");
                            jSONObjectLIZIZ.put("callee", "lynx");
                            AbstractC21092417Zf abstractC21092417Zf = (AbstractC21092417Zf) C1486800ogV.LIZ(C21092317Ze.class);
                            InterfaceC15980067j.LJJLIL.getClass();
                            InterfaceC1936107bQ interfaceC1936107bQLIZ = C15979067i.LIZ();
                            if ((interfaceC1936107bQLIZ instanceof InterfaceC1605870rmY) && (interfaceC1605870rmY = (InterfaceC1605870rmY) interfaceC1936107bQLIZ) != null) {
                                scope = interfaceC1605870rmY.getScope();
                            } else {
                                scope = null;
                            }
                            String strLIZ = abstractC21092417Zf.LIZ(scope);
                            if (strLIZ != null) {
                                jSONObjectLIZIZ.put("service_version", strLIZ);
                            }
                            for (Map.Entry entry : new LinkedHashMap().entrySet()) {
                                jSONObjectLIZIZ.put((String) entry.getKey(), entry.getValue());
                            }
                            JSONObject jSONObject = new JSONObject();
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            linkedHashMap.put("duration", Long.valueOf(jCurrentTimeMillis));
                            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                                jSONObject.put((String) entry2.getKey(), entry2.getValue());
                            }
                            if (jSONObject.length() <= 0) {
                                jSONObject = null;
                            }
                            JSONObject jSONObjectLIZIZ2 = C784530UjI.LIZIZ(TuplesKt.to("url", str2));
                            String str6 = channelId;
                            if (str6 != null) {
                                jSONObjectLIZIZ2.put("channel_id", str6);
                            }
                            for (Map.Entry entry3 : new LinkedHashMap().entrySet()) {
                                jSONObjectLIZIZ2.put((String) entry3.getKey(), entry3.getValue());
                            }
                            interfaceC21138417h5.zo(view2, "ttlive_aio_foundation_call_perf", str3, jSONObjectLIZIZ, jSONObject, jSONObjectLIZIZ2, true);
                            return Unit.INSTANCE;
                        }
                    }, 903), new AConsumerS130S0100000_43((Function1) C21131417fx.a, 903));
                }
            }
        };
        Observable observableCreate = Observable.create(new ObservableOnSubscribe<Object>() { // from class: X.17g7
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(final ObservableEmitter<Object> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                C21132717gA c21132717gA = new C21132717gA();
                final CompositeDisposable compositeDisposable = new CompositeDisposable();
                Disposables disposables = Disposables.INSTANCE;
                final View view = first;
                final String str2 = second;
                final InterfaceC21132617g9<Object, Object> interfaceC21132617g9 = aVarLIZIZ;
                final String str3 = interfaceId;
                final String str4 = methodId;
                final Object obj = arguments;
                final Disposable disposableFromAction = disposables.fromAction(new Function0() { // from class: X.17g4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        final View view2 = view;
                        final String str5 = str2;
                        InterfaceC21132617g9 interfaceC21132617g92 = interfaceC21132617g9;
                        final String interfaceId2 = str3;
                        final String methodId2 = str4;
                        Object obj2 = obj;
                        final String channelId = interfaceC21132617g92.getChannelId();
                        final long j = ((C21130017fj) obj2).LIZIZ;
                        Intrinsics.checkNotNullParameter(channelId, "channelId");
                        Intrinsics.checkNotNullParameter(interfaceId2, "interfaceId");
                        Intrinsics.checkNotNullParameter(methodId2, "methodId");
                        Single.just(1).subscribeOn(Schedulers.computation()).subscribe(new AConsumerS130S0100000_43((Function1) new Function1<Integer, Unit>() { // from class: X.17gz
                            @Override // kotlin.jvm.functions.Function1
                            public final Unit invoke(Integer num) throws JSONException {
                                RevenueInstanceScope scope;
                                InterfaceC1605870rmY interfaceC1605870rmY;
                                InterfaceC21138417h5 interfaceC21138417h5 = (InterfaceC21138417h5) C658270Pl8.LIZ(InterfaceC21138417h5.class);
                                View view3 = view2;
                                String str6 = str5;
                                JSONObject jSONObjectLIZIZ = C784530UjI.LIZIZ(TuplesKt.to("platform_type", "android"));
                                jSONObjectLIZIZ.put("caller", "android");
                                jSONObjectLIZIZ.put("callee", "lynx");
                                AbstractC21092417Zf abstractC21092417Zf = (AbstractC21092417Zf) C1486800ogV.LIZ(C21092317Ze.class);
                                InterfaceC15980067j.LJJLIL.getClass();
                                InterfaceC1936107bQ interfaceC1936107bQLIZ = C15979067i.LIZ();
                                if ((interfaceC1936107bQLIZ instanceof InterfaceC1605870rmY) && (interfaceC1605870rmY = (InterfaceC1605870rmY) interfaceC1936107bQLIZ) != null) {
                                    scope = interfaceC1605870rmY.getScope();
                                } else {
                                    scope = null;
                                }
                                String strLIZ = abstractC21092417Zf.LIZ(scope);
                                if (strLIZ != null) {
                                    jSONObjectLIZIZ.put("service_version", strLIZ);
                                }
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                linkedHashMap.put("channel_id", channelId);
                                linkedHashMap.put("interface_id", interfaceId2);
                                linkedHashMap.put("method_id", methodId2);
                                for (Map.Entry entry : linkedHashMap.entrySet()) {
                                    jSONObjectLIZIZ.put((String) entry.getKey(), entry.getValue());
                                }
                                JSONObject jSONObject = new JSONObject();
                                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                linkedHashMap2.put("lifetime_duration", Long.valueOf(System.currentTimeMillis() - j));
                                for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                                    jSONObject.put((String) entry2.getKey(), entry2.getValue());
                                }
                                if (jSONObject.length() <= 0) {
                                    jSONObject = null;
                                }
                                JSONObject jSONObjectLIZIZ2 = C784530UjI.LIZIZ(TuplesKt.to("url", str5));
                                for (Map.Entry entry3 : new LinkedHashMap().entrySet()) {
                                    jSONObjectLIZIZ2.put((String) entry3.getKey(), entry3.getValue());
                                }
                                interfaceC21138417h5.zo(view3, "ttlive_aio_foundation_channel_interruption", str6, jSONObjectLIZIZ, jSONObject, jSONObjectLIZIZ2, false);
                                return Unit.INSTANCE;
                            }
                        }, 903), new AConsumerS130S0100000_43((Function1) C21131417fx.a, 903));
                        return Unit.INSTANCE;
                    }
                });
                final Disposable disposableFromAction2 = disposables.fromAction(new AObjectS521S0100000_43(aVarLIZIZ, 243));
                final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                booleanRef2.element = true;
                PublishSubject publishSubject = c21132717gA.LIZJ;
                final View view2 = first;
                final String str5 = second;
                final InterfaceC21132617g9<Object, Object> interfaceC21132617g92 = aVarLIZIZ;
                final String str6 = interfaceId;
                final String str7 = methodId;
                Consumer consumer = new Consumer() { // from class: X.17gD
                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj2) {
                        Ref.BooleanRef booleanRef3 = booleanRef2;
                        View view3 = view2;
                        String str8 = str5;
                        InterfaceC21132617g9 interfaceC21132617g93 = interfaceC21132617g92;
                        String str9 = str6;
                        String str10 = str7;
                        ObservableEmitter observableEmitter = emitter;
                        if (booleanRef3.element) {
                            booleanRef3.element = false;
                            C21132017g3.LIZIZ(view3, str8, 1, interfaceC21132617g93.getChannelId(), str9, str10);
                        }
                        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type R of com.bytedance.android.live.revenue.platform.container.impl.RevenueJsDriver.invokeMethod");
                        observableEmitter.onNext(obj2);
                    }
                };
                final Ref.BooleanRef booleanRef3 = booleanRef;
                compositeDisposable.addAll(disposableFromAction, disposableFromAction2, publishSubject.subscribe(consumer, new AConsumerS130S0100000_43((Object) new Function1() { // from class: X.17g2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        final View view3;
                        final String str8;
                        int i2;
                        Ref.BooleanRef booleanRef4 = booleanRef2;
                        final View view4 = view2;
                        final String str9 = str5;
                        InterfaceC21132617g9 interfaceC21132617g93 = interfaceC21132617g92;
                        final String interfaceId2 = str6;
                        final String methodId2 = str7;
                        Ref.BooleanRef booleanRef5 = booleanRef3;
                        ObservableEmitter observableEmitter = emitter;
                        CompositeDisposable compositeDisposable2 = compositeDisposable;
                        Disposable disposable = disposableFromAction;
                        Disposable disposable2 = disposableFromAction2;
                        Throwable th = (Throwable) obj2;
                        if (booleanRef4.element) {
                            booleanRef4.element = false;
                            C21132017g3.LIZIZ(view4, str9, 0, interfaceC21132617g93.getChannelId(), interfaceId2, methodId2);
                        }
                        booleanRef5.element = true;
                        observableEmitter.onError(th);
                        if (th instanceof RpcException) {
                            RpcException rpcException = (RpcException) th;
                            String rpcCategory = rpcException.getRpcCategory();
                            final String str10 = "unknown message";
                            if (Intrinsics.areEqual(rpcCategory, "no_such_service")) {
                                final String channelId = interfaceC21132617g93.getChannelId();
                                String message = rpcException.getMessage();
                                if (message != null) {
                                    str10 = message;
                                }
                                Intrinsics.checkNotNullParameter(channelId, "channelId");
                                Intrinsics.checkNotNullParameter(interfaceId2, "interfaceId");
                                Intrinsics.checkNotNullParameter(methodId2, "methodId");
                                i2 = 1;
                                str8 = str9;
                                view3 = view4;
                                Single.just(1).subscribeOn(Schedulers.computation()).subscribe(new AConsumerS130S0100000_43((Function1) new Function1<Integer, Unit>() { // from class: X.17h4
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Unit invoke(Integer num) throws JSONException {
                                        RevenueInstanceScope scope;
                                        InterfaceC1605870rmY interfaceC1605870rmY;
                                        InterfaceC21138417h5 interfaceC21138417h5 = (InterfaceC21138417h5) C658270Pl8.LIZ(InterfaceC21138417h5.class);
                                        View view5 = view4;
                                        String str11 = str9;
                                        JSONObject jSONObjectLIZIZ = C784530UjI.LIZIZ(TuplesKt.to("platform_type", "android"));
                                        String str12 = interfaceId2;
                                        String str13 = methodId2;
                                        if (str12 != null) {
                                            jSONObjectLIZIZ.put("interface_id", str12);
                                        }
                                        if (str13 != null) {
                                            jSONObjectLIZIZ.put("method_id", str13);
                                        }
                                        jSONObjectLIZIZ.put("caller", "android");
                                        jSONObjectLIZIZ.put("callee", "lynx");
                                        AbstractC21092417Zf abstractC21092417Zf = (AbstractC21092417Zf) C1486800ogV.LIZ(C21092317Ze.class);
                                        InterfaceC15980067j.LJJLIL.getClass();
                                        InterfaceC1936107bQ interfaceC1936107bQLIZ = C15979067i.LIZ();
                                        if ((interfaceC1936107bQLIZ instanceof InterfaceC1605870rmY) && (interfaceC1605870rmY = (InterfaceC1605870rmY) interfaceC1936107bQLIZ) != null) {
                                            scope = interfaceC1605870rmY.getScope();
                                        } else {
                                            scope = null;
                                        }
                                        String strLIZ = abstractC21092417Zf.LIZ(scope);
                                        if (strLIZ != null) {
                                            jSONObjectLIZIZ.put("service_version", strLIZ);
                                        }
                                        for (Map.Entry entry : new LinkedHashMap().entrySet()) {
                                            jSONObjectLIZIZ.put((String) entry.getKey(), entry.getValue());
                                        }
                                        JSONObject jSONObject = new JSONObject();
                                        for (Map.Entry entry2 : new LinkedHashMap().entrySet()) {
                                            jSONObject.put((String) entry2.getKey(), entry2.getValue());
                                        }
                                        if (jSONObject.length() <= 0) {
                                            jSONObject = null;
                                        }
                                        JSONObject jSONObjectLIZIZ2 = C784530UjI.LIZIZ(TuplesKt.to("url", str9));
                                        String str14 = channelId;
                                        if (str14 != null) {
                                            jSONObjectLIZIZ2.put("channel_id", str14);
                                        }
                                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                                        linkedHashMap.put("message", str10);
                                        for (Map.Entry entry3 : linkedHashMap.entrySet()) {
                                            jSONObjectLIZIZ2.put((String) entry3.getKey(), entry3.getValue());
                                        }
                                        interfaceC21138417h5.zo(view5, "ttlive_aio_foundation_service_not_found", str11, jSONObjectLIZIZ, jSONObject, jSONObjectLIZIZ2, false);
                                        return Unit.INSTANCE;
                                    }
                                }, 903), new AConsumerS130S0100000_43((Function1) C21131417fx.a, 903));
                            } else {
                                view3 = view4;
                                str8 = str9;
                                i2 = 1;
                                if (Intrinsics.areEqual(rpcCategory, "no_such_method")) {
                                    final String channelId2 = interfaceC21132617g93.getChannelId();
                                    String message2 = rpcException.getMessage();
                                    if (message2 != null) {
                                        str10 = message2;
                                    }
                                    Intrinsics.checkNotNullParameter(channelId2, "channelId");
                                    Intrinsics.checkNotNullParameter(interfaceId2, "interfaceId");
                                    Intrinsics.checkNotNullParameter(methodId2, "methodId");
                                    Single.just(1).subscribeOn(Schedulers.computation()).subscribe(new AConsumerS130S0100000_43((Function1) new Function1<Integer, Unit>() { // from class: X.17h3
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Unit invoke(Integer num) throws JSONException {
                                            RevenueInstanceScope scope;
                                            InterfaceC1605870rmY interfaceC1605870rmY;
                                            InterfaceC21138417h5 interfaceC21138417h5 = (InterfaceC21138417h5) C658270Pl8.LIZ(InterfaceC21138417h5.class);
                                            View view5 = view3;
                                            String str11 = str8;
                                            JSONObject jSONObjectLIZIZ = C784530UjI.LIZIZ(TuplesKt.to("platform_type", "android"));
                                            String str12 = interfaceId2;
                                            String str13 = methodId2;
                                            if (str12 != null) {
                                                jSONObjectLIZIZ.put("interface_id", str12);
                                            }
                                            if (str13 != null) {
                                                jSONObjectLIZIZ.put("method_id", str13);
                                            }
                                            jSONObjectLIZIZ.put("caller", "android");
                                            jSONObjectLIZIZ.put("callee", "lynx");
                                            AbstractC21092417Zf abstractC21092417Zf = (AbstractC21092417Zf) C1486800ogV.LIZ(C21092317Ze.class);
                                            InterfaceC15980067j.LJJLIL.getClass();
                                            InterfaceC1936107bQ interfaceC1936107bQLIZ = C15979067i.LIZ();
                                            if ((interfaceC1936107bQLIZ instanceof InterfaceC1605870rmY) && (interfaceC1605870rmY = (InterfaceC1605870rmY) interfaceC1936107bQLIZ) != null) {
                                                scope = interfaceC1605870rmY.getScope();
                                            } else {
                                                scope = null;
                                            }
                                            String strLIZ = abstractC21092417Zf.LIZ(scope);
                                            if (strLIZ != null) {
                                                jSONObjectLIZIZ.put("service_version", strLIZ);
                                            }
                                            for (Map.Entry entry : new LinkedHashMap().entrySet()) {
                                                jSONObjectLIZIZ.put((String) entry.getKey(), entry.getValue());
                                            }
                                            JSONObject jSONObject = new JSONObject();
                                            for (Map.Entry entry2 : new LinkedHashMap().entrySet()) {
                                                jSONObject.put((String) entry2.getKey(), entry2.getValue());
                                            }
                                            if (jSONObject.length() <= 0) {
                                                jSONObject = null;
                                            }
                                            JSONObject jSONObjectLIZIZ2 = C784530UjI.LIZIZ(TuplesKt.to("url", str8));
                                            String str14 = channelId2;
                                            if (str14 != null) {
                                                jSONObjectLIZIZ2.put("channel_id", str14);
                                            }
                                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                                            linkedHashMap.put("message", str10);
                                            for (Map.Entry entry3 : linkedHashMap.entrySet()) {
                                                jSONObjectLIZIZ2.put((String) entry3.getKey(), entry3.getValue());
                                            }
                                            interfaceC21138417h5.zo(view5, "ttlive_aio_foundation_method_not_found", str11, jSONObjectLIZIZ, jSONObject, jSONObjectLIZIZ2, false);
                                            return Unit.INSTANCE;
                                        }
                                    }, 903), new AConsumerS130S0100000_43((Function1) C21131417fx.a, 903));
                                } else {
                                    C21132017g3.LIZJ(view3, str8, interfaceC21132617g93.getChannelId(), interfaceId2, methodId2, th, "android", "lynx");
                                }
                            }
                            final String channelId3 = interfaceC21132617g93.getChannelId();
                            final String reason = rpcException.getRpcCategory();
                            final String message3 = rpcException.getMessage();
                            if (message3 == null) {
                                message3 = "";
                            }
                            final Map<String, String> extra = rpcException.getRpcExtra();
                            Intrinsics.checkNotNullParameter(channelId3, "channelId");
                            Intrinsics.checkNotNullParameter(interfaceId2, "interfaceId");
                            Intrinsics.checkNotNullParameter(methodId2, "methodId");
                            Intrinsics.checkNotNullParameter(reason, "reason");
                            Intrinsics.checkNotNullParameter(extra, "extra");
                            Single.just(Integer.valueOf(i2)).subscribeOn(Schedulers.computation()).subscribe(new AConsumerS130S0100000_43((Function1) new Function1<Integer, Unit>() { // from class: X.17h0
                                public final /* synthetic */ String h = "";

                                @Override // kotlin.jvm.functions.Function1
                                public final Unit invoke(Integer num) throws JSONException {
                                    RevenueInstanceScope scope;
                                    InterfaceC1605870rmY interfaceC1605870rmY;
                                    InterfaceC21138417h5 interfaceC21138417h5 = (InterfaceC21138417h5) C658270Pl8.LIZ(InterfaceC21138417h5.class);
                                    View view5 = view3;
                                    String str11 = str8;
                                    JSONObject jSONObjectLIZIZ = C784530UjI.LIZIZ(TuplesKt.to("platform_type", "android"));
                                    String str12 = interfaceId2;
                                    String str13 = methodId2;
                                    if (str12 != null) {
                                        jSONObjectLIZIZ.put("interface_id", str12);
                                    }
                                    if (str13 != null) {
                                        jSONObjectLIZIZ.put("method_id", str13);
                                    }
                                    jSONObjectLIZIZ.put("caller", "android");
                                    jSONObjectLIZIZ.put("callee", "lynx");
                                    AbstractC21092417Zf abstractC21092417Zf = (AbstractC21092417Zf) C1486800ogV.LIZ(C21092317Ze.class);
                                    InterfaceC15980067j.LJJLIL.getClass();
                                    InterfaceC1936107bQ interfaceC1936107bQLIZ = C15979067i.LIZ();
                                    if ((interfaceC1936107bQLIZ instanceof InterfaceC1605870rmY) && (interfaceC1605870rmY = (InterfaceC1605870rmY) interfaceC1936107bQLIZ) != null) {
                                        scope = interfaceC1605870rmY.getScope();
                                    } else {
                                        scope = null;
                                    }
                                    String strLIZ = abstractC21092417Zf.LIZ(scope);
                                    if (strLIZ != null) {
                                        jSONObjectLIZIZ.put("service_version", strLIZ);
                                    }
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    linkedHashMap.put(MiPushCommandMessage.KEY_REASON, reason);
                                    linkedHashMap.put("message", message3);
                                    linkedHashMap.put("releaseVersion", this.h);
                                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                                        jSONObjectLIZIZ.put((String) entry.getKey(), entry.getValue());
                                    }
                                    JSONObject jSONObject = new JSONObject();
                                    for (Map.Entry entry2 : new LinkedHashMap().entrySet()) {
                                        jSONObject.put((String) entry2.getKey(), entry2.getValue());
                                    }
                                    if (jSONObject.length() <= 0) {
                                        jSONObject = null;
                                    }
                                    JSONObject jSONObjectLIZIZ2 = C784530UjI.LIZIZ(TuplesKt.to("url", str8));
                                    String str14 = channelId3;
                                    if (str14 != null) {
                                        jSONObjectLIZIZ2.put("channel_id", str14);
                                    }
                                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                    for (Map.Entry entry3 : extra.entrySet()) {
                                        linkedHashMap2.put(entry3.getKey(), entry3.getValue());
                                    }
                                    for (Map.Entry entry4 : linkedHashMap2.entrySet()) {
                                        jSONObjectLIZIZ2.put((String) entry4.getKey(), entry4.getValue());
                                    }
                                    interfaceC21138417h5.zo(view5, "ttlive_aio_foundation_call_err", str11, jSONObjectLIZIZ, jSONObject, jSONObjectLIZIZ2, false);
                                    return Unit.INSTANCE;
                                }
                            }, 903), new AConsumerS130S0100000_43((Function1) C21131417fx.a, 903));
                        } else {
                            String channelId4 = interfaceC21132617g93.getChannelId();
                            Intrinsics.checkNotNull(th);
                            C21132017g3.LIZJ(view4, str9, channelId4, interfaceId2, methodId2, th, "android", "lynx");
                        }
                        compositeDisposable2.delete(disposable);
                        compositeDisposable2.remove(disposable2);
                        return Unit.INSTANCE;
                    }
                }, 896), new AActionS80S0400000_32(emitter, compositeDisposable, disposableFromAction, disposableFromAction2, 2)));
                emitter.setDisposable(compositeDisposable);
                aVarLIZIZ.LIZ(c21132717gA);
                C21132917gC<Object> c21132917gCLIZIZ = this.f.LIZIZ(((C21130017fj) arguments).LIZ, BytesContentType.PROTOBUF);
                aVarLIZIZ.LIZJ(c21132917gCLIZIZ.LIZ, c21132917gCLIZIZ.LIZIZ);
                aVarLIZIZ.LIZLLL();
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(source)");
        return new C21124017el(observableCreate, (Object) null, 4);
    }
}
