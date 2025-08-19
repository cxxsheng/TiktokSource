package X;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.utils.JsonUtil;
import com.bytedance.android.live.room.IMiddlewareRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge2.JsBridge2;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0oY6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1481590oY6 implements IJavaMethod {
    public final WeakReference<Context> a;
    public WeakReference<JsBridge2> b;
    public final WeakReference<View> c;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x06e7  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0700  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x08b4  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0968  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0990  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x09a8  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x0aac  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0abf  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0ad6  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0aec  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0aff  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0b0e  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x0b45  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x0b61  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x0b72  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x0b92  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x0b95  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x0b99  */
    @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void call(com.bytedance.ies.web.jsbridge.JsMsg r49, org.json.JSONObject r50) throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 3716
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1481590oY6.call(com.bytedance.ies.web.jsbridge.JsMsg, org.json.JSONObject):void");
    }

    public AbstractC1481590oY6(WeakReference<Context> weakReference) {
        this.a = weakReference;
    }

    public static Bundle LIZ(JSONObject jSONObject) throws JSONException {
        Bundle bundle = new Bundle();
        if (jSONObject == null) {
            return bundle;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object obj = jSONObject.get(next);
            if ((obj instanceof Boolean) || (obj instanceof Byte) || (obj instanceof Character) || (obj instanceof Double) || (obj instanceof Float) || (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Short) || (obj instanceof String)) {
                bundle.putString(next, String.valueOf(obj));
            }
        }
        return bundle;
    }

    public AbstractC1481590oY6(WeakReference<Context> weakReference, WeakReference<View> weakReference2) {
        this.a = weakReference;
        this.c = weakReference2;
    }

    public final void LIZIZ(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        Map<String, String> mapJsonObjectToMap;
        String strOptString = jSONObject.optString("user_id");
        if (TextUtils.isEmpty(strOptString)) {
            jSONObject2.put("msg", "E-9");
            jSONObject2.put("code", 0);
            return;
        }
        String strOptString2 = jSONObject.optString("sec_user_id");
        if (TextUtils.isEmpty(strOptString2)) {
            strOptString2 = jSONObject.optString("sec_uid");
        }
        String strOptString3 = jSONObject.optString("source");
        String strOptString4 = jSONObject.optString("click_user_position");
        String strOptString5 = jSONObject.optString("order");
        String strOptString6 = jSONObject.optString("ksong_user_type");
        String strOptString7 = jSONObject.optString("ksong_to_user_type");
        String strOptString8 = jSONObject.optString("vs_follow_position");
        String strOptString9 = jSONObject.optString("mystery_man");
        String strOptString10 = jSONObject.optString("is_anonymous");
        String strOptString11 = jSONObject.optString("commont_report_model");
        String strOptString12 = jSONObject.optString("to_comment_category");
        String strOptString13 = jSONObject.optString("is_from_at_user_nickname");
        String strOptString14 = jSONObject.optString("to_discussion_board_comment_id");
        String strOptString15 = jSONObject.optString("request_page");
        String strOptString16 = jSONObject.optString("report_type");
        String strOptString17 = jSONObject.optString("report_type_for_log");
        String strOptString18 = jSONObject.optString("dress_id");
        String strOptString19 = jSONObject.optString("skip_privacy_check");
        String strOptString20 = jSONObject.optString("skip_android_exist_panel_check");
        HashMap map = new HashMap();
        map.put("report_from_pre", jSONObject.optString("report_from_pre"));
        map.put("report_from_label", jSONObject.optString("report_from_label"));
        map.put("report_from_action", jSONObject.optString("report_from_action"));
        HashMap map2 = new HashMap();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("event_params");
        if (jSONObjectOptJSONObject != null && (mapJsonObjectToMap = JsonUtil.jsonObjectToMap(jSONObjectOptJSONObject)) != null) {
            map2.putAll(mapJsonObjectToMap);
        }
        if (!TextUtils.isEmpty(strOptString2)) {
            map2.put("sec_user_id", strOptString2);
        }
        if (!TextUtils.isEmpty(strOptString3)) {
            map2.put("source", strOptString3);
        }
        if (!TextUtils.isEmpty(strOptString4)) {
            map2.put("click_user_position", strOptString4);
        }
        if (!TextUtils.isEmpty(strOptString5)) {
            map2.put("order", strOptString5);
        }
        if (!TextUtils.isEmpty(strOptString6)) {
            map2.put("ksong_user_type", strOptString6);
        }
        if (!TextUtils.isEmpty(strOptString7)) {
            map2.put("ksong_to_user_type", strOptString7);
        }
        if (!TextUtils.isEmpty(strOptString8)) {
            map2.put("vs_follow_position", strOptString8);
        }
        if (!TextUtils.isEmpty(strOptString9)) {
            map2.put("mystery_man", strOptString9);
        }
        if (!TextUtils.isEmpty(strOptString10)) {
            map2.put("is_anonymous", strOptString10);
        }
        if (!TextUtils.isEmpty(strOptString11)) {
            map2.put("commont_report_model", strOptString11);
        }
        if (!TextUtils.isEmpty(strOptString12)) {
            map2.put("to_comment_category", strOptString12);
        }
        if (!TextUtils.isEmpty(strOptString13)) {
            map2.put("is_from_at_user_nickname", strOptString13);
        }
        if (!TextUtils.isEmpty(strOptString14)) {
            map2.put("to_discussion_board_comment_id", strOptString14);
        }
        if (!TextUtils.isEmpty(strOptString15)) {
            map2.put("request_page", strOptString15);
        }
        if (!TextUtils.isEmpty(strOptString16)) {
            map2.put("report_type", strOptString16);
        }
        if (!TextUtils.isEmpty(strOptString17) && new SSettingKey<Boolean>() { // from class: X.0OlU
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            map2.put("report_type_for_log", strOptString17);
        }
        if (!TextUtils.isEmpty(strOptString18)) {
            map2.put("dress_id", strOptString18);
        }
        if (!TextUtils.isEmpty(strOptString19)) {
            map2.put("skip_privacy_check", strOptString19);
        }
        try {
            map2.put("extra_follow_params", JsonUtil.toJSONString(map));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.met.abs94", "oppro", "java/lang/Exception", ProfileManager.VERSION);
            SafetyGuard.ensureNotReachHere(e);
        }
        String strOptString21 = jSONObject.optString("follow_scene");
        if (!TextUtils.isEmpty(strOptString21)) {
            map2.put("follow_scene", strOptString21);
        }
        map2.put("show_anchor_live_entrance", jSONObject.optString("show_anchor_live_entrance"));
        if (!TextUtils.isEmpty(strOptString20)) {
            map2.put("skip_android_exist_panel_check", strOptString20);
        }
        if (C1414420mnl.LIZ.getValue().booleanValue()) {
            String strOptString22 = jSONObject.optString("report_source");
            if (!TextUtils.isEmpty(strOptString22)) {
                map2.put("report_source", strOptString22);
            }
            String strOptString23 = jSONObject.optString("show_send_gift");
            if (!TextUtils.isEmpty(strOptString23)) {
                map2.put("show_send_gift", strOptString23);
            }
            String strOptString24 = jSONObject.optString("from_interact_emoji_panel");
            if (!TextUtils.isEmpty(strOptString24)) {
                map2.put("from_interact_emoji_panel", strOptString24);
            }
        }
        map2.put("is_in_room", "true");
        boolean zShowUserProfileExt = ((IMiddlewareRoomService) ServiceManager.getService(IMiddlewareRoomService.class)).actionHandler().showUserProfileExt(this.a.get(), strOptString, jSONObject.optString("type"), map2);
        jSONObject2.put("msg", "E-10");
        jSONObject2.put("code", zShowUserProfileExt ? 1 : 0);
    }
}
