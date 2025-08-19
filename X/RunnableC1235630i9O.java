package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.squirtle.security.schedule.ThreadUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0i9O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1235630i9O implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1235610i9M a;
    public final /* synthetic */ String b;

    public RunnableC1235630i9O(C1235610i9M c1235610i9M, String str) {
        this.a = c1235610i9M;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        SortedMap sortedMap;
        Set<Map.Entry> setEntrySet;
        Object objCreateFailure;
        Object objCreateFailure2;
        C1235700i9V c1235700i9V = this.a.LIZLLL;
        c1235700i9V.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        try {
            Map<String, ?> all = c1235700i9V.LIZ.getAll();
            if (all != null) {
                sortedMap = MapsKt__MapsJVMKt.toSortedMap(all, new Comparator<String>() { // from class: X.02DM
                    /* JADX WARN: Removed duplicated region for block: B:23:0x0060  */
                    /* JADX WARN: Removed duplicated region for block: B:5:0x0017  */
                    @Override // java.util.Comparator
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final int compare(java.lang.String r18, java.lang.String r19) {
                        /*
                            r17 = this;
                            r0 = r19
                            r11 = r18
                            java.lang.String r11 = (java.lang.String) r11
                            java.lang.String r0 = (java.lang.String) r0
                            java.lang.String r10 = "_trace_node_"
                            java.lang.String r6 = "1"
                            java.lang.String r5 = "java/lang/Throwable"
                            java.lang.String r4 = "com13"
                            java.lang.String r3 = "c.b.squirtle.sec.ut.ComparatorFactory$KEVA_RECORD_CMP$1"
                            r2 = 1
                            r1 = 0
                            if (r11 == 0) goto L17
                            goto L19
                        L17:
                            r9 = r1
                            goto L38
                        L19:
                            java.lang.String[] r12 = new java.lang.String[]{r10}     // Catch: java.lang.Throwable -> L3c
                            r13 = 0
                            r15 = 6
                            r16 = 0
                            r14 = r13
                            java.util.List r7 = kotlin.text.StringsKt.split$default(r11, r12, r13, r14, r15, r16)     // Catch: java.lang.Throwable -> L3c
                            if (r7 == 0) goto L17
                            java.lang.Object r7 = r7.get(r2)     // Catch: java.lang.Throwable -> L3c
                            java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Throwable -> L3c
                            if (r7 == 0) goto L17
                            int r7 = java.lang.Integer.parseInt(r7)     // Catch: java.lang.Throwable -> L3c
                            java.lang.Integer r9 = java.lang.Integer.valueOf(r7)     // Catch: java.lang.Throwable -> L3c
                        L38:
                            kotlin.Result.m1866constructorimpl(r9)     // Catch: java.lang.Throwable -> L3c
                            goto L47
                        L3c:
                            r7 = move-exception
                            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r7, r3, r4, r5, r6)
                            java.lang.Object r9 = kotlin.ResultKt.createFailure(r7)
                            kotlin.Result.m1866constructorimpl(r9)
                        L47:
                            boolean r7 = kotlin.Result.m1872isFailureimpl(r9)
                            if (r7 == 0) goto L4e
                            r9 = r1
                        L4e:
                            java.lang.Integer r9 = (java.lang.Integer) r9
                            r8 = 2147483647(0x7fffffff, float:NaN)
                            if (r9 == 0) goto L5c
                            int r7 = r9.intValue()
                        L59:
                            if (r0 == 0) goto L60
                            goto L62
                        L5c:
                            r7 = 2147483647(0x7fffffff, float:NaN)
                            goto L59
                        L60:
                            r9 = r1
                            goto L81
                        L62:
                            java.lang.String[] r10 = new java.lang.String[]{r10}     // Catch: java.lang.Throwable -> L85
                            r11 = 0
                            r13 = 6
                            r14 = 0
                            r12 = r11
                            r9 = r0
                            java.util.List r0 = kotlin.text.StringsKt.split$default(r9, r10, r11, r12, r13, r14)     // Catch: java.lang.Throwable -> L85
                            if (r0 == 0) goto L60
                            java.lang.Object r0 = r0.get(r2)     // Catch: java.lang.Throwable -> L85
                            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L85
                            if (r0 == 0) goto L60
                            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.Throwable -> L85
                            java.lang.Integer r9 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L85
                        L81:
                            kotlin.Result.m1866constructorimpl(r9)     // Catch: java.lang.Throwable -> L85
                            goto L90
                        L85:
                            r0 = move-exception
                            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
                            java.lang.Object r9 = kotlin.ResultKt.createFailure(r0)
                            kotlin.Result.m1866constructorimpl(r9)
                        L90:
                            boolean r0 = kotlin.Result.m1872isFailureimpl(r9)
                            if (r0 != 0) goto L97
                            r1 = r9
                        L97:
                            java.lang.Integer r1 = (java.lang.Integer) r1
                            if (r1 == 0) goto L9f
                            int r8 = r1.intValue()
                        L9f:
                            if (r7 != r8) goto La3
                            r2 = 0
                        La2:
                            return r2
                        La3:
                            if (r7 > r8) goto La2
                            r2 = -1
                            return r2
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C02DM.compare(java.lang.Object, java.lang.Object):int");
                    }
                });
                if (sortedMap != null && (setEntrySet = sortedMap.entrySet()) != null) {
                    for (Map.Entry entry : setEntrySet) {
                        Object key = entry.getKey();
                        Intrinsics.checkExpressionValueIsNotNull(key, "entry.key");
                        if (StringsKt__StringsJVMKt.startsWith$default((String) key, "page_trace_node_", false, 2, null)) {
                            try {
                                Gson gson = C1242220iK1.LIZ;
                                objCreateFailure2 = (C1235410i92) C1242220iK1.LIZ(String.valueOf(entry.getValue()), C1235410i92.class);
                                Result.m1866constructorimpl(objCreateFailure2);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.squirtle.sec.nod.InletDataStore", "getNodesFromStorage", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure2 = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure2);
                            }
                            if (Result.m1872isFailureimpl(objCreateFailure2)) {
                                objCreateFailure2 = null;
                            }
                            C1235410i92 c1235410i92 = (C1235410i92) objCreateFailure2;
                            if (c1235410i92 != null) {
                                linkedHashSet.add(c1235410i92);
                            }
                        } else {
                            Object key2 = entry.getKey();
                            Intrinsics.checkExpressionValueIsNotNull(key2, "entry.key");
                            if (StringsKt__StringsJVMKt.startsWith$default((String) key2, "hybrid_trace_node_", false, 2, null)) {
                                try {
                                    Gson gson2 = C1242220iK1.LIZ;
                                    objCreateFailure = (C1235420i93) C1242220iK1.LIZ(String.valueOf(entry.getValue()), C1235420i93.class);
                                    Result.m1866constructorimpl(objCreateFailure);
                                } catch (Throwable th2) {
                                    CatcherTrace.reportThrowable(th2, "c.b.squirtle.sec.nod.InletDataStore", "getNodesFromStorage", "java/lang/Throwable", ProfileManager.VERSION);
                                    objCreateFailure = ResultKt.createFailure(th2);
                                    Result.m1866constructorimpl(objCreateFailure);
                                }
                                if (Result.m1872isFailureimpl(objCreateFailure)) {
                                    objCreateFailure = null;
                                }
                                C1235420i93 c1235420i93 = (C1235420i93) objCreateFailure;
                                if (c1235420i93 != null) {
                                    linkedHashSet.add(c1235420i93);
                                }
                            }
                        }
                    }
                }
            } else {
                sortedMap = null;
            }
            Result.m1866constructorimpl(sortedMap);
            obj = sortedMap;
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.squirtle.sec.nod.InletDataStore", "getNodesFromStorage", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure3 = ResultKt.createFailure(th3);
            Result.m1866constructorimpl(objCreateFailure3);
            obj = objCreateFailure3;
        }
        Result.m1869exceptionOrNullimpl(obj);
        final List list = CollectionsKt___CollectionsKt.toList(linkedHashSet);
        if (!list.isEmpty()) {
            AtomicInteger atomicInteger = ThreadUtils.LIZ;
            ThreadUtils.LIZLLL(new Runnable() { // from class: X.0i9J
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Object objCreateFailure4;
                    boolean z = C1235550i9G.LIZ;
                    List list2 = list;
                    String str = this.a.b;
                    if (!list2.isEmpty()) {
                        Iterator<InterfaceC1235570i9I> it = C1235550i9G.LIZJ.iterator();
                        while (it.hasNext()) {
                            try {
                                it.next().LIZ(str, list2);
                                objCreateFailure4 = Unit.INSTANCE;
                                Result.m1866constructorimpl(objCreateFailure4);
                            } catch (Throwable th4) {
                                CatcherTrace.reportThrowable(th4, "c.b.squirtle.sec.mon.RouteEventCollector", "er", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure4 = ResultKt.createFailure(th4);
                                Result.m1866constructorimpl(objCreateFailure4);
                            }
                            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure4);
                            if (thM1869exceptionOrNullimpl != null) {
                                C1235250i8m.LIZ("RouteEventCollector", "consume failed", thM1869exceptionOrNullimpl);
                            }
                        }
                    }
                }
            });
            C1235700i9V c1235700i9V2 = this.a.LIZLLL;
            c1235700i9V2.getClass();
            c1235700i9V2.LIZIZ = new AtomicInteger();
            try {
                c1235700i9V2.LIZ.clear();
                ((LinkedHashMap) c1235700i9V2.LIZJ).clear();
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th4) {
                CatcherTrace.reportThrowable(th4, "c.b.squirtle.sec.nod.InletDataStore", "clearStorageCache", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th4));
            }
        }
    }
}
