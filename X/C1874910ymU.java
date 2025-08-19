package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creationkit.domainservice.extractor.FeatureExtractorConfig;
import com.bytedance.creationkit.domainservice.utils.AppEventUtils;
import com.bytedance.creationkit.jni.NPRecommendScene;
import com.bytedance.scene.Scene;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ymU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1874910ymU {
    public static final NPRecommendScene LIZ = NPRecommendScene.MIX;

    public static void LIZIZ(int i, String errorMsg, boolean z, long j, boolean z2, FeatureExtractorConfig featureExtractorConfig, Map mobMap, boolean z3) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        Object obj10;
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(featureExtractorConfig, "featureExtractorConfig");
        Intrinsics.checkNotNullParameter(mobMap, "mobMap");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("error_code", String.valueOf(i));
        linkedHashMap.put("error_msg", errorMsg);
        linkedHashMap.put("duration", String.valueOf(j));
        String str = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap.put("type", obj);
        if (!z2) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        linkedHashMap.put("from_cache", obj2);
        if (!featureExtractorConfig.getIlaClip128ExtractorConfig().getNeedExtract()) {
            obj3 = "0";
        } else {
            obj3 = ProfileManager.VERSION;
        }
        linkedHashMap.put("contain_clip128", obj3);
        if (!featureExtractorConfig.getIlaClip12830MExtractorConfig().getNeedExtract()) {
            obj4 = "0";
        } else {
            obj4 = ProfileManager.VERSION;
        }
        linkedHashMap.put("contain_clip12830M", obj4);
        if (!featureExtractorConfig.getIlaC3300ExtractorConfig().getNeedExtract()) {
            obj5 = "0";
        } else {
            obj5 = ProfileManager.VERSION;
        }
        linkedHashMap.put("contain_c3_300", obj5);
        if (!featureExtractorConfig.getIlaFaceExtractorConfig().getNeedExtract()) {
            obj6 = "0";
        } else {
            obj6 = ProfileManager.VERSION;
        }
        linkedHashMap.put("contain_face", obj6);
        if (!featureExtractorConfig.getIlaVidaAESExtractorConfig().getNeedExtract()) {
            obj7 = "0";
        } else {
            obj7 = ProfileManager.VERSION;
        }
        linkedHashMap.put("contain_vida_aes", obj7);
        if (!featureExtractorConfig.getIlaAfterEffectExtractorConfig().getNeedExtract()) {
            obj8 = "0";
        } else {
            obj8 = ProfileManager.VERSION;
        }
        linkedHashMap.put("contain_after_effect", obj8);
        if (!featureExtractorConfig.getIlaC3300ExtExtractorConfig().getNeedExtract()) {
            obj9 = "0";
        } else {
            obj9 = ProfileManager.VERSION;
        }
        linkedHashMap.put("contain_c3_300_ext", obj9);
        if (!featureExtractorConfig.getIlaC1500ExtractorConfig().getNeedExtract()) {
            obj10 = "0";
        } else {
            obj10 = ProfileManager.VERSION;
        }
        linkedHashMap.put("contain_c1500", obj10);
        if (!z3) {
            str = "0";
        }
        linkedHashMap.put("is_single_frame", str);
        linkedHashMap.putAll(mobMap);
        AppEventUtils.LIZ("preset_gain_ila_feature", linkedHashMap);
    }

    public static void LIZ(int i, String errorMsg, long j, int i2, int i3, Boolean bool, Boolean bool2, String logid, Map map) {
        Object obj;
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(logid, "logid");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("error_code", String.valueOf(i));
        linkedHashMap.put("error_msg", errorMsg);
        linkedHashMap.put("duration", String.valueOf(j));
        linkedHashMap.put("video_cnt", String.valueOf(i2));
        linkedHashMap.put("pic_cnt", String.valueOf(i3));
        linkedHashMap.put("log_id", logid);
        String str = "success";
        if (bool == null) {
            obj = "pending";
        } else if (bool.booleanValue()) {
            obj = "success";
        } else {
            obj = "failed";
        }
        linkedHashMap.put("recommend_feature_check_tag", obj);
        if (bool2 == null) {
            str = "pending";
        } else if (!bool2.booleanValue()) {
            str = "failed";
        }
        linkedHashMap.put("recommend_feature_check_c3", str);
        linkedHashMap.put(Scene.SCENE_SERVICE, String.valueOf(LIZ.swigValue()));
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        AppEventUtils.LIZ("recommend_fetch_list", linkedHashMap);
    }

    public static void LIZLLL(int i, String errorMsg, boolean z, long j, boolean z2, int i2, FeatureExtractorConfig featureExtractorConfig, Map mobMap, boolean z3) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        Object obj10;
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(featureExtractorConfig, "featureExtractorConfig");
        Intrinsics.checkNotNullParameter(mobMap, "mobMap");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("error_code", String.valueOf(i));
        linkedHashMap.put("error_msg", errorMsg);
        linkedHashMap.put("duration", String.valueOf(j));
        String str = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap.put("type", obj);
        if (!z2) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        linkedHashMap.put("from_cache", obj2);
        if (!featureExtractorConfig.getIlaClip128ExtractorConfig().getNeedExtract()) {
            obj3 = "0";
        } else {
            obj3 = ProfileManager.VERSION;
        }
        linkedHashMap.put("contain_clip128", obj3);
        if (!featureExtractorConfig.getIlaClip12830MExtractorConfig().getNeedExtract()) {
            obj4 = "0";
        } else {
            obj4 = ProfileManager.VERSION;
        }
        linkedHashMap.put("contain_clip12830M", obj4);
        if (!featureExtractorConfig.getIlaC3300ExtractorConfig().getNeedExtract()) {
            obj5 = "0";
        } else {
            obj5 = ProfileManager.VERSION;
        }
        linkedHashMap.put("contain_c3_300", obj5);
        if (!featureExtractorConfig.getIlaFaceExtractorConfig().getNeedExtract()) {
            obj6 = "0";
        } else {
            obj6 = ProfileManager.VERSION;
        }
        linkedHashMap.put("contain_face", obj6);
        if (!featureExtractorConfig.getIlaVidaAESExtractorConfig().getNeedExtract()) {
            obj7 = "0";
        } else {
            obj7 = ProfileManager.VERSION;
        }
        linkedHashMap.put("contain_vida_aes", obj7);
        if (!featureExtractorConfig.getIlaAfterEffectExtractorConfig().getNeedExtract()) {
            obj8 = "0";
        } else {
            obj8 = ProfileManager.VERSION;
        }
        linkedHashMap.put("contain_after_effect", obj8);
        if (!featureExtractorConfig.getIlaC3300ExtExtractorConfig().getNeedExtract()) {
            obj9 = "0";
        } else {
            obj9 = ProfileManager.VERSION;
        }
        linkedHashMap.put("contain_c3_300_ext", obj9);
        if (!featureExtractorConfig.getIlaC1500ExtractorConfig().getNeedExtract()) {
            obj10 = "0";
        } else {
            obj10 = ProfileManager.VERSION;
        }
        linkedHashMap.put("contain_c1500", obj10);
        linkedHashMap.put("frame_count", String.valueOf(i2));
        if (!z3) {
            str = "0";
        }
        linkedHashMap.put("is_single_frame", str);
        linkedHashMap.putAll(mobMap);
        AppEventUtils.LIZ("recommend_extract_feature", linkedHashMap);
    }
}
