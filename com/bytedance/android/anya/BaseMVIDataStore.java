package com.bytedance.android.anya;

import X.C21109417cP;
import X.C21112317cs;
import X.C21113817d7;
import X.C21114217dB;
import X.C21117117de;
import X.C21117217df;
import X.C21117917dm;
import X.C21118817dv;
import X.C21118917dw;
import X.InterfaceC21115717dQ;
import X.InterfaceC21118017dn;
import com.bytedance.android.anya.BaseMVIDataStore;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS10S0700000_43;
import kotlin.jvm.internal.ALambdaS18S0600000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public abstract class BaseMVIDataStore<STORE extends BaseMVIDataStore<STORE>> {
    public final Lock a;
    public final List<Function2<Map<Object, ? extends C21109417cP<?>>, C21113817d7, Unit>> b;
    public final List<C21114217dB> c;
    public final Map<Object, Object> d;

    public boolean LIZJ() {
        return false;
    }

    public BaseMVIDataStore() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock(false);
        Intrinsics.checkExpressionValueIsNotNull(reentrantReadWriteLock.readLock(), "lock.readLock()");
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        Intrinsics.checkExpressionValueIsNotNull(writeLock, "lock.writeLock()");
        this.a = writeLock;
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.d = new ConcurrentHashMap();
    }

    public final C21117917dm LJFF(Object obj) {
        return new C21117917dm(new C21117117de(this, obj, true));
    }

    public final C21117917dm LJII(Object obj) {
        return new C21117917dm(new C21117117de(this, obj, false));
    }

    public final void LIZLLL(Object obj, Function1<? super InterfaceC21118017dn<STORE>, Unit> function1) {
        C21117217df c21117217df = new C21117217df();
        Lock lock = this.a;
        lock.lock();
        try {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("mutateExternal source=");
                sb.append(obj);
                String strRelease = StringBuilderCache.release(sb);
                InterfaceC21115717dQ interfaceC21115717dQ = C21112317cs.LIZ;
                if (interfaceC21115717dQ != null) {
                    interfaceC21115717dQ.logD("ttlive_anya_ds", strRelease);
                }
            } catch (Throwable th) {
                th = th;
            }
            try {
                function1.invoke(c21117217df);
                c21117217df.LIZIZ = true;
                Map<C21117117de<?, ?>, Object> map = c21117217df.LIZ;
                LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
                for (Object obj2 : ((LinkedHashMap) map).entrySet()) {
                    Object key = ((Map.Entry) obj2).getKey();
                    Map.Entry entry = (Map.Entry) obj2;
                    linkedHashMap.put(key, new C21109417cP(entry.getValue(), ((C21117117de) entry.getKey()).LIZ(), true));
                }
                if (!LIZJ()) {
                    Iterator it = ((ArrayList) this.c).iterator();
                    while (it.hasNext()) {
                        C21114217dB c21114217dB = (C21114217dB) it.next();
                        c21114217dB.LIZ.LJIILIIL(new ALambdaS18S0600000_43(c21114217dB, linkedHashMap, this, obj, function1, c21117217df, 0));
                    }
                } else {
                    List<C21114217dB> list = this.c;
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator it2 = ((ArrayList) list).iterator();
                    while (it2.hasNext()) {
                        arrayList.add(((C21114217dB) it2.next()).LIZ);
                    }
                    for (C21118917dw c21118917dw : CollectionsKt___CollectionsKt.toSet(arrayList)) {
                        c21118917dw.getClass();
                        C21118817dv c21118817dv = new C21118817dv(c21118917dw);
                        List<C21114217dB> list2 = this.c;
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it3 = ((ArrayList) list2).iterator();
                        while (it3.hasNext()) {
                            Object next = it3.next();
                            if (Intrinsics.areEqual(((C21114217dB) next).LIZ, c21118917dw)) {
                                arrayList2.add(next);
                            }
                        }
                        Iterator it4 = arrayList2.iterator();
                        while (it4.hasNext()) {
                            C21114217dB c21114217dB2 = (C21114217dB) it4.next();
                            c21118817dv.LIZ.add(new ALambdaS10S0700000_43(c21114217dB2, c21118817dv, linkedHashMap, this, obj, function1, c21117217df, 0));
                            c21118817dv.LIZIZ = c21114217dB2.LIZJ;
                        }
                        c21118817dv.LIZ();
                    }
                }
                ((LinkedHashMap) c21117217df.LIZ).clear();
            } catch (Throwable th2) {
                th = th2;
                c21117217df.LIZIZ = true;
                Map<C21117117de<?, ?>, Object> map2 = c21117217df.LIZ;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map2.size()));
                for (Object obj3 : ((LinkedHashMap) map2).entrySet()) {
                    Object key2 = ((Map.Entry) obj3).getKey();
                    Map.Entry entry2 = (Map.Entry) obj3;
                    linkedHashMap2.put(key2, new C21109417cP(entry2.getValue(), ((C21117117de) entry2.getKey()).LIZ(), true));
                }
                if (!LIZJ()) {
                    Iterator it5 = ((ArrayList) this.c).iterator();
                    while (it5.hasNext()) {
                        C21114217dB c21114217dB3 = (C21114217dB) it5.next();
                        c21114217dB3.LIZ.LJIILIIL(new ALambdaS18S0600000_43(c21114217dB3, linkedHashMap2, this, obj, function1, c21117217df, 1));
                    }
                } else {
                    List<C21114217dB> list3 = this.c;
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                    Iterator it6 = ((ArrayList) list3).iterator();
                    while (it6.hasNext()) {
                        arrayList3.add(((C21114217dB) it6.next()).LIZ);
                    }
                    for (C21118917dw c21118917dw2 : CollectionsKt___CollectionsKt.toSet(arrayList3)) {
                        c21118917dw2.getClass();
                        C21118817dv c21118817dv2 = new C21118817dv(c21118917dw2);
                        List<C21114217dB> list4 = this.c;
                        ArrayList arrayList4 = new ArrayList();
                        Iterator it7 = ((ArrayList) list4).iterator();
                        while (it7.hasNext()) {
                            Object next2 = it7.next();
                            if (Intrinsics.areEqual(((C21114217dB) next2).LIZ, c21118917dw2)) {
                                arrayList4.add(next2);
                            }
                        }
                        Iterator it8 = arrayList4.iterator();
                        while (it8.hasNext()) {
                            C21114217dB c21114217dB4 = (C21114217dB) it8.next();
                            c21118817dv2.LIZ.add(new ALambdaS10S0700000_43(c21114217dB4, c21118817dv2, linkedHashMap2, this, obj, function1, c21117217df, 1));
                            c21118817dv2.LIZIZ = c21114217dB4.LIZJ;
                        }
                        c21118817dv2.LIZ();
                    }
                }
                ((LinkedHashMap) c21117217df.LIZ).clear();
                throw th;
            }
        } finally {
            lock.unlock();
        }
    }
}
