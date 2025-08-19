package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.rips.DI;
import com.ss.android.ugc.aweme.rips.DINotFoundException;
import com.ss.android.ugc.aweme.rips.InjectionAwareNotFoundException;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.1E5h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2279821E5h implements InterfaceC1713600uaJ {
    public final AtomicInteger LIZ;
    public final Map<RipsUI<?, ?>, String> LIZIZ;
    public final Map<InterfaceC1738350vEE, String> LIZJ;
    public final Map<String, InterfaceC2279861E5l> LIZLLL;
    public final Map<Method, Function1<Object[], Object>> LJ;
    public final Function1<Class<? extends RipsServiceLogic>, RipsServiceLogic> LJFF;

    @Override // X.InterfaceC1866910yZa
    public final void clear() {
        Iterator it = ((LinkedHashMap) this.LIZLLL).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if ((!Intrinsics.areEqual(entry.getKey(), "root")) && (!Intrinsics.areEqual(entry.getKey(), "preload"))) {
                it.remove();
            }
            if (!Intrinsics.areEqual(entry.getKey(), "preload")) {
                ((InterfaceC1866910yZa) entry.getValue()).clear();
            }
        }
        ((LinkedHashMap) this.LIZIZ).clear();
        ((LinkedHashMap) this.LIZJ).clear();
    }

    @Override // X.InterfaceC1866910yZa
    public final void LIZIZ(RipsServiceLogic t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        InterfaceC2279861E5l interfaceC2279861E5lLJIIL = LJIIL(t2);
        if (interfaceC2279861E5lLJIIL != null) {
            interfaceC2279861E5lLJIIL.LIZIZ(t2);
            interfaceC2279861E5lLJIIL.LJFF(t2);
            return;
        }
        throw new InjectionAwareNotFoundException();
    }

    @Override // X.InterfaceC1866910yZa
    public final <T> void LJFF(T t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        InterfaceC2279861E5l interfaceC2279861E5lLJIIL = LJIIL(t2);
        if (interfaceC2279861E5lLJIIL != null) {
            interfaceC2279861E5lLJIIL.LJFF(t2);
            return;
        }
        throw new InjectionAwareNotFoundException();
    }

    public final String LJIIJJI(RipsUI<?, ?> ripsUI) {
        while (ripsUI != null) {
            String str = (String) ((LinkedHashMap) this.LIZIZ).get(ripsUI);
            if (str != null && str.length() > 0) {
                return str;
            }
            ripsUI = ripsUI.getParent();
        }
        return "root";
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0074 A[EDGE_INSN: B:30:0x0074->B:28:0x0074 BREAK  A[LOOP:0: B:14:0x0034->B:27:0x0070]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC2279861E5l LJIIL(java.lang.Object r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof X.InterfaceC1738350vEE
            if (r0 == 0) goto L1e
            java.lang.String r0 = "logic"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.util.Map<X.0vEE, java.lang.String> r0 = r4.LIZJ
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r1 = r0.get(r5)
            if (r1 == 0) goto L74
        L13:
            java.util.Map<java.lang.String, X.1E5l> r0 = r4.LIZLLL
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r0 = r0.get(r1)
            X.1E5l r0 = (X.InterfaceC2279861E5l) r0
            return r0
        L1e:
            boolean r0 = r5 instanceof com.ss.android.ugc.aweme.rips.RipsUI
            if (r0 == 0) goto L2e
            com.ss.android.ugc.aweme.rips.RipsUI r5 = (com.ss.android.ugc.aweme.rips.RipsUI) r5
            java.lang.String r0 = "ui"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r1 = r4.LJIIJJI(r5)
            goto L13
        L2e:
            boolean r0 = r5 instanceof android.view.View
            if (r0 == 0) goto L74
            android.view.View r5 = (android.view.View) r5
        L34:
            if (r5 == 0) goto L74
            java.util.Map<com.ss.android.ugc.aweme.rips.RipsUI<?, ?>, java.lang.String> r0 = r4.LIZIZ
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.util.Set r0 = r0.keySet()
            java.util.Iterator r3 = r0.iterator()
        L42:
            boolean r0 = r3.hasNext()
            r2 = 0
            if (r0 == 0) goto L67
            java.lang.Object r1 = r3.next()
            r0 = r1
            com.ss.android.ugc.aweme.rips.RipsUI r0 = (com.ss.android.ugc.aweme.rips.RipsUI) r0
            android.view.View r0 = r0.getMyView()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            if (r0 == 0) goto L42
            if (r1 == 0) goto L67
            java.util.Map<com.ss.android.ugc.aweme.rips.RipsUI<?, ?>, java.lang.String> r0 = r4.LIZIZ
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r1 = r0.get(r1)
            if (r1 == 0) goto L74
            goto L13
        L67:
            android.view.ViewParent r1 = r5.getParent()
            boolean r0 = r1 instanceof android.view.View
            if (r0 == 0) goto L70
            r2 = r1
        L70:
            r5 = r2
            android.view.View r5 = (android.view.View) r5
            goto L34
        L74:
            java.lang.String r1 = "root"
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2279821E5h.LJIIL(java.lang.Object):X.1E5l");
    }

    @Override // com.ss.android.ugc.aweme.rips.InjectionAware
    public final <T> T LIZ(Class<T> clazz, String str) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Object obj = ((LinkedHashMap) this.LIZLLL).get("root");
        Intrinsics.checkNotNull(obj);
        return (T) ((InterfaceC2279861E5l) obj).LIZ(clazz, str);
    }

    @Override // com.ss.android.ugc.aweme.rips.InjectionAware
    public final <T> T LIZJ(Class<T> clazz, String str) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Object obj = ((LinkedHashMap) this.LIZLLL).get("preload");
        Intrinsics.checkNotNull(obj);
        return (T) ((InterfaceC2279861E5l) obj).LIZ(clazz, str);
    }

    @Override // com.ss.android.ugc.aweme.rips.InjectionAware
    public final <T> T get(Class<T> clazz, String str) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Object obj = ((LinkedHashMap) this.LIZLLL).get("root");
        Intrinsics.checkNotNull(obj);
        return (T) ((InterfaceC2279861E5l) obj).get(clazz, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0010  */
    @Override // com.ss.android.ugc.aweme.rips.InjectionAware
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T> T LJ(java.lang.Class<T> r7, java.lang.String r8) {
        /*
            r6 = this;
            java.lang.String r0 = "clazz"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r5 = 0
            if (r8 == 0) goto L10
            int r0 = r8.length()     // Catch: com.ss.android.ugc.aweme.rips.DINotFoundException -> L26
            if (r0 == 0) goto L10
            r0 = 0
            goto L11
        L10:
            r0 = 1
        L11:
            if (r0 == 0) goto L15
            java.lang.String r8 = "root"
        L15:
            java.util.Map<java.lang.String, X.1E5l> r0 = r6.LIZLLL     // Catch: com.ss.android.ugc.aweme.rips.DINotFoundException -> L26
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0     // Catch: com.ss.android.ugc.aweme.rips.DINotFoundException -> L26
            java.lang.Object r0 = r0.get(r8)     // Catch: com.ss.android.ugc.aweme.rips.DINotFoundException -> L26
            X.1E5l r0 = (X.InterfaceC2279861E5l) r0     // Catch: com.ss.android.ugc.aweme.rips.DINotFoundException -> L26
            if (r0 == 0) goto L32
            java.lang.Object r5 = r0.getService(r7)     // Catch: com.ss.android.ugc.aweme.rips.DINotFoundException -> L26
            return r5
        L26:
            r4 = move-exception
            java.lang.String r3 = "com/ss/android/ugc/aweme/rips/DINotFoundException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.ri.ScopeInjectionAware"
            java.lang.String r0 = "optService"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L32:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2279821E5h.LJ(java.lang.Class, java.lang.String):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2279821E5h(Map<Method, Function1<Object[], Object>> defaultMethodInterceptor, Function1<? super Class<? extends RipsServiceLogic>, ? extends RipsServiceLogic> serviceLogicProvider) {
        Intrinsics.checkNotNullParameter(defaultMethodInterceptor, "defaultMethodInterceptor");
        Intrinsics.checkNotNullParameter(serviceLogicProvider, "serviceLogicProvider");
        this.LJ = defaultMethodInterceptor;
        this.LJFF = serviceLogicProvider;
        this.LIZ = new AtomicInteger();
        this.LIZIZ = new LinkedHashMap();
        this.LIZJ = new LinkedHashMap();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("root", new C2279941E5t(serviceLogicProvider));
        linkedHashMap.put("preload", new C2279941E5t(serviceLogicProvider));
        this.LIZLLL = linkedHashMap;
    }

    public static void LJIIJ(DI di, Class cls) {
        if ((di instanceof RipsServiceLogic) && ((RipsServiceLogic) di).isBasicServiceType$rips_release()) {
            Object objLIZ = di.getInjectionAware().LIZ(HashMap.class, "service_logic_register");
            if (!(objLIZ instanceof HashMap)) {
                objLIZ = null;
            }
            HashMap map = (HashMap) objLIZ;
            if (map != null && map.get(cls) != RipsServiceLogic.ServiceType.Basic) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("basic service logic require upper level components is limited: ");
                sb.append(cls);
                throw new RuntimeException(StringBuilderCache.release(sb));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1E5k] */
    @Override // com.ss.android.ugc.aweme.rips.InjectionAware
    public final C2279851E5k LJI(final DI di, final Class clazz, final String str) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return new ReadOnlyProperty<DI, T>() { // from class: X.1E5k
            @Override // kotlin.properties.ReadOnlyProperty
            public final Object getValue(DI thisRef, KProperty property) {
                Intrinsics.checkNotNullParameter(thisRef, "thisRef");
                Intrinsics.checkNotNullParameter(property, "property");
                C2279821E5h c2279821E5h = this.a;
                DI di2 = di;
                Class cls = clazz;
                c2279821E5h.getClass();
                C2279821E5h.LJIIJ(di2, cls);
                String str2 = str;
                if (str2 != null && str2.length() > 0) {
                    InterfaceC2279861E5l interfaceC2279861E5l = (InterfaceC2279861E5l) ((LinkedHashMap) this.a.LIZLLL).get(str);
                    if (interfaceC2279861E5l != null) {
                        return interfaceC2279861E5l.LJIIIIZZ(clazz);
                    }
                    return null;
                }
                InterfaceC2279861E5l interfaceC2279861E5lLJIIL = this.a.LJIIL(di);
                if (interfaceC2279861E5lLJIIL != null) {
                    return interfaceC2279861E5lLJIIL.LJIIIIZZ(clazz);
                }
                return null;
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1E5i] */
    @Override // com.ss.android.ugc.aweme.rips.InjectionAware
    public final C2279831E5i LJIIIZ(final DI di, final Class clazz, final String str) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return new ReadOnlyProperty<DI, T>() { // from class: X.1E5i
            @Override // kotlin.properties.ReadOnlyProperty
            public final Object getValue(DI thisRef, KProperty property) {
                boolean z;
                Intrinsics.checkNotNullParameter(thisRef, "thisRef");
                Intrinsics.checkNotNullParameter(property, "property");
                C2279821E5h c2279821E5h = this.a;
                DI di2 = di;
                Class cls = clazz;
                c2279821E5h.getClass();
                C2279821E5h.LJIIJ(di2, cls);
                try {
                    String str2 = str;
                    if (str2 != null) {
                        if (str2.length() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            InterfaceC2279861E5l interfaceC2279861E5l = (InterfaceC2279861E5l) ((LinkedHashMap) this.a.LIZLLL).get(str);
                            if (interfaceC2279861E5l != null) {
                                return interfaceC2279861E5l.getService(clazz);
                            }
                            throw new InjectionAwareNotFoundException();
                        }
                    }
                    InterfaceC2279861E5l interfaceC2279861E5lLJIIL = this.a.LJIIL(di);
                    if (interfaceC2279861E5lLJIIL != null) {
                        return interfaceC2279861E5lLJIIL.getService(clazz);
                    }
                    throw new InjectionAwareNotFoundException();
                } catch (DINotFoundException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ri.ScopeInjectionAware$getDelegate$1", "gva", "com/ss/android/ugc/aweme/rips/DINotFoundException", ProfileManager.VERSION);
                    Class<?> cls2 = clazz;
                    Map<Method, Function1<Object[], Object>> interceptors = this.a.LJ;
                    Intrinsics.checkNotNullParameter(cls2, "cls");
                    Intrinsics.checkNotNullParameter(interceptors, "interceptors");
                    Map<Class<?>, Object> map = C1278510jGY.b;
                    Object obj = ((LinkedHashMap) map).get(cls2);
                    if (obj == null) {
                        Object objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(cls2.getClassLoader(), new Class[]{cls2}, new C1278510jGY(interceptors));
                        map.put(cls2, objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance);
                        return objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance;
                    }
                    return obj;
                }
            }
        };
    }

    @Override // X.InterfaceC1866910yZa
    public final InterfaceC1867400yaN LIZLLL(Class clazz, Object t2, String str) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(t2, "t");
        Object obj = ((LinkedHashMap) this.LIZLLL).get("root");
        Intrinsics.checkNotNull(obj);
        return ((InterfaceC1866910yZa) obj).LIZLLL(clazz, t2, str);
    }

    @Override // X.InterfaceC1866910yZa
    public final <T> void LJII(Class<T> clazz, String str, Function0<? extends T> t2) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(t2, "t");
        Object obj = ((LinkedHashMap) this.LIZLLL).get("root");
        Intrinsics.checkNotNull(obj);
        ((InterfaceC1866910yZa) obj).LJII(clazz, str, t2);
    }

    public final InterfaceC1867400yaN LJIILIIL(Class clazz, Object t2, String str) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(t2, "t");
        Object obj = ((LinkedHashMap) this.LIZLLL).get("preload");
        Intrinsics.checkNotNull(obj);
        return ((InterfaceC1866910yZa) obj).LIZLLL(clazz, t2, str);
    }
}
