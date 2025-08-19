package X;

import O.O;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.util.LuckyDogEventHelper;
import com.bytedance.ug.sdk.luckydog.api.util.ToastUtil;
import com.bytedance.ug.sdk.luckyhost.api.api.countTimer.LuckyCounterTaskSourceType;
import com.bytedance.ug.sdk.luckyhost.api.api.countTimer.LuckyCounterTaskStatus;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.14xg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20476914xg implements InterfaceC20477814xp {
    public final ConcurrentHashMap<String, String> LIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, C20476714xe> LIZIZ = new ConcurrentHashMap<>();
    public final CopyOnWriteArrayList<String> LIZJ = new CopyOnWriteArrayList<>();
    public final CopyOnWriteArrayList<String> LIZLLL = new CopyOnWriteArrayList<>();
    public final ConcurrentHashMap<String, String> LJ = new ConcurrentHashMap<>();

    @Override // X.InterfaceC20477814xp
    public final void LIZ(String str, LuckyCounterTaskStatus luckyCounterTaskStatus) throws JSONException {
        String str2;
        if (this.LIZIZ.get(str) == null && this.LIZJ.contains(str)) {
            LuckyDogLogger.i("LuckyCounterTaskService", "pending removeTask, need add token to remove");
            this.LIZLLL.add(str);
        }
        C20476714xe c20476714xe = this.LIZIZ.get(str);
        if (c20476714xe != null) {
            C20477114xi c20477114xi = c20476714xe.c;
            ((InterfaceC20477614xn) C1127650fLE.LIZ(InterfaceC20477614xn.class)).LIZ(c20477114xi);
            ((InterfaceC1153560g11) C1127650fLE.LIZ(InterfaceC1153560g11.class)).LIZ(c20477114xi);
            Iterator<InterfaceC20476514xc> it = c20476714xe.a.LIZ.iterator();
            while (it.hasNext()) {
                it.next().LJ(luckyCounterTaskStatus);
            }
            C20476814xf c20476814xf = c20476714xe.a;
            LuckyDogLogger.i("LuckyCounterTaskContext", "clear()");
            c20476814xf.LIZ.clear();
            c20476814xf.LIZIZ.clear();
            c20476814xf.LIZJ.clear();
            c20476814xf.LIZLLL.clear();
            c20476814xf.LJ.clear();
            C20482414yZ.LJFF.LIZJ(c20476714xe);
        }
        this.LIZIZ.remove(str);
        ArrayList arrayList = new ArrayList();
        String str3 = "";
        for (Map.Entry<String, String> entry : this.LIZ.entrySet()) {
            String key = entry.getKey();
            if (Intrinsics.areEqual(entry.getValue(), str)) {
                arrayList.add(key);
                str3 = key;
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            this.LIZ.remove(it2.next());
        }
        if (luckyCounterTaskStatus == LuckyCounterTaskStatus.TASK_STATUS_REMOVED && (str2 = this.LJ.get(str)) != null) {
            LuckyDogLogger.i("LuckyCounterTaskService", O.C("STATUS_TYPE = done_fail, MSG = remove_task, token = ", str, ", taskKey = ", str3, ", taskTag = lucky_crossover, activityId = ", str2));
            LuckyDogEventHelper.LIZLLL("done_fail", "remove_task", str, str3, "lucky_crossover", str2);
        }
    }

    @Override // X.InterfaceC20477814xp
    public final void LIZIZ(String str, String str2) {
        for (Map.Entry<String, C20476714xe> entry : this.LIZIZ.entrySet()) {
            if (Intrinsics.areEqual(str, "time")) {
                LuckyDogLogger.i("LuckyCounterTaskService", "addCountWithActionType time");
                return;
            }
            C20476814xf c20476814xf = entry.getValue().a;
            boolean z = false;
            if (str2 != null && str2.length() != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("addCountWithActionType uniqueId: ");
                sb.append(str2);
                LuckyDogLogger.i("LuckyCounterTaskService", StringBuilderCache.release(sb));
                z = false;
                for (Map.Entry<String, String> entry2 : this.LIZ.entrySet()) {
                    String key = entry2.getKey();
                    if (Intrinsics.areEqual(entry2.getValue(), entry.getKey())) {
                        C20473214x5.c.getClass();
                        JSONArray jSONArrayLJIJJ = C20473214x5.LJIJJ(key, "cache_unique_ids");
                        if (jSONArrayLJIJJ != null) {
                            int length = jSONArrayLJIJJ.length();
                            for (int i = 0; i < length; i++) {
                                if (Intrinsics.areEqual(str2, jSONArrayLJIJJ.get(i))) {
                                    z = true;
                                }
                            }
                        }
                    }
                }
            }
            if (Intrinsics.areEqual(str, c20476814xf.LJFF.LIZIZ()) && !z) {
                Iterator<InterfaceC20479214y3> it = c20476814xf.LIZJ.iterator();
                while (it.hasNext()) {
                    it.next().LJIIIIZZ(str2);
                }
                try {
                    C20473914xC c20473914xC = c20476814xf.LJFF;
                    LuckyDogEventHelper.LIZLLL("start_count", "start_count", entry.getKey(), c20473914xC.LIZLLL(), "lucky_crossover", c20476814xf.LJI.optString("activity_id"));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ta.newTimer.counter.LuckyCounterTaskService", "addCountWithActionType", "java/lang/Throwable", ProfileManager.VERSION);
                    LuckyDogLogger.e("LuckyCounterTaskService", "addCountWithActionType error", th);
                }
            }
        }
    }

    @Override // X.InterfaceC20477814xp
    public final synchronized void LIZJ(final String str, final JSONObject jSONObject, final LuckyCounterTaskSourceType luckyCounterTaskSourceType, final C20480414yF c20480414yF) {
        String str2;
        final String strOptString = jSONObject.optString("activity_id");
        if (strOptString != null && strOptString.length() != 0) {
            this.LJ.put(str, strOptString);
        }
        if (this.LIZIZ.containsKey(str)) {
            LuckyDogEventHelper.LIZLLL("create_fail", "token_repeat", str, "", "lucky_crossover", strOptString);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("STATUS_TYPE = create_fail, MSG = token_repeat, token = ");
            sb.append(str);
            sb.append(", taskKey is repeat, taskType = ");
            sb.append("lucky_crossover");
            LuckyDogLogger.i("LuckyCounterTaskService", StringBuilderCache.release(sb));
            c20480414yF.onError(2, "token is repeat");
            return;
        }
        if (this.LIZLLL.contains(str)) {
            LuckyDogLogger.i("LuckyCounterTaskService", "current token need remove, and not request");
            c20480414yF.onError(10, "current token need remove, and dont request");
            this.LIZLLL.remove(str);
            return;
        }
        this.LIZJ.add(str);
        C20473214x5 c20473214x5 = C20473214x5.c;
        if (strOptString != null) {
            str2 = strOptString;
        } else {
            str2 = "";
        }
        InterfaceC20473514x8 interfaceC20473514x8 = new InterfaceC20473514x8() { // from class: X.14xk
            public final /* synthetic */ String LIZLLL = "lucky_crossover";

            @Override // X.InterfaceC20473514x8
            public final void LIZ(C20473914xC c20473914xC) throws JSONException {
                this.LIZ.LIZJ.remove(str);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("token: ");
                sb2.append(str);
                sb2.append(", needRemoveTokenTask.contains(token): ");
                sb2.append(this.LIZ.LIZLLL.contains(str));
                LuckyDogLogger.i("LuckyCounterTaskService", StringBuilderCache.release(sb2));
                if (this.LIZ.LIZLLL.contains(str)) {
                    this.LIZ.LIZLLL.remove(str);
                    LuckyDogLogger.i("LuckyCounterTaskService", "get config but return");
                    InterfaceC20478014xr interfaceC20478014xr = c20480414yF;
                    if (interfaceC20478014xr != null) {
                        interfaceC20478014xr.onError(10, "get config but return");
                        return;
                    }
                    return;
                }
                ConcurrentHashMap<String, String> concurrentHashMap = this.LIZ.LIZ;
                String strLIZLLL = c20473914xC.LIZLLL();
                if (concurrentHashMap != null) {
                    if (concurrentHashMap.containsKey(strLIZLLL)) {
                        String strLIZLLL2 = c20473914xC.LIZLLL();
                        if (strLIZLLL2 != null) {
                            String str3 = this.LIZ.LIZ.get(strLIZLLL2);
                            this.LIZ.LIZ.put(strLIZLLL2, str);
                            C20476714xe c20476714xe = this.LIZ.LIZIZ.get(str3);
                            if (c20476714xe != null) {
                                this.LIZ.LIZIZ.put(str, c20476714xe);
                                ConcurrentHashMap<String, C20476714xe> concurrentHashMap2 = this.LIZ.LIZIZ;
                                if (concurrentHashMap2 != null) {
                                    TypeIntrinsics.asMutableMap(concurrentHashMap2).remove(str3);
                                } else {
                                    throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.MutableMap<K, V>");
                                }
                            }
                        }
                        InterfaceC20478014xr interfaceC20478014xr2 = c20480414yF;
                        if (interfaceC20478014xr2 != null) {
                            interfaceC20478014xr2.onError(7, "has_task");
                            return;
                        }
                        return;
                    }
                    C20476714xe c20476714xe2 = new C20476714xe(this.LIZLLL, str, c20473914xC, luckyCounterTaskSourceType, jSONObject);
                    LuckyDogEventHelper.LIZLLL("create_success", "create_success", str, c20473914xC.LIZLLL(), this.LIZLLL, strOptString);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("STATUS_TYPE = create_success, MSG = create_success, token = ");
                    sb3.append(str);
                    sb3.append(", taskKey = ");
                    sb3.append(c20473914xC.LIZLLL());
                    sb3.append(", taskType = ");
                    sb3.append(this.LIZLLL);
                    LuckyDogLogger.i("LuckyCounterTaskService", StringBuilderCache.release(sb3));
                    this.LIZ.LIZIZ.put(str, c20476714xe2);
                    String strLIZLLL3 = c20473914xC.LIZLLL();
                    if (strLIZLLL3 != null) {
                        this.LIZ.LIZ.put(strLIZLLL3, str);
                    }
                    InterfaceC20478014xr interfaceC20478014xr3 = c20480414yF;
                    if (interfaceC20478014xr3 != null) {
                        interfaceC20478014xr3.LIZ(c20476714xe2.a);
                    }
                    C20476814xf c20476814xf = c20476714xe2.a;
                    if (c20476814xf != null) {
                        C1127650fLE.LIZIZ(InterfaceC1222280hnr.class, c20476814xf);
                    }
                    CopyOnWriteArrayList<InterfaceC20478214xt> copyOnWriteArrayList = C435750Gw6.LIZ;
                    if (!copyOnWriteArrayList.isEmpty()) {
                        Iterator<InterfaceC20478214xt> it = copyOnWriteArrayList.iterator();
                        while (it.hasNext()) {
                            it.next().LIZ();
                        }
                        return;
                    }
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.Map<K, *>");
            }

            @Override // X.InterfaceC20473514x8
            public final void onFail(int i, String str3) {
                InterfaceC20478014xr interfaceC20478014xr = c20480414yF;
                if (interfaceC20478014xr != null) {
                    interfaceC20478014xr.onError(i, str3);
                }
                Context appContext = LuckyDogApiConfigManager.INSTANCE.getAppContext();
                if (appContext != null && luckyCounterTaskSourceType == LuckyCounterTaskSourceType.SCHEMA && i == 3) {
                    ToastUtil.showToast(appContext, "网络异常请稍后重试");
                }
                CopyOnWriteArrayList<InterfaceC20478214xt> copyOnWriteArrayList = C435750Gw6.LIZ;
                if (!copyOnWriteArrayList.isEmpty()) {
                    Iterator<InterfaceC20478214xt> it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        it.next().LIZIZ();
                    }
                }
            }
        };
        c20473214x5.getClass();
        C20473214x5.LJIJJLI(interfaceC20473514x8, "lucky_crossover", str2, str, false);
    }
}
