package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.entertainment.mob.context.EnterData;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u9l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1697140u9l {
    public static final ConcurrentHashMap<InterfaceC1697150u9m, ConcurrentLinkedDeque<InterfaceC1697150u9m>> LIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<InterfaceC1697150u9m, ConcurrentLinkedDeque<InterfaceC1697110u9i>> LIZIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<InterfaceC1697110u9i, ConcurrentLinkedDeque<InterfaceC1697310uA2>> LIZJ = new ConcurrentHashMap<>();
    public static final ConcurrentLinkedDeque<InterfaceC1697150u9m> LIZLLL = new ConcurrentLinkedDeque<>();
    public static final C1697170u9o LJ = new C1697170u9o();

    public static InterfaceC1697150u9m LIZLLL() {
        ConcurrentLinkedDeque<InterfaceC1697150u9m> concurrentLinkedDeque;
        ConcurrentLinkedDeque<InterfaceC1697150u9m> concurrentLinkedDeque2 = LIZLLL;
        if (concurrentLinkedDeque2.isEmpty()) {
            return null;
        }
        InterfaceC1697150u9m interfaceC1697150u9mPeek = concurrentLinkedDeque2.peek();
        if (interfaceC1697150u9mPeek != null && (concurrentLinkedDeque = LIZ.get(interfaceC1697150u9mPeek)) != null && concurrentLinkedDeque.size() != 0) {
            return concurrentLinkedDeque.peek();
        }
        return concurrentLinkedDeque2.peek();
    }

    public static InterfaceC1697110u9i LJ() {
        ConcurrentLinkedDeque<InterfaceC1697110u9i> concurrentLinkedDeque;
        InterfaceC1697150u9m interfaceC1697150u9mLIZLLL = LIZLLL();
        if (interfaceC1697150u9mLIZLLL == null || (concurrentLinkedDeque = LIZIZ.get(interfaceC1697150u9mLIZLLL)) == null || concurrentLinkedDeque.size() <= 0) {
            return null;
        }
        return concurrentLinkedDeque.peek();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJFF() {
        /*
            java.util.concurrent.ConcurrentLinkedDeque<X.0u9m> r1 = X.C1697140u9l.LIZLLL
            boolean r0 = r1.isEmpty()
            java.lang.String r3 = ""
            if (r0 == 0) goto Lb
            return r3
        Lb:
            java.lang.Object r5 = r1.peek()
            X.0u9m r5 = (X.InterfaceC1697150u9m) r5
            r6 = 0
            if (r5 == 0) goto L40
            java.util.concurrent.ConcurrentHashMap<X.0u9m, java.util.concurrent.ConcurrentLinkedDeque<X.0u9m>> r0 = X.C1697140u9l.LIZ
            java.lang.Object r1 = r0.get(r5)
            java.util.concurrent.ConcurrentLinkedDeque r1 = (java.util.concurrent.ConcurrentLinkedDeque) r1
        L1c:
            r4 = 93
            r2 = 91
            if (r1 == 0) goto L28
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L46
        L28:
            if (r5 == 0) goto L42
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r2)
            java.lang.String r0 = r5.LJIIZILJ()
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            return r0
        L40:
            r1 = r6
            goto L1c
        L42:
            if (r1 != 0) goto L46
            r1 = r6
            goto L4a
        L46:
            java.util.List r1 = kotlin.collections.CollectionsKt.reversed(r1)
        L4a:
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r3)
            r0.append(r2)
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            if (r1 == 0) goto L82
            java.util.Iterator r2 = r1.iterator()
        L5e:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L82
            java.lang.Object r0 = r2.next()
            X.0u9m r0 = (X.InterfaceC1697150u9m) r0
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r3)
            java.lang.String r0 = r0.LJIIZILJ()
            r1.append(r0)
            r0 = 44
            r1.append(r0)
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            goto L5e
        L82:
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r3)
            if (r5 == 0) goto L8f
            java.lang.String r6 = r5.LJIIZILJ()
        L8f:
            r0.append(r6)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r1)
            r0.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1697140u9l.LJFF():java.lang.String");
    }

    public static InterfaceC1697150u9m LJI(String str) {
        ConcurrentLinkedDeque<InterfaceC1697150u9m> concurrentLinkedDeque = LIZLLL;
        InterfaceC1697150u9m interfaceC1697150u9m = null;
        if (concurrentLinkedDeque.isEmpty()) {
            return null;
        }
        Iterator<InterfaceC1697150u9m> it = concurrentLinkedDeque.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            InterfaceC1697150u9m next = it.next();
            if (Intrinsics.areEqual(next.key(), str)) {
                interfaceC1697150u9m = next;
                break;
            }
        }
        return interfaceC1697150u9m;
    }

    public static boolean LIZJ(String str) {
        InterfaceC1697150u9m next;
        InterfaceC1697150u9m interfaceC1697150u9mPeek;
        ConcurrentLinkedDeque<InterfaceC1697150u9m> concurrentLinkedDeque = LIZLLL;
        if (concurrentLinkedDeque.size() > 0 && (interfaceC1697150u9mPeek = concurrentLinkedDeque.peek()) != null) {
            interfaceC1697150u9mPeek.onUnBind();
        }
        Iterator<InterfaceC1697150u9m> it = concurrentLinkedDeque.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.key(), str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InterfaceC1697150u9m interfaceC1697150u9m = next;
        if (interfaceC1697150u9m != null) {
            ConcurrentLinkedDeque<InterfaceC1697150u9m> concurrentLinkedDeque2 = LIZLLL;
            concurrentLinkedDeque2.remove(interfaceC1697150u9m);
            concurrentLinkedDeque2.push(interfaceC1697150u9m);
            C1697220u9t c1697220u9t = C1697210u9s.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("changeRootContext ");
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            c1697220u9t.getClass();
            C1697220u9t.LIZJ("MobStackTracker", strRelease);
            interfaceC1697150u9m.onBind();
            return true;
        }
        return false;
    }

    public static InterfaceC1697150u9m LJIIIIZZ(String str) {
        String strKey;
        ConcurrentLinkedDeque<InterfaceC1697150u9m> concurrentLinkedDeque;
        InterfaceC1697150u9m next;
        ConcurrentLinkedDeque<InterfaceC1697150u9m> concurrentLinkedDeque2 = LIZLLL;
        InterfaceC1697150u9m interfaceC1697150u9m = null;
        if (concurrentLinkedDeque2.isEmpty()) {
            return null;
        }
        InterfaceC1697150u9m interfaceC1697150u9mPeek = concurrentLinkedDeque2.peek();
        if (interfaceC1697150u9mPeek != null && (concurrentLinkedDeque = LIZ.get(interfaceC1697150u9mPeek)) != null && concurrentLinkedDeque.size() != 0) {
            Iterator<InterfaceC1697150u9m> it = concurrentLinkedDeque.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(next.key(), str)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            InterfaceC1697150u9m interfaceC1697150u9m2 = next;
            if (interfaceC1697150u9m2 == null) {
                Iterator<InterfaceC1697150u9m> it2 = LIZLLL.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    InterfaceC1697150u9m next2 = it2.next();
                    if (Intrinsics.areEqual(next2.key(), str)) {
                        interfaceC1697150u9m = next2;
                        break;
                    }
                }
                return interfaceC1697150u9m;
            }
            return interfaceC1697150u9m2;
        }
        InterfaceC1697150u9m interfaceC1697150u9mPeek2 = concurrentLinkedDeque2.peek();
        if (interfaceC1697150u9mPeek2 != null) {
            strKey = interfaceC1697150u9mPeek2.key();
        } else {
            strKey = null;
        }
        if (!Intrinsics.areEqual(strKey, str)) {
            return null;
        }
        return concurrentLinkedDeque2.peek();
    }

    public static void LIZ(InterfaceC1697150u9m context) {
        InterfaceC1697150u9m interfaceC1697150u9mPeek;
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        ConcurrentLinkedDeque<InterfaceC1697150u9m> concurrentLinkedDeque = LIZLLL;
        if (concurrentLinkedDeque.isEmpty()) {
            String strLJIIIZ = context.LJIIIZ("previous_page");
            if (strLJIIIZ != null && strLJIIIZ.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                if (!LIZJ(strLJIIIZ)) {
                    LJIIJ(strLJIIIZ, null);
                }
                InterfaceC1697150u9m interfaceC1697150u9mLJI = LJI(strLJIIIZ);
                if (interfaceC1697150u9mLJI != null) {
                    context.key();
                    interfaceC1697150u9mLJI.LJFF(context);
                }
            } else {
                LJIIJ(MiPushMessage.KEY_EXTRA, null);
            }
        }
        InterfaceC1697150u9m interfaceC1697150u9mPeek2 = concurrentLinkedDeque.peek();
        if (interfaceC1697150u9mPeek2 != null) {
            ConcurrentHashMap<InterfaceC1697150u9m, ConcurrentLinkedDeque<InterfaceC1697150u9m>> concurrentHashMap = LIZ;
            ConcurrentLinkedDeque<InterfaceC1697150u9m> concurrentLinkedDeque2 = concurrentHashMap.get(interfaceC1697150u9mPeek2);
            if (concurrentLinkedDeque2 == null) {
                concurrentLinkedDeque2 = new ConcurrentLinkedDeque<>();
                concurrentHashMap.put(interfaceC1697150u9mPeek2, concurrentLinkedDeque2);
                interfaceC1697150u9mPeek2.onUnBind();
            } else if (concurrentLinkedDeque2.size() > 0 && (interfaceC1697150u9mPeek = concurrentLinkedDeque2.peek()) != null) {
                interfaceC1697150u9mPeek.onUnBind();
            }
            concurrentLinkedDeque2.push(context);
            context.onBind();
            C1697220u9t c1697220u9t = C1697210u9s.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addMobContext ");
            sb.append(context.key());
            String strRelease = StringBuilderCache.release(sb);
            c1697220u9t.getClass();
            C1697220u9t.LIZJ("MobStackTracker", strRelease);
        }
    }

    public static InterfaceC1697110u9i LJIIIZ(String str, String str2) {
        ConcurrentLinkedDeque<InterfaceC1697110u9i> concurrentLinkedDeque;
        InterfaceC1697150u9m interfaceC1697150u9mLJIIIIZZ = LJIIIIZZ(str2);
        InterfaceC1697110u9i interfaceC1697110u9i = null;
        if (interfaceC1697150u9mLJIIIIZZ == null || (concurrentLinkedDeque = LIZIZ.get(interfaceC1697150u9mLJIIIIZZ)) == null || concurrentLinkedDeque.size() == 0) {
            return null;
        }
        Iterator<InterfaceC1697110u9i> it = concurrentLinkedDeque.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            InterfaceC1697110u9i next = it.next();
            if (Intrinsics.areEqual(next.key(), str)) {
                interfaceC1697110u9i = next;
                break;
            }
        }
        return interfaceC1697110u9i;
    }

    public static void LJIIJ(String str, EnterData enterData) {
        InterfaceC1697150u9m interfaceC1697150u9mPeek;
        ConcurrentLinkedDeque<InterfaceC1697150u9m> concurrentLinkedDeque = LIZLLL;
        if (concurrentLinkedDeque.size() > 0 && (interfaceC1697150u9mPeek = concurrentLinkedDeque.peek()) != null) {
            interfaceC1697150u9mPeek.onUnBind();
        }
        C1697260u9x c1697260u9x = new C1697260u9x(str, enterData);
        C1697220u9t c1697220u9t = C1697210u9s.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerRootContext ");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        c1697220u9t.getClass();
        C1697220u9t.LIZJ("MobStackTracker", strRelease);
        c1697260u9x.onBind();
        concurrentLinkedDeque.push(c1697260u9x);
    }

    public static Map LJII(String str, boolean z, boolean z2) {
        Map linkedHashMap;
        Map mutableMap;
        Map<String, String> mapLJIIL;
        InterfaceC1697150u9m interfaceC1697150u9mLJIIIIZZ = LJIIIIZZ(str);
        if (interfaceC1697150u9mLJIIIIZZ == null || (mapLJIIL = interfaceC1697150u9mLJIIIIZZ.LJIIL(z, z2)) == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(mapLJIIL)) == null) {
            linkedHashMap = new LinkedHashMap();
        }
        Map<String, String> mapLJIIL2 = LJ.LJIIL(false, false);
        if (mapLJIIL2 != null && (mutableMap = MapsKt__MapsKt.toMutableMap(mapLJIIL2)) != null) {
            linkedHashMap.putAll(mutableMap);
        }
        return linkedHashMap;
    }

    public static void LIZIZ(String str, InterfaceC1697150u9m interfaceC1697150u9m, Map map) {
        ConcurrentLinkedDeque concurrentLinkedDeque;
        String strKey;
        if (interfaceC1697150u9m == null || (concurrentLinkedDeque = (ConcurrentLinkedDeque) ((ConcurrentHashMap) map).get(interfaceC1697150u9m)) == null) {
            return;
        }
        InterfaceC1697150u9m interfaceC1697150u9m2 = (InterfaceC1697150u9m) concurrentLinkedDeque.peek();
        Object obj = null;
        if (interfaceC1697150u9m2 != null) {
            strKey = interfaceC1697150u9m2.key();
        } else {
            strKey = null;
        }
        if (Intrinsics.areEqual(strKey, str)) {
            return;
        }
        Iterator it = concurrentLinkedDeque.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((InterfaceC1697150u9m) next).key(), str)) {
                obj = next;
                break;
            }
        }
        InterfaceC1697150u9m interfaceC1697150u9m3 = (InterfaceC1697150u9m) obj;
        if (interfaceC1697150u9m3 != null) {
            InterfaceC1697150u9m interfaceC1697150u9m4 = (InterfaceC1697150u9m) concurrentLinkedDeque.peek();
            if (interfaceC1697150u9m4 != null) {
                interfaceC1697150u9m4.onUnBind();
            }
            concurrentLinkedDeque.remove(interfaceC1697150u9m3);
            concurrentLinkedDeque.push(interfaceC1697150u9m3);
            interfaceC1697150u9m.LJIJJ(interfaceC1697150u9m3);
            interfaceC1697150u9m3.onBind();
            C1697220u9t c1697220u9t = C1697210u9s.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("changeCurrentContext ");
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            c1697220u9t.getClass();
            C1697220u9t.LIZJ("MobStackTracker", strRelease);
        }
    }
}
