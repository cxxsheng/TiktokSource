package X;

import com.bytedance.android.live.browser.jsbridge.base.SendCommerceEventResultModel;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.Mob;
import com.bytedance.android.livesdk.utils.DouPlusUtil;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.net.URLDecoder;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Bp4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C303990Bp4 extends AbstractC304000Bp5<C304010Bp6, SendCommerceEventResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) throws JSONException {
        String asString;
        JsonElement jsonElement;
        String asString2;
        String asString3;
        String asString4;
        String asString5;
        String asString6;
        String asString7;
        String asString8;
        String asString9;
        String asString10;
        C304010Bp6 params = (C304010Bp6) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZ = params.LIZ();
        JsonObject jsonObjectLIZIZ = params.LIZIZ();
        if (jsonObjectLIZIZ != null) {
            try {
                JsonElement jsonElement2 = jsonObjectLIZIZ.get("enter_from_dou_plus");
                String asString11 = null;
                if (jsonElement2 != null) {
                    asString = jsonElement2.getAsString();
                } else {
                    asString = null;
                }
                if (Intrinsics.areEqual(asString, ProfileManager.VERSION) && (jsonElement = jsonObjectLIZIZ.get("creative_id")) != null) {
                    String asString12 = jsonElement.getAsString();
                    if (asString12 != null) {
                        try {
                            if (asString12.length() != 0) {
                                try {
                                    JSONObject jSONObject = new JSONObject();
                                    JsonElement jsonElement3 = jsonObjectLIZIZ.get("enter_from_merge");
                                    if (jsonElement3 != null) {
                                        asString2 = jsonElement3.getAsString();
                                    } else {
                                        asString2 = null;
                                    }
                                    jSONObject.put("enter_from_merge", asString2);
                                    JsonElement jsonElement4 = jsonObjectLIZIZ.get("enter_method");
                                    if (jsonElement4 != null) {
                                        asString3 = jsonElement4.getAsString();
                                    } else {
                                        asString3 = null;
                                    }
                                    jSONObject.put("enter_from_method", asString3);
                                    JsonElement jsonElement5 = jsonObjectLIZIZ.get("room_id");
                                    if (jsonElement5 != null) {
                                        asString4 = jsonElement5.getAsString();
                                    } else {
                                        asString4 = null;
                                    }
                                    jSONObject.put("room_id", asString4);
                                    JsonElement jsonElement6 = jsonObjectLIZIZ.get("author_id");
                                    if (jsonElement6 != null) {
                                        asString5 = jsonElement6.getAsString();
                                    } else {
                                        asString5 = null;
                                    }
                                    jSONObject.put("author_id", asString5);
                                    JsonElement jsonElement7 = jsonObjectLIZIZ.get("vs_episode_id");
                                    if (jsonElement7 != null) {
                                        asString6 = jsonElement7.getAsString();
                                    } else {
                                        asString6 = null;
                                    }
                                    jSONObject.put("vs_episode_id", asString6);
                                    JsonElement jsonElement8 = jsonObjectLIZIZ.get("vs_episode_stage");
                                    if (jsonElement8 != null) {
                                        asString11 = jsonElement8.getAsString();
                                    }
                                    jSONObject.put("vs_episode_stage", asString11);
                                    JsonElement jsonElement9 = jsonObjectLIZIZ.get("vs_follow_position");
                                    if (jsonElement9 != null) {
                                        jSONObject.put("vs_follow_position", jsonElement9.getAsString());
                                    }
                                    jSONObject.put("is_ad_event", ProfileManager.VERSION);
                                    HashMap<String, String> map = new HashMap<>();
                                    JsonElement jsonElement10 = jsonObjectLIZIZ.get("creative_id");
                                    String str = "";
                                    if (jsonElement10 == null || (asString7 = jsonElement10.getAsString()) == null) {
                                        asString7 = "";
                                    }
                                    map.put("value", asString7);
                                    JsonElement jsonElement11 = jsonObjectLIZIZ.get("ad_id");
                                    if (jsonElement11 == null || (asString8 = jsonElement11.getAsString()) == null) {
                                        asString8 = "";
                                    }
                                    map.put("ad_id", asString8);
                                    JsonElement jsonElement12 = jsonObjectLIZIZ.get("is_other_channel");
                                    if (jsonElement12 == null || (asString9 = jsonElement12.getAsString()) == null) {
                                        asString9 = "";
                                    }
                                    map.put("is_other_channel", asString9);
                                    JsonElement jsonElement13 = jsonObjectLIZIZ.get("log_extra");
                                    if (jsonElement13 != null && (asString10 = jsonElement13.getAsString()) != null) {
                                        str = asString10;
                                    }
                                    map.put("log_extra", URLDecoder.decode(str));
                                    map.put("event_type", "vs_video_native_action");
                                    ILiveDouPlusService iLiveDouPlusService = (ILiveDouPlusService) ServiceManager.LJIIJ(ILiveDouPlusService.class);
                                    Mob.Extra extraObtain = Mob.Extra.obtain();
                                    extraObtain.putAdExtra(jSONObject);
                                    extraObtain.putAll(map);
                                    iLiveDouPlusService.logEvent(true, "vs_ad", strLIZ, extraObtain.map());
                                    DouPlusUtil.LIZ = jSONObject;
                                    DouPlusUtil.LIZIZ = map;
                                    SendCommerceEventResultModel sendCommerceEventResultModel = new SendCommerceEventResultModel();
                                    sendCommerceEventResultModel.LIZ(SendCommerceEventResultModel.Code.Success);
                                    finishWithResult(sendCommerceEventResultModel);
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.new.sen24", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                                    SendCommerceEventResultModel sendCommerceEventResultModel2 = new SendCommerceEventResultModel();
                                    sendCommerceEventResultModel2.LIZ(SendCommerceEventResultModel.Code.Failed);
                                    finishWithResult(sendCommerceEventResultModel2);
                                }
                            }
                        } catch (Exception e2) {
                            e = e2;
                            CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.new.sen24", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                }
            } catch (Exception e3) {
                e = e3;
            }
        }
    }
}
