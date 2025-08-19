package X;

import Y.AComparatorS98S0000000_49;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.android.live.middlelayer.alog.ILiveALogService;
import com.bytedance.android.livesdk.room.Task.LiveTaskException;
import com.bytedance.android.livesdk.room.Task.api.LiveTaskType;
import com.bytedance.android.livesdk.room.Task.base.LiveTask;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dn7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2270461Dn7 {
    public C2270461Dn7() {
        new HashMap();
    }

    public static void LIZ(String nodeName, List list, C04Q3 c04q3) {
        int iIntValue;
        int size;
        Intrinsics.checkNotNullParameter(nodeName, "nodeName");
        Intrinsics.checkNotNullParameter(list, "list");
        if (!TextUtils.isEmpty(nodeName) && !list.isEmpty()) {
            C2270481Dn9 c2270481Dn9 = new C2270481Dn9();
            c2270481Dn9.LIZ = nodeName;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                LiveTask liveTask = (LiveTask) it.next();
                Intrinsics.checkNotNullParameter(liveTask, "liveTask");
                ((ArrayList) c2270481Dn9.LIZIZ).add(liveTask);
                liveTask.LIZIZ();
                c2270481Dn9.LJII.incrementAndGet();
            }
            c2270481Dn9.LJIIIIZZ.add(c04q3);
            List<LiveTask> list2 = c2270481Dn9.LIZIZ;
            Map<String, LiveTask> taskMap = c2270481Dn9.LIZJ;
            Map<String, ArrayList<LiveTask>> taskChildMap = c2270481Dn9.LIZLLL;
            Intrinsics.checkNotNullParameter(list2, "list");
            Intrinsics.checkNotNullParameter(taskMap, "taskMap");
            Intrinsics.checkNotNullParameter(taskChildMap, "taskChildMap");
            ArrayList arrayList = new ArrayList();
            ArrayDeque arrayDeque = new ArrayDeque();
            HashMap map = new HashMap();
            ArrayList arrayList2 = new ArrayList();
            C2270451Dn6 c2270451Dn6 = C937230aO6.LIZ;
            if (c2270451Dn6 != null && c2270451Dn6.LIZ() && c2270451Dn6.LIZJ()) {
                ArrayList arrayList3 = (ArrayList) list2;
                if (arrayList3.size() > 1) {
                    CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList3, new AComparatorS98S0000000_49(2));
                }
            }
            ArrayList arrayList4 = (ArrayList) list2;
            Iterator it2 = arrayList4.iterator();
            while (it2.hasNext()) {
                LiveTask liveTask2 = (LiveTask) it2.next();
                String strTaskID = liveTask2.taskID();
                if (!map.containsKey(strTaskID)) {
                    arrayList2.add(strTaskID);
                    List<String> listLIZLLL = liveTask2.LIZLLL();
                    if (listLIZLLL != null) {
                        size = listLIZLLL.size();
                    } else {
                        size = 0;
                    }
                    map.put(strTaskID, Integer.valueOf(size));
                    ((HashMap) taskMap).put(strTaskID, liveTask2);
                    if (size == 0) {
                        arrayDeque.offer(liveTask2);
                    }
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("task is repeat, the task ID： ");
                    sb.append(strTaskID);
                    throw new LiveTaskException(StringBuilderCache.release(sb));
                }
            }
            Iterator it3 = arrayList4.iterator();
            while (it3.hasNext()) {
                LiveTask liveTask3 = (LiveTask) it3.next();
                List<String> listLIZLLL2 = liveTask3.LIZLLL();
                if (listLIZLLL2 != null) {
                    for (String str : listLIZLLL2) {
                        if (arrayList2.contains(str)) {
                            HashMap map2 = (HashMap) taskChildMap;
                            ArrayList arrayList5 = (ArrayList) map2.get(str);
                            if (arrayList5 == null) {
                                arrayList5 = new ArrayList();
                            }
                            arrayList5.add(liveTask3);
                            map2.put(str, arrayList5);
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("the task ");
                            sb2.append(liveTask3.taskID());
                            sb2.append(" depends ");
                            sb2.append(str);
                            sb2.append(" not found！");
                            throw new LiveTaskException(StringBuilderCache.release(sb2));
                        }
                    }
                }
            }
            while (!arrayDeque.isEmpty()) {
                LiveTask liveTask4 = (LiveTask) arrayDeque.pop();
                arrayList.add(liveTask4);
                ArrayList arrayList6 = (ArrayList) ((HashMap) taskChildMap).get(liveTask4.taskID());
                if (arrayList6 != null) {
                    Iterator it4 = arrayList6.iterator();
                    while (it4.hasNext()) {
                        LiveTask liveTask5 = (LiveTask) it4.next();
                        String strTaskID2 = liveTask5.taskID();
                        Integer num = (Integer) map.get(strTaskID2);
                        if (num != null) {
                            iIntValue = num.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        int i = iIntValue - 1;
                        if (i == 0) {
                            arrayDeque.offer(liveTask5);
                        }
                        map.put(strTaskID2, Integer.valueOf(i));
                    }
                }
            }
            if (arrayList4.size() == arrayList.size()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Node:::  ");
                sb3.append(c2270481Dn9.LIZ);
                sb3.append(" ，拓扑排序后 :  ");
                StringBuilder sb4 = new StringBuilder(StringBuilderCache.release(sb3));
                Iterator it5 = arrayList.iterator();
                while (it5.hasNext()) {
                    LiveTask liveTask6 = (LiveTask) it5.next();
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(liveTask6.taskID());
                    sb5.append(" -> ");
                    sb4.append(StringBuilderCache.release(sb5));
                }
                C2270521DnD c2270521DnD = C2270521DnD.LIZ;
                String string = sb4.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                c2270521DnD.getClass();
                ILiveALogService iLiveALogServiceLJFF = C936980aNh.LJFF();
                if (iLiveALogServiceLJFF != null) {
                    iLiveALogServiceLJFF.i("LIVE_TASK_LOG", string);
                }
                Iterator it6 = arrayList.iterator();
                while (it6.hasNext()) {
                    LiveTask liveTask7 = (LiveTask) it6.next();
                    if (liveTask7.taskType() == LiveTaskType.ASYNC) {
                        ((ArrayList) c2270481Dn9.LJFF).add(liveTask7);
                    } else {
                        ((ArrayList) c2270481Dn9.LJ).add(liveTask7);
                    }
                }
                c2270481Dn9.LJI = new CountDownLatch(c2270481Dn9.LJII.get());
                final C2270471Dn8 c2270471Dn8 = new C2270471Dn8(c2270481Dn9);
                C2270511DnC c2270511DnC = c2270471Dn8.LJIIIZ;
                c2270511DnC.getClass();
                c2270511DnC.LIZJ = System.currentTimeMillis();
                C2270521DnD c2270521DnD2 = C2270521DnD.LIZ;
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("Group: ");
                sb6.append(c2270511DnC.LIZ);
                sb6.append(":::::   group start execute time  :  ");
                sb6.append(c2270511DnC.LIZJ);
                String strRelease = StringBuilderCache.release(sb6);
                c2270521DnD2.getClass();
                C2270521DnD.LIZ(strRelease);
                Iterator<InterfaceC2270541DnF> it7 = c2270471Dn8.LJIIIIZZ.iterator();
                while (it7.hasNext()) {
                    it7.next().LIZ();
                }
                Iterator it8 = ((ArrayList) c2270471Dn8.LJFF).iterator();
                while (it8.hasNext()) {
                    final LiveTask liveTask8 = (LiveTask) it8.next();
                    c2270471Dn8.LIZ.execute(new Runnable(c2270471Dn8, liveTask8) { // from class: X.1Dn5
                        public CallbackRunnable _d_p;
                        public final C2270471Dn8 a;
                        public final LiveTask b;
                        public final boolean c;

                        /* JADX WARN: Removed duplicated region for block: B:16:0x0044  */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void LIZ() {
                            /*
                                r5 = this;
                                java.lang.Thread r0 = com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy.currentThread()
                                long r2 = r0.getId()
                                boolean r0 = r5.c
                                if (r0 == 0) goto L44
                                boolean r0 = com.bytedance.common.jato.Jato.isInited()
                                if (r0 == 0) goto L44
                                com.bytedance.android.livesdk.room.Task.base.LiveTask r0 = r5.b
                                com.bytedance.android.livesdk.room.Task.api.LiveTaskType r1 = r0.taskType()
                                com.bytedance.android.livesdk.room.Task.api.LiveTaskType r0 = com.bytedance.android.livesdk.room.Task.api.LiveTaskType.BOOT
                                r4 = 1
                                if (r1 != r0) goto L35
                                int r0 = (int) r2
                                com.bytedance.common.jato.Jato.bindBigCore(r0)
                                r0 = 500(0x1f4, double:2.47E-321)
                                com.bytedance.common.jato.Jato.tryCpuBoost(r0)
                            L26:
                                com.bytedance.android.livesdk.room.Task.base.LiveTask r0 = r5.b
                                r0.run()
                                if (r4 == 0) goto L34
                                int r0 = (int) r2
                                com.bytedance.common.jato.Jato.resetCoreBind(r0)
                                com.bytedance.common.jato.Jato.releaseBoost()
                            L34:
                                return
                            L35:
                                com.bytedance.android.livesdk.room.Task.base.LiveTask r0 = r5.b
                                com.bytedance.android.livesdk.room.Task.api.LiveTaskType r1 = r0.taskType()
                                com.bytedance.android.livesdk.room.Task.api.LiveTaskType r0 = com.bytedance.android.livesdk.room.Task.api.LiveTaskType.POST
                                if (r1 != r0) goto L44
                                int r0 = (int) r2
                                com.bytedance.common.jato.Jato.bindLittleCore(r0)
                                goto L26
                            L44:
                                r4 = 0
                                goto L26
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.RunnableC2270441Dn5.LIZ():void");
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.b.getClass();
                            LiveTask liveTask9 = this.b;
                            synchronized (liveTask9) {
                                if (liveTask9.LIZ == null) {
                                    liveTask9.LIZ = new CountDownLatch(liveTask9.LIZLLL().size());
                                }
                            }
                            CountDownLatch countDownLatch = null;
                            if (liveTask9.LIZLLL > 0) {
                                CountDownLatch countDownLatch2 = liveTask9.LIZ;
                                if (countDownLatch2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("countDownLatch");
                                } else {
                                    countDownLatch = countDownLatch2;
                                }
                                countDownLatch.await(liveTask9.LIZLLL, TimeUnit.MILLISECONDS);
                            } else {
                                CountDownLatch countDownLatch3 = liveTask9.LIZ;
                                if (countDownLatch3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("countDownLatch");
                                } else {
                                    countDownLatch = countDownLatch3;
                                }
                                countDownLatch.await();
                            }
                            this.b.LIZ();
                            try {
                                try {
                                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                                    LIZ();
                                    this.a.LIZ(SystemClock.elapsedRealtime() - jElapsedRealtime, this.b.taskID());
                                    this.b.LJFF();
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.li.r.tas15.exe5.LiveNodeTaskRunnable", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                    this.b.LIZJ(e);
                                    C2270521DnD c2270521DnD3 = C2270521DnD.LIZ;
                                    String stackTraceString = Log.getStackTraceString(e);
                                    Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
                                    c2270521DnD3.getClass();
                                    C2270521DnD.LIZIZ(stackTraceString);
                                    C937020aNl.LIZ(e, "3", null, this.b.taskID(), null, null, null);
                                }
                            } finally {
                                this.a.LIZIZ(this.b);
                            }
                        }

                        {
                            Intrinsics.checkNotNullParameter(c2270471Dn8, "node");
                            Intrinsics.checkNotNullParameter(liveTask8, "task");
                            this.a = c2270471Dn8;
                            this.b = liveTask8;
                            C2270451Dn6 c2270451Dn62 = C937230aO6.LIZ;
                            this.c = c2270451Dn62 != null && c2270451Dn62.LIZ() && c2270451Dn62.LIZIZ();
                        }
                    });
                }
                Iterator it9 = ((ArrayList) c2270471Dn8.LJ).iterator();
                while (it9.hasNext()) {
                    final LiveTask liveTask9 = (LiveTask) it9.next();
                    new Runnable(c2270471Dn8, liveTask9) { // from class: X.1Dn5
                        public CallbackRunnable _d_p;
                        public final C2270471Dn8 a;
                        public final LiveTask b;
                        public final boolean c;

                        public final void LIZ() {
                            /*
                                this = this;
                                java.lang.Thread r0 = com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy.currentThread()
                                long r2 = r0.getId()
                                boolean r0 = r5.c
                                if (r0 == 0) goto L44
                                boolean r0 = com.bytedance.common.jato.Jato.isInited()
                                if (r0 == 0) goto L44
                                com.bytedance.android.livesdk.room.Task.base.LiveTask r0 = r5.b
                                com.bytedance.android.livesdk.room.Task.api.LiveTaskType r1 = r0.taskType()
                                com.bytedance.android.livesdk.room.Task.api.LiveTaskType r0 = com.bytedance.android.livesdk.room.Task.api.LiveTaskType.BOOT
                                r4 = 1
                                if (r1 != r0) goto L35
                                int r0 = (int) r2
                                com.bytedance.common.jato.Jato.bindBigCore(r0)
                                r0 = 500(0x1f4, double:2.47E-321)
                                com.bytedance.common.jato.Jato.tryCpuBoost(r0)
                            L26:
                                com.bytedance.android.livesdk.room.Task.base.LiveTask r0 = r5.b
                                r0.run()
                                if (r4 == 0) goto L34
                                int r0 = (int) r2
                                com.bytedance.common.jato.Jato.resetCoreBind(r0)
                                com.bytedance.common.jato.Jato.releaseBoost()
                            L34:
                                return
                            L35:
                                com.bytedance.android.livesdk.room.Task.base.LiveTask r0 = r5.b
                                com.bytedance.android.livesdk.room.Task.api.LiveTaskType r1 = r0.taskType()
                                com.bytedance.android.livesdk.room.Task.api.LiveTaskType r0 = com.bytedance.android.livesdk.room.Task.api.LiveTaskType.POST
                                if (r1 != r0) goto L44
                                int r0 = (int) r2
                                com.bytedance.common.jato.Jato.bindLittleCore(r0)
                                goto L26
                            L44:
                                r4 = 0
                                goto L26
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.RunnableC2270441Dn5.LIZ():void");
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.b.getClass();
                            LiveTask liveTask92 = this.b;
                            synchronized (liveTask92) {
                                if (liveTask92.LIZ == null) {
                                    liveTask92.LIZ = new CountDownLatch(liveTask92.LIZLLL().size());
                                }
                            }
                            CountDownLatch countDownLatch = null;
                            if (liveTask92.LIZLLL > 0) {
                                CountDownLatch countDownLatch2 = liveTask92.LIZ;
                                if (countDownLatch2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("countDownLatch");
                                } else {
                                    countDownLatch = countDownLatch2;
                                }
                                countDownLatch.await(liveTask92.LIZLLL, TimeUnit.MILLISECONDS);
                            } else {
                                CountDownLatch countDownLatch3 = liveTask92.LIZ;
                                if (countDownLatch3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("countDownLatch");
                                } else {
                                    countDownLatch = countDownLatch3;
                                }
                                countDownLatch.await();
                            }
                            this.b.LIZ();
                            try {
                                try {
                                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                                    LIZ();
                                    this.a.LIZ(SystemClock.elapsedRealtime() - jElapsedRealtime, this.b.taskID());
                                    this.b.LJFF();
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.li.r.tas15.exe5.LiveNodeTaskRunnable", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                    this.b.LIZJ(e);
                                    C2270521DnD c2270521DnD3 = C2270521DnD.LIZ;
                                    String stackTraceString = Log.getStackTraceString(e);
                                    Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
                                    c2270521DnD3.getClass();
                                    C2270521DnD.LIZIZ(stackTraceString);
                                    C937020aNl.LIZ(e, "3", null, this.b.taskID(), null, null, null);
                                }
                            } finally {
                                this.a.LIZIZ(this.b);
                            }
                        }

                        {
                            Intrinsics.checkNotNullParameter(c2270471Dn8, "node");
                            Intrinsics.checkNotNullParameter(liveTask9, "task");
                            this.a = c2270471Dn8;
                            this.b = liveTask9;
                            C2270451Dn6 c2270451Dn62 = C937230aO6.LIZ;
                            this.c = c2270451Dn62 != null && c2270451Dn62.LIZ() && c2270451Dn62.LIZIZ();
                        }
                    }.run();
                }
                return;
            }
            throw new LiveTaskException("Ring appeared，Please check! list is " + arrayList4 + ",  result is " + arrayList);
        }
        C2270521DnD c2270521DnD3 = C2270521DnD.LIZ;
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("the node  ");
        sb7.append(nodeName);
        sb7.append(" tasks was empty");
        String strRelease2 = StringBuilderCache.release(sb7);
        c2270521DnD3.getClass();
        C2270521DnD.LIZIZ(strRelease2);
    }
}
