package X;

import android.text.TextUtils;
import com.bytedance.android.live.browser.jsbridge.event.OpenCommentPanelAtUserParam;
import com.bytedance.android.live.browser.jsbridge.event.OpenCommentPanelEvent;
import com.bytedance.android.live.gson.ILiveGsonService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_COMMENT_JSB_LOG_ENABLE;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0r4D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1578380r4D extends BaseStatefulMethod<C1578370r4C, Object> implements OpenCommentPanelEvent.CommentCallback {
    public boolean a;

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    @Override // com.bytedance.android.live.browser.jsbridge.event.OpenCommentPanelEvent.CommentCallback
    public final void onCommentCanceled() throws JSONException {
        if (!this.a) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status_code", 2);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("code", 1);
        jSONObject2.put("data", jSONObject);
        finishWithResult(jSONObject2);
    }

    @Override // com.bytedance.android.live.browser.jsbridge.event.OpenCommentPanelEvent.CommentCallback
    public final void onCommentFailed(String reason) throws JSONException {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (!this.a) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status_code", 0);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("code", 1);
        jSONObject2.put("data", jSONObject);
        finishWithResult(jSONObject2);
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(C1578370r4C c1578370r4C, CallContext context) {
        boolean zBooleanValue;
        int iIntValue;
        C1578370r4C params = c1578370r4C;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        C1578260r41 c1578260r41 = C1578250r40.LIZ;
        C1578250r40.LIZLLL(params.LJIILJJIL(), params.LIZJ());
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strLJIIIIZZ = params.LJIIIIZZ();
        String strLJII = params.LJII();
        String strLJIIIZ = params.LJIIIZ();
        if (TextUtils.isEmpty(strLJIIIIZZ) && TextUtils.isEmpty(strLJII) && TextUtils.isEmpty(strLJIIIZ) && !TextUtils.isEmpty(params.LIZ())) {
            try {
                JsonObject jsonObject = (JsonObject) ((ILiveGsonService) ServiceManager.LJIIJ(ILiveGsonService.class)).get().fromJson(params.LIZ(), JsonObject.class);
                strLJIIIIZZ = jsonObject.get("pre_at_user_id").getAsString();
                strLJII = jsonObject.get("pre_at_sec_user_id").getAsString();
                strLJIIIZ = jsonObject.get("pre_at_user_name").getAsString();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.new.ope144", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                C1484260ocP.LIZLLL("OpenCommentPanelMethod", "opt params fail", false);
            }
        }
        this.a = !Intrinsics.areEqual(params.LJIILJJIL(), "vs_send_danmaku");
        String strLIZJ = params.LIZJ();
        Boolean boolLJ = params.LJ();
        if (boolLJ != null) {
            zBooleanValue = boolLJ.booleanValue();
        } else {
            zBooleanValue = true;
        }
        String strLJIILJJIL = params.LJIILJJIL();
        if (strLJIILJJIL == null) {
            strLJIILJJIL = "jsbridge";
        }
        List<String> listLJIIZILJ = params.LJIIZILJ();
        String strLJIILIIL = params.LJIILIIL();
        Integer numLJFF = params.LJFF();
        if (numLJFF != null) {
            iIntValue = numLJFF.intValue();
        } else {
            iIntValue = 0;
        }
        RxBus.LIZJ().LIZ(new OpenCommentPanelEvent(strLIZJ, zBooleanValue, "jsbridge", strLJIILJJIL, this, listLJIIZILJ, iIntValue, new OpenCommentPanelAtUserParam(params.LJIIJJI(), params.LJIIL(), params.LJIILL(), strLJIIIIZZ, strLJII, strLJIIIZ, params.LIZIZ(), params.LJI(), params.LJIILLIIL(), params.LJIIJ()), strLJIILIIL, params.LIZLLL(), jCurrentTimeMillis, true, params.LJIJ()));
        if (LiveConfigSettingKeysCollection$LIVE_COMMENT_JSB_LOG_ENABLE.INSTANCE.getValue().booleanValue()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("sender", "jsbridge");
            String strLJIILIIL2 = params.LJIILIIL();
            if (strLJIILIIL2 == null) {
                strLJIILIIL2 = "";
            }
            linkedHashMap.put("request_source", strLJIILIIL2);
            linkedHashMap.put("jsb_name", "openCommentPanel");
            MiddlewareLiveLogger.inst().sendLog("livesdk_comment_jsb_usage_stat", linkedHashMap, new Object[0]);
        }
    }

    @Override // com.bytedance.android.live.browser.jsbridge.event.OpenCommentPanelEvent.CommentCallback
    public final void onCommentSuccess(CharSequence charSequence, InterfaceC1578390r4E interfaceC1578390r4E, List<C01F8> list) throws JSONException {
        Object string;
        Object objValueOf;
        Object objValueOf2;
        Object id;
        Object objValueOf3;
        Object webUri;
        Object animateType;
        Object displayName;
        String string2;
        int i;
        String string3;
        List<String> list2;
        if (!this.a) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status_code", 1);
        String str = "";
        if (charSequence == null || (string = charSequence.toString()) == null) {
            string = "";
        }
        jSONObject.put("message", string);
        JSONObject jSONObject2 = new JSONObject();
        String id2 = null;
        if (interfaceC1578390r4E != null) {
            objValueOf = Integer.valueOf(interfaceC1578390r4E.getViewHeight());
        } else {
            objValueOf = null;
        }
        jSONObject2.put("height", objValueOf);
        if (interfaceC1578390r4E != null) {
            objValueOf2 = Integer.valueOf(interfaceC1578390r4E.getViewWidth());
        } else {
            objValueOf2 = null;
        }
        jSONObject2.put("width", objValueOf2);
        if (interfaceC1578390r4E != null) {
            id = interfaceC1578390r4E.getId();
        } else {
            id = null;
        }
        jSONObject2.put("id", id);
        JSONArray jSONArray = new JSONArray();
        int i2 = 0;
        if (interfaceC1578390r4E != null && (list2 = interfaceC1578390r4E.getmUrls()) != null) {
            int i3 = 0;
            for (Object obj : list2) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                jSONArray.put(obj);
                i3 = i4;
            }
        }
        jSONObject2.put("url_list", jSONArray);
        if (interfaceC1578390r4E != null) {
            objValueOf3 = Boolean.valueOf(interfaceC1578390r4E.isGif());
        } else {
            objValueOf3 = null;
        }
        jSONObject2.put("is_gif", objValueOf3);
        if (interfaceC1578390r4E != null) {
            webUri = interfaceC1578390r4E.getWebUri();
        } else {
            webUri = null;
        }
        jSONObject2.put("web_uri", webUri);
        if (interfaceC1578390r4E != null) {
            animateType = interfaceC1578390r4E.getAnimateType();
        } else {
            animateType = null;
        }
        jSONObject2.put("animate_type", animateType);
        if (interfaceC1578390r4E != null) {
            displayName = interfaceC1578390r4E.getDisplayName();
        } else {
            displayName = null;
        }
        jSONObject2.put("display_name", displayName);
        jSONObject.put("image", jSONObject2);
        JSONArray jSONArray2 = new JSONArray();
        if (list != null) {
            int i5 = 0;
            for (Object obj2 : list) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                JSONObject jSONObject3 = new JSONObject();
                obj2.getClass();
                jSONObject3.put("sec_uid", "null");
                jSONObject3.put("start", 0);
                jSONObject3.put("end", 0);
                jSONObject3.put("type", 0);
                jSONObject3.put("sub_type", 0);
                jSONObject3.put("user_id", GeckoXAdapter.INVALID_BUCKET_ID);
                jSONArray2.put(jSONObject3);
                i5 = i6;
            }
        }
        jSONObject.put("at_info", jSONArray2);
        if (charSequence == null || (string2 = charSequence.toString()) == null) {
            string2 = "";
        }
        int length = string2.length();
        int i7 = 0;
        while (true) {
            if (i7 < length) {
                if (C07SH.LIZIZ(string2.charAt(i7))) {
                    i = 1;
                    break;
                }
                i7++;
            } else {
                i = 0;
                break;
            }
        }
        if (charSequence != null && (string3 = charSequence.toString()) != null) {
            str = string3;
        }
        boolean zLIZ = C07SH.LIZ(str);
        jSONObject.put("has_keyboard_emoji", zLIZ ? 1 : 0);
        jSONObject.put("has_system_emoji", i);
        if (!zLIZ && i == 0) {
            i2 = 1;
        }
        jSONObject.put("is_pure_text", i2);
        if (interfaceC1578390r4E != null) {
            id2 = interfaceC1578390r4E.getId();
        }
        jSONObject.put("has_emoji_package", !TextUtils.isEmpty(id2) ? 1 : 0);
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("code", 1);
        jSONObject4.put("data", jSONObject);
        finishWithResult(jSONObject4);
    }
}
