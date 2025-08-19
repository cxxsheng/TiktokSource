package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.aicreation.AIType;
import com.ss.android.ugc.aweme.aicreation.MultiLoraTemplateList;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionFollowRecordType;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionMainConfig;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCBusinessMobParams;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCCoreMobParams;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCMobParams;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcSceneMobEnum;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcSourceMobEnum;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcTypeMobEnum;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcPromptStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt;
import com.ss.android.ugc.aweme.property.AICreationLoraAfterProcessOptimizeFirstFrame;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcInfoModel;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.sticker.EffectSdkExtra;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.CukaieManifest;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0GMn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C418540GMn {
    public static final String LJI(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        return C699860RQn.LJIIIIZZ(effect, "categoryKey");
    }

    public static final String LJII(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        return C699860RQn.LJIIIIZZ(effect, "commonStickerID");
    }

    public static final String LJIIIIZZ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        return C699860RQn.LJIIIIZZ(effect, "panelKey");
    }

    public static final String LJIIIZ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        return C699860RQn.LJIIIIZZ(effect, "AISuiteType");
    }

    public static final String LJIJ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        return C699860RQn.LJIIIIZZ(effect, "style_id");
    }

    public static final MultiLoraTemplateList LJIL(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        return C0GM5.LIZJ(effect.getExtra());
    }

    public static final String LJJ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        String effect_source_id = effect.getEffect_source_id();
        if (effect_source_id == null) {
            return effect.getEffectId();
        }
        return effect_source_id;
    }

    public static final String LJJIII(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        return C699860RQn.LJII(effect.getExtra(), "styleEffectId");
    }

    public static final boolean LJJIIJ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        return C699860RQn.LIZIZ(effect, "support_cloud_edit", true);
    }

    public static final boolean LJJJI(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        return Intrinsics.areEqual(LJIIJ(effect), "aisuite");
    }

    public static final boolean LJJJJIZL(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        return C699860RQn.LIZIZ(effect, "support_new_aigc_pipeline", false);
    }

    public static final boolean LJJJJJ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        return C699860RQn.LIZIZ(effect, "AIGCMultipleStyles", false);
    }

    public static final boolean LJJJJJL(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        return Intrinsics.areEqual(LJIIIZ(effect), "txt2img");
    }

    public static final boolean LJJJJL(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        if (LJJIJIIJI(effect) == 1) {
            return true;
        }
        return false;
    }

    public static final boolean LIZ(Effect effect) {
        boolean z;
        Intrinsics.checkNotNullParameter(effect, "<this>");
        String sdk_extra = effect.getSdk_extra();
        if (!LJJIJLIJ(effect) && !LJJJIL(effect)) {
            z = true;
        } else {
            z = false;
        }
        return C699860RQn.LIZJ(sdk_extra, "depend_edit_effect_msg", z);
    }

    public static final boolean LIZLLL(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        List<String> listLJ = LJ(effect);
        if (listLJ != null && listLJ.contains("record")) {
            return true;
        }
        return false;
    }

    public static final String LJFF(Effect effect) {
        String strLJII;
        Intrinsics.checkNotNullParameter(effect, "<this>");
        if (!AICreationLoraAfterProcessOptimizeFirstFrame.LIZ() || (strLJII = C699860RQn.LJII(effect.getExtra(), "ai_lora_static_cover_url")) == null || strLJII.length() == 0) {
            return null;
        }
        return strLJII;
    }

    public static final AigcSourceMobEnum LJIILIIL(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        int provider = effect.getProvider();
        if (provider != 18) {
            if (provider != 19) {
                if (provider != 25) {
                    return null;
                }
                return AigcSourceMobEnum.DyUgc;
            }
            return AigcSourceMobEnum.Dyeh;
        }
        return AigcSourceMobEnum.InHouse;
    }

    public static final boolean LJIJI(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        return C699860RQn.LIZJ(effect.getExtra(), "isAI", false);
    }

    public static final Integer LJIJJLI(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        if (LJJJJI(effect)) {
            return C0GJ5.LIZIZ;
        }
        if (!LJJIJLIJ(effect) && !LJJJIL(effect)) {
            return null;
        }
        return C0GJ5.LIZ;
    }

    public static final String LJJI(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        String strLJII = C699860RQn.LJII(effect.getExtra(), "post_process_effect_id");
        if (strLJII == null || strLJII.length() == 0) {
            return null;
        }
        return strLJII;
    }

    public static final String LJJIFFI(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        String strLJII = C699860RQn.LJII(effect.getExtra(), "ReferenceImageInfo");
        if (strLJII == null || strLJII.length() == 0) {
            return null;
        }
        return strLJII;
    }

    public static final String LJJIIJZLJL(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        String strLJII = C699860RQn.LJII(effect.getSdk_extra(), "effect_support_output_resource");
        if (strLJII == null || strLJII.length() == 0) {
            return null;
        }
        return strLJII;
    }

    public static final int LJJIJIIJI(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        return C699860RQn.LJ(0, effect.getExtra(), "ugc_version");
    }

    public static final boolean LJJIJIL(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        if (C699860RQn.LJ(0, effect.getSdkExtra(), "AIGCPicNum") <= 0 && !C699860RQn.LIZJ(effect.getExtra(), "isAI", false)) {
            return false;
        }
        return true;
    }

    public static final boolean LJJIJL(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        return Intrinsics.areEqual(LJIIJ(effect), AIType.AIDance.getValue());
    }

    public static final boolean LJJIJLIJ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        return Intrinsics.areEqual(C699860RQn.LJII(effect.getExtra(), "aigc_type"), AIType.AILora.getValue());
    }

    public static final boolean LJJIL(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        return C699860RQn.LIZJ(effect.getSdkExtra(), "ai_music", false);
    }

    public static final boolean LJJJJI(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        if (LJJIJLIJ(effect) && C699860RQn.LJI(effect.getExtra()) != null) {
            return true;
        }
        return false;
    }

    public static final boolean LJJJJLI(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        if (!LJIILL(effect)) {
            return true;
        }
        return C699860RQn.LIZJ(effect.getSdk_extra(), "need_post_process", false);
    }

    public static final boolean LIZIZ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        if (!LJJJIL(effect) && !LJJJJL(effect)) {
            if (LJJIJIIJIL(effect) && LJJJJIZL(effect)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static final boolean LIZJ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        if (!LJJIJIL(effect) && !LJJIJL(effect) && !Intrinsics.areEqual(LJJIIJZLJL(effect), UGCMonitor.TYPE_VIDEO) && !C0RQX.LJJIJLIJ(effect)) {
            return false;
        }
        return true;
    }

    public static final AigcSceneMobEnum LJIIL(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        AigcTypeMobEnum aigcTypeMobEnumLJIILJJIL = LJIILJJIL(effect);
        if (aigcTypeMobEnumLJIILJJIL == null) {
            return null;
        }
        switch (C418550GMo.LIZ[aigcTypeMobEnumLJIILJJIL.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                return AigcSceneMobEnum.AIPortrait;
            case 5:
                return AigcSceneMobEnum.AIVideo;
            case 6:
                return AigcSceneMobEnum.AIMusic;
            case 7:
                return AigcSceneMobEnum.AIEffectUGC;
            default:
                return AigcSceneMobEnum.AICreation;
        }
    }

    public static final boolean LJIILL(Effect effect) {
        boolean z;
        Intrinsics.checkNotNullParameter(effect, "<this>");
        if (!LJJIJL(effect) && !LJJJIL(effect) && !LJJIJLIJ(effect)) {
            z = false;
        } else {
            z = true;
        }
        return C699860RQn.LIZJ(effect.getSdk_extra(), "clientRender", z);
    }

    public static final Pair<Integer, Integer> LJIIZILJ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        String extra = effect.getExtra();
        if (extra == null || !C699860RQn.LJIILL(extra, "input_min_count")) {
            return null;
        }
        int iLJ = C699860RQn.LJ(-1, extra, "input_min_count");
        int iLJ2 = C699860RQn.LJ(-1, extra, "input_max_count");
        if (iLJ <= -1 || iLJ2 <= -1) {
            return null;
        }
        return new Pair<>(Integer.valueOf(iLJ), Integer.valueOf(iLJ2));
    }

    public static final String LJJIIZ(Effect effect) {
        boolean z;
        Intrinsics.checkNotNullParameter(effect, "<this>");
        String extra = effect.getExtra();
        if (extra != null && extra.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        String string = null;
        if (z) {
            return null;
        }
        try {
            String extra2 = effect.getExtra();
            if (extra2 != null) {
                try {
                    string = JSONObjectProtectorUtils.getString(new JSONObject(extra2), "ugc_prompt");
                    return string;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.aic.aic2", "gugpro13", "java/lang/Exception", ProfileManager.VERSION);
                    return string;
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.aic.aic2", "gugpro13", "java/lang/Exception", ProfileManager.VERSION);
        }
        return string;
    }

    public static final LoraUgcPrompt LJJIIZI(Effect effect) {
        boolean z;
        Intrinsics.checkNotNullParameter(effect, "<this>");
        String extra = effect.getExtra();
        if (extra != null && extra.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        LoraUgcPrompt loraUgcPromptLJJIJ = null;
        if (z) {
            return null;
        }
        try {
            String extra2 = effect.getExtra();
            if (extra2 != null) {
                loraUgcPromptLJJIJ = LJJIJ(extra2);
                return loraUgcPromptLJJIJ;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.aic.aic2", "gugtag1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return loraUgcPromptLJJIJ;
    }

    public static final LoraUgcPrompt LJJIJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            return (LoraUgcPrompt) GsonUtil.fromJson(JSONObjectProtectorUtils.getString(new JSONObject(str), "ugc_tags"), LoraUgcPrompt.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.aic.aic2", "gugtag1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final boolean LJJIJIIJIL(Effect effect) {
        boolean zOptBoolean;
        Intrinsics.checkNotNullParameter(effect, "<this>");
        try {
            if (effect.getSource() == 10002) {
                return true;
            }
            String strLIZLLL = C699860RQn.LIZLLL(effect.getSdkExtra(), "editor");
            if (strLIZLLL != null && StringExtKt.isNotNullOrEmpty(strLIZLLL)) {
                zOptBoolean = new JSONObject(strLIZLLL).optBoolean("as_template");
            } else {
                zOptBoolean = true;
            }
            return !zOptBoolean;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.aic.aic2", "isaicrechi1ef", "org/json/JSONException", ProfileManager.VERSION);
            return false;
        }
    }

    public static final boolean LJJIZ(Effect effect) {
        String strLJII;
        Intrinsics.checkNotNullParameter(effect, "<this>");
        if ((!LJJJI(effect) && !LJJJJJL(effect)) || (strLJII = LJII(effect)) == null || strLJII.length() == 0 || Intrinsics.areEqual(LJII(effect), effect.getEffect_id())) {
            return false;
        }
        return true;
    }

    public static final boolean LJJJ(Effect effect) {
        String strLJII;
        Intrinsics.checkNotNullParameter(effect, "<this>");
        if ((!LJJJI(effect) && !LJJJJJL(effect)) || (strLJII = LJII(effect)) == null || strLJII.length() == 0 || !Intrinsics.areEqual(LJII(effect), effect.getEffect_id())) {
            return false;
        }
        return true;
    }

    public static final boolean LJJJIL(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        String strLJII = C699860RQn.LJII(effect.getExtra(), "aigc_type");
        AIType aIType = AIType.AIUGCLora;
        if (!Intrinsics.areEqual(strLJII, aIType.getValue()) && !Intrinsics.areEqual(C699860RQn.LJIIIIZZ(effect, "AIType"), aIType.getValue())) {
            return false;
        }
        return true;
    }

    public static final boolean LJJJJ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        List<String> listLJ = LJ(effect);
        if (listLJ != null && listLJ.size() == 1 && listLJ.contains("record")) {
            String strLJII = C699860RQn.LJII(effect.getSdkExtra(), "AIType");
            if (strLJII == null || strLJII.length() == 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final EffectSdkExtra LJJJJLL(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        if (TextUtils.isEmpty(effect.getSdkExtra())) {
            return null;
        }
        try {
            return (EffectSdkExtra) CukaieManifest.LJ().fromJson(effect.getSdkExtra(), EffectSdkExtra.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.aic.aic2", "paalg", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static final boolean LJJJLIIL(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        if (LJJJJL(effect)) {
            return true;
        }
        if (AigcUgcFusionMainConfig.LIZ() && LIZIZ(effect) && AigcUgcFusionFollowRecordType.LIZ() != 2) {
            return true;
        }
        return false;
    }

    public static final String LJJL(Integer num) {
        if (num != null) {
            if (num.intValue() == 3) {
                return AIType.AIDance.getValue();
            }
            if (num.intValue() == 4) {
                return AIType.AILora.getValue();
            }
            if (num.intValue() == 6) {
                return AIType.AIUGCLora.getValue();
            }
            return null;
        }
        return null;
    }

    public static final List<String> LJ(Effect effect) {
        boolean z;
        Intrinsics.checkNotNullParameter(effect, "<this>");
        String sdkExtra = effect.getSdkExtra();
        if (sdkExtra != null && sdkExtra.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(effect.getSdkExtra());
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "supporting_scenario");
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                String string = JSONArrayProtectorUtils.getString(jSONArray, i);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                arrayList.add(string);
            }
            return arrayList;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.aic.aic2", "gaicresup1sce3", "org/json/JSONException", ProfileManager.VERSION);
            return null;
        }
    }

    public static final Pair<Integer, Integer> LJIILLIIL(Effect effect) {
        int iOptInt;
        int iOptInt2;
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkNotNullParameter(effect, "<this>");
        String sdkExtra = effect.getSdkExtra();
        if (sdkExtra != null && StringsKt__StringsKt.contains$default((CharSequence) sdkExtra, (CharSequence) "pl", false, 2, (Object) null) && StringsKt__StringsKt.contains$default((CharSequence) sdkExtra, (CharSequence) "alg", false, 2, (Object) null)) {
            try {
                jSONObjectOptJSONObject = new JSONObject(sdkExtra).optJSONObject("pl");
            } catch (Exception e) {
                e = e;
                iOptInt = -1;
            }
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("min_count") && jSONObjectOptJSONObject.has("max_count")) {
                iOptInt = jSONObjectOptJSONObject.optInt("min_count");
                try {
                    iOptInt2 = jSONObjectOptJSONObject.optInt("max_count");
                } catch (Exception e2) {
                    e = e2;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.aic.aic2", "gcoulim", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    iOptInt2 = -1;
                    if (iOptInt > -1) {
                        return new Pair<>(Integer.valueOf(iOptInt), Integer.valueOf(iOptInt2));
                    }
                    return null;
                }
                if (iOptInt > -1 && iOptInt2 > -1) {
                    return new Pair<>(Integer.valueOf(iOptInt), Integer.valueOf(iOptInt2));
                }
            }
        }
        return null;
    }

    public static final String LJIJJ(Effect effect) {
        JSONObject jSONObject;
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkNotNullParameter(effect, "<this>");
        if (!TextUtils.isEmpty(effect.getBiz_extra())) {
            return effect.getBiz_extra();
        }
        String extra = effect.getExtra();
        if (!TextUtils.isEmpty(extra)) {
            try {
                jSONObject = new JSONObject(extra);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.st.cor", "getJsonObjExtra", "org/json/JSONException", ProfileManager.VERSION);
            }
        } else {
            jSONObject = null;
        }
        if (jSONObject != null) {
            jSONObjectOptJSONObject = jSONObject.optJSONObject("aigc_business_param");
        } else {
            jSONObjectOptJSONObject = null;
        }
        if (jSONObjectOptJSONObject == null) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
    }

    public static final int LJJJJZ(Effect effect) {
        String sdkExtra;
        if (effect == null || (sdkExtra = effect.getSdkExtra()) == null) {
            return -1;
        }
        Object obj = null;
        if (!StringsKt__StringsKt.contains$default((CharSequence) sdkExtra, (CharSequence) "pl", false, 2, (Object) null)) {
            return -1;
        }
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(sdkExtra).optJSONObject("pl");
            if (jSONObjectOptJSONObject == null) {
                return -1;
            }
            return jSONObjectOptJSONObject.optInt("scan_count", -1);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.aic.aic2", "scanCount", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            Object obj2 = (Void) obj;
            if (obj2 == null) {
                return -1;
            }
            return ((Number) obj2).intValue();
        }
    }

    public static final boolean LJJJLL(Effect effect) {
        String sdkExtra;
        if (effect == null || (sdkExtra = effect.getSdkExtra()) == null) {
            return false;
        }
        Object obj = null;
        if (!StringsKt__StringsKt.contains$default((CharSequence) sdkExtra, (CharSequence) "pl", false, 2, (Object) null)) {
            return false;
        }
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(sdkExtra).optJSONObject("pl");
            if (jSONObjectOptJSONObject == null) {
                return false;
            }
            return jSONObjectOptJSONObject.optBoolean("use_media_path");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.aic.aic2", "supportImagePath", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            Object obj2 = (Void) obj;
            if (obj2 == null) {
                return false;
            }
            return ((Boolean) obj2).booleanValue();
        }
    }

    public static final boolean LJJJLZIJ(Effect effect) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(effect, "<this>");
        String strLJII = C699860RQn.LJII(effect.getSdk_extra(), "effect_support_input_resource");
        if (strLJII != null) {
            try {
                objCreateFailure = (String[]) CukaieManifest.LJ().fromJson(strLJII, String[].class);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.aic.aic2", "supinpmulph", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            Object[] objArr = (Object[]) objCreateFailure;
            if (objArr != null && ArraysKt___ArraysKt.contains((String[]) objArr, "multi_photo")) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final LoraUgcPrompt LJJLI(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        try {
            String strLJII = C699860RQn.LJII(effect.getExtra(), "ugc_prompt");
            if (strLJII != null && strLJII.length() != 0) {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strLJII, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
                Iterator it = listSplit$default.iterator();
                while (it.hasNext()) {
                    arrayList.add(new AigcPromptStruct((String) it.next(), 1, null));
                }
                return new LoraUgcPrompt(arrayList, null);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.aic.aic2", "ugcPrompt", "java/lang/Exception", ProfileManager.VERSION);
        }
        return null;
    }

    public static final String LJIIJ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        String str = null;
        if (LJJIJIL(effect)) {
            String strLJII = C699860RQn.LJII(effect.getSdkExtra(), "AIType");
            if (strLJII != null && strLJII.length() != 0) {
                str = strLJII;
            } else {
                String strLJII2 = C699860RQn.LJII(effect.getExtra(), "aigc_type");
                if (strLJII2 != null && strLJII2.length() != 0) {
                    str = strLJII2;
                }
            }
            if (Intrinsics.areEqual(str, "ai_generated") || Intrinsics.areEqual(str, "") || str == null) {
                return "sticker_aigc";
            }
        } else {
            if (C699860RQn.LIZJ(effect.getSdkExtra(), "time_consuming_generate_prop", false)) {
                return "real_camera_ai";
            }
            if (!TextUtils.isEmpty(effect.getLabels()) && C699860RQn.LJIIZILJ(effect.getLabels(), "3345")) {
                return "real_camera_ai_gan";
            }
            String strLJII3 = C699860RQn.LJII(effect.getSdkExtra(), "AIType");
            if (strLJII3 != null && strLJII3.length() != 0) {
                return strLJII3;
            }
            String strLJII4 = C699860RQn.LJII(effect.getExtra(), "aigc_type");
            if (strLJII4 != null) {
                if (strLJII4.length() == 0) {
                    return null;
                }
                return strLJII4;
            }
        }
        return str;
    }

    public static final AigcTypeMobEnum LJIILJJIL(Effect effect) {
        String strLJJIFFI;
        Intrinsics.checkNotNullParameter(effect, "<this>");
        String strLJII = C699860RQn.LJII(effect.getSdkExtra(), "AIType");
        String strLJII2 = C699860RQn.LJII(effect.getExtra(), "aigc_type");
        if (LJJJJI(effect)) {
            return AigcTypeMobEnum.AILoraMulti;
        }
        if (LJJIJLIJ(effect)) {
            return AigcTypeMobEnum.AILoraInHouse;
        }
        if (LJJJIL(effect) && (strLJJIFFI = LJJIFFI(effect)) != null && strLJJIFFI.length() != 0) {
            return AigcTypeMobEnum.AILoraUgcRef;
        }
        if (LJJJIL(effect)) {
            return AigcTypeMobEnum.AILoraUgc;
        }
        if (Intrinsics.areEqual(LJJIIJZLJL(effect), UGCMonitor.TYPE_VIDEO) && ((strLJII == null || strLJII.length() == 0) && (strLJII2 == null || strLJII2.length() == 0))) {
            return AigcTypeMobEnum.AIVideo;
        }
        if (!Intrinsics.areEqual(strLJII, "aidance") && !Intrinsics.areEqual(strLJII2, "aidance")) {
            if (LJJIL(effect)) {
                return AigcTypeMobEnum.AIMusic;
            }
            if (C699860RQn.LIZJ(effect.getSdkExtra(), "time_consuming_generate_prop", false) && (strLJII == null || strLJII.length() == 0)) {
                return AigcTypeMobEnum.RealCameraAI;
            }
            if (!TextUtils.isEmpty(effect.getLabels()) && C699860RQn.LJIIZILJ(effect.getLabels(), "3345")) {
                return AigcTypeMobEnum.RealCameraAIGan;
            }
            if (!Intrinsics.areEqual(strLJII, "ai_effect_ugc") && !Intrinsics.areEqual(strLJII2, "ai_effect_ugc")) {
                if (!Intrinsics.areEqual(strLJII, "ai_generated") && !LJJIJIL(effect)) {
                    return null;
                }
                return AigcTypeMobEnum.StickerAigc;
            }
            return AigcTypeMobEnum.AIEffectUGC;
        }
        return AigcTypeMobEnum.AIVideo;
    }

    public static final C384080Eux LJJII(Effect effect) {
        String sdkExtra;
        JSONObject jSONObjectOptJSONObject;
        Object obj = null;
        if (effect == null || (sdkExtra = effect.getSdkExtra()) == null) {
            return null;
        }
        if (!StringsKt__StringsKt.contains$default((CharSequence) sdkExtra, (CharSequence) "pl", false, 2, (Object) null)) {
            return null;
        }
        try {
            JSONObject jSONObjectOptJSONObject2 = new JSONObject(sdkExtra).optJSONObject("pl");
            if (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("resize_params")) == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObjectOptJSONObject, "min_size");
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                arrayList.add(Integer.valueOf(JSONArrayProtectorUtils.getInt(jSONArray, i)));
            }
            JSONArray jSONArray2 = JSONObjectProtectorUtils.getJSONArray(jSONObjectOptJSONObject, "target_size");
            int length2 = jSONArray2.length();
            for (int i2 = 0; i2 < length2; i2++) {
                arrayList2.add(Integer.valueOf(JSONArrayProtectorUtils.getInt(jSONArray2, i2)));
            }
            int iOptInt = jSONObjectOptJSONObject.optInt("min_size_option");
            int iOptInt2 = jSONObjectOptJSONObject.optInt("target_size_option");
            String strOptString = jSONObjectOptJSONObject.optString("format");
            Intrinsics.checkNotNull(strOptString);
            return new C384080Eux(iOptInt, iOptInt2, strOptString, arrayList, arrayList2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.aic.aic2", "getResizeParams", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            return (C384080Eux) obj;
        }
    }

    public static final void LJJJJZI(InfiniEditEffectData infiniEditEffectData, Function1<? super AIGCMobParams, Unit> builder) {
        AIGCMobParams aigcMobParams;
        Intrinsics.checkNotNullParameter(infiniEditEffectData, "<this>");
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (infiniEditEffectData.getAigcInfoModel() == null) {
            infiniEditEffectData.setAigcInfoModel(new AigcInfoModel(new AIGCMobParams(new AIGCCoreMobParams("", "", null, null, null, null, null, null), new AIGCBusinessMobParams("", 0, 0, -1, "", 0, null, false, null, 0, false, 0, false, 0, 0L)), null, null, null));
        }
        AigcInfoModel aigcInfoModel = infiniEditEffectData.getAigcInfoModel();
        if (aigcInfoModel != null && (aigcMobParams = aigcInfoModel.getAigcMobParams()) != null) {
            builder.invoke(aigcMobParams);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0069 A[PHI: r1
      0x0069: PHI (r1v6 java.lang.String) = (r1v4 java.lang.String), (r1v7 java.lang.String) binds: [B:49:0x0085, B:36:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LJIIJJI(com.ss.android.ugc.effectmanager.effect.model.Effect r8, java.lang.String r9) {
        /*
            r7 = 1
            if (r9 == 0) goto L10
            int r0 = r9.length()
            if (r0 == 0) goto L10
            r0 = 0
        La:
            java.lang.String r5 = "resource_type"
            r6 = 0
            if (r0 != 0) goto L4a
            goto L12
        L10:
            r0 = 1
            goto La
        L12:
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> L3e
            r1.<init>(r9)     // Catch: org.json.JSONException -> L3e
            java.lang.String r2 = r1.optString(r5)     // Catch: org.json.JSONException -> L3e
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)     // Catch: org.json.JSONException -> L3e
            int r0 = r2.length()     // Catch: org.json.JSONException -> L3e
            if (r0 <= 0) goto L26
            r0 = 1
            goto L27
        L26:
            r0 = 0
        L27:
            if (r0 != 0) goto L2a
            r2 = r6
        L2a:
            if (r2 != 0) goto L4f
            java.lang.String r0 = "lora_resource_type"
            java.lang.String r2 = r1.optString(r0)     // Catch: org.json.JSONException -> L3e
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)     // Catch: org.json.JSONException -> L3e
            int r0 = r2.length()     // Catch: org.json.JSONException -> L3e
            if (r0 <= 0) goto L3c
            goto L4c
        L3c:
            r0 = 0
            goto L4d
        L3e:
            r4 = move-exception
            java.lang.String r3 = "org/json/JSONException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.aic.aic2"
            java.lang.String r0 = "parseResourceTypeFromJson"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L4a:
            r2 = r6
            goto L4f
        L4c:
            r0 = 1
        L4d:
            if (r0 == 0) goto L4a
        L4f:
            if (r2 != 0) goto L72
            if (r8 == 0) goto L6a
            java.lang.String r0 = r8.getExtra()
            java.lang.String r1 = X.C699860RQn.LJII(r0, r5)
            if (r1 == 0) goto L75
            int r0 = r1.length()
            if (r0 <= 0) goto L73
            r0 = 1
        L64:
            if (r0 != 0) goto L67
            r1 = r6
        L67:
            if (r1 == 0) goto L75
        L69:
            r6 = r1
        L6a:
            if (r6 != 0) goto L95
            com.ss.android.ugc.aweme.aigc.model.monitor.AigcMediaEnum r0 = com.ss.android.ugc.aweme.aigc.model.monitor.AigcMediaEnum.Image
            java.lang.String r2 = r0.getValue()
        L72:
            return r2
        L73:
            r0 = 0
            goto L64
        L75:
            java.lang.String r1 = X.C0RQX.LIZLLL(r8)
            if (r1 == 0) goto L88
            int r0 = r1.length()
            if (r0 > 0) goto L82
            r7 = 0
        L82:
            if (r7 != 0) goto L85
            r1 = r6
        L85:
            if (r1 == 0) goto L88
            goto L69
        L88:
            boolean r0 = LJJIJL(r8)
            if (r0 == 0) goto L6a
            com.ss.android.ugc.aweme.aigc.model.monitor.AigcMediaEnum r0 = com.ss.android.ugc.aweme.aigc.model.monitor.AigcMediaEnum.Video
            java.lang.String r6 = r0.getValue()
            goto L6a
        L95:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C418540GMn.LJIIJJI(com.ss.android.ugc.effectmanager.effect.model.Effect, java.lang.String):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData LJJJZ(com.ss.android.ugc.effectmanager.effect.model.Effect r20, com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData.Flow r21, com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData.ContentType r22) {
        /*
            r5 = r21
            java.lang.String r0 = "<this>"
            r2 = r20
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "objectType"
            r7 = r22
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData r3 = new com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData
            r4 = 0
            r1 = 1
            if (r5 != 0) goto L2a
            boolean r0 = LJJJLIIL(r2)
            if (r0 == 0) goto L72
            boolean r0 = LJJJIL(r2)
            if (r0 == 0) goto L66
            int r0 = com.ss.android.ugc.aweme.aigc.AigcUgcFusionFollowRecordType.LIZ()
            if (r0 != r1) goto L72
            com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData$Flow r5 = com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData.Flow.TO_TOOLS
        L2a:
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt r8 = LJJIIZI(r2)
            if (r8 != 0) goto L36
            com.ss.android.ugc.aweme.aigc_kmp.server.model.LoraUgcPrompt r8 = LJJLI(r2)
        L36:
            r9 = 0
            boolean r0 = LJJJLIIL(r2)
            if (r0 == 0) goto L63
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.aigc.AigcUgcFusionFollowDefault.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L63
            r19 = 1
        L4d:
            r10 = r9
            r11 = r9
            r12 = r9
            r13 = r9
            r14 = r9
            r15 = r9
            r16 = r9
            r17 = r9
            r18 = r9
            r20 = r9
            r21 = r9
            r22 = r9
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            return r3
        L63:
            r19 = 0
            goto L4d
        L66:
            int r0 = com.ss.android.ugc.aweme.aigc.AigcUgcFusionFollowRecordType.LIZ()
            if (r0 != r1) goto L6f
            com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData$Flow r5 = com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData.Flow.TO_ALBUM_THEN_TOOLS
            goto L2a
        L6f:
            com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData$Flow r5 = com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData.Flow.TO_ALBUM_THEN_LOADING
            goto L2a
        L72:
            r5 = 0
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C418540GMn.LJJJZ(com.ss.android.ugc.effectmanager.effect.model.Effect, com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData$Flow, com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData$ContentType):com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData");
    }
}
