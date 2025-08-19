package com.bytedance.android.livesdk.dynamicstrategy.impl.nfa;

import X.C1615990s2s;
import X.C1619360s8J;
import X.C1619500s8X;
import X.C1620260s9l;
import X.C1620270s9m;
import X.C1620280s9n;
import X.C1620650sAO;
import X.C1620670sAQ;
import X.InterfaceC1620250s9k;
import X.InterfaceC1620440sA3;
import X.InterfaceC1620680sAR;
import X.InterfaceC1620700sAT;
import X.InterfaceC1620710sAU;
import com.bytedance.android.livesdk.dynamicstrategy.api.entity.NFA;
import com.bytedance.android.livesdk.dynamicstrategy.api.entity.NfaPattern;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class EventCepNfa implements InterfaceC1620440sA3, InterfaceC1620710sAU, InterfaceC1620700sAT {
    public final String LIZ;
    public final NFA LIZIZ;
    public final String LIZJ;
    public final LinkedList<C1620280s9n> LIZLLL;
    public C1620650sAO LJ;
    public InterfaceC1620680sAR LJFF;
    public boolean LJI;
    public int LJII;
    public boolean LJIIIIZZ;
    public final Set<InterfaceC1620250s9k> LJIIIZ;

    @Override // X.InterfaceC1620440sA3
    public final String a8() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1620440sA3
    public final boolean c8() {
        return this.LJIIIIZZ;
    }

    public final List<String> LIZLLL() {
        if (this.LJI) {
            return new ArrayList();
        }
        List<String> list = this.LIZIZ.c;
        if (list != null) {
            return list;
        }
        return new ArrayList();
    }

    public final List<String> LIZJ() {
        NfaPattern nfaPattern;
        List<String> list;
        if (this.LJI) {
            return new ArrayList();
        }
        List<NfaPattern> list2 = this.LIZIZ.b;
        if (list2 == null || (nfaPattern = (NfaPattern) CollectionsKt___CollectionsKt.getOrNull(list2, 0)) == null || (list = nfaPattern.h) == null) {
            return new ArrayList();
        }
        return list;
    }

    @Override // X.InterfaceC1620440sA3
    public final List<String> Z7() {
        NfaPattern nfaPattern;
        List<String> list;
        if (this.LJI) {
            return new ArrayList();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<C1620280s9n> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            C1620280s9n next = it.next();
            C1620260s9l c1620260s9l = next.LJ;
            if (c1620260s9l != null && (nfaPattern = c1620260s9l.LIZJ) != null && (list = nfaPattern.h) != null && next.LJFF > -1 && (!list.isEmpty())) {
                linkedHashSet.addAll(list);
            }
        }
        return CollectionsKt___CollectionsKt.toList(linkedHashSet);
    }

    @Override // X.InterfaceC1620440sA3
    public final void b8(C1615990s2s callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LJIIIZ.add(callback);
    }

    @Override // X.InterfaceC1620440sA3
    public final void d8(InterfaceC1620250s9k callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LJIIIZ.remove(callback);
    }

    @Override // X.InterfaceC1620710sAU
    public final void LIZIZ(final long j) {
        final String str = "Nfa Time Out";
        final long j2 = 0;
        if (j > 0) {
            CollectionsKt__MutableCollectionsKt.removeAll((List) this.LIZLLL, (Function1) new Function1<C1620280s9n, Boolean>() { // from class: com.bytedance.android.livesdk.dynamicstrategy.impl.nfa.EventCepNfa$finishFollow$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(C1620280s9n c1620280s9n) {
                    boolean z;
                    C1620650sAO c1620650sAO;
                    C1620280s9n it = c1620280s9n;
                    Intrinsics.checkNotNullParameter(it, "it");
                    long j3 = it.LIZJ;
                    long j4 = j;
                    if (j3 == j4) {
                        C1620270s9m.LIZ(j2, j4, this.LIZJ, it.LIZ, str);
                        C1620670sAQ c1620670sAQ = it.LIZLLL;
                        if (c1620670sAQ != null && (c1620650sAO = this.LJ) != null) {
                            c1620650sAO.LIZJ(c1620670sAQ);
                        }
                        z = true;
                    } else {
                        z = false;
                    }
                    return Boolean.valueOf(z);
                }
            });
        }
        InterfaceC1620680sAR interfaceC1620680sAR = this.LJFF;
        if (interfaceC1620680sAR != null) {
            interfaceC1620680sAR.LIZIZ(this.LIZ);
            interfaceC1620680sAR.LIZ(this.LIZ);
        }
    }

    public final void LJFF(C1619360s8J result) {
        boolean zBooleanValue;
        C1619500s8X c1619500s8X;
        Boolean bool;
        Boolean bool2;
        Intrinsics.checkNotNullParameter(result, "result");
        String roomId = this.LIZJ;
        String name = this.LIZ;
        C1619500s8X c1619500s8X2 = result.LIZIZ;
        boolean zBooleanValue2 = false;
        if (c1619500s8X2 != null && (bool2 = c1619500s8X2.LIZ) != null) {
            zBooleanValue = bool2.booleanValue();
        } else {
            zBooleanValue = false;
        }
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(name, "name");
        C1620270s9m.LIZIZ("StrategyCepNfa_result", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("room_id", roomId), TuplesKt.to("nfa_name", name), TuplesKt.to("nfa_result", Boolean.valueOf(zBooleanValue))));
        if (result.LIZ == 1 && (c1619500s8X = result.LIZIZ) != null && (bool = c1619500s8X.LIZ) != null) {
            zBooleanValue2 = bool.booleanValue();
        }
        this.LJIIIIZZ = zBooleanValue2;
        Iterator<InterfaceC1620250s9k> it = this.LJIIIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(this.LIZ, this.LJIIIIZZ);
        }
    }

    public final void LJ(long j, String stopReason) {
        C1620260s9l c1620260s9l;
        C1620650sAO c1620650sAO;
        Intrinsics.checkNotNullParameter(stopReason, "stopReason");
        String roomId = this.LIZJ;
        String name = this.LIZ;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(name, "name");
        C1620270s9m.LIZIZ("StrategyCepNfa_nfa_stop", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("room_id", roomId), TuplesKt.to("nfa_name", name), TuplesKt.to(MiPushCommandMessage.KEY_REASON, stopReason)));
        Iterator<C1620280s9n> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            C1620280s9n next = it.next();
            C1620670sAQ c1620670sAQ = next.LIZLLL;
            if (c1620670sAQ != null && (c1620650sAO = this.LJ) != null) {
                c1620650sAO.LIZJ(c1620670sAQ);
            }
            if ((j == 0 || j != next.LIZIZ) && (c1620260s9l = next.LJ) != null) {
                c1620260s9l.LIZ(stopReason, false);
            }
            next.LJ = null;
            next.LIZLLL = null;
            next.LJFF = -1;
        }
        this.LIZLLL.clear();
        this.LJ = null;
        this.LJI = true;
    }

    public EventCepNfa(NFA nfa, String name, String roomId) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(nfa, "nfa");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        this.LIZ = name;
        this.LIZIZ = nfa;
        this.LIZJ = roomId;
        this.LIZLLL = new LinkedList<>();
        this.LJIIIZ = new LinkedHashSet();
    }

    @Override // X.InterfaceC1620700sAT
    public final void LIZ(long j, long j2, String nfaName) {
        C1620280s9n next;
        NfaPattern nfaPattern;
        Intrinsics.checkNotNullParameter(nfaName, "nfaName");
        if (this.LJI) {
            return;
        }
        Iterator<C1620280s9n> it = this.LIZLLL.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                C1620280s9n c1620280s9n = next;
                if ((j > 0 && c1620280s9n.LIZIZ == j) || (j2 > 0 && c1620280s9n.LIZJ == j2)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1620280s9n c1620280s9n2 = next;
        if (c1620280s9n2 != null) {
            int i = c1620280s9n2.LJFF + 1;
            c1620280s9n2.LJFF = i;
            List<NfaPattern> list = this.LIZIZ.b;
            if (list != null && (nfaPattern = (NfaPattern) CollectionsKt___CollectionsKt.getOrNull(list, i)) != null) {
                C1620260s9l c1620260s9l = new C1620260s9l(this.LIZJ, this.LIZ, nfaPattern, System.nanoTime(), this.LJ, c1620280s9n2, this);
                c1620280s9n2.LJ = c1620260s9l;
                NfaPattern nfaPattern2 = c1620260s9l.LIZJ;
                if (nfaPattern2 != null && nfaPattern2.c == 6) {
                    C1619360s8J c1619360s8J = new C1619360s8J();
                    c1619360s8J.LIZ = 1;
                    C1619500s8X c1619500s8X = new C1619500s8X();
                    c1619500s8X.LIZ = Boolean.TRUE;
                    c1619360s8J.LIZIZ = c1619500s8X;
                    LJFF(c1619360s8J);
                    c1620280s9n2.LJ = null;
                    LJ(c1620280s9n2.LIZIZ, "Nfa Pattern TimeOut Move To End");
                }
            }
            InterfaceC1620680sAR interfaceC1620680sAR = this.LJFF;
            if (interfaceC1620680sAR != null) {
                interfaceC1620680sAR.LIZIZ(nfaName);
                interfaceC1620680sAR.LIZ(nfaName);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x036a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01d2 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onNewEvent(java.lang.String r33, java.util.Map<java.lang.String, java.lang.Object> r34, boolean r35) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1090
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.dynamicstrategy.impl.nfa.EventCepNfa.onNewEvent(java.lang.String, java.util.Map, boolean):void");
    }
}
