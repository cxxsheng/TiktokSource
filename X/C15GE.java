package X;

import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.awemepushapi.IPushPermissionGuideData;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.15GE, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15GE {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(IPushPermissionGuideData pushPermissionGuideData) {
        Intrinsics.checkNotNullParameter(pushPermissionGuideData, "pushPermissionGuideData");
        long jLJFF = pushPermissionGuideData.LJFF();
        String strValueOf = String.valueOf(pushPermissionGuideData.getGroupId());
        int iLJJJLZIJ = pushPermissionGuideData.LJJJLZIJ();
        String strLJJLIIIJILLIZJL = pushPermissionGuideData.LJJLIIIJILLIZJL();
        String sender = pushPermissionGuideData.getSender();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("rule_id", jLJFF);
            jSONObject.put("group_id", strValueOf);
            jSONObject.put("push_show_type", iLJJJLZIJ);
            jSONObject.put("ttpush_event_extra", strLJJLIIIJILLIZJL);
            jSONObject.put("rule_id64", String.valueOf(jLJFF));
            jSONObject.put("sender", sender);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pus.per3.ReportUtils", "reportPushClick", "org/json/JSONException", ProfileManager.VERSION);
        }
        C447300HZd.LIZ.LJIIJJI(jLJFF, ApplicationHolder.getApplication().getApplicationContext(), strValueOf, "", jSONObject, false);
    }

    public static void LIZLLL(IPushPermissionGuideData pushPermissionGuideData, JSONObject ttpushEventExtra) throws JSONException {
        Intrinsics.checkNotNullParameter(pushPermissionGuideData, "pushPermissionGuideData");
        Intrinsics.checkNotNullParameter(ttpushEventExtra, "ttpushEventExtra");
        long jLJFF = pushPermissionGuideData.LJFF();
        String strValueOf = String.valueOf(pushPermissionGuideData.getGroupId());
        int iLJJJLZIJ = pushPermissionGuideData.LJJJLZIJ();
        String sender = pushPermissionGuideData.getSender();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("rule_id", jLJFF);
            jSONObject.put("group_id", strValueOf);
            jSONObject.put("push_show_type", iLJJJLZIJ);
            jSONObject.put("ttpush_event_extra", ttpushEventExtra);
            jSONObject.put("rule_id64", String.valueOf(jLJFF));
            jSONObject.put("sender", sender);
            jSONObject.put("biz_type", "pull_push_guide");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pus.per3.ReportUtils", "reportPushClick$aweme_push_lib_base_release", "org/json/JSONException", ProfileManager.VERSION);
        }
        C447300HZd.LIZ.LJIIJJI(jLJFF, ApplicationHolder.getApplication().getApplicationContext(), strValueOf, "", jSONObject, false);
    }

    public static void LIZIZ(String enterFrom, String reason, Map map) throws JSONException {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(reason, "reason");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enter_from", enterFrom);
        jSONObject.put("event_type", "show_failed");
        jSONObject.put("failed_reason", reason);
        try {
            Set<Map.Entry> setEntrySet = ((HashMap) map).entrySet();
            if (setEntrySet != null) {
                for (Map.Entry entry : setEntrySet) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pus.per3.ReportUtils", "reportDialogShowFailedEvent", "org/json/JSONException", ProfileManager.VERSION);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("out_app_notify_guide", jSONObject, "com.ss.android.ugc.push.permission_dialog.ReportUtils", "com.ss.android.ugc.push.permission_dialog.ReportUtils", "reportDialogShowFailedEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "0");
    }

    public static void LJ(C15G0 subscribeGuideRequest, String eventType, Integer num) throws JSONException {
        Intrinsics.checkNotNullParameter(subscribeGuideRequest, "subscribeGuideRequest");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("enter_from", subscribeGuideRequest.LIZ);
            jSONObject.put("event_type", eventType);
            jSONObject.put("guide_type", "half_screen");
            jSONObject.put("show_reason", subscribeGuideRequest.LIZIZ);
            jSONObject.put("scene_id", subscribeGuideRequest.LIZJ);
            jSONObject.put("object_id", subscribeGuideRequest.LJFF);
            if (num != null) {
                jSONObject.put("target_landing_type", num.intValue());
            }
            Map<String, Object> map = subscribeGuideRequest.LJII;
            if (map != null) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pus.per3.ReportUtils", "reportSubscribeDialogClick", "org/json/JSONException", ProfileManager.VERSION);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("subscription_push_pop_click", jSONObject, "com.ss.android.ugc.push.permission_dialog.ReportUtils", "com.ss.android.ugc.push.permission_dialog.ReportUtils", "reportSubscribeDialogClick", "(Lcom/ss/android/ugc/awemepushapi/SubscribeGuideRequest;Ljava/lang/String;Ljava/lang/Integer;)V", "0");
    }

    public static void LJFF(C15G0 subscribeGuideRequest, String eventType, String failedReason) throws JSONException {
        Intrinsics.checkNotNullParameter(subscribeGuideRequest, "subscribeGuideRequest");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(failedReason, "failedReason");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("enter_from", subscribeGuideRequest.LIZ);
            jSONObject.put("event_type", eventType);
            jSONObject.put("guide_type", "half_screen");
            jSONObject.put("show_reason", subscribeGuideRequest.LIZIZ);
            jSONObject.put("scene_id", subscribeGuideRequest.LIZJ);
            jSONObject.put("object_id", subscribeGuideRequest.LJFF);
            jSONObject.put("fail_reason", failedReason);
            Map<String, Object> map = subscribeGuideRequest.LJII;
            if (map != null) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pus.per3.ReportUtils", "reportSubscribeDialogShow", "org/json/JSONException", ProfileManager.VERSION);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("subscription_push_pop_show", jSONObject, "com.ss.android.ugc.push.permission_dialog.ReportUtils", "com.ss.android.ugc.push.permission_dialog.ReportUtils", "reportSubscribeDialogShow", "(Lcom/ss/android/ugc/awemepushapi/SubscribeGuideRequest;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public static void LIZ(String enterFrom, String guideType, String eventType, String notifyType, Map map) {
        Set<Map.Entry> setEntrySet;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(guideType, "guideType");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(notifyType, "notifyType");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enter_from", enterFrom);
        jSONObject.put("guide_type", guideType);
        jSONObject.put("event_type", eventType);
        jSONObject.put("notify_type", notifyType);
        if (map != null && (setEntrySet = map.entrySet()) != null) {
            for (Map.Entry entry : setEntrySet) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("out_app_notify_guide", jSONObject, "com.ss.android.ugc.push.permission_dialog.ReportUtils", "com.ss.android.ugc.push.permission_dialog.ReportUtils", "reportDialogEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "0");
        switch (eventType.hashCode()) {
            case -1367724422:
                if (eventType.equals("cancel")) {
                    C447300HZd.LIZ.LJFF(enterFrom, "cancel", false);
                    break;
                }
                break;
            case 3529469:
                if (eventType.equals("show")) {
                    C447300HZd.LIZ.getClass();
                    PushServiceManager.get().getIPermissionBootExternalService().onNotificationPermissionDialogRequestResultEvent(enterFrom, "host", 0, 0, true, "success");
                    break;
                }
                break;
            case 94750088:
                if (eventType.equals("click")) {
                    C447300HZd.LIZ.LJFF(enterFrom, "click", true);
                    break;
                }
                break;
            case 94756344:
                if (eventType.equals("close")) {
                    C447300HZd.LIZ.LJFF(enterFrom, "close", false);
                    break;
                }
                break;
        }
    }
}
