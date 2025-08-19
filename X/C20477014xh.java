package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.util.LuckyDogEventHelper;
import com.bytedance.ug.sdk.luckyhost.api.api.timer.LuckyTimerStatus;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.14xh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20477014xh implements InterfaceC20473014x3 {
    public final ConcurrentHashMap<String, String> LIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, C20477514xm> LIZIZ = new ConcurrentHashMap<>();
    public final CopyOnWriteArrayList<String> LIZJ = new CopyOnWriteArrayList<>();
    public final CopyOnWriteArrayList<String> LIZLLL = new CopyOnWriteArrayList<>();

    @Override // X.InterfaceC20473014x3
    public final void LIZ(String str, boolean z) throws JSONException {
        LuckyTimerStatus luckyTimerStatus;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeTask, token = ");
        sb.append(str);
        sb.append(", isComplete = ");
        sb.append(z);
        LuckyDogLogger.i("LuckyNewTimerService", StringBuilderCache.release(sb));
        if (str != null && str.length() != 0) {
            if (this.LIZIZ.get(str) == null && this.LIZJ.contains(str)) {
                LuckyDogLogger.i("LuckyNewTimerService", "pending removeTask, need add token to remove");
                this.LIZLLL.add(str);
            }
            C20477514xm c20477514xm = this.LIZIZ.get(str);
            if (c20477514xm != null) {
                if (z) {
                    LuckyDogEventHelper.LJ("done_success", "done_success", c20477514xm.LJ, c20477514xm.LJFF.LJFF(), c20477514xm.LIZLLL);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("STATUS_TYPE = done_success, MSG = done_success, token = ");
                    sb2.append(c20477514xm.LJ);
                    sb2.append(", taskKey = ");
                    sb2.append(c20477514xm.LJFF.LJFF());
                    sb2.append(", taskType = ");
                    sb2.append(c20477514xm.LIZLLL);
                    LuckyDogLogger.i("LuckyTimerTaskItem", StringBuilderCache.release(sb2));
                    luckyTimerStatus = LuckyTimerStatus.TASK_TIME_END;
                } else {
                    C20479914yA c20479914yA = c20477514xm.LIZ;
                    if (c20479914yA != null) {
                        c20479914yA.LJ(LuckyTimerStatus.TASK_TIMER_FAILED);
                    }
                    C20481114yM c20481114yM = c20477514xm.LIZIZ;
                    if (c20481114yM != null) {
                        c20481114yM.LIZJ(LuckyTimerStatus.TASK_TIMER_FAILED);
                    }
                    LuckyDogEventHelper.LJ("done_fail", "remove_task", c20477514xm.LJ, c20477514xm.LJFF.LJFF(), c20477514xm.LIZLLL);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("STATUS_TYPE = done_fail, MSG = remove_task, token = ");
                    sb3.append(c20477514xm.LJ);
                    sb3.append(", taskKey = ");
                    sb3.append(c20477514xm.LJFF.LJFF());
                    sb3.append(", taskType = ");
                    sb3.append(c20477514xm.LIZLLL);
                    LuckyDogLogger.i("LuckyTimerTaskItem", StringBuilderCache.release(sb3));
                    luckyTimerStatus = LuckyTimerStatus.TASK_TIMER_FAILED;
                }
                C20477214xj c20477214xj = c20477514xm.LIZJ;
                if (c20477214xj != null) {
                    ((InterfaceC20477614xn) C1127650fLE.LIZ(InterfaceC20477614xn.class)).LIZ(c20477214xj);
                    ((InterfaceC1153560g11) C1127650fLE.LIZ(InterfaceC1153560g11.class)).LIZ(c20477214xj);
                    C20482414yZ.LJFF.LIZJ(c20477214xj);
                }
                C20479914yA c20479914yA2 = c20477514xm.LIZ;
                if (c20479914yA2 != null) {
                    c20479914yA2.LJ(luckyTimerStatus);
                }
                C20481114yM c20481114yM2 = c20477514xm.LIZIZ;
                if (c20481114yM2 != null) {
                    c20481114yM2.LIZJ(luckyTimerStatus);
                }
            }
            this.LIZIZ.remove(str);
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<String, String> entry : this.LIZ.entrySet()) {
                String key = entry.getKey();
                if (Intrinsics.areEqual(entry.getValue(), str)) {
                    arrayList.add(key);
                }
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("removeKeyList.size = ");
            sb4.append(arrayList.size());
            LuckyDogLogger.i("LuckyNewTimerService", StringBuilderCache.release(sb4));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                this.LIZ.remove(it.next());
            }
            return;
        }
        LuckyDogLogger.i("LuckyNewTimerService", "removeTask token is null");
    }

    @Override // X.InterfaceC20473014x3
    public final synchronized void LIZIZ(final String str, final String str2, final JSONObject jSONObject, final C20480214yD c20480214yD) {
        String str3;
        if (str2 != null) {
            if (str2.length() != 0) {
                if (this.LIZIZ.containsKey(str2)) {
                    LuckyDogEventHelper.LJ("create_fail", "token_repeat", str2, "", str);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("STATUS_TYPE = create_fail, MSG = token_repeat, token = ");
                    sb.append(str2);
                    sb.append(", taskKey is repeat, taskType = ");
                    sb.append(str);
                    LuckyDogLogger.i("LuckyNewTimerService", StringBuilderCache.release(sb));
                    if (c20480214yD != null) {
                        c20480214yD.onError(2, "token已经存在");
                    }
                    return;
                }
                if (this.LIZLLL.contains(str2)) {
                    LuckyDogLogger.i("LuckyNewTimerService", "current token need remove, and not request");
                    if (c20480214yD != null) {
                        c20480214yD.onError(10, "current token need remove, and dont request");
                    }
                    this.LIZLLL.remove(str2);
                    return;
                }
                this.LIZJ.add(str2);
                C20473214x5 c20473214x5 = C20473214x5.c;
                if (str != null) {
                    str3 = str;
                } else {
                    str3 = "";
                }
                InterfaceC20473614x9 interfaceC20473614x9 = new InterfaceC20473614x9() { // from class: X.14xl
                    @Override // X.InterfaceC20473614x9
                    public final void LIZ(C20473814xB c20473814xB) throws JSONException {
                        String str4;
                        this.LIZ.LIZJ.remove(str2);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("token: ");
                        sb2.append(str2);
                        sb2.append(", needRemoveTokenTask.contains(token): ");
                        sb2.append(this.LIZ.LIZLLL.contains(str2));
                        LuckyDogLogger.i("LuckyNewTimerService", StringBuilderCache.release(sb2));
                        if (this.LIZ.LIZLLL.contains(str2)) {
                            this.LIZ.LIZLLL.remove(str2);
                            LuckyDogLogger.i("LuckyNewTimerService", "get config but return");
                            InterfaceC20478114xs interfaceC20478114xs = c20480214yD;
                            if (interfaceC20478114xs != null) {
                                interfaceC20478114xs.onError(10, "get config but return");
                                return;
                            }
                            return;
                        }
                        ConcurrentHashMap<String, String> concurrentHashMap = this.LIZ.LIZ;
                        String strLJFF = c20473814xB.LJFF();
                        if (concurrentHashMap != null) {
                            if (concurrentHashMap.containsKey(strLJFF)) {
                                String strLJFF2 = c20473814xB.LJFF();
                                if (strLJFF2 != null) {
                                    String str5 = this.LIZ.LIZ.get(strLJFF2);
                                    this.LIZ.LIZ.put(strLJFF2, str2);
                                    C20477514xm c20477514xm = this.LIZ.LIZIZ.get(str5);
                                    if (c20477514xm != null) {
                                        this.LIZ.LIZIZ.put(str2, c20477514xm);
                                        ConcurrentHashMap<String, C20477514xm> concurrentHashMap2 = this.LIZ.LIZIZ;
                                        if (concurrentHashMap2 != null) {
                                            TypeIntrinsics.asMutableMap(concurrentHashMap2).remove(str5);
                                        } else {
                                            throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.MutableMap<K, V>");
                                        }
                                    }
                                }
                                InterfaceC20478114xs interfaceC20478114xs2 = c20480214yD;
                                if (interfaceC20478114xs2 != null) {
                                    interfaceC20478114xs2.onError(7, "has_task");
                                    return;
                                }
                                return;
                            }
                            String str6 = str;
                            if (str6 == null) {
                                str6 = "";
                            }
                            C20477514xm c20477514xm2 = new C20477514xm(str6, str2, jSONObject, c20473814xB);
                            this.LIZ.LIZIZ.put(str2, c20477514xm2);
                            String strLJFF3 = c20473814xB.LJFF();
                            if (strLJFF3 != null) {
                                this.LIZ.LIZ.put(strLJFF3, str2);
                            }
                            if (c20473814xB.LIZLLL() != null) {
                                str4 = "create_success";
                            } else {
                                str4 = "create_success_no_pendant";
                            }
                            LuckyDogEventHelper.LJ("create_success", str4, str2, c20473814xB.LJFF(), str);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("STATUS_TYPE = create_success, MSG = create_success, token = ");
                            sb3.append(str2);
                            sb3.append(", taskKey = ");
                            sb3.append(c20473814xB.LJFF());
                            sb3.append(", taskType = ");
                            sb3.append(str);
                            LuckyDogLogger.i("LuckyNewTimerService", StringBuilderCache.release(sb3));
                            InterfaceC20478114xs interfaceC20478114xs3 = c20480214yD;
                            if (interfaceC20478114xs3 != null) {
                                interfaceC20478114xs3.LIZ(c20477514xm2.LIZ);
                                return;
                            }
                            return;
                        }
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.Map<K, *>");
                    }

                    @Override // X.InterfaceC20473614x9
                    public final void onFail(int i, String str4) {
                        InterfaceC20478114xs interfaceC20478114xs = c20480214yD;
                        if (interfaceC20478114xs != null) {
                            interfaceC20478114xs.onError(i, str4);
                        }
                    }
                };
                c20473214x5.getClass();
                C20473214x5.LJIL(interfaceC20473614x9, str3, str2, false);
                return;
            }
        }
        LuckyDogEventHelper.LJ("create_fail", "token_null", str2, "", str);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("STATUS_TYPE = create_fail, MSG = token_null, token = ");
        sb2.append(str2);
        sb2.append(", taskKey is empty, taskType = ");
        sb2.append(str);
        LuckyDogLogger.i("LuckyNewTimerService", StringBuilderCache.release(sb2));
        if (c20480214yD != null) {
            c20480214yD.onError(1, "create_failtoken_null");
        }
    }
}
