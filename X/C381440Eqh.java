package X;

import Y.ACallableS4S1100000_8;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.usercenter.experiment.TableExpiredTimeConfig;
import com.ss.android.ugc.aweme.usercenter.experiment.UserCenterTableExpiredTimeExp;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import com.ss.android.ugc.aweme.usercenter.internal.storage.TableStorageIns;
import com.ss.android.ugc.aweme.usercenter.internal.utils.UserCenterUtils;
import com.ss.android.ugc.aweme.usercenter.service.UCUserRelationStatusLocalUpdateService;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Eqh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C381440Eqh {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str) {
        if (str != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(' ');
            sb.append("");
            ALog.i("UserCenterMonitor", StringBuilderCache.release(sb));
        }
    }

    public static void LIZIZ(String str, String str2) {
        if (str == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(' ');
        if (str2 == null) {
            str2 = "";
        }
        sb.append(str2);
        ALog.w("UserCenterMonitor", StringBuilderCache.release(sb));
    }

    public static void LJ(String str, List list) {
        if (list != null && !list.isEmpty() && UserCenterUtils.LIZ()) {
            String curUserId = AccountProxyService.userService().getCurUserId();
            if (UIUtils.isInUIThread()) {
                Task.callInBackground(new ACallableS4S1100000_8(list, str, curUserId, 0));
            } else {
                LIZLLL(str, list);
            }
        }
    }

    public static void LIZLLL(String str, List list) {
        HashMap map;
        HashMap map2;
        int i;
        boolean zEquals;
        boolean z;
        ArrayList arrayList;
        Iterator it;
        String recommendReason;
        String str2;
        int i2;
        String json;
        int i3;
        String str3;
        int iHashCode;
        long j;
        int i4;
        String str4 = "recommend_api";
        if (list.isEmpty()) {
            return;
        }
        long familiarExpiredTime = ((TableExpiredTimeConfig) UserCenterTableExpiredTimeExp.LIZ.getValue()).getFamiliarExpiredTime() * 1000;
        try {
            map = new HashMap();
            map2 = new HashMap();
            if (!UCTable.FAMILIAR.isNotDowngrade()) {
                i = 1;
            } else {
                i = 0;
            }
            zEquals = TextUtils.equals(str, "recommend_api");
            if (!TextUtils.equals(str, "recommend_api")) {
                z = true;
            } else {
                z = false;
            }
            arrayList = new ArrayList();
            it = list.iterator();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.use.mon.mon25", "realReportDbDiff", "java/lang/Exception", ProfileManager.VERSION);
            return;
        }
        while (true) {
            String str5 = "";
            if (!it.hasNext()) {
                break;
            }
            User user = (User) it.next();
            map.clear();
            map2.clear();
            InterfaceC379390EnO<E> interfaceC379390EnOLJI = TableStorageIns.LIZ.LJ().LJI();
            String uid = user.getUid();
            if (uid == null) {
                uid = "";
            }
            Map mapLJII = interfaceC379390EnOLJI.LJII(CollectionsKt__CollectionsJVMKt.listOf(uid));
            String uid2 = user.getUid();
            if (uid2 == null) {
                uid2 = "";
            }
            C381450Eqi c381450Eqi = (C381450Eqi) mapLJII.get(uid2);
            if (c381450Eqi == null) {
                if ((zEquals || z) && StringUtilsKt.isNonNullOrEmpty(user.getUid())) {
                    C381450Eqi c381450Eqi2 = new C381450Eqi();
                    C381520Eqp.LJI(user, c381450Eqi2);
                    arrayList.add(c381450Eqi2);
                    LIZJ("add", null, user.getRecommendReason());
                }
                i3 = 1;
                i2 = 0;
            } else {
                if (str == null || ((iHashCode = str.hashCode()) == -2056419560 ? !str.equals("familiar_feed") : iHashCode == -1141638121 ? !str.equals("recommend_api") : !(iHashCode == 3138974 && str.equals("feed")))) {
                    recommendReason = null;
                } else {
                    recommendReason = user.getRecommendReason();
                }
                String str6 = c381450Eqi.LJ;
                if (str6 == null) {
                    str6 = "";
                }
                if (recommendReason == null) {
                    str2 = "";
                } else {
                    str2 = recommendReason;
                }
                if (!TextUtils.equals(str6, str2)) {
                    if (recommendReason == null) {
                        str3 = "";
                    } else {
                        str3 = recommendReason;
                    }
                    map.put("recommend_reason", str3);
                    String str7 = c381450Eqi.LJ;
                    if (str7 == null) {
                        str7 = "";
                    }
                    map2.put("recommend_reason", str7);
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                try {
                    json = GsonProvider.CC.get().getGson().toJson(user.recommendTemplate);
                    if (json == null) {
                        json = "";
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.use.mon.mon25", "realReportDbDiff", "java/lang/Exception", ProfileManager.VERSION);
                    json = "";
                }
                String str8 = c381450Eqi.LJFF;
                if (str8 == null) {
                    str8 = "";
                }
                if (!TextUtils.equals(str8, json)) {
                    map.put("recommend_template", json);
                    map2.put("recommend_template", c381450Eqi.LJFF);
                    i2++;
                }
                if ((zEquals || z) && StringUtilsKt.isNonNullOrEmpty(recommendReason)) {
                    LIZJ("update", c381450Eqi.LJ, recommendReason);
                    C381520Eqp.LJI(user, c381450Eqi);
                    arrayList.add(c381450Eqi);
                }
                i3 = 0;
            }
            long jLIZJ = UserCenterUtils.LIZJ();
            long j2 = 0;
            if (c381450Eqi != null) {
                j = c381450Eqi.LIZ;
                if (j <= 0) {
                    j = c381450Eqi.LIZIZ;
                }
            } else {
                j = 0;
            }
            if (jLIZJ > j + familiarExpiredTime) {
                i4 = 1;
            } else {
                i4 = 0;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("uid", user.getUid());
            eventMapBuilderNewBuilder.appendParam("is_local_empty", i3);
            eventMapBuilderNewBuilder.appendParam("is_local_data_expired", i4);
            eventMapBuilderNewBuilder.appendParam("total_fields_count", 2);
            eventMapBuilderNewBuilder.appendParam("diff_fields_count", i2);
            eventMapBuilderNewBuilder.appendParam("diff_server_fields", GsonProvider.CC.get().getGson().toJson(map));
            eventMapBuilderNewBuilder.appendParam("diff_local_fields", GsonProvider.CC.get().getGson().toJson(map2));
            if (c381450Eqi != null) {
                long j3 = c381450Eqi.LIZ;
                if (j3 > 0) {
                    j2 = j3;
                } else {
                    j2 = c381450Eqi.LIZIZ;
                }
            }
            eventMapBuilderNewBuilder.appendParam("last_update_time", j2);
            eventMapBuilderNewBuilder.appendParam("is_familiar_downgrade", i);
            if (str != null) {
                str5 = str;
            }
            eventMapBuilderNewBuilder.appendParam("source", str5);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("user_center_data_diff", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.usercenter.monitor.MonitorHelper", "com.ss.android.ugc.aweme.usercenter.monitor.MonitorHelper", "realReportDbDiff", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "0");
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.use.mon.mon25", "realReportDbDiff", "java/lang/Exception", ProfileManager.VERSION);
            return;
        }
        if (str == null) {
            str4 = "";
        } else {
            int iHashCode2 = str.hashCode();
            if (iHashCode2 != -2056419560) {
                if (iHashCode2 != -1141638121) {
                    if (iHashCode2 == 3138974 && str.equals("feed")) {
                        str4 = "familiar_feed";
                    }
                } else if (!str.equals("recommend_api")) {
                }
                str4 = "";
            } else {
                if (!str.equals("familiar_feed")) {
                    str4 = "";
                }
                str4 = "familiar_feed";
            }
        }
        if ((!arrayList.isEmpty()) && str4.length() > 0 && UCUserRelationStatusLocalUpdateService.LJIIIZ(str4)) {
            TableStorageIns tableStorageIns = TableStorageIns.LIZ;
        }
    }

    public static void LIZJ(String str, String str2, String str3) {
        if (TextUtils.equals(str2, str3)) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("table_name", "familiar");
        eventMapBuilderNewBuilder.appendParam("column", MiPushCommandMessage.KEY_REASON);
        eventMapBuilderNewBuilder.appendParam("type", str);
        eventMapBuilderNewBuilder.appendParam("origin_value", str2);
        eventMapBuilderNewBuilder.appendParam("new_value", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("local_user_center_correct", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.usercenter.monitor.MonitorHelper", "com.ss.android.ugc.aweme.usercenter.monitor.MonitorHelper", "mobReasonLocalUserCenterCorrect", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJFF(UCTable uCTable, int i, boolean z, boolean z2, long j, Throwable th) {
        String idlTableName;
        if (!UserCenterUtils.LIZ()) {
            return;
        }
        int statusCode = 0;
        String message = null;
        if (th == null) {
            if (!z2) {
                statusCode = -1;
            }
        } else {
            try {
                statusCode = ObjectExtKt.getStatusCode(-1, th);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.use.mon.mon25", "reportNet", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (uCTable != null) {
            idlTableName = uCTable.getIdlTableName();
        } else {
            idlTableName = null;
        }
        eventMapBuilderNewBuilder.appendParam("table_name", idlTableName);
        eventMapBuilderNewBuilder.appendParam("uid", AccountProxyService.userService().getCurUserId());
        eventMapBuilderNewBuilder.appendParam("request_source", i);
        eventMapBuilderNewBuilder.appendParam("is_first_request", z ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("is_success", z2 ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("cost_time", SystemClock.elapsedRealtime() - j);
        if (th != null) {
            message = th.getMessage();
        }
        eventMapBuilderNewBuilder.appendParam("error_msg", message);
        eventMapBuilderNewBuilder.appendParam("error_code", statusCode);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("user_center_net_report", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.usercenter.monitor.MonitorHelper", "com.ss.android.ugc.aweme.usercenter.monitor.MonitorHelper", "reportNet", "(Lcom/ss/android/ugc/aweme/usercenter/internal/model/UCTable;IZZJLjava/lang/Throwable;)V", "0");
    }

    public static void LJI(String str, long j, String str2, int i, Throwable th, String str3, int i2) {
        String str4;
        String message = null;
        if ((i2 & 32) != 0) {
            str3 = null;
        }
        if ((i2 & 64) != 0) {
            str4 = "db";
        } else {
            str4 = null;
        }
        if (UserCenterUtils.LIZ()) {
            String stackTraceString = "";
            if (th != null) {
                try {
                    message = th.getMessage();
                    stackTraceString = Log.getStackTraceString(th);
                    Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
                    if (stackTraceString.length() > 2000) {
                        stackTraceString = stackTraceString.substring(0, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
                        Intrinsics.checkNotNullExpressionValue(stackTraceString, "substring(...)");
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.use.mon.mon25", "reportOperateDb", "java/lang/Exception", ProfileManager.VERSION);
                    return;
                }
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("table_name", str);
            eventMapBuilderNewBuilder.appendParam("stage", str4);
            eventMapBuilderNewBuilder.appendParam("uid", AccountProxyService.userService().getCurUserId());
            eventMapBuilderNewBuilder.appendParam("op_type", str2);
            eventMapBuilderNewBuilder.appendParam(PushMessageHelper.ERROR_TYPE, str3);
            eventMapBuilderNewBuilder.appendParam("is_success", i);
            eventMapBuilderNewBuilder.appendParam("cost_time", Float.valueOf((SystemClock.elapsedRealtimeNanos() - j) / 1000.0f));
            eventMapBuilderNewBuilder.appendParam("error_msg", message);
            eventMapBuilderNewBuilder.appendParam("error_stack", stackTraceString);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("user_center_operate_db_report", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.usercenter.monitor.MonitorHelper", "com.ss.android.ugc.aweme.usercenter.monitor.MonitorHelper", "reportOperateDb", "(Ljava/lang/String;JLjava/lang/String;ILjava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V", "0");
        }
    }
}
