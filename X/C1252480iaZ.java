package X;

import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS41S0001000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0iaZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1252480iaZ implements WeakHandler.IHandler, InterfaceC2209471BSs, ByteXGenericLifecycleObserver {
    public static final C1252480iaZ a = new C1252480iaZ();
    public static final C1252380iaP b = new C1252380iaP();
    public static final WeakHandler c;
    public static long d;
    public static long e;
    public static final ArrayList<C1252490iaa> f;
    public static final Calendar g;
    public static final HashMap<Integer, Long> h;
    public static final HashMap<Integer, Long> i;
    public static final HashMap<Integer, Boolean> j;
    public static final ArrayList<InterfaceC1000603ov> k;
    public static final Keva l;

    /* renamed from: m, reason: collision with root package name */
    public static final boolean f3108m;
    public static AbstractC21647719h2 n;
    public static final C1000503ou o;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_START) {
            resumeListener();
        } else if (event == Lifecycle.Event.ON_STOP) {
            suspendListener();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            clearAndStore();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void clearAndStore() {
        QmiHandler.removeMessages2(c, 1);
        Iterator<C1252490iaa> it = f.iterator();
        while (it.hasNext()) {
            QmiHandler.removeMessages2(c, it.next().LIZ + 2);
        }
        f.clear();
        Iterator<InterfaceC1000603ov> it2 = k.iterator();
        while (it2.hasNext()) {
            it2.next().onDestroy();
        }
    }

    static {
        long jLongValue;
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        C1252480iaZ c1252480iaZ = a;
        WeakHandler weakHandler = new WeakHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, c1252480iaZ);
        QmiHandler.setName2(weakHandler, "MainActivityShowTimer_<clinit>_handler");
        c = weakHandler;
        f = new ArrayList<>();
        Calendar calendar = Calendar.getInstance();
        g = calendar;
        h = new HashMap<>();
        i = new HashMap<>();
        j = new HashMap<>();
        k = new ArrayList<>();
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("in_burn", 0);
        l = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
        f3108m = true;
        o = C1000503ou.a;
        long j2 = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getLong("MainActivityTimerStoredTime", 0L);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(j2);
        if (calendar2.get(1) != calendar.get(1) || calendar2.get(6) != calendar.get(6)) {
            f3108m = false;
        }
        c1252480iaZ.getClass();
        Set<String> stringSet = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getStringSet("MainActivityTimers", null);
        if (stringSet != null) {
            for (String str : stringSet) {
                Intrinsics.checkNotNull(str);
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                listSplit$default.size();
                Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull((String) listSplit$default.get(0));
                if (intOrNull != null) {
                    HashMap<Integer, Long> map = i;
                    Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull((String) listSplit$default.get(1));
                    if (longOrNull != null) {
                        jLongValue = longOrNull.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    map.put(intOrNull, Long.valueOf(jLongValue));
                    j.put(intOrNull, Boolean.valueOf(Boolean.parseBoolean((String) listSplit$default.get(2))));
                }
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final void resumeListener() {
        C1252380iaP c1252380iaP = b;
        c1252380iaP.LIZJ = 0L;
        c1252380iaP.LIZIZ = false;
        C212727186o.LIZIZ(true, "This stopwatch is already running.");
        c1252380iaP.LIZIZ = true;
        c1252380iaP.LIZ.getClass();
        c1252380iaP.LIZLLL = System.nanoTime();
        c.sendEmptyMessageDelayed(1, 6000L);
        d = 0L;
        e = 0L;
        ArrayList<C1252490iaa> arrayList = f;
        ArrayList arrayList2 = new ArrayList();
        Iterator<C1252490iaa> it = arrayList.iterator();
        while (it.hasNext()) {
            C1252490iaa next = it.next();
            if (next.LIZLLL == 0) {
                arrayList2.add(next);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            C1252490iaa c1252490iaa = (C1252490iaa) it2.next();
            Long l2 = h.get(Integer.valueOf(c1252490iaa.LIZ));
            if (l2 != null) {
                c1252490iaa.LIZIZ = l2.longValue();
            }
        }
        LJFF(true);
        Iterator<InterfaceC1000603ov> it3 = k.iterator();
        while (it3.hasNext()) {
            it3.next().onResume();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void suspendListener() {
        long jConvert;
        C1252380iaP c1252380iaP = b;
        if (c1252380iaP.LIZIZ) {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            c1252380iaP.LIZ.getClass();
            jConvert = timeUnit.convert((System.nanoTime() - c1252380iaP.LIZLLL) + c1252380iaP.LIZJ, TimeUnit.NANOSECONDS);
        } else {
            jConvert = 0;
        }
        if (c1252380iaP.LIZIZ) {
            c1252380iaP.LIZ.getClass();
            long jNanoTime = System.nanoTime();
            C212727186o.LIZIZ(c1252380iaP.LIZIZ, "This stopwatch is already stopped.");
            c1252380iaP.LIZIZ = false;
            c1252380iaP.LIZJ += jNanoTime - c1252380iaP.LIZLLL;
        }
        d = jConvert;
        e += jConvert;
        QmiHandler.removeMessages2(c, 1);
        Iterator<C1252490iaa> it = f.iterator();
        while (it.hasNext()) {
            QmiHandler.removeMessages2(c, it.next().LIZ + 2);
        }
        LJFF(false);
        Keva keva = l;
        keva.storeLong("MainActivityTimerStoredTime", g.getTimeInMillis());
        Set<String> stringSet = keva.getStringSet("MainActivityTimers", new LinkedHashSet());
        if (stringSet == null) {
            stringSet = new LinkedHashSet<>();
        }
        ArrayList<C1252490iaa> arrayList = f;
        ArrayList arrayList2 = new ArrayList();
        Iterator<C1252490iaa> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            C1252490iaa next = it2.next();
            if (next.LIZLLL >= 1) {
                arrayList2.add(next);
            }
        }
        Iterator<String> it3 = stringSet.iterator();
        while (it3.hasNext()) {
            String next2 = it3.next();
            Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) next2, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
            listSplit$default.size();
            Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull((String) listSplit$default.get(0));
            if (intOrNull != null) {
                Iterator it4 = arrayList2.iterator();
                while (true) {
                    if (it4.hasNext()) {
                        Object next3 = it4.next();
                        if (intOrNull.intValue() == ((C1252490iaa) next3).LIZ) {
                            if (next3 != null) {
                                it3.remove();
                            }
                        }
                    }
                }
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it5 = arrayList2.iterator();
        while (it5.hasNext()) {
            C1252490iaa c1252490iaa = (C1252490iaa) it5.next();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c1252490iaa.LIZ);
            sb.append(',');
            sb.append(c1252490iaa.LIZIZ);
            sb.append(',');
            sb.append(c1252490iaa.LJI);
            arrayList3.add(StringBuilderCache.release(sb));
        }
        stringSet.addAll(arrayList3);
        Iterator<String> it6 = stringSet.iterator();
        while (it6.hasNext()) {
            it6.next();
        }
        l.storeStringSet("MainActivityTimers", stringSet);
        ArrayList<C1252490iaa> arrayList4 = f;
        ArrayList arrayList5 = new ArrayList();
        Iterator<C1252490iaa> it7 = arrayList4.iterator();
        while (it7.hasNext()) {
            C1252490iaa next4 = it7.next();
            if (next4.LIZLLL == 0) {
                arrayList5.add(next4);
            }
        }
        Iterator it8 = arrayList5.iterator();
        while (it8.hasNext()) {
            Function1<Long, Unit> function1 = ((C1252490iaa) it8.next()).LJFF;
            if (function1 != null) {
                function1.invoke(Long.valueOf(e));
            }
        }
        Iterator<InterfaceC1000603ov> it9 = k.iterator();
        while (it9.hasNext()) {
            it9.next().onPause();
        }
    }

    public static void LIZ(InterfaceC1000603ov lifecycleObserver) {
        Intrinsics.checkNotNullParameter(lifecycleObserver, "lifecycleObserver");
        ArrayList<InterfaceC1000603ov> arrayList = k;
        if (!arrayList.contains(lifecycleObserver)) {
            arrayList.add(lifecycleObserver);
        }
    }

    public static void LJFF(boolean z) {
        Iterator<C1252490iaa> it = f.iterator();
        while (it.hasNext()) {
            C1252490iaa next = it.next();
            next.LIZIZ -= d;
            if (z) {
                a.getClass();
                LIZLLL(next);
            }
        }
    }

    public static void LIZIZ(C1252490iaa observer) {
        long jNanoTime;
        Intrinsics.checkNotNullParameter(observer, "observer");
        h.put(Integer.valueOf(observer.LIZ), Long.valueOf(observer.LIZIZ));
        LIZJ(observer, true);
        int i2 = observer.LIZ;
        ArrayList<C1252490iaa> arrayList = f;
        CollectionsKt__MutableCollectionsKt.removeAll((List) arrayList, (Function1) new ALambdaS41S0001000_27(i2, 0));
        observer.LJI = false;
        int i3 = observer.LIZ;
        long j2 = observer.LIZIZ;
        Function0<Unit> onTimerEvent = observer.LIZJ;
        int i4 = observer.LIZLLL;
        boolean z = observer.LJ;
        Function1<Long, Unit> function1 = observer.LJFF;
        Intrinsics.checkNotNullParameter(onTimerEvent, "onTimerEvent");
        arrayList.add(new C1252490iaa(i3, j2, onTimerEvent, i4, z, (Function1<? super Long, Unit>) function1, false));
        QmiHandler.removeMessages2(c, observer.LIZ + 2);
        C1252380iaP c1252380iaP = b;
        if (c1252380iaP.LIZIZ && !LIZLLL(observer)) {
            long j3 = observer.LIZIZ;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            if (c1252380iaP.LIZIZ) {
                c1252380iaP.LIZ.getClass();
                jNanoTime = (System.nanoTime() - c1252380iaP.LIZLLL) + c1252380iaP.LIZJ;
            } else {
                jNanoTime = c1252380iaP.LIZJ;
            }
            observer.LIZIZ = j3 + timeUnit.convert(jNanoTime, TimeUnit.NANOSECONDS);
        }
    }

    public static boolean LIZLLL(C1252490iaa c1252490iaa) {
        boolean z;
        long j2 = c1252490iaa.LIZIZ;
        if (1 <= j2 && j2 < 6000) {
            z = true;
        } else {
            z = false;
        }
        if (z || (j2 < 0 && !c1252490iaa.LJI)) {
            WeakHandler weakHandler = c;
            if (!QmiHandler.hasMessages2(weakHandler, c1252490iaa.LIZ + 2)) {
                Message messageObtain = Message.obtain();
                messageObtain.obj = Integer.valueOf(c1252490iaa.LIZ);
                messageObtain.what = c1252490iaa.LIZ + 2;
                weakHandler.sendMessageDelayed(messageObtain, Math.max(c1252490iaa.LIZIZ, 0L));
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        long jConvert;
        if (message != null) {
            if (message.what == 1) {
                C1252380iaP c1252380iaP = b;
                if (c1252380iaP.LIZIZ) {
                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                    c1252380iaP.LIZ.getClass();
                    jConvert = timeUnit.convert((System.nanoTime() - c1252380iaP.LIZLLL) + c1252380iaP.LIZJ, TimeUnit.NANOSECONDS);
                } else {
                    jConvert = 0;
                }
                d = jConvert;
                e += jConvert;
                LJFF(true);
                c1252380iaP.LIZJ = 0L;
                c1252380iaP.LIZIZ = false;
                C212727186o.LIZIZ(true, "This stopwatch is already running.");
                c1252380iaP.LIZIZ = true;
                c1252380iaP.LIZ.getClass();
                c1252380iaP.LIZLLL = System.nanoTime();
                c.sendEmptyMessageDelayed(1, 6000L);
                d = 0L;
                return;
            }
            C1252490iaa c1252490iaa = null;
            if (message == null || message.obj == null || !(message.obj instanceof Integer)) {
                return;
            }
            Iterator<C1252490iaa> it = f.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C1252490iaa next = it.next();
                int i2 = next.LIZ;
                Object obj = message.obj;
                if ((obj instanceof Integer) && i2 == ((Number) obj).intValue()) {
                    c1252490iaa = next;
                    break;
                }
            }
            C1252490iaa c1252490iaa2 = c1252490iaa;
            if (c1252490iaa2 == null) {
                return;
            }
            c1252490iaa2.LJI = true;
            Function0<Unit> function0 = c1252490iaa2.LIZJ;
            if (function0 != null) {
                function0.invoke();
            }
            if (!c1252490iaa2.LJ) {
                return;
            }
            HashMap<Integer, Long> map = h;
            if (map.get(Integer.valueOf(c1252490iaa2.LIZ)) == null) {
                return;
            }
            c1252490iaa2.LJI = false;
            Long l2 = map.get(Integer.valueOf(c1252490iaa2.LIZ));
            Intrinsics.checkNotNull(l2);
            c1252490iaa2.LIZIZ = l2.longValue();
            LIZIZ(c1252490iaa2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0051 A[PHI: r3
      0x0051: PHI (r3v3 long) = (r3v2 long), (r3v4 long) binds: [B:19:0x004a, B:7:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZJ(X.C1252490iaa r8, boolean r9) {
        /*
            java.util.HashMap<java.lang.Integer, java.lang.Long> r1 = X.C1252480iaZ.i
            int r0 = r8.LIZ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r7 = r1.get(r0)
            java.lang.Long r7 = (java.lang.Long) r7
            java.util.HashMap<java.lang.Integer, java.lang.Boolean> r1 = X.C1252480iaZ.j
            int r0 = r8.LIZ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r6 = r1.get(r0)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            long r3 = r8.LIZIZ
            boolean r1 = r8.LJI
            r5 = 0
            if (r7 == 0) goto L32
            int r2 = r8.LIZLLL
            r0 = 2
            if (r2 <= r0) goto L40
            long r3 = r7.longValue()
            if (r6 == 0) goto L51
            boolean r1 = r6.booleanValue()
        L32:
            if (r9 == 0) goto L38
            r8.LIZIZ = r3
            r8.LJI = r1
        L38:
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 > 0) goto L3f
            r5 = 1
        L3f:
            return r5
        L40:
            if (r2 != r0) goto L32
            boolean r0 = X.C1252480iaZ.f3108m
            if (r0 == 0) goto L32
            long r3 = r7.longValue()
            if (r6 == 0) goto L51
            boolean r1 = r6.booleanValue()
            goto L32
        L51:
            r1 = 0
            goto L32
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1252480iaZ.LIZJ(X.0iaa, boolean):boolean");
    }

    public final void LJ(String str, String str2, boolean z, boolean z2) {
        Iterator<InterfaceC1000603ov> it = k.iterator();
        while (it.hasNext()) {
            it.next().LIZJ(str2);
        }
    }

    @Override // X.InterfaceC2209471BSs
    public final void LJJLJLI(String str, String str2, boolean z, boolean z2, Bundle bundle) {
        LJ(str, str2, z, z2);
    }
}
