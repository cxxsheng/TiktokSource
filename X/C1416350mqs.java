package X;

import O.O;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.browser.AnnieParamUtil;
import com.bytedance.android.live.core.utils.JsonUtil;
import com.bytedance.android.live.core.verify.utils.IIdentityVerifyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.model.LiveCertificationModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0mqs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1416350mqs extends BaseStatefulMethod<C1416380mqv, JsonObject> {
    public static final boolean a = new SSettingKey<Boolean>() { // from class: X.0Ooe
        {
            Boolean bool = Boolean.FALSE;
        }
    }.getValue().booleanValue();

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(C1416380mqv c1416380mqv, CallContext callContext) throws JSONException, NumberFormatException {
        Object objLIZLLL;
        JsonElement jsonTree;
        String inputInfo;
        int liveCertificationUseOcr;
        JsonElement jsonTree2;
        C1416380mqv c1416380mqv2 = c1416380mqv;
        JsonObject jsonObject = new JsonObject();
        JsonObject jsonObject2 = new JsonObject();
        if (TextUtils.isEmpty(c1416380mqv2.LIZ) && TextUtils.isEmpty(c1416380mqv2.LIZJ)) {
            finishWithResult(jsonObject);
            return;
        }
        String str = c1416380mqv2.LIZ;
        String str2 = c1416380mqv2.LIZJ;
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(c1416380mqv2.LIZ)) {
            Gson gson = C937190aO2.LIZ;
            Object objLIZLLL2 = C937180aO1.LIZLLL(str);
            String[] strArrSplit = str2.split("\\.");
            Gson gson2 = GsonHelper.get();
            int i = 0;
            while (true) {
                if (i < strArrSplit.length) {
                    String str3 = strArrSplit[i];
                    if (objLIZLLL2 instanceof JSONObject) {
                        JSONObject jSONObject = (JSONObject) objLIZLLL2;
                        if (!jSONObject.has(str3)) {
                            break;
                        }
                        objLIZLLL2 = jSONObject.get(str3);
                        i++;
                    } else if (objLIZLLL2 instanceof JSONArray) {
                        JSONArray jSONArray = (JSONArray) objLIZLLL2;
                        int length = jSONArray.length();
                        int i2 = Integer.parseInt(str3);
                        if (i2 < 0 || i2 >= length) {
                            break;
                        }
                        objLIZLLL2 = jSONArray.get(i2);
                        i++;
                    } else {
                        if (objLIZLLL2 instanceof String) {
                            String str4 = (String) objLIZLLL2;
                            if (!TextUtils.isEmpty(str4)) {
                                try {
                                    JsonUtil.parseObject(str4);
                                    JSONObject jSONObject2 = new JSONObject(str4);
                                    if (!jSONObject2.has(str3)) {
                                        break;
                                    } else {
                                        objLIZLLL2 = jSONObject2.get(str3);
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.new.rea20", "isjob", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                            if (TextUtils.isEmpty(str4)) {
                                continue;
                            } else {
                                try {
                                    new JSONArray(str4);
                                    JSONArray jSONArray2 = new JSONArray(str4);
                                    int length2 = jSONArray2.length();
                                    int i3 = Integer.parseInt(str3);
                                    if (i3 < 0 || i3 >= length2) {
                                        break;
                                    } else {
                                        objLIZLLL2 = jSONArray2.get(i3);
                                    }
                                } catch (Exception e2) {
                                    CatcherTrace.reportThrowable(e2, "c.b.a.l.bro1.j.new.rea20", "isjar", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        } else {
                            continue;
                        }
                        i++;
                    }
                } else if (objLIZLLL2 != null) {
                    if (objLIZLLL2 instanceof JSONObject) {
                        jsonTree2 = GsonProtectorUtils.toJsonTree(gson2, GsonProtectorUtils.fromJson(gson2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) objLIZLLL2), Object.class));
                    } else if (objLIZLLL2 instanceof JSONArray) {
                        jsonTree2 = GsonProtectorUtils.toJsonTree(gson2, GsonProtectorUtils.fromJson(gson2, ((JSONArray) objLIZLLL2).toString(), new TypeToken<List<Object>>() { // from class: X.0897
                        }.getType()));
                    } else if (objLIZLLL2 instanceof Boolean) {
                        if (((Boolean) objLIZLLL2).booleanValue()) {
                            jsonTree2 = GsonProtectorUtils.toJsonTree(gson2, 1);
                        } else {
                            jsonTree2 = GsonProtectorUtils.toJsonTree(gson2, 0);
                        }
                    } else {
                        jsonTree2 = GsonProtectorUtils.toJsonTree(gson2, objLIZLLL2);
                    }
                    jsonObject2.add(O.C(str, ".", str2), jsonTree2);
                }
            }
        } else if ("live_certification_setting_dic".equals(str)) {
            IIdentityVerifyService iIdentityVerifyService = (IIdentityVerifyService) ServiceManager.getService(IIdentityVerifyService.class);
            if (iIdentityVerifyService != null) {
                if (iIdentityVerifyService.supportTryPreload()) {
                    iIdentityVerifyService.getRealFaceIdentifySync(callContext.getContext(), true, new C1416360mqt(this, iIdentityVerifyService, jsonObject2, str, jsonObject));
                    return;
                }
                JsonObject jsonObject3 = new JsonObject();
                String realFaceIdentify = iIdentityVerifyService.getRealFaceIdentify();
                jsonObject3.addProperty("live_certification_setting_face_identify", realFaceIdentify);
                LiveCertificationModel value = C1416370mqu.LIZ.getValue();
                if (value != null) {
                    boolean zHostOCRSdkReady = iIdentityVerifyService.hostOCRSdkReady();
                    if (zHostOCRSdkReady) {
                        inputInfo = value.getInputInfo();
                    } else {
                        inputInfo = "default";
                    }
                    jsonObject3.addProperty("live_certification_setting_info_input", inputInfo);
                    jsonObject3.addProperty("live_certification_setting_show_artificial_entrance", Boolean.valueOf(value.getArtificialEntrance()));
                    if (zHostOCRSdkReady) {
                        liveCertificationUseOcr = value.getLiveCertificationUseOcr();
                    } else {
                        liveCertificationUseOcr = 0;
                    }
                    jsonObject3.addProperty("live_certification_setting_manual_use_ocr", Integer.valueOf(liveCertificationUseOcr));
                    jsonObject3.addProperty("live_certification_setting_use_reflection", Boolean.valueOf(value.getUseCertReflection()));
                    jsonObject2.add(str, jsonObject3);
                    iIdentityVerifyService.mobReadSetting(iIdentityVerifyService.getFaceIdentify(), realFaceIdentify);
                }
            }
        } else {
            Gson gson3 = GsonHelper.get();
            if (a) {
                objLIZLLL = AnnieParamUtil.LJII(str);
            } else {
                Gson gson4 = C937190aO2.LIZ;
                objLIZLLL = C937180aO1.LIZLLL(str);
            }
            if (objLIZLLL != null) {
                if (objLIZLLL instanceof JSONObject) {
                    jsonTree = GsonProtectorUtils.toJsonTree(gson3, GsonProtectorUtils.fromJson(gson3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) objLIZLLL), Object.class));
                } else if (objLIZLLL instanceof JSONArray) {
                    jsonTree = GsonProtectorUtils.toJsonTree(gson3, GsonProtectorUtils.fromJson(gson3, ((JSONArray) objLIZLLL).toString(), new TypeToken<List<Object>>() { // from class: X.0898
                    }.getType()));
                } else if (objLIZLLL instanceof Boolean) {
                    if (((Boolean) objLIZLLL).booleanValue()) {
                        jsonTree = GsonProtectorUtils.toJsonTree(gson3, 1);
                    } else {
                        jsonTree = GsonProtectorUtils.toJsonTree(gson3, 0);
                    }
                } else {
                    jsonTree = GsonProtectorUtils.toJsonTree(gson3, objLIZLLL);
                }
                jsonObject2.add(str, jsonTree);
            }
        }
        jsonObject.add("data", jsonObject2);
        finishWithResult(jsonObject);
    }
}
