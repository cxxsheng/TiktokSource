package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.ug.sdk.luckycat.impl.lynx.Statistics;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS27S0600000_25;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0g6N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1156880g6N<T> {
    public static final /* synthetic */ int LJIIIZ = 0;
    public Statistics LIZ;
    public final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public final C778320UYh LIZJ;
    public T LIZLLL;
    public final TransmitHandler LJ;
    public final List<AbstractC1156890g6O<T>> LJFF;
    public final List<Function1<T, Unit>> LJI;
    public final List<Function1<C1156840g6J, Unit>> LJII;
    public final Function1<AbstractC1156890g6O<T>, Unit> LJIIIIZZ;

    public final boolean LIZIZ() {
        List<AbstractC1156890g6O<T>> list = this.LJFF;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            AbstractC1156890g6O abstractC1156890g6O = (AbstractC1156890g6O) it.next();
            boolean zLIZ = abstractC1156890g6O.LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(abstractC1156890g6O.LIZJ());
            sb.append(" is ready? ");
            sb.append(zLIZ);
            C1160410gC4.LIZJ("WaitTask", StringBuilderCache.release(sb));
            if (!zLIZ) {
                return false;
            }
        }
        return true;
    }

    public final void LIZJ(Statistics.Action action) {
        this.LIZIZ.set(false);
        Iterator<T> it = this.LJFF.iterator();
        while (it.hasNext()) {
            ((AbstractC1156890g6O) it.next()).LJFF();
        }
        Statistics statistics = this.LIZ;
        if (statistics != null) {
            statistics.LIZ(action);
        }
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0g6M] */
    public final void LIZ(final C1156790g6E c1156790g6E, final Statistics statistics) {
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        C1160410gC4.LIZJ("WaitTask", "start wait task");
        ?? r3 = new Runnable() { // from class: X.0g6M
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (atomicBoolean.compareAndSet(false, true)) {
                    this.a.LIZIZ.set(false);
                    this.a.LIZJ(Statistics.Action.SUCCESS);
                    for (Function1 function1 : this.a.LJI) {
                        T t2 = this.a.LIZLLL;
                        if (t2 == 0) {
                            Intrinsics.throwNpe();
                        }
                        function1.invoke(t2);
                    }
                }
            }
        };
        List<AbstractC1156890g6O<T>> list = this.LJFF;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((AbstractC1156890g6O) it.next()).LIZJ());
        }
        Object[] array = arrayList.toArray(new String[0]);
        if (array != null) {
            String[] strArr = (String[]) array;
            final C1156900g6P c1156900g6P = new C1156900g6P(r3, (String[]) Arrays.copyOf(strArr, strArr.length));
            Iterator<T> it2 = this.LJFF.iterator();
            while (it2.hasNext()) {
                final AbstractC1156890g6O abstractC1156890g6O = (AbstractC1156890g6O) it2.next();
                abstractC1156890g6O.LIZIZ = new Function0<Unit>() { // from class: com.bytedance.ug.sdk.luckycat.impl.lynx.queue.LynxWaitQueue$doStartLocked$$inlined$forEach$lambda$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:19:0x0076  */
                    @Override // kotlin.jvm.functions.Function0
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                        /*
                            r6 = this;
                            X.0g6N r0 = r3
                            kotlin.jvm.functions.Function1<X.0g6O<T>, kotlin.Unit> r1 = r0.LJIIIIZZ
                            if (r1 == 0) goto Lb
                            X.0g6O r0 = r2
                            r1.invoke(r0)
                        Lb:
                            com.bytedance.ug.sdk.luckycat.impl.lynx.Statistics r5 = r4
                            X.0g6O r0 = r2
                            java.lang.String r4 = r0.LIZJ()
                            long r2 = java.lang.System.currentTimeMillis()
                            long r0 = r5.LJ
                            long r2 = r2 - r0
                            java.util.Map<java.lang.String, java.lang.Long> r1 = r5.LIZIZ
                            java.lang.Long r0 = java.lang.Long.valueOf(r2)
                            r1.put(r4, r0)
                            X.0g6P r3 = r5
                            r4 = 1
                            java.lang.String[] r1 = new java.lang.String[r4]
                            X.0g6O r0 = r2
                            java.lang.String r0 = r0.LIZJ()
                            r2 = 0
                            r1[r2] = r0
                            r3.getClass()
                            r1 = r1[r2]
                            java.util.Map<java.lang.String, java.util.concurrent.atomic.AtomicBoolean> r0 = r3.LIZ
                            java.lang.Object r0 = r0.get(r1)
                            java.util.concurrent.atomic.AtomicBoolean r0 = (java.util.concurrent.atomic.AtomicBoolean) r0
                            if (r0 == 0) goto L43
                            r0.set(r4)
                        L43:
                            java.util.Map<java.lang.String, java.util.concurrent.atomic.AtomicBoolean> r1 = r3.LIZ
                            boolean r0 = r1.isEmpty()
                            if (r0 != 0) goto L6e
                            java.util.Set r0 = r1.entrySet()
                            java.util.Iterator r1 = r0.iterator()
                        L53:
                            boolean r0 = r1.hasNext()
                            if (r0 == 0) goto L6e
                            java.lang.Object r0 = r1.next()
                            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                            java.lang.Object r0 = r0.getValue()
                            java.util.concurrent.atomic.AtomicBoolean r0 = (java.util.concurrent.atomic.AtomicBoolean) r0
                            boolean r0 = r0.get()
                            if (r0 != 0) goto L53
                        L6b:
                            kotlin.Unit r0 = kotlin.Unit.INSTANCE
                            return r0
                        L6e:
                            java.util.concurrent.atomic.AtomicBoolean r0 = r3.LIZIZ
                            boolean r0 = r0.compareAndSet(r2, r4)
                            if (r0 == 0) goto L6b
                            java.lang.Runnable r0 = r3.LIZJ
                            r0.run()
                            goto L6b
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ug.sdk.luckycat.impl.lynx.queue.LynxWaitQueue$doStartLocked$$inlined$forEach$lambda$1.invoke():java.lang.Object");
                    }
                };
                abstractC1156890g6O.LIZJ = new ALambdaS27S0600000_25(abstractC1156890g6O, this, statistics, c1156900g6P, atomicBoolean, c1156790g6E, 0);
                abstractC1156890g6O.LIZ = new ALambdaS27S0600000_25(abstractC1156890g6O, this, statistics, c1156900g6P, atomicBoolean, c1156790g6E, 1);
                abstractC1156890g6O.LJ(c1156790g6E);
            }
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1156880g6N(List<? extends AbstractC1156890g6O<T>> list, List<? extends Function1<? super T, Unit>> list2, List<? extends Function1<? super C1156840g6J, Unit>> list3, Function1<? super Integer, Unit> function1, Function1<? super AbstractC1156890g6O<T>, Unit> function12) {
        this.LJFF = list;
        this.LJI = list2;
        this.LJII = list3;
        this.LJIIIIZZ = function12;
        this.LIZJ = new C778320UYh(list.size(), function1);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LynxWaitQueue_<init>_handler");
        this.LJ = transmitHandler;
    }
}
