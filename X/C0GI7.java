package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aigc.model.AIGCUnifyLocalRequestParams;
import com.ss.android.ugc.aweme.aigc.model.AILivePhotoLocalRequestParams;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcResource;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt;
import com.ss.android.ugc.aweme.setting.SupportFaceDriveSubmitAsyncTask;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.UGCFusionPostProcessResource;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0GI7, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GI7 {
    public static final /* synthetic */ int LIZ = 0;

    public static JSONObject LIZJ(Object obj) {
        try {
            JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(CreativeNetworkFactory.LIZLLL(), obj);
            Intrinsics.checkNotNull(jSONObjectAnyToJSONObject);
            return jSONObjectAnyToJSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.aig.aig8", "tjsonob", "java/lang/Exception", ProfileManager.VERSION);
            return new JSONObject();
        }
    }

    public static String LIZIZ(String str, List resourceList) {
        boolean z;
        String strOptString;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Intrinsics.checkNotNullParameter(resourceList, "resourceList");
        boolean z2 = false;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return str;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : resourceList) {
            if (C0GGL.LIZ((AigcResource) obj)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return str;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONArray jSONArray = new JSONArray();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                jSONArray.put(LIZJ(it.next()));
            }
            String string = jSONArray.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("biz_param");
            if (jSONObjectOptJSONObject != null) {
                strOptString = jSONObjectOptJSONObject.optString("loki_param_str");
            } else {
                strOptString = null;
            }
            if (strOptString == null || strOptString.length() == 0) {
                z2 = true;
            }
            if (z2) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("ReferenceImageInfo", string);
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            } else {
                JSONObject jSONObject3 = new JSONObject(strOptString);
                jSONObject3.put("ReferenceImageInfo", string);
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
            }
            Intrinsics.checkNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("biz_param");
            if (jSONObjectOptJSONObject2 != null) {
                jSONObjectOptJSONObject2.put("loki_param_str", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
            str = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            return str;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.aig.aig8", "rebailorugref3imrep", "org/json/JSONException", ProfileManager.VERSION);
            return str;
        }
    }

    public static String LIZ(AIGCUnifyLocalRequestParams reqParams, JSONObject jSONObject, Boolean bool, String str, String str2) throws JSONException {
        String negativeTextImpl;
        boolean z;
        Object objLJIJ;
        Effect effect;
        String referenceEffectId;
        AIGCUgcFusionToolsData ugcFusionData;
        boolean zBooleanValue;
        Boolean needGenerateSticker;
        String intentWorkFlow;
        String aiAutoExtraInfo;
        Effect effect2;
        List<UGCFusionPostProcessResource> postProcessResources;
        List<String> customizedKeywords;
        String strJoinToString$default;
        Intrinsics.checkNotNullParameter(reqParams, "reqParams");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.putOpt("effect_param", jSONObject);
        String effectId = reqParams.getEffectId();
        if (effectId == null) {
            Effect effect3 = reqParams.getEffect();
            if (effect3 != null) {
                effectId = effect3.getEffectId();
            } else {
                effectId = null;
            }
        }
        JSONObject jSONObject3 = new JSONObject();
        if (StringExtKt.isNotNullOrEmpty(effectId)) {
            Intrinsics.checkNotNull(jSONObject3.put("id", effectId));
        }
        jSONObject3.putOpt("need_generate_sticker", bool);
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("UserScene", effectId);
        jSONObject3.putOpt("user_monitor", jSONObject4);
        Boolean bool2 = Boolean.TRUE;
        String str3 = "";
        if (Intrinsics.areEqual(bool, bool2) && (customizedKeywords = reqParams.getCustomizedKeywords()) != null && !customizedKeywords.isEmpty()) {
            JSONObject jSONObject5 = new JSONObject();
            List<String> customizedKeywords2 = reqParams.getCustomizedKeywords();
            if (customizedKeywords2 != null && (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(customizedKeywords2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null)) != null) {
                str3 = strJoinToString$default;
            }
            jSONObject5.putOpt("ugc_prompt", str3);
            jSONObject3.put("effect_ugc_extra", jSONObject5);
        } else if (Intrinsics.areEqual(bool, bool2) && reqParams.getUgcPrompts() != null) {
            JSONObject jSONObject6 = new JSONObject();
            LoraUgcPrompt ugcPrompts = reqParams.getUgcPrompts();
            if (ugcPrompts != null && (negativeTextImpl = ugcPrompts.getNegativeTextImpl()) != null) {
                str3 = negativeTextImpl;
            }
            jSONObject6.putOpt("ugc_prompt", str3);
            jSONObject3.put("effect_ugc_extra", jSONObject6);
        }
        Effect effect4 = reqParams.getEffect();
        if (effect4 != null && C418540GMn.LJJIJLIJ(effect4)) {
            z = true;
        } else {
            z = false;
        }
        if (z || reqParams.isLoraUGC()) {
            Effect effect5 = reqParams.getEffect();
            if (effect5 != null) {
                objLJIJ = C418540GMn.LJIJ(effect5);
            } else {
                objLJIJ = null;
            }
            jSONObject3.putOpt("styleId", objLJIJ);
            jSONObject3.put("is_ugc_lora", reqParams.isLoraUGC());
            LoraUgcPrompt ugcPrompts2 = reqParams.getUgcPrompts();
            if (ugcPrompts2 != null) {
                JSONObject jSONObject7 = new JSONObject();
                jSONObject7.put("ugc_tags", LIZJ(ugcPrompts2));
                jSONObject3.put("effect_ugc_extra", jSONObject7);
            }
            jSONObject3.putOpt("loki_param_str", reqParams.getLokiParamStr());
            if (str2 != null) {
                jSONObject3.putOpt("model_id", str2);
            }
            if (StringExtKt.isNotNullOrEmpty(reqParams.getAigcGenerateResourceType())) {
                jSONObject3.putOpt("lora_resource_type", reqParams.getAigcGenerateResourceType());
            }
        }
        List<String> modelIdList = reqParams.getModelIdList();
        if (modelIdList != null && !modelIdList.isEmpty()) {
            JSONObject jSONObject8 = new JSONObject();
            jSONObject8.put("slot_number", modelIdList.size());
            JSONArray jSONArray = new JSONArray();
            for (String str4 : modelIdList) {
                JSONObject jSONObject9 = new JSONObject();
                jSONObject9.put("model_id", str4);
                jSONArray.put(jSONObject9);
            }
            jSONObject8.put("role_type", 1);
            jSONObject8.put("slot_list", jSONArray);
            jSONObject8.put("req_source", 0);
            jSONObject3.put("multi_portrait_param", jSONObject8);
        }
        Effect effect6 = reqParams.getEffect();
        if ((effect6 != null && C418540GMn.LJJJJL(effect6)) || reqParams.isUGCFusion()) {
            AIGCUgcFusionToolsData ugcFusionData2 = reqParams.getUgcFusionData();
            if (ugcFusionData2 != null) {
                referenceEffectId = ugcFusionData2.getReferenceEffectId();
            } else {
                referenceEffectId = null;
            }
            C1022980ccP.LIZ("reference_effect_id", referenceEffectId, jSONObject3);
            JSONObject jSONObject10 = new JSONObject();
            AIGCUgcFusionToolsData ugcFusionData3 = reqParams.getUgcFusionData();
            if ((ugcFusionData3 != null && (needGenerateSticker = ugcFusionData3.getNeedIntentDetect()) != null) || ((ugcFusionData = reqParams.getUgcFusionData()) != null && (needGenerateSticker = ugcFusionData.getNeedGenerateSticker()) != null)) {
                zBooleanValue = needGenerateSticker.booleanValue();
            } else {
                zBooleanValue = false;
            }
            jSONObject10.put("need_intent_detect", zBooleanValue);
            AIGCUgcFusionToolsData ugcFusionData4 = reqParams.getUgcFusionData();
            if (ugcFusionData4 != null) {
                intentWorkFlow = ugcFusionData4.getIntentWorkFlow();
            } else {
                intentWorkFlow = null;
            }
            jSONObject10.put("intent_workflow", intentWorkFlow);
            AIGCUgcFusionToolsData ugcFusionData5 = reqParams.getUgcFusionData();
            if (ugcFusionData5 != null && (postProcessResources = ugcFusionData5.getPostProcessResources()) != null && (!postProcessResources.isEmpty())) {
                JSONArray jSONArray2 = new JSONArray();
                Iterator<T> it = postProcessResources.iterator();
                while (it.hasNext()) {
                    jSONArray2.put(LIZJ(it.next()));
                }
                jSONObject10.put("post_process_id_list", FormatExtensionKtKt.toJSONString(jSONArray2));
            }
            AIGCUgcFusionToolsData ugcFusionData6 = reqParams.getUgcFusionData();
            if (ugcFusionData6 != null) {
                aiAutoExtraInfo = ugcFusionData6.getAiAutoExtraInfo();
            } else {
                aiAutoExtraInfo = null;
            }
            C1022980ccP.LIZ(MiPushMessage.KEY_EXTRA, aiAutoExtraInfo, jSONObject10);
            jSONObject3.put("ai_auto_prompt_info", jSONObject10);
            LoraUgcPrompt ugcPrompts3 = reqParams.getUgcPrompts();
            if (ugcPrompts3 != null) {
                JSONObject jSONObject11 = new JSONObject();
                jSONObject11.put("ugc_tags", LIZJ(ugcPrompts3));
                jSONObject3.put("effect_ugc_extra", jSONObject11);
            }
            if (!jSONObject3.has("model_id") && str2 != null) {
                jSONObject3.putOpt("model_id", str2);
            }
            String aigcGenerateResourceType = reqParams.getAigcGenerateResourceType();
            if (!StringExtKt.isNotNullOrEmpty(aigcGenerateResourceType)) {
                aigcGenerateResourceType = null;
            }
            if (aigcGenerateResourceType == null && (((effect2 = reqParams.getEffect()) == null || (aigcGenerateResourceType = C699860RQn.LJII(effect2.getExtra(), "resource_type")) == null) && (aigcGenerateResourceType = C0RQX.LIZLLL(reqParams.getEffect())) == null)) {
                aigcGenerateResourceType = "image";
            }
            C1022980ccP.LIZ("resource_type", aigcGenerateResourceType, jSONObject3);
        }
        AILivePhotoLocalRequestParams aiLivePhotoLocalRequestParams = reqParams.getAiLivePhotoLocalRequestParams();
        if (aiLivePhotoLocalRequestParams != null) {
            String regenerateLastTaskId = aiLivePhotoLocalRequestParams.getRegenerateLastTaskId();
            if (regenerateLastTaskId != null && regenerateLastTaskId.length() != 0) {
                jSONObject3.put("regenerate_last_task_id", aiLivePhotoLocalRequestParams.getRegenerateLastTaskId());
            }
            JSONObject jSONObject12 = new JSONObject();
            jSONObject12.put("UserScene", reqParams.getEffectId());
            jSONObject3.put("user_monitor", jSONObject12);
            jSONObject3.put("id", reqParams.getEffectId());
            jSONObject3.put("model_id", str2);
        }
        jSONObject3.putOpt("device_score", str);
        if (SupportFaceDriveSubmitAsyncTask.INSTANCE.getEnable() && (effect = reqParams.getEffect()) != null && C418540GMn.LJJJJ(effect)) {
            jSONObject3.put("is_face_driving", true);
        }
        jSONObject2.put("biz_param", jSONObject3);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }
}
