package com.bytedance.android.live.plugin_api;

import X.C0Q7O;
import X.C14NB;
import X.C2320471Fla;
import X.C2320511Fle;
import X.InterfaceC1710806gB;
import X.InterfaceC2320551Fli;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes47.dex */
public final class LivePluginSPIManager {
    public static final /* synthetic */ KProperty[] LIZ;
    public static final ConcurrentHashMap<String, CopyOnWriteArrayList<C14NB>> LIZIZ;
    public static boolean LIZJ;
    public static InterfaceC2320551Fli LIZLLL;
    public static final Lazy LJ;
    public static final LivePluginSPIManager LJFF;

    public static boolean LIZIZ() {
        InterfaceC2320551Fli interfaceC2320551Fli = LIZLLL;
        if (interfaceC2320551Fli != null) {
            return interfaceC2320551Fli.isPlugin();
        }
        Intrinsics.throwNpe();
        throw null;
    }

    public static boolean LIZJ() {
        InterfaceC2320551Fli interfaceC2320551Fli = LIZLLL;
        if (interfaceC2320551Fli != null) {
            return interfaceC2320551Fli.LIZ();
        }
        Intrinsics.throwNpe();
        throw null;
    }

    public static C0Q7O LIZ() {
        InterfaceC2320551Fli interfaceC2320551Fli = LIZLLL;
        if (interfaceC2320551Fli != null) {
            C2320511Fle plugin = interfaceC2320551Fli.getPlugin();
            Intrinsics.checkExpressionValueIsNotNull(plugin, "realPluginServiceImpl!!.…Plugin(targetPackageName)");
            return plugin;
        }
        Intrinsics.throwNpe();
        throw null;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(LivePluginSPIManager.class), "service", "getService()Lcom/bytedance/android/live/plugin_api/service/IPluginService;");
        Reflection.property1(propertyReference1Impl);
        LIZ = new KProperty[]{propertyReference1Impl};
        LJFF = new LivePluginSPIManager();
        LIZIZ = new ConcurrentHashMap<>();
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(3));
    }

    public static InterfaceC1710806gB LIZLLL(Class cls) {
        InterfaceC2320551Fli interfaceC2320551Fli = LIZLLL;
        if (interfaceC2320551Fli != null) {
            C2320471Fla c2320471FlaLIZIZ = interfaceC2320551Fli.LIZIZ(cls);
            Intrinsics.checkExpressionValueIsNotNull(c2320471FlaLIZIZ, "realPluginServiceImpl!!.loadService(clz)");
            return c2320471FlaLIZIZ;
        }
        Intrinsics.throwNpe();
        throw null;
    }

    public static void LJ(C14NB c14nb) {
        CopyOnWriteArrayList<C14NB> copyOnWriteArrayListPutIfAbsent;
        if (!LIZJ() && LIZIZ()) {
            ConcurrentHashMap<String, CopyOnWriteArrayList<C14NB>> concurrentHashMap = LIZIZ;
            CopyOnWriteArrayList<C14NB> copyOnWriteArrayList = concurrentHashMap.get("com.ss.android.live.broadcast");
            if (copyOnWriteArrayList == null && (copyOnWriteArrayListPutIfAbsent = concurrentHashMap.putIfAbsent("com.ss.android.live.broadcast", (copyOnWriteArrayList = new CopyOnWriteArrayList<>()))) != null) {
                copyOnWriteArrayList = copyOnWriteArrayListPutIfAbsent;
            }
            copyOnWriteArrayList.add(c14nb);
            return;
        }
        c14nb.LIZ();
    }
}
