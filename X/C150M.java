package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogAppLog;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.task.taskmanager.ConfigStatus;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import com.google.gson.Gson;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.150M, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C150M {
    public static final SharePrefHelper LIZ;
    public static int LIZIZ;
    public static ArrayList<String> LIZJ;
    public static HashMap<String, C408220Fsn> LIZLLL;
    public static C784140Uif LJ;
    public static final ConcurrentHashMap<String, C409290FuW> LJFF;
    public static final C150M LJI = new C150M();

    public static HashMap LIZIZ() {
        ArrayList<C408220Fsn> arrayListLIZ;
        HashMap map = new HashMap();
        C784140Uif c784140Uif = LJ;
        if (c784140Uif != null && (arrayListLIZ = c784140Uif.LIZ()) != null) {
            int size = arrayListLIZ.size();
            for (int i = 0; i < size; i++) {
                String strLIZIZ = arrayListLIZ.get(i).LIZIZ();
                C408220Fsn c408220Fsn = arrayListLIZ.get(i);
                Intrinsics.checkExpressionValueIsNotNull(c408220Fsn, "modelList[i]");
                map.put(strLIZIZ, c408220Fsn);
            }
        }
        return map;
    }

    static {
        ArrayList<String> arrayListLIZIZ;
        int status;
        SharePrefHelper sharePrefHelper = SharePrefHelper.getInstance("luckydog_task_full_path_config");
        Intrinsics.checkExpressionValueIsNotNull(sharePrefHelper, "SharePrefHelper.getInstance(KEY_SP_CONFIG)");
        LIZ = sharePrefHelper;
        LJFF = new ConcurrentHashMap<>();
        try {
            LJ = (C784140Uif) new Gson().fromJson(sharePrefHelper.getPref("full_path_config", ""), C784140Uif.class);
            LuckyDogLogger.i("TaskFullPathManager", "initConfig onCall: taskFullPathConfig: " + LJ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.ta.taskmanager.TaskFullPathManager", "incon", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.e("TaskFullPathManager", th.getLocalizedMessage());
        }
        C784140Uif c784140Uif = LJ;
        if (c784140Uif != null) {
            arrayListLIZIZ = c784140Uif.LIZIZ();
        } else {
            arrayListLIZIZ = null;
        }
        LIZJ = arrayListLIZIZ;
        LIZLLL = LIZIZ();
        C784140Uif c784140Uif2 = LJ;
        if (c784140Uif2 != null) {
            status = c784140Uif2.LIZLLL();
        } else {
            status = ConfigStatus.NotReady.getStatus();
        }
        LIZIZ = status;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init variables: isEnable: ");
        sb.append(LIZIZ);
        sb.append(" gidListConfig: ");
        sb.append(LIZJ);
        sb.append(", hostEventMatchMap: ");
        sb.append(LIZLLL);
        LuckyDogLogger.i("TaskFullPathManager", StringBuilderCache.release(sb));
    }

    public static C409280FuV LIZLLL(String str) {
        C409290FuW c409290FuW = LJFF.get(str);
        if (c409290FuW != null) {
            return c409290FuW.LIZ;
        }
        return null;
    }

    public static boolean LIZ(String str) {
        if (LIZIZ != ConfigStatus.ReadyAndOpen.getStatus()) {
            LuckyDogLogger.i("TaskFullPathManager", "开关没有ready 不返回全链路参数");
            return false;
        }
        ArrayList<String> arrayList = LIZJ;
        if (arrayList != null && arrayList.contains(str)) {
            return true;
        }
        LuckyDogLogger.i("TaskFullPathManager", "任务不需要关联 不返回全链路参数");
        return false;
    }

    public static void LIZJ(String str, boolean z) {
        C409290FuW c409290FuW = LJFF.get(str);
        if (c409290FuW != null) {
            c409290FuW.LIZ.LIZIZ++;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("doNewEventAssociated onCall, globalTaskId：");
            sb.append(str);
            sb.append(" 新事件加入后index+1, 当前index: ");
            sb.append(c409290FuW.LIZ.LIZIZ);
            LuckyDogLogger.i("TaskFullPathManager", StringBuilderCache.release(sb));
            if (z) {
                c409290FuW.LIZIZ = true;
            }
        }
    }

    public static void LJII(C409280FuV c409280FuV, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("origin_tag", str);
        jSONObject.put("global_task_id", c409280FuV.LIZJ);
        jSONObject.put("session_id", c409280FuV.LIZ);
        jSONObject.put("index", c409280FuV.LIZIZ);
        LuckyDogAppLog.onAppLogEvent("luckydog_task_full_road", jSONObject);
        LIZJ(c409280FuV.LIZJ, false);
    }

    public static C409280FuV LJ(String str, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("前端尝试获取全链路参数, gid: ");
        sb.append(str);
        sb.append(", isBeginEvent: ");
        sb.append(z);
        LuckyDogLogger.i("TaskFullPathManager", StringBuilderCache.release(sb));
        if (!LIZ(str)) {
            return null;
        }
        C409280FuV c409280FuVLIZLLL = LIZLLL(str);
        if (z && c409280FuVLIZLLL == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("doPathFirstBegin onCall, globalTaskId：");
            sb2.append(str);
            sb2.append(" 创建新的全链路参数");
            LuckyDogLogger.i("TaskFullPathManager", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(LuckyDogApiConfigManager.INSTANCE.getDeviceId());
            sb3.append("_");
            sb3.append(System.currentTimeMillis());
            LJFF.put(str, new C409290FuW(new C409280FuV(StringBuilderCache.release(sb3), str)));
            return LIZLLL(str);
        }
        return c409280FuVLIZLLL;
    }

    public static boolean LJI(String str, JSONObject jSONObject) {
        C408220Fsn c408220Fsn = LIZLLL.get(str);
        if (c408220Fsn == null) {
            return false;
        }
        HashMap<String, ArrayList<String>> mapLIZJ = c408220Fsn.LIZJ();
        if (mapLIZJ == null || mapLIZJ.isEmpty()) {
            return true;
        }
        for (String str2 : mapLIZJ.keySet()) {
            String strOptString = jSONObject.optString(str2, "");
            ArrayList<String> arrayList = mapLIZJ.get(str2);
            if (arrayList == null || !arrayList.contains(strOptString)) {
                return false;
            }
        }
        return true;
    }

    public static void LJFF(String str, String str2, JSONObject jSONObject) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("任务管理器尝试获取全链路参数, gid: ");
        sb.append(str2);
        sb.append(", event: ");
        sb.append(str);
        LuckyDogLogger.i("TaskFullPathManager", StringBuilderCache.release(sb));
        if (!LIZ(str2)) {
            return;
        }
        if (Intrinsics.areEqual(str, "luckydog_task_manager_receive")) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("该事件不加全链路: ");
            sb2.append(str);
            LuckyDogLogger.i("TaskFullPathManager", StringBuilderCache.release(sb2));
            return;
        }
        C409280FuV c409280FuVLIZLLL = LIZLLL(str2);
        if (c409280FuVLIZLLL == null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("未获取到全链路参数: ");
            sb3.append(str);
            sb3.append(", gid: ");
            sb3.append(str2);
            LuckyDogLogger.i("TaskFullPathManager", StringBuilderCache.release(sb3));
            return;
        }
        jSONObject.put("session_id", c409280FuVLIZLLL.LIZ);
        jSONObject.put("index", c409280FuVLIZLLL.LIZIZ);
        if (Intrinsics.areEqual(str, "luckydog_task_manager_begin_open")) {
            LIZJ(str2, true);
        } else if (!Intrinsics.areEqual(str, "luckydog_task_manager_complete") && !Intrinsics.areEqual(str, "luckydog_task_manager_failure")) {
            LIZJ(str2, false);
        } else {
            LuckyDogLogger.i("TaskFullPathManager", "doLastEventAssociated onCall, 最后一个事件上报后删除entry");
            LJFF.remove(str2);
        }
    }

    /* JADX WARN: Not initialized variable reg: 11, insn: 0x0153: INVOKE 
      (r9v0 ?? I:X.150M)
      (r10v0 ?? I:java.lang.String)
      (r11 I:java.lang.String)
      (r12 I:int)
      (r13 I:java.lang.String)
      (r14 I:java.lang.String)
      (r15 I:java.lang.String)
      (r16 I:int)
     STATIC call: X.150M.LJIIIIZZ(X.150M, java.lang.String, java.lang.String, int, java.lang.String, java.lang.String, java.lang.String, int):void A[MD:(X.150M, java.lang.String, java.lang.String, int, java.lang.String, java.lang.String, java.lang.String, int):void (m)] (LINE:117899603), block:B:66:0x013f */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x0153: INVOKE 
      (r9 I:X.150M)
      (r10 I:java.lang.String)
      (r11 I:java.lang.String)
      (r12 I:int)
      (r13 I:java.lang.String)
      (r14 I:java.lang.String)
      (r15 I:java.lang.String)
      (r16 I:int)
     STATIC call: X.150M.LJIIIIZZ(X.150M, java.lang.String, java.lang.String, int, java.lang.String, java.lang.String, java.lang.String, int):void A[MD:(X.150M, java.lang.String, java.lang.String, int, java.lang.String, java.lang.String, java.lang.String, int):void (m)] (LINE:117899603), block:B:66:0x013f */
    public final void onAppLogEvent(String str, String str2, String str3, Long l, Long l2, Boolean bool, String str4) {
        C150M c150mLJIIIIZZ;
        String strLJIIIIZZ;
        ArrayList<String> arrayListLIZ;
        String str5;
        String string;
        HashMap<String, ArrayList<String>> mapLIZJ;
        if (str2 != null) {
            try {
                LJIIIIZZ(this, str2, str4, 1, null, null, null, 56);
                if (LIZLLL.get(str2) == null) {
                    return;
                }
                if (LIZIZ < ConfigStatus.ReadyAndOpen.getStatus()) {
                    LJIIIIZZ(this, str2, str4, 0, "config_switch_off", null, null, 52);
                    return;
                }
                ArrayList<String> arrayList = LIZJ;
                if (arrayList != null && !arrayList.isEmpty()) {
                    C408220Fsn c408220Fsn = LIZLLL.get(str2);
                    if (c408220Fsn != null && (arrayListLIZ = c408220Fsn.LIZ()) != null && !arrayListLIZ.isEmpty()) {
                        if (str4 != null) {
                            str5 = str4;
                        } else {
                            str5 = "";
                        }
                        if (LJI(str2, new JSONObject(str5))) {
                            int size = arrayListLIZ.size();
                            for (int i = 0; i < size; i++) {
                                String str6 = arrayListLIZ.get(i);
                                if (str6 != null) {
                                    String str7 = str6;
                                    ArrayList<String> arrayList2 = LIZJ;
                                    if (arrayList2 != null && arrayList2.contains(str7)) {
                                        ConcurrentHashMap<String, C409290FuW> concurrentHashMap = LJFF;
                                        if (concurrentHashMap.get(str7) == null) {
                                            LJIIIIZZ(this, str2, str4, 0, "task_not_show", str7, null, 36);
                                        } else {
                                            C409290FuW c409290FuW = concurrentHashMap.get(str7);
                                            if (c409290FuW != null && c409290FuW.LIZIZ) {
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append("成功匹配业务埋点tag: ");
                                                sb.append(str2);
                                                sb.append(", globalTaskId: ");
                                                sb.append(str7);
                                                sb.append(", 上报全链路标准埋点");
                                                LuckyDogLogger.i("TaskFullPathManager", StringBuilderCache.release(sb));
                                                C409290FuW c409290FuW2 = concurrentHashMap.get(str7);
                                                if (c409290FuW2 == null) {
                                                    Intrinsics.throwNpe();
                                                }
                                                LJII(c409290FuW2.LIZ, str2);
                                            } else {
                                                LJIIIIZZ(this, str2, str4, 0, "task_not_begin_open", str7, null, 36);
                                            }
                                        }
                                    } else {
                                        LJIIIIZZ(this, str2, str4, 0, "task_gid_not_match", str7, null, 36);
                                    }
                                } else {
                                    throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
                                }
                            }
                            return;
                        }
                        C408220Fsn c408220Fsn2 = LIZLLL.get(str2);
                        if (c408220Fsn2 == null || (mapLIZJ = c408220Fsn2.LIZJ()) == null || (string = mapLIZJ.toString()) == null) {
                            string = "null";
                        }
                        LJIIIIZZ(this, str2, str4, 0, "task_rule_not_match", null, string, 20);
                        return;
                    }
                    LJIIIIZZ(this, str2, str4, 0, "config_empty_associated_gid", null, null, 52);
                    return;
                }
                LJIIIIZZ(this, str2, str4, 0, "config_gid_list_empty", null, null, 52);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.ta.taskmanager.TaskFullPathManager", "onAppLogEvent", "java/lang/Throwable", ProfileManager.VERSION);
                LJIIIIZZ(c150mLJIIIIZZ, str2, strLJIIIIZZ, 0, th.getLocalizedMessage(), null, null, 48);
            }
        }
    }

    public static void LJIIIIZZ(C150M c150m, String str, String str2, int i, String str3, String str4, String str5, int i2) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        if ((i2 & 8) != 0) {
            str3 = null;
        }
        if ((i2 & 16) != 0) {
            str4 = null;
        }
        if ((i2 & 32) != 0) {
            str5 = null;
        }
        c150m.getClass();
        LuckyDogApiConfigManager.INSTANCE.getClass();
        if (LuckyDogApiConfigManager.LJIJJ == 8663) {
            if (Intrinsics.areEqual(str, "shoot") || Intrinsics.areEqual(str, "publish")) {
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("tryReportFullPathHelperEvent, originTag: ");
                    sb.append(str);
                    LuckyDogLogger.i("TaskFullPathManager", StringBuilderCache.release(sb));
                    if (str2 == null) {
                        str2 = "";
                    }
                    JSONObject jSONObject = new JSONObject(str2);
                    jSONObject.put("origin_tag", str);
                    jSONObject.put("is_record", i);
                    if (str3 != null) {
                        jSONObject.put(MiPushCommandMessage.KEY_REASON, str3);
                    }
                    if (str4 != null) {
                        jSONObject.put("global_task_id", str4);
                    }
                    if (str5 != null) {
                        jSONObject.put("match_rules", str5);
                    }
                    LuckyDogAppLog.onAppLogEvent("luckydog_task_full_road_helper", jSONObject);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.ta.taskmanager.TaskFullPathManager", "tryReportFullPathHelperEvent", "java/lang/Throwable", ProfileManager.VERSION);
                    LuckyDogLogger.e("TaskFullPathManager", th.getLocalizedMessage());
                }
            }
        }
    }
}
