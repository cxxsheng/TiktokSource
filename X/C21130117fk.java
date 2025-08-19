package X;

import Y.AActionS602S0100000_43;
import Y.AConsumerS130S0100000_43;
import Y.AFunctionS475S0100000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS23S2100000_43;
import android.os.Looper;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revenue.core.scope.RevenueInstanceScope;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.platform.aio.channel.RpcException;
import com.bytedance.platform.aio.context.AioCallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.revenue.platform.api.core.rx.BehaviorObservable;
import com.bytedance.tools.kcp.aio.runtime.RpcParam;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.17fk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21130117fk implements InterfaceC21124217en, C07VH, InterfaceC21130717fq {
    public final InterfaceC21093617Zr a;
    public final Gson b;
    public final ConcurrentHashMap<Class<? extends InterfaceC1530005s7>, Set<InterfaceC21131217fv>> c;
    public final Map<Class<?>, InterfaceC21130917fs> d;
    public final Map<String, C21131017ft> e;
    public final Map<Class<?>, Pair<InterfaceC1530005s7, Object>> f;

    @Override // X.InterfaceC21124217en
    public final void LIZJ(C21123917ek serviceHub) {
        Intrinsics.checkNotNullParameter(serviceHub, "serviceHub");
    }

    @Override // X.InterfaceC21124217en
    public final void LJII(C21123917ek serviceHub) {
        Intrinsics.checkNotNullParameter(serviceHub, "serviceHub");
    }

    @Override // X.C07VH
    public final void onStart() {
        this.a.LJIIZILJ(this);
    }

    @Override // X.C07VH
    public final void onStop() {
        this.a.LJIIIZ(this);
    }

    @Override // X.InterfaceC21124217en
    public final boolean LIZ(String interfaceId) {
        Intrinsics.checkNotNullParameter(interfaceId, "interfaceId");
        if (LJIILLIIL(interfaceId) != null) {
            return true;
        }
        return false;
    }

    public static InterfaceC1530005s7 LJIILIIL(InterfaceC1530005s7 interfaceC1530005s7) {
        if (Intrinsics.areEqual(interfaceC1530005s7, RevenueGlobalScope.Companion)) {
            return interfaceC1530005s7;
        }
        Intrinsics.checkNotNull(interfaceC1530005s7, "null cannot be cast to non-null type com.bytedance.android.scope.internal.ScopeChild<*>");
        return ((InterfaceC21081417Uz) interfaceC1530005s7).getParentScope();
    }

    public C21130117fk(InterfaceC21093617Zr rpcService) {
        Intrinsics.checkNotNullParameter(rpcService, "rpcService");
        this.a = rpcService;
        this.b = GsonHelper.get();
        this.c = new ConcurrentHashMap<>();
        this.d = new LinkedHashMap();
        this.e = new LinkedHashMap();
        this.f = new LinkedHashMap();
    }

    public final C21131017ft LJIILJJIL(String str) {
        C21131017ft c21131017ft = (C21131017ft) ((LinkedHashMap) this.e).get(str);
        if (c21131017ft != null) {
            return c21131017ft;
        }
        if (!SequencesKt___SequencesKt.contains(SequencesKt___SequencesKt.flatMap(CollectionsKt___CollectionsKt.asSequence(((LinkedHashMap) this.d).values()), new AObjectS134S0000000_43(267)), str)) {
            if (LJIILLIIL(str) != null) {
                C21131017ft c21131017ft2 = (C21131017ft) ((LinkedHashMap) this.e).get(str);
                if (c21131017ft2 != null) {
                    return c21131017ft2;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("current service:");
                sb.append(str);
                sb.append(" is not started");
                StringBuilderCache.release(sb);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("no such interfaceId:  ");
                sb2.append(str);
                StringBuilderCache.release(sb2);
            }
            throw C21129117fa.LIZLLL(str);
        }
        throw C21129117fa.LIZLLL(str);
    }

    @Override // X.InterfaceC21130717fq
    public final void LIZLLL(InterfaceC1530005s7 scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Map<String, C21131017ft> map = this.e;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            if (Intrinsics.areEqual(((C21131017ft) entry.getValue()).LIZJ, scope)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.keySet().iterator();
        while (it.hasNext()) {
            this.e.remove(it.next());
        }
        Map<Class<?>, Pair<InterfaceC1530005s7, Object>> map2 = this.f;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry2 : ((LinkedHashMap) map2).entrySet()) {
            if (Intrinsics.areEqual(((Pair) entry2.getValue()).getFirst(), scope)) {
                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
            }
        }
        Iterator it2 = linkedHashMap2.keySet().iterator();
        while (it2.hasNext()) {
            this.f.remove(it2.next());
        }
    }

    public final InterfaceC21130917fs LJIILLIIL(String str) {
        Iterator<Map.Entry<Class<? extends InterfaceC1530005s7>, Set<InterfaceC21131217fv>>> it = this.c.entrySet().iterator();
        while (it.hasNext()) {
            Iterator<InterfaceC21131217fv> it2 = it.next().getValue().iterator();
            while (it2.hasNext()) {
                InterfaceC21131217fv next = it2.next();
                C21130317fm c21130317fmLIZIZ = next.LIZIZ();
                Iterator<Map.Entry<String, C21131117fu>> it3 = c21130317fmLIZIZ.LIZ.entrySet().iterator();
                while (it3.hasNext()) {
                    this.a.LIZ(it3.next().getValue().LIZ, this);
                }
                this.d.put(next.LIZ(), c21130317fmLIZIZ);
                Pair pair = (Pair) ((LinkedHashMap) this.f).get(c21130317fmLIZIZ.LIZIZ);
                if (pair != null) {
                    LJIIZILJ(c21130317fmLIZIZ, (InterfaceC1530005s7) pair.getFirst(), pair.getSecond());
                    this.f.remove(c21130317fmLIZIZ.LIZIZ);
                }
                it2.remove();
                if (c21130317fmLIZIZ.LIZ.containsKey(str)) {
                    return c21130317fmLIZIZ;
                }
            }
        }
        return null;
    }

    public static RpcException LJIIJJI(String str, String str2) {
        if (!Intrinsics.areEqual(str, "initial_prop")) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unsupported response type [");
        sb.append(str2);
        sb.append("], please use BehaviorObservable instead if it has currentValue");
        return C21129117fa.LIZIZ(StringBuilderCache.release(sb), null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC21130717fq
    public final void LJIIIIZZ(C21130217fl provider, InterfaceC1530005s7 scope) {
        Object objPutIfAbsent;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(scope, "scope");
        if (!this.d.containsKey(provider.LIZ())) {
            ConcurrentHashMap<Class<? extends InterfaceC1530005s7>, Set<InterfaceC21131217fv>> concurrentHashMap = this.c;
            Class<?> cls = scope.getClass();
            Object linkedHashSet = concurrentHashMap.get(cls);
            if (linkedHashSet == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(cls, (linkedHashSet = new LinkedHashSet()))) != null) {
                linkedHashSet = objPutIfAbsent;
            }
            ((Set) linkedHashSet).add(provider);
        }
    }

    public static C21124017el LJIIIZ(Object obj, String str) {
        Object obj2 = null;
        if (obj instanceof BehaviorObservable) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type io.reactivex.Observable<R of com.bytedance.android.live.revenue.platform.container.impl.RevenueNativeServiceDriver.buildFunctionCallResult>");
            Observable observable = (Observable) obj;
            Object value = ((BehaviorObservable) obj).getValue();
            if (value != null) {
                obj2 = value;
            }
            return new C21124017el(observable, obj2, 4);
        }
        if (obj instanceof Observable) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type io.reactivex.Observable<R of com.bytedance.android.live.revenue.platform.container.impl.RevenueNativeServiceDriver.buildFunctionCallResult>");
            return new C21124017el((Observable<Object>) obj, (Object) null, LJIIJJI(str, "Observable"));
        }
        if (obj instanceof Single) {
            Observable observable2 = ((Single) obj).toObservable();
            Intrinsics.checkNotNull(observable2, "null cannot be cast to non-null type io.reactivex.Observable<R of com.bytedance.android.live.revenue.platform.container.impl.RevenueNativeServiceDriver.buildFunctionCallResult>");
            return new C21124017el((Observable<Object>) observable2, (Object) null, LJIIJJI(str, "Single"));
        }
        if (obj == null) {
            Observable observableJust = Observable.just(Unit.INSTANCE);
            Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
            return new C21124017el(observableJust, (Object) null, 6);
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type R of com.bytedance.android.live.revenue.platform.container.impl.RevenueNativeServiceDriver.buildFunctionCallResult");
        Observable observableJust2 = Observable.just(obj);
        Intrinsics.checkNotNullExpressionValue(observableJust2, "just(...)");
        return new C21124017el(observableJust2, obj, 4);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0066, code lost:
    
        r4 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006f, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x005c, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJIIJ(X.InterfaceC1530005s7 r4, X.C21131017ft r5) {
        /*
            X.05s7 r2 = r5.LIZJ
        L2:
            com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope$Companion r0 = com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope.Companion
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            r3 = 0
            if (r0 != 0) goto L6f
            com.bytedance.android.scope.ScopeManager r0 = com.bytedance.android.scope.ScopeManager.LIZ
            r0.getClass()
            X.05s7 r0 = com.bytedance.android.scope.ScopeManager.LJ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto L6f
            java.lang.Class r1 = r2.getClass()
            java.lang.Class<com.bytedance.android.live.revenue.core.scope.RevenueInstanceScope> r0 = com.bytedance.android.live.revenue.core.scope.RevenueInstanceScope.class
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L61
            X.05s7 r2 = r5.LIZJ
        L26:
            com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope$Companion r1 = com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope.Companion
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r1)
            if (r0 != 0) goto L66
            com.bytedance.android.scope.ScopeManager r0 = com.bytedance.android.scope.ScopeManager.LIZ
            r0.getClass()
            X.05s7 r0 = com.bytedance.android.scope.ScopeManager.LJ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 != 0) goto L66
            r1 = r2
        L3c:
            com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope$Companion r0 = com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope.Companion
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L5c
            com.bytedance.android.scope.ScopeManager r0 = com.bytedance.android.scope.ScopeManager.LIZ
            r0.getClass()
            X.05s7 r0 = com.bytedance.android.scope.ScopeManager.LJ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L5c
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r1)
            if (r0 != 0) goto L67
            X.05s7 r1 = LJIILIIL(r1)
            goto L3c
        L5c:
            X.05s7 r4 = LJIILIIL(r4)
            goto L26
        L61:
            X.05s7 r2 = LJIILIIL(r2)
            goto L2
        L66:
            r4 = r1
        L67:
            com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope$Companion r0 = com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope.Companion
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 != 0) goto L70
        L6f:
            r3 = 1
        L70:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21130117fk.LJIIJ(X.05s7, X.17ft):boolean");
    }

    @Override // X.InterfaceC21130717fq
    public final void LJFF(Object serviceInstance, Class<?> serviceCls, InterfaceC1530005s7 scope) {
        Intrinsics.checkNotNullParameter(serviceInstance, "serviceInstance");
        Intrinsics.checkNotNullParameter(serviceCls, "serviceCls");
        Intrinsics.checkNotNullParameter(scope, "scope");
        InterfaceC21130917fs interfaceC21130917fs = (InterfaceC21130917fs) ((LinkedHashMap) this.d).get(serviceCls);
        if (interfaceC21130917fs != null) {
            LJIIZILJ(interfaceC21130917fs, scope, serviceInstance);
        } else {
            this.f.put(serviceCls, TuplesKt.to(scope, serviceInstance));
        }
    }

    public final void LJIIZILJ(InterfaceC21130917fs interfaceC21130917fs, InterfaceC1530005s7 interfaceC1530005s7, Object obj) {
        Iterator<Map.Entry<String, C21131117fu>> it = interfaceC21130917fs.LIZ().entrySet().iterator();
        while (it.hasNext()) {
            this.e.put(it.next().getValue().LIZ, new C21131017ft(interfaceC21130917fs, interfaceC1530005s7, obj));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [T, X.17ft] */
    @Override // X.InterfaceC21124217en
    public final C21124017el LIZIZ(final Object arguments, final String interfaceId, final String methodId) {
        StringBuilder sb;
        Method method;
        final long jCurrentTimeMillis;
        C21124017el c21124017elLJIILL;
        Observable observableDoOnError;
        Intrinsics.checkNotNullParameter(interfaceId, "interfaceId");
        Intrinsics.checkNotNullParameter(methodId, "methodId");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        C21130617fp c21130617fp = (C21130617fp) arguments;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        InterfaceC1530005s7 interfaceC1530005s7 = (InterfaceC1530005s7) c21130617fp.LJ.get(C21093317Zo.LIZ.LIZIZ());
        if (interfaceC1530005s7 == null) {
            interfaceC1530005s7 = RevenueGlobalScope.Companion;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        try {
            ?? LJIILJJIL = LJIILJJIL(interfaceId);
            if (Boolean.valueOf(LJIIJ(interfaceC1530005s7, LJIILJJIL)).booleanValue() && LJIILJJIL != 0) {
                objectRef.element = LJIILJJIL;
                C21131317fw c21131317fwLIZIZ = LJIILJJIL.LIZ.LIZIZ(interfaceId, methodId);
                if (c21131317fwLIZIZ != null && (method = c21131317fwLIZIZ.LIZIZ) != null) {
                    final long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis2;
                    try {
                        jCurrentTimeMillis = System.currentTimeMillis();
                        c21124017elLJIILL = LJIILL(interfaceId, methodId, ((C21131017ft) objectRef.element).LIZIZ, method, (C21130617fp) arguments);
                        observableDoOnError = c21124017elLJIILL.LIZ.doOnError(new AConsumerS130S0100000_43((Object) new AObjectS23S2100000_43(arguments, interfaceId, methodId, 5), 910));
                        Intrinsics.checkNotNullExpressionValue(observableDoOnError, "doOnError(...)");
                    } catch (Throwable th) {
                        th = th;
                    }
                    try {
                        Function0 function0 = new Function0() { // from class: X.17fr
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Object obj = arguments;
                                final String interfaceId2 = interfaceId;
                                final String methodId2 = methodId;
                                long j = jCurrentTimeMillis;
                                final long j2 = jCurrentTimeMillis3;
                                C21130617fp c21130617fp2 = (C21130617fp) obj;
                                final View view = c21130617fp2.LIZIZ;
                                final String str = c21130617fp2.LIZJ;
                                final String channelId = c21130617fp2.LIZLLL;
                                final Long lValueOf = Long.valueOf(j);
                                Intrinsics.checkNotNullParameter(channelId, "channelId");
                                Intrinsics.checkNotNullParameter(interfaceId2, "interfaceId");
                                Intrinsics.checkNotNullParameter(methodId2, "methodId");
                                Single.just(1).subscribeOn(Schedulers.computation()).subscribe(new AConsumerS130S0100000_43((Function1) new Function1<Integer, Unit>() { // from class: X.17gy
                                    public final /* synthetic */ String e = "lynx";
                                    public final /* synthetic */ String f = "android";

                                    @Override // kotlin.jvm.functions.Function1
                                    public final Unit invoke(Integer num) throws JSONException {
                                        RevenueInstanceScope scope;
                                        InterfaceC1605870rmY interfaceC1605870rmY;
                                        InterfaceC21138417h5 interfaceC21138417h5 = (InterfaceC21138417h5) C658270Pl8.LIZ(InterfaceC21138417h5.class);
                                        View view2 = view;
                                        String str2 = str;
                                        JSONObject jSONObjectLIZIZ = C784530UjI.LIZIZ(TuplesKt.to("platform_type", "android"));
                                        String str3 = interfaceId2;
                                        String str4 = methodId2;
                                        String str5 = this.e;
                                        String str6 = this.f;
                                        if (str3 != null) {
                                            jSONObjectLIZIZ.put("interface_id", str3);
                                        }
                                        if (str4 != null) {
                                            jSONObjectLIZIZ.put("method_id", str4);
                                        }
                                        jSONObjectLIZIZ.put("caller", str5);
                                        jSONObjectLIZIZ.put("callee", str6);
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
                                        if (lValueOf != null) {
                                            linkedHashMap.put("lifetime_duration", Long.valueOf(System.currentTimeMillis() - lValueOf.longValue()));
                                        }
                                        linkedHashMap.put("method_autobind_duration", Long.valueOf(j2));
                                        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                                            jSONObject.put((String) entry2.getKey(), entry2.getValue());
                                        }
                                        if (jSONObject.length() <= 0) {
                                            jSONObject = null;
                                        }
                                        JSONObject jSONObjectLIZIZ2 = C784530UjI.LIZIZ(TuplesKt.to("url", str));
                                        String str7 = channelId;
                                        if (str7 != null) {
                                            jSONObjectLIZIZ2.put("channel_id", str7);
                                        }
                                        for (Map.Entry entry3 : new LinkedHashMap().entrySet()) {
                                            jSONObjectLIZIZ2.put((String) entry3.getKey(), entry3.getValue());
                                        }
                                        interfaceC21138417h5.zo(view2, "ttlive_aio_foundation_call_success", str2, jSONObjectLIZIZ, jSONObject, jSONObjectLIZIZ2, true);
                                        return Unit.INSTANCE;
                                    }
                                }, 903), new AConsumerS130S0100000_43((Function1) C21131417fx.a, 903));
                                return Unit.INSTANCE;
                            }
                        };
                        Intrinsics.checkNotNullExpressionValue(observableDoOnError.doOnComplete(new AActionS602S0100000_43(function0, 54)).doOnDispose(new AActionS602S0100000_43(function0, 55)), "doOnDispose(...)");
                        return c21124017elLJIILL;
                    } catch (Throwable th2) {
                        th = th2;
                        CatcherTrace.reportThrowable(th, "c.b.a.l.rev1.pla.con.im.RevenueNativeServiceDriver", "inv1met", "java/lang/Throwable", ProfileManager.VERSION);
                        if (th instanceof RpcException) {
                            return C21129117fa.LIZ(th);
                        }
                        C21132017g3.LIZ(c21130617fp.LIZIZ, c21130617fp.LIZJ, c21130617fp.LIZLLL, interfaceId, methodId, th);
                        String message = th.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        return C21129117fa.LIZ(C21129117fa.LIZIZ(message, th));
                    }
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("method ");
                sb2.append(methodId);
                sb2.append(" not found");
                return C21129117fa.LIZ(new RpcException("no_such_method", StringBuilderCache.release(sb2), MapsKt__MapsKt.emptyMap(), null));
            }
            try {
                sb = StringBuilderCache.get();
                sb.append("current scope is: ");
                sb.append(interfaceC1530005s7);
                sb.append(", but instance scope is ");
            } catch (Throwable th3) {
                th = th3;
            }
            try {
                sb.append(LJIILJJIL(interfaceId).LIZJ);
                String message2 = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(message2, "message");
                throw new RpcException("scope_not_match", message2, MapsKt__MapsKt.emptyMap(), null);
            } catch (Throwable th4) {
                th = th4;
                CatcherTrace.reportThrowable(th, "c.b.a.l.rev1.pla.con.im.RevenueNativeServiceDriver", "inv1met", "java/lang/Throwable", ProfileManager.VERSION);
                if (th instanceof RpcException) {
                    return C21129117fa.LIZ(th);
                }
                C21132017g3.LIZJ(c21130617fp.LIZIZ, c21130617fp.LIZJ, c21130617fp.LIZLLL, interfaceId, methodId, th, "lynx", "android");
                String message3 = th.getMessage();
                if (message3 == null) {
                    message3 = "";
                }
                return C21129117fa.LIZ(C21129117fa.LIZJ(message3, th));
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [X.0iFS] */
    public final <R> C21124017el<R> LJIILL(final String str, final String str2, final Object obj, final Method method, final C21130617fp c21130617fp) {
        Object objFromJson;
        final ArrayList arrayList = new ArrayList();
        Annotation[][] parameterAnnotations = method.getParameterAnnotations();
        Intrinsics.checkNotNullExpressionValue(parameterAnnotations, "getParameterAnnotations(...)");
        int length = parameterAnnotations.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            Annotation[] annotationArr = parameterAnnotations[i];
            int i3 = i2 + 1;
            Class<?> cls = method.getParameterTypes()[i2];
            Type type = method.getGenericParameterTypes()[i2];
            Intrinsics.checkNotNull(annotationArr);
            int length2 = annotationArr.length;
            int i4 = 0;
            while (true) {
                if (i4 >= length2) {
                    break;
                }
                Annotation annotation = annotationArr[i4];
                if (annotation instanceof RpcParam) {
                    if (annotation != null) {
                        JsonObject jsonObject = c21130617fp.LIZ;
                        Intrinsics.checkNotNull(annotation, "null cannot be cast to non-null type com.bytedance.tools.kcp.aio.runtime.RpcParam");
                        JsonElement jsonElement = jsonObject.get(((RpcParam) annotation).paramName());
                        if (jsonElement instanceof JsonObject) {
                            Intrinsics.checkNotNull(cls);
                            objFromJson = C21095817aD.LIZ((JsonObject) jsonElement, JvmClassMappingKt.getKotlinClass(cls), null);
                        } else {
                            objFromJson = GsonProtectorUtils.fromJson(this.b, jsonElement, type);
                        }
                        arrayList.add(objFromJson);
                    }
                } else {
                    i4++;
                }
            }
            if (cls.isAssignableFrom(AioCallContext.class)) {
                arrayList.add(c21130617fp.LJ);
            } else {
                JsonObject jsonObject2 = c21130617fp.LIZ;
                Intrinsics.checkNotNull(cls);
                arrayList.add(C21095817aD.LIZ(jsonObject2, JvmClassMappingKt.getKotlinClass(cls), null));
            }
            i++;
            i2 = i3;
        }
        final ?? r2 = new Function0() { // from class: X.0iFS
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Method method2 = method;
                Object obj2 = obj;
                Object[] array = arrayList.toArray(new Object[0]);
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method2, obj2, Arrays.copyOf(array, array.length));
            }
        };
        if (!((List) C0QIZ.LIZIZ.getValue(null, C0QIZ.LIZ[0])).contains(str) && !Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            Observable<R> observableFlatMap = Observable.defer(new Callable() { // from class: X.17fn
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    C21130117fk c21130117fk = this.a;
                    C21130617fp c21130617fp2 = c21130617fp;
                    Function0 function0 = r2;
                    String str3 = str;
                    String str4 = str2;
                    try {
                        String str5 = c21130617fp2.LIZLLL;
                        Object objInvoke = function0.invoke();
                        c21130117fk.getClass();
                        return Observable.just(C21130117fk.LJIIIZ(objInvoke, str5));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.rev1.pla.con.im.RevenueNativeServiceDriver", "postToMainThreadIfNeed$lambda$24", "java/lang/Exception", ProfileManager.VERSION);
                        C21132017g3.LIZ(c21130617fp2.LIZIZ, c21130617fp2.LIZJ, c21130617fp2.LIZLLL, str3, str4, e);
                        String message = e.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        return Observable.error(C21129117fa.LIZIZ(message, e));
                    }
                }
            }).subscribeOn(AndroidSchedulers.mainThread()).flatMap(new AFunctionS475S0100000_43((Object) new AObjectS134S0000000_43(263), 119));
            Intrinsics.checkNotNull(observableFlatMap);
            return new C21124017el<>(observableFlatMap, (Object) null, 4);
        }
        return LJIIIZ(r2.invoke(), c21130617fp.LIZLLL);
    }
}
