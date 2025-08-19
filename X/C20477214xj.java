package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.util.LuckyDogEventHelper;
import com.bytedance.ug.sdk.luckyhost.api.api.timer.LuckyTimerStatus;
import com.google.gson.Gson;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import org.json.JSONException;

/* renamed from: X.14xj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20477214xj implements InterfaceC20483514yk, InterfaceC1153570g12, InterfaceC1153600g15 {
    public final ConcurrentLinkedQueue<String> a = new ConcurrentLinkedQueue<>();
    public final ConcurrentLinkedQueue<String> b = new ConcurrentLinkedQueue<>();
    public final List<String> c;
    public final List<String> d;
    public LuckyTimerStatus e;
    public boolean f;
    public final String g;
    public final String h;
    public final String i;
    public final C20473814xB j;
    public final InterfaceC20477914xq k;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v5 */
    public final void LJFF() throws JSONException {
        Map<String, List<String>> mapLJII;
        List<String> list = null;
        ?? r7 = 0;
        if (this.a.isEmpty()) {
            Gson gson = C1155680g4R.LIZ;
            C1155680g4R.LIZJ("LuckyDogTimerComponent", "updateAndCheck onCall, 任务没有正在计时的action, 解注册计时器回调", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("task_key", this.g)), null);
            C20482414yZ.LJFF.LIZJ(this);
            LJI(false);
            return;
        }
        Iterator<String> it = this.a.iterator();
        while (it.hasNext()) {
            String next = it.next();
            C1139700fef c1139700fefLJ = this.j.LJ();
            if (c1139700fefLJ != null && (mapLJII = c1139700fefLJ.LJII()) != null) {
                list = mapLJII.get(next);
            }
            if (list == null) {
                if (!this.f) {
                    LuckyDogEventHelper.LJ("start_time", "start_time", this.i, this.j.LJFF(), this.h);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("STATUS_TYPE = start_time, MSG = start_time, token = ");
                    sb.append(this.i);
                    sb.append(", taskKey = ");
                    sb.append(this.j.LJFF());
                    sb.append(", taskTag = ");
                    sb.append(this.h);
                    LuckyDogLogger.i("LuckyTimerHelper", StringBuilderCache.release(sb));
                    this.f = true;
                }
                Gson gson2 = C1155680g4R.LIZ;
                Pair[] pairArr = new Pair[2];
                pairArr[r7] = TuplesKt.to("action", next);
                pairArr[1] = TuplesKt.to("task_key", this.g);
                C1155680g4R.LIZJ("LuckyDogTimerComponent", "updateAndCheck onCall, 没有规则限制, 注册计时器回调 开始计时", MapsKt__MapsKt.mapOf(pairArr), null);
                C20482414yZ.LJFF.LIZ(this);
                LJI(true);
                return;
            }
            AtomicBoolean atomicBoolean = new AtomicBoolean(true);
            Iterator<String> it2 = list.iterator();
            while (it2.hasNext()) {
                if (!this.b.contains(it2.next())) {
                    atomicBoolean.compareAndSet(true, false);
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("isAllMatch = ");
            sb2.append(atomicBoolean.get());
            LuckyDogLogger.i("LuckyTimerHelper", StringBuilderCache.release(sb2));
            if (atomicBoolean.get()) {
                if (!this.f) {
                    LuckyDogEventHelper.LJ("start_time", "start_time", this.i, this.j.LJFF(), this.h);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("STATUS_TYPE = start_time, MSG = start_time, token = ");
                    sb3.append(this.i);
                    sb3.append(", taskKey = ");
                    sb3.append(this.j.LJFF());
                    sb3.append(", taskTag = ");
                    sb3.append(this.h);
                    LuckyDogLogger.i("LuckyTimerHelper", StringBuilderCache.release(sb3));
                    this.f = true;
                }
                Gson gson3 = C1155680g4R.LIZ;
                C1155680g4R.LIZJ("LuckyDogTimerComponent", "updateAndCheck onCall, 规则全部满足, 注册计时器回调 开始计时", MapsKt__MapsKt.mapOf(TuplesKt.to("action", next), TuplesKt.to("task_key", this.g)), null);
                C20482414yZ.LJFF.LIZ(this);
                LJI(true);
                return;
            }
            list = null;
            r7 = 0;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("updateAndCheck: mRunningActions is null, stop LuckyCountDownTimer，STATUS_TYPE = start_time, MSG = stop LuckyCountDownTimer, token = ");
        sb4.append(this.i);
        sb4.append(", taskKey = ");
        sb4.append(this.j.LJFF());
        sb4.append(", taskTag = ");
        sb4.append(this.h);
        LuckyDogLogger.i("LuckyTimerHelper", StringBuilderCache.release(sb4));
        C20482414yZ.LJFF.LIZJ(this);
        LJI(r7);
    }

    @Override // X.InterfaceC1153600g15
    public final void LIZ(String str) throws JSONException {
        Gson gson = C1155680g4R.LIZ;
        C1155680g4R.LIZJ("LuckyDogTimerComponent", "matchRule onCall", MapsKt__MapsKt.mapOf(TuplesKt.to("rule", str), TuplesKt.to("mMatchRules", this.b), TuplesKt.to("rules", this.d), TuplesKt.to("task_key", this.g)), null);
        List<String> list = this.d;
        if (list != null && list.contains(str) && !this.b.contains(str)) {
            this.b.add(str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateAndCheck, matchRule: rule: ");
            sb.append(str);
            sb.append(", mMatchRules: ");
            sb.append(this.b);
            sb.append(", rules: ");
            sb.append(this.d);
            LuckyDogLogger.i("LuckyTimerHelper", StringBuilderCache.release(sb));
            LJFF();
        }
    }

    @Override // X.InterfaceC1153570g12
    public final void LIZIZ(String str) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startTiming: action: ");
        sb.append(str);
        sb.append(", mRunningActions: ");
        sb.append(this.a);
        sb.append(", actions: ");
        sb.append(this.c);
        LuckyDogLogger.i("LuckyTimerHelper", StringBuilderCache.release(sb));
        List<String> list = this.c;
        if (list != null && list.contains(str) && !this.a.contains(str)) {
            Gson gson = C1155680g4R.LIZ;
            C1155680g4R.LIZJ("LuckyDogTimerComponent", "enableTiming onCall helper维护的runningActions不包含，更新runningActions并检查更新计时状态", MapsKt__MapsKt.mapOf(TuplesKt.to("action", str), TuplesKt.to("mRunningActions", this.a), TuplesKt.to("actions", this.c), TuplesKt.to("task_key", this.g)), null);
            this.a.add(str);
            LJFF();
        }
    }

    @Override // X.InterfaceC1153570g12
    public final void LIZJ(String str) throws JSONException {
        Gson gson = C1155680g4R.LIZ;
        C1155680g4R.LIZJ("LuckyDogTimerComponent", "disableTiming onCall 开始停止计时", MapsKt__MapsKt.mapOf(TuplesKt.to("action", str), TuplesKt.to("mRunningActions", this.a), TuplesKt.to("actions", this.c), TuplesKt.to("task_key", this.g)), null);
        this.a.remove(str);
        LJFF();
    }

    @Override // X.InterfaceC1153600g15
    public final void LJ(String str) throws JSONException {
        Gson gson = C1155680g4R.LIZ;
        C1155680g4R.LIZJ("LuckyDogTimerComponent", "disMatchRule onCall", MapsKt__MapsKt.mapOf(TuplesKt.to("rule", str), TuplesKt.to("mMatchRules", this.b), TuplesKt.to("rules", this.d), TuplesKt.to("task_key", this.g)), null);
        this.b.remove(str);
        LJFF();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(boolean r5) {
        /*
            r4 = this;
            if (r5 == 0) goto L55
            com.bytedance.ug.sdk.luckyhost.api.api.timer.LuckyTimerStatus r1 = r4.e
            com.bytedance.ug.sdk.luckyhost.api.api.timer.LuckyTimerStatus r0 = com.bytedance.ug.sdk.luckyhost.api.api.timer.LuckyTimerStatus.TASK_TIME_CREATED
            if (r1 == r0) goto Lc
            com.bytedance.ug.sdk.luckyhost.api.api.timer.LuckyTimerStatus r0 = com.bytedance.ug.sdk.luckyhost.api.api.timer.LuckyTimerStatus.TASK_TIME_STOP
            if (r1 != r0) goto L63
        Lc:
            X.14xq r0 = r4.k
            r0.LIZ(r1)
            com.bytedance.ug.sdk.luckyhost.api.api.timer.LuckyTimerStatus r0 = com.bytedance.ug.sdk.luckyhost.api.api.timer.LuckyTimerStatus.TASK_TIME_RUNNING
        L13:
            r4.e = r0
            com.google.gson.Gson r0 = X.C1155680g4R.LIZ
            r0 = 3
            kotlin.Pair[] r2 = new kotlin.Pair[r0]
            java.lang.String r1 = "isTiming"
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            r0 = 0
            r2[r0] = r1
            com.bytedance.ug.sdk.luckyhost.api.api.timer.LuckyTimerStatus r0 = r4.e
            java.lang.String r1 = r0.toString()
            java.lang.String r0 = "state"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 1
            r2[r0] = r1
            java.lang.String r1 = "task_key"
            java.lang.String r0 = r4.g
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            r0 = 2
            r2[r0] = r1
            java.util.Map r3 = kotlin.collections.MapsKt.mapOf(r2)
            r2 = 0
            java.lang.String r1 = "LuckyDogTimerComponent"
            java.lang.String r0 = "计时状态更新"
            X.C1155680g4R.LIZJ(r1, r0, r3, r2)
            X.14xq r1 = r4.k
            com.bytedance.ug.sdk.luckyhost.api.api.timer.LuckyTimerStatus r0 = r4.e
            r1.LIZ(r0)
            return
        L55:
            com.bytedance.ug.sdk.luckyhost.api.api.timer.LuckyTimerStatus r1 = r4.e
            com.bytedance.ug.sdk.luckyhost.api.api.timer.LuckyTimerStatus r0 = com.bytedance.ug.sdk.luckyhost.api.api.timer.LuckyTimerStatus.TASK_TIME_RUNNING
            if (r1 != r0) goto L63
            X.14xq r0 = r4.k
            r0.LIZ(r1)
            com.bytedance.ug.sdk.luckyhost.api.api.timer.LuckyTimerStatus r0 = com.bytedance.ug.sdk.luckyhost.api.api.timer.LuckyTimerStatus.TASK_TIME_STOP
            goto L13
        L63:
            com.bytedance.ug.sdk.luckyhost.api.api.timer.LuckyTimerStatus r0 = r4.e
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20477214xj.LJI(boolean):void");
    }

    @Override // X.InterfaceC20483514yk
    public final void LIZLLL(float f) {
        if (!this.j.LIZ() && f != 0.0f) {
            if (this.j.LJ() != null) {
                C1139700fef c1139700fefLJ = this.j.LJ();
                if (c1139700fefLJ != null) {
                    if (c1139700fefLJ.LIZ() >= c1139700fefLJ.LJI() && c1139700fefLJ.LJI() != -1) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("ackedTs = ");
                        sb.append(c1139700fefLJ.LIZ());
                        sb.append(",targetTs = ");
                        sb.append(c1139700fefLJ.LJI());
                        LuckyDogLogger.i("LuckyTimerHelper", StringBuilderCache.release(sb));
                        return;
                    }
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type com.bytedance.ug.sdk.luckyhost.api.api.timer.TimerConfig");
                }
            }
            this.k.LIZJ(f);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("expire = ");
        sb2.append(this.j.LIZ());
        sb2.append(",onTimerTrigger: ");
        sb2.append(f);
        LuckyDogLogger.i("LuckyTimerHelper", StringBuilderCache.release(sb2));
    }

    public C20477214xj(String str, String str2, C20473814xB c20473814xB, C20479814y9 c20479814y9) throws JSONException {
        List<String> listLIZIZ;
        this.h = str;
        this.i = str2;
        this.j = c20473814xB;
        this.k = c20479814y9;
        C1139700fef c1139700fefLJ = c20473814xB.LJ();
        if (c1139700fefLJ != null) {
            listLIZIZ = c1139700fefLJ.LIZIZ();
        } else {
            listLIZIZ = null;
        }
        this.c = listLIZIZ;
        this.e = LuckyTimerStatus.TASK_TIME_CREATED;
        String strLJFF = c20473814xB.LJFF();
        this.g = strLJFF;
        Gson gson = C1155680g4R.LIZ;
        C1155680g4R.LIZJ("LuckyDogTimerComponent", "LuckyTimerHelper init onCall", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("task_key", strLJFF)), null);
        if (listLIZIZ != null) {
            for (String str3 : ((InterfaceC1153560g11) C1127650fLE.LIZ(InterfaceC1153560g11.class)).LIZLLL(this, listLIZIZ)) {
                if (!this.a.contains(str3)) {
                    this.a.add(str3);
                }
            }
        }
        C1139700fef c1139700fefLJ2 = this.j.LJ();
        Map<String, List<String>> mapLJII = c1139700fefLJ2 != null ? c1139700fefLJ2.LJII() : null;
        HashSet hashSet = new HashSet();
        if (mapLJII != null) {
            Iterator<Map.Entry<String, List<String>>> it = mapLJII.entrySet().iterator();
            while (it.hasNext()) {
                List<String> value = it.next().getValue();
                if (value != null) {
                    hashSet.addAll(value);
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.Collection<kotlin.String>");
                }
            }
        }
        List<String> list = CollectionsKt___CollectionsKt.toList(hashSet);
        this.d = list;
        if (list != null && list.size() > 0) {
            this.b.addAll(((InterfaceC20477614xn) C1127650fLE.LIZ(InterfaceC20477614xn.class)).LIZJ(this, list));
        }
        LuckyDogLogger.i("LuckyTimerHelper", "init and updateAndCheck");
        LJFF();
    }
}
