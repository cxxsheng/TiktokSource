package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0neL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1447020neL implements InterfaceC1446960neF {
    public final String LIZ;
    public LinkedList<C1447040neN> LIZIZ;
    public final HashSet<InterfaceC1447060neP> LIZJ;
    public final HashSet<InterfaceC1447060neP> LIZLLL;
    public final TransmitHandler LJ;
    public final CompositeDisposable LJFF;

    public final void LJFF() {
        QmiHandler.removeCallbacksAndMessages2(this.LJ, null);
        this.LJFF.clear();
    }

    public final void LJI() {
        if (this.LIZIZ.isEmpty()) {
            ALogger.i(this.LIZ, "all task is completed.");
            return;
        }
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            C1447040neN c1447040neNLIZLLL = LIZLLL();
            if (c1447040neNLIZLLL != null) {
                this.LIZIZ.remove(c1447040neNLIZLLL);
                LJ(c1447040neNLIZLLL.LIZ);
                return;
            }
            return;
        }
        this.LJ.post(new Runnable() { // from class: X.0neM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1447040neN c1447040neNLIZLLL2 = this.a.LIZLLL();
                if (c1447040neNLIZLLL2 != null) {
                    this.a.LIZIZ.remove(c1447040neNLIZLLL2);
                    this.a.LJ(c1447040neNLIZLLL2.LIZ);
                }
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0040, code lost:
    
        if (r1 != null) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1447040neN LIZLLL() {
        /*
            r7 = this;
            java.util.LinkedList<X.0neN> r0 = r7.LIZIZ
            java.util.Iterator r6 = r0.iterator()
        L6:
            boolean r1 = r6.hasNext()
            r0 = 0
            if (r1 == 0) goto L44
            java.lang.Object r5 = r6.next()
            X.0neN r5 = (X.C1447040neN) r5
            java.util.ArrayList<X.0UhS> r0 = r5.LIZIZ
            java.util.Iterator r4 = r0.iterator()
        L19:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L43
            java.lang.Object r3 = r4.next()
            java.util.HashSet<X.0neP> r0 = r7.LIZLLL
            java.util.Iterator r2 = r0.iterator()
        L29:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L6
            java.lang.Object r1 = r2.next()
            r0 = r1
            X.0neP r0 = (X.InterfaceC1447060neP) r0
            X.0UhS r0 = r0.getName()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 == 0) goto L29
            if (r1 != 0) goto L19
            goto L6
        L43:
            return r5
        L44:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1447020neL.LIZLLL():X.0neN");
    }

    public C1447020neL(String tagName) {
        Intrinsics.checkNotNullParameter(tagName, "tagName");
        this.LIZ = tagName;
        this.LIZIZ = new LinkedList<>();
        this.LIZJ = new HashSet<>();
        this.LIZLLL = new HashSet<>();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PreviewStartLiveTaskExecutor_<init>_mainHandler");
        this.LJ = transmitHandler;
        this.LJFF = new CompositeDisposable();
    }

    @Override // X.InterfaceC1446960neF
    public final void LIZ(InterfaceC1447060neP stateTask) {
        Intrinsics.checkNotNullParameter(stateTask, "stateTask");
        String str = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(stateTask.getName());
        sb.append(" is success.");
        ALogger.i(str, StringBuilderCache.release(sb));
        this.LIZJ.remove(stateTask);
        this.LIZLLL.add(stateTask);
        LJI();
    }

    @Override // X.InterfaceC1446960neF
    public final void LIZIZ(AbstractC1446950neE stateTask) {
        Intrinsics.checkNotNullParameter(stateTask, "stateTask");
        String str = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(stateTask.getName());
        sb.append(" is error.");
        ALogger.i(str, StringBuilderCache.release(sb));
        InterfaceC1446990neI interfaceC1446990neI = stateTask.LIZ;
        if (interfaceC1446990neI != null) {
            interfaceC1446990neI.onError();
        }
        this.LIZJ.remove(stateTask);
        this.LIZLLL.add(stateTask);
    }

    public final void LJII(AbstractC783390UhS taskName) {
        C1447040neN next;
        InterfaceC1447060neP interfaceC1447060neP;
        InterfaceC1447060neP next2;
        C1446720ndr c1446720ndr;
        C1446720ndr c1446720ndr2;
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        Iterator<C1447040neN> it = this.LIZIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.LIZ.getName(), taskName)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1447040neN c1447040neN = next;
        if (c1447040neN != null) {
            interfaceC1447060neP = c1447040neN.LIZ;
        } else {
            interfaceC1447060neP = null;
        }
        if ((interfaceC1447060neP instanceof C1446720ndr) && (c1446720ndr2 = (C1446720ndr) interfaceC1447060neP) != null) {
            c1446720ndr2.LIZIZ(this);
        }
        Iterator<InterfaceC1447060neP> it2 = this.LIZJ.iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (Intrinsics.areEqual(next2.getName(), taskName)) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if ((next2 instanceof C1446720ndr) && (c1446720ndr = (C1446720ndr) next2) != null) {
            c1446720ndr.LIZIZ(this);
        }
    }

    public final void LJ(InterfaceC1447060neP interfaceC1447060neP) {
        Object objCreateFailure;
        Disposable disposable;
        Object objCreateFailure2;
        if (interfaceC1447060neP instanceof AbstractC1446950neE) {
            Intrinsics.checkNotNull(interfaceC1447060neP, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.corepath.base.AbsPreviewStateTask");
            AbstractC1446950neE abstractC1446950neE = (AbstractC1446950neE) interfaceC1447060neP;
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                objCreateFailure2 = abstractC1446950neE.LIZ(this);
                Result.m1866constructorimpl(objCreateFailure2);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.bro.corepath.PreviewStartLiveTaskExecutor", "invokeStateTask", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure2 = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure2);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure2);
            if (thM1869exceptionOrNullimpl != null) {
                String str = this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("run StateTask ");
                sb.append(abstractC1446950neE.getName());
                sb.append(" error. ");
                sb.append(thM1869exceptionOrNullimpl);
                ALogger.e(str, StringBuilderCache.release(sb));
                SafetyGuard.ensureNotReachHere(thM1869exceptionOrNullimpl, "LiveStateTaskExecutorError");
                objCreateFailure2 = new C1446940neD("default");
            }
            if (objCreateFailure2 instanceof C1446970neG) {
                if (!this.LIZLLL.contains(abstractC1446950neE)) {
                    this.LIZJ.add(abstractC1446950neE);
                    LJI();
                }
                Disposable disposable2 = abstractC1446950neE.LIZIZ;
                if (disposable2 != null) {
                    RxUtilKt.LIZIZ(disposable2, this.LJFF);
                }
            } else if (objCreateFailure2 instanceof C1446980neH) {
                LIZ(abstractC1446950neE);
            } else if (objCreateFailure2 instanceof C1446940neD) {
                LIZIZ(abstractC1446950neE);
                LJI();
            } else {
                throw new NoWhenBranchMatchedException();
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            ALogger.i(this.LIZ, "run state task " + abstractC1446950neE.getName() + " spending " + (jCurrentTimeMillis2 - jCurrentTimeMillis) + " ms, return " + objCreateFailure2.getClass().getSimpleName());
            return;
        }
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        try {
            interfaceC1447060neP.run();
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.l.bro.corepath.PreviewStartLiveTaskExecutor", "invokeTask", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl2 != null) {
            String str2 = this.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("run task ");
            sb2.append(interfaceC1447060neP.getName());
            sb2.append(" error. ");
            sb2.append(thM1869exceptionOrNullimpl2);
            ALogger.e(str2, StringBuilderCache.release(sb2));
            SafetyGuard.ensureNotReachHere(thM1869exceptionOrNullimpl2, "LiveTaskExecutorError");
        }
        if ((interfaceC1447060neP instanceof AbstractC1446010nci) && (disposable = ((AbstractC1446010nci) interfaceC1447060neP).LIZ) != null) {
            this.LJFF.add(disposable);
        }
        this.LIZJ.remove(interfaceC1447060neP);
        this.LIZLLL.add(interfaceC1447060neP);
        LJI();
        long jCurrentTimeMillis4 = System.currentTimeMillis();
        ALogger.i(this.LIZ, "run normal task " + interfaceC1447060neP.getName() + " spending " + (jCurrentTimeMillis4 - jCurrentTimeMillis3) + " ms.");
    }

    public final void LIZJ(List<? extends InterfaceC1447060neP> list, HashMap<InterfaceC1447060neP, ArrayList<AbstractC783390UhS>> map) {
        ArrayList<AbstractC783390UhS> arrayList;
        int iIntValue;
        int size;
        ArrayList<AbstractC783390UhS> arrayList2;
        List<? extends InterfaceC1447060neP> list2 = list;
        Intrinsics.checkNotNullParameter(list2, "list");
        String str = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("task size = ");
        ArrayList arrayList3 = (ArrayList) list2;
        sb.append(arrayList3.size());
        ALogger.i(str, StringBuilderCache.release(sb));
        if (map != null && !arrayList3.isEmpty()) {
            ArrayList arrayList4 = new ArrayList();
            HashMap map2 = new HashMap();
            LinkedList linkedList = new LinkedList();
            for (InterfaceC1447060neP interfaceC1447060neP : list2) {
                AbstractC783390UhS name = interfaceC1447060neP.getName();
                ArrayList<AbstractC783390UhS> arrayList5 = map.get(interfaceC1447060neP);
                if (arrayList5 != null) {
                    size = arrayList5.size();
                } else {
                    size = 0;
                }
                map2.put(name, Integer.valueOf(size));
                if (map.get(interfaceC1447060neP) == null || ((arrayList2 = map.get(interfaceC1447060neP)) != null && arrayList2.isEmpty())) {
                    linkedList.add(interfaceC1447060neP);
                }
            }
            while (!linkedList.isEmpty()) {
                InterfaceC1447060neP interfaceC1447060neP2 = (InterfaceC1447060neP) linkedList.poll();
                if (interfaceC1447060neP2 != null) {
                    arrayList4.add(interfaceC1447060neP2);
                    for (InterfaceC1447060neP interfaceC1447060neP3 : list2) {
                        ArrayList<AbstractC783390UhS> arrayList6 = map.get(interfaceC1447060neP3);
                        if (arrayList6 != null && arrayList6.contains(interfaceC1447060neP2.getName())) {
                            AbstractC783390UhS name2 = interfaceC1447060neP3.getName();
                            Integer num = (Integer) map2.get(name2);
                            if (num != null) {
                                iIntValue = num.intValue() - 1;
                            } else {
                                iIntValue = 0;
                            }
                            map2.put(name2, Integer.valueOf(iIntValue));
                            Integer num2 = (Integer) map2.get(name2);
                            if (num2 != null && num2.intValue() == 0) {
                                linkedList.add(interfaceC1447060neP3);
                            }
                        }
                    }
                }
            }
            if (arrayList4.size() != arrayList3.size()) {
                StringBuilder sb2 = new StringBuilder("Error : + ");
                List listMinus = CollectionsKt___CollectionsKt.minus((Iterable) list2, (Iterable) arrayList4);
                ArrayList arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listMinus, 10));
                Iterator it = listMinus.iterator();
                while (it.hasNext()) {
                    arrayList7.add(((InterfaceC1447060neP) it.next()).getName());
                }
                sb2.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList7, ", ", null, null, 0, null, null, 62, null));
                ALogger.e("topologicalSort", sb2.toString());
            } else {
                ALogger.e("topologicalSort", "Success.");
            }
            list2 = arrayList4;
        }
        if (list2.isEmpty()) {
            ALogger.i(this.LIZ, "sortList is empty");
            return;
        }
        String str2 = this.LIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("sorted task size = ");
        sb3.append(list2.size());
        ALogger.i(str2, StringBuilderCache.release(sb3));
        ArrayList arrayList8 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (InterfaceC1447060neP interfaceC1447060neP4 : list2) {
            if (map == null || (arrayList = map.get(interfaceC1447060neP4)) == null) {
                arrayList = new ArrayList<>();
            }
            arrayList8.add(new C1447040neN(interfaceC1447060neP4, arrayList));
        }
        this.LIZIZ = new LinkedList<>(arrayList8);
        LJI();
    }
}
