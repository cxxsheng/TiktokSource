package X;

import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.multi_device_resume.constant.MDRClientType;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0thH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1679480thH {
    public static boolean LIZ;

    public static void LIZJ(String str) {
        JSONObject jSONObject;
        if (str == null) {
            jSONObject = null;
        } else {
            try {
                jSONObject = new JSONObject(str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mul7.ut.mul24", "con20sea4s", "java/lang/Throwable", ProfileManager.VERSION);
                return;
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("continued_broadcast_searching", jSONObject, "com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeTracker", "com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeTracker", "continueSearchingShow", "(Ljava/lang/String;)V", "0");
    }

    public static boolean LJIIIIZZ(C305500BrV c305500BrV) {
        try {
            String strOptString = new JSONObject(c305500BrV.LIZLLL).optString("from_platform");
            if (strOptString != null && StringsKt__StringsKt.contains((CharSequence) strOptString, (CharSequence) "Android", true)) {
                return true;
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro11.mul10.MultiDeviceData", "commonParams", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIL(X.C1679450thE r14) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1679480thH.LJIIL(X.0thE):void");
    }

    public static void LJIIJ(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("schema", str);
        jSONObject.put(PushMessageHelper.ERROR_MESSAGE, str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("pad_schema_route_fail_monitor", jSONObject, "com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeTracker", "com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeTracker", "padSchemaOpenFail", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZLLL(int i, String str) {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("continued_broadcast_guide_click", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("guide_style", String.valueOf(i)), TuplesKt.to("trigger_name", str)), "com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeTracker", "com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeTracker", "continuedBroadcastGuideClick", "(ILjava/lang/String;)V", "0");
    }

    public static void LJ(int i, String str) {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("continued_broadcast_guide_show", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("guide_style", String.valueOf(i)), TuplesKt.to("trigger_name", str)), "com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeTracker", "com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeTracker", "continuedBroadcastGuideShow", "(ILjava/lang/String;)V", "0");
    }

    public static void LIZ(Integer num, String str, String str2) {
        JSONObject jSONObject;
        if (str == null) {
            jSONObject = null;
        } else {
            try {
                jSONObject = new JSONObject(str);
                jSONObject.put("record_type", num);
                jSONObject.put("item_id", str2);
                jSONObject.put("push_version_code", jSONObject.optString("version_code"));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mul7.ut.mul24", "con20rem2s", "java/lang/Throwable", ProfileManager.VERSION);
                return;
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("continuing_remind_show", jSONObject, "com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeTracker", "com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeTracker", "continueRemindShow", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "0");
        LIZ = true;
    }

    public static void LJIIJJI(int i, String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("error_code", i);
        jSONObject.put(PushMessageHelper.ERROR_MESSAGE, str2);
        jSONObject.put(Scene.SCENE_SERVICE, str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("continued_broadcast_push_result", jSONObject, "com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeTracker", "com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeTracker", "recordPushResult", "(Ljava/lang/String;ILjava/lang/String;)V", "0");
    }

    public static void LJIJI(int i, String enterFrom, String clickPosition) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(clickPosition, "clickPosition");
        MDRClientType.Companion.getClass();
        TrackerAttributionWrapper.mobClickHelperOnEventV3("continued_broadcast_popup_click", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", enterFrom), TuplesKt.to("click_position", clickPosition), TuplesKt.to("continued_broadcast_from", C1679940ti1.LIZ(i))), "com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeTracker", "com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeTracker", "reportPopupClick", "(Ljava/lang/String;Ljava/lang/String;I)V", "0");
    }

    public static void LJIL(int i, String enterFrom, String clickPosition) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(clickPosition, "clickPosition");
        MDRClientType.Companion.getClass();
        TrackerAttributionWrapper.mobClickHelperOnEventV3("continued_broadcast_toast_click", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", enterFrom), TuplesKt.to("toast_type", "play"), TuplesKt.to("click_position", clickPosition), TuplesKt.to("continued_broadcast_from", C1679940ti1.LIZ(i))), "com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeTracker", "com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeTracker", "reportToastClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "0");
    }

    public static void LIZIZ(long j, List list, JSONObject jSONObject) throws JSONException {
        int i;
        int i2;
        int i3;
        String str;
        int i4 = 0;
        String str2 = null;
        if (list != null) {
            Iterator it = list.iterator();
            i = 0;
            i2 = 0;
            i3 = 0;
            while (it.hasNext()) {
                C305500BrV c305500BrV = (C305500BrV) it.next();
                int i5 = c305500BrV.LIZIZ;
                if (i5 == 2) {
                    i4++;
                    str2 = c305500BrV.LIZJ;
                    if (LJIIIIZZ(c305500BrV)) {
                        i2++;
                    } else {
                        i++;
                    }
                } else if (i5 == 4 || i5 == 3) {
                    i3++;
                }
            }
        } else {
            i = 0;
            i2 = 0;
            i3 = 0;
        }
        JSONObject jSONObject2 = new JSONObject();
        ExtensionsKt.LIZJ(jSONObject2, jSONObject);
        int i6 = i4 + i3;
        jSONObject2.put("success_device_num", i6);
        jSONObject2.put("success_pc_num", i3);
        jSONObject2.put("success_pad_num", i4);
        jSONObject2.put("success_version_code", str2);
        jSONObject2.put("success_ios_num", i);
        jSONObject2.put("success_android_num", i2);
        if (i6 > 0) {
            str = "success";
        } else {
            str = "fail";
        }
        jSONObject2.put("result", str);
        jSONObject2.put("push_response_time", (System.currentTimeMillis() - j) / 2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("continued_broadcast_result_show", jSONObject2, "com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeTracker", "com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeTracker", "continueSearchingResultShow", "(Lorg/json/JSONObject;Ljava/util/List;J)V", "0");
    }

    public static void LJII(long j, List list, JSONObject jSONObject) throws JSONException {
        int i;
        int i2;
        int i3;
        String str;
        int i4 = 0;
        String str2 = null;
        if (list != null) {
            Iterator it = list.iterator();
            i = 0;
            i2 = 0;
            i3 = 0;
            while (it.hasNext()) {
                C305500BrV c305500BrV = (C305500BrV) it.next();
                int i5 = c305500BrV.LIZIZ;
                if (i5 == 2) {
                    i4++;
                    str2 = c305500BrV.LIZJ;
                    if (LJIIIIZZ(c305500BrV)) {
                        i2++;
                    } else {
                        i++;
                    }
                } else if (i5 == 4 || i5 == 3) {
                    i3++;
                }
            }
        } else {
            i = 0;
            i2 = 0;
            i3 = 0;
        }
        JSONObject jSONObject2 = new JSONObject();
        ExtensionsKt.LIZJ(jSONObject2, jSONObject);
        int i6 = i4 + i3;
        jSONObject2.put("success_device_num", i6);
        jSONObject2.put("success_pc_num", i3);
        jSONObject2.put("success_pad_num", i4);
        jSONObject2.put("success_version_code", str2);
        jSONObject2.put("success_ios_num", i);
        jSONObject2.put("success_android_num", i2);
        jSONObject2.put("push_response_time", (System.currentTimeMillis() - j) / 2);
        if (i6 > 0) {
            str = "success";
        } else {
            str = "fail";
        }
        jSONObject2.put("result", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_screen_share_search_result", jSONObject2, "com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeTracker", "com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeTracker", "continuedLiveSearchingResultShow", "(Lorg/json/JSONObject;Ljava/util/List;J)V", "0");
    }

    public static void LJFF(int i, int i2, String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status_code", i);
        jSONObject.put("status_msg", str);
        jSONObject.put("impr_id", str2);
        jSONObject.put("has_task", i2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("continued_broadcast_query_video", jSONObject, "com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeTracker", "com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeTracker", "continuedBroadcastQueryVideo", "(ILjava/lang/String;Ljava/lang/String;I)V", "0");
    }

    public static void LJIJ(int i, Integer num, String errorMsg, String str) throws JSONException {
        JSONObject jSONObject;
        String strOptString;
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        String strOptString2 = null;
        try {
            jSONObject = new JSONObject(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mul7.ut.mul24", "reportPadResumeFail", "java/lang/Throwable", ProfileManager.VERSION);
            jSONObject = null;
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("error_code", i);
        jSONObject2.put(PushMessageHelper.ERROR_MESSAGE, errorMsg);
        jSONObject2.put("record_type", num);
        if (jSONObject != null) {
            strOptString = jSONObject.optString("version_code");
        } else {
            strOptString = null;
        }
        jSONObject2.put("push_version_code", strOptString);
        if (jSONObject != null) {
            strOptString2 = jSONObject.optString("push_system");
        }
        jSONObject2.put("push_system", strOptString2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("pad_continued_broadcast_fail", jSONObject2, "com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeTracker", "com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeTracker", "reportPadResumeFail", "(ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIIZ(X.C1679450thE r19, X.C1679440thD r20, java.lang.Integer r21, int r22) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1679480thH.LJIIIZ(X.0thE, X.0thD, java.lang.Integer, int):void");
    }

    public static void LJIIZILJ(Integer num, String str, String from_user_id, String popup_type, String receive_type) {
        Intrinsics.checkNotNullParameter(from_user_id, "from_user_id");
        Intrinsics.checkNotNullParameter(popup_type, "popup_type");
        Intrinsics.checkNotNullParameter(receive_type, "receive_type");
        IPadCommonServiceDelegate iPadCommonServiceDelegate = IPadCommonServiceDelegate.INSTANCE;
        if (iPadCommonServiceDelegate.isPad()) {
            Pair[] pairArr = new Pair[7];
            pairArr[0] = TuplesKt.to("from_device_id", str);
            pairArr[1] = TuplesKt.to("from_user_id", from_user_id);
            String str2 = ProfileManager.VERSION;
            if (Intrinsics.areEqual(popup_type, ProfileManager.VERSION)) {
                popup_type = "trans_layer";
            } else if (Intrinsics.areEqual(popup_type, "2")) {
                popup_type = "feed_guide";
            }
            pairArr[2] = TuplesKt.to("popup_type", popup_type);
            if (!iPadCommonServiceDelegate.LJIILIIL()) {
                str2 = "0";
            }
            pairArr[3] = TuplesKt.to("is_first_active", str2);
            pairArr[4] = TuplesKt.to("is_pad_landscape", String.valueOf(iPadCommonServiceDelegate.LJJIIJZLJL()));
            pairArr[5] = TuplesKt.to("record_type", String.valueOf(num));
            pairArr[6] = TuplesKt.to("receive_type", receive_type);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("pad_continued_broadcast_receive", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeTracker", "com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeTracker", "reportPadContinuedBroadcastReceive", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "0");
        }
    }

    public static void LJI(String str, int i, long j, Integer num, int i2, int i3, int i4, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("item_id", str);
        jSONObject.put("item_type", i);
        jSONObject.put("play_progress", j);
        jSONObject.put("to_client", num);
        jSONObject.put("record_type", i2);
        jSONObject.put("enter_from", i3);
        jSONObject.put("error_code", i4);
        jSONObject.put(PushMessageHelper.ERROR_MESSAGE, str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("continued_broadcast_record_video", jSONObject, "com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeTracker", "com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeTracker", "continuedBroadcastRecordVideo", "(Ljava/lang/String;IJLjava/lang/Integer;IIILjava/lang/String;)V", "0");
    }

    public static void LJIILIIL(boolean z, String enterFrom, Integer num, Integer num2, String enterMethod, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        Object obj;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("enter_from", enterFrom);
        pairArr[1] = TuplesKt.to("enter_method", enterMethod);
        String str8 = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[2] = TuplesKt.to("is_landscape_status", obj);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("continued_broadcast_function_click", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeTracker", "com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeTracker", "reportEntranceClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Z)V", "0");
        Pair[] pairArr2 = new Pair[12];
        pairArr2[0] = TuplesKt.to("enter_from", enterFrom);
        pairArr2[1] = TuplesKt.to("enter_method", enterMethod);
        if (!z) {
            str8 = "0";
        }
        pairArr2[2] = TuplesKt.to("is_landscape_status", str8);
        pairArr2[3] = TuplesKt.to(Scene.SCENE_SERVICE, str);
        pairArr2[4] = TuplesKt.to("previous_page", str2);
        pairArr2[5] = TuplesKt.to("item_duration", str3);
        pairArr2[6] = TuplesKt.to("aweme_type", str4);
        pairArr2[7] = TuplesKt.to("room_id", str5);
        pairArr2[8] = TuplesKt.to("item_id", str6);
        pairArr2[9] = TuplesKt.to("is_support_pad", String.valueOf(num2));
        pairArr2[10] = TuplesKt.to("is_support_pc", String.valueOf(num));
        pairArr2[11] = TuplesKt.to("request_id", str7);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("continued_broadcast_button_click", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr2), "com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeTracker", "com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeTracker", "reportEntranceClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Z)V", "0");
    }

    public static void LJIILL(String enterFrom, String enterMethod, String str, String str2, String str3, String str4, String str5, String str6, int i, int i2, String str7, boolean z) {
        Object obj;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("enter_from", enterFrom);
        pairArr[1] = TuplesKt.to("enter_method", enterMethod);
        String str8 = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[2] = TuplesKt.to("is_landscape_status", obj);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("continued_broadcast_function_show", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeTracker", "com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeTracker", "reportEntranceShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Z)V", "0");
        Pair[] pairArr2 = new Pair[12];
        pairArr2[0] = TuplesKt.to("enter_from", enterFrom);
        pairArr2[1] = TuplesKt.to("enter_method", enterMethod);
        if (!z) {
            str8 = "0";
        }
        pairArr2[2] = TuplesKt.to("is_landscape_status", str8);
        pairArr2[3] = TuplesKt.to(Scene.SCENE_SERVICE, str);
        pairArr2[4] = TuplesKt.to("previous_page", str2);
        pairArr2[5] = TuplesKt.to("item_duration", str3);
        pairArr2[6] = TuplesKt.to("aweme_type", str4);
        pairArr2[7] = TuplesKt.to("room_id", str5);
        pairArr2[8] = TuplesKt.to("item_id", str6);
        pairArr2[9] = TuplesKt.to("is_support_pad", String.valueOf(i2));
        pairArr2[10] = TuplesKt.to("is_support_pc", String.valueOf(i));
        pairArr2[11] = TuplesKt.to("request_id", str7);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("continued_broadcast_button_show", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr2), "com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeTracker", "com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeTracker", "reportEntranceShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Z)V", "0");
    }

    public static void LJIJJ(String enterFrom, String enterMethod, String str, String str2, String str3, String str4, String str5, String isSupportPc, String str6, String str7, String str8, boolean z) {
        String str9;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(isSupportPc, "isSupportPc");
        Pair[] pairArr = new Pair[13];
        pairArr[0] = TuplesKt.to("enter_from", enterFrom);
        pairArr[1] = TuplesKt.to("enter_method", enterMethod);
        if (z) {
            str9 = ProfileManager.VERSION;
        } else {
            str9 = "0";
        }
        pairArr[2] = TuplesKt.to("is_landscape_status", str9);
        pairArr[3] = TuplesKt.to(Scene.SCENE_SERVICE, str);
        pairArr[4] = TuplesKt.to("previous_page", str2);
        pairArr[5] = TuplesKt.to("item_duration", str3);
        pairArr[6] = TuplesKt.to("aweme_type", str4);
        pairArr[7] = TuplesKt.to("item_id", str5);
        pairArr[8] = TuplesKt.to("is_support_pad", str6);
        pairArr[9] = TuplesKt.to("is_support_pc", isSupportPc);
        pairArr[10] = TuplesKt.to("request_id", str7);
        pairArr[11] = TuplesKt.to("toast_detail", str8);
        pairArr[12] = TuplesKt.to("is_success", "success");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("continued_broadcast_toast_show", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeTracker", "com.ss.android.ugc.aweme.feed.multi_device_resume.utils.MultiDeviceResumeTracker", "reportRemindShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "0");
    }
}
