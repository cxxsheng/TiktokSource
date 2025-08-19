package X;

import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.port.in.recommend.FeatureInfoResultConfig;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.recommend.RecommendFrameResult;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Sr4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C738390Sr4 {
    public static final Map<String, String> LIZ = new LinkedHashMap();

    /* JADX WARN: Multi-variable type inference failed */
    public static String LJFF() {
        String str;
        String str2;
        List list = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        try {
            C0JX1 c0jx1RecommendFrameService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).recommendFrameService();
            C731250SfY uploadFrameResult = c0jx1RecommendFrameService.getUploadFrameResult(new C0SHE(list, objArr3 == true ? 1 : 0, objArr2 == true ? 1 : 0, objArr == true ? 1 : 0, 255));
            String str3 = "";
            if (uploadFrameResult == null || (str = uploadFrameResult.LIZJ) == null) {
                str = "";
            }
            String cloudFeatureResult = c0jx1RecommendFrameService.getCloudFeatureResult();
            if (cloudFeatureResult == null) {
                cloudFeatureResult = "";
            }
            JsonObject jsonObject = new JsonObject();
            if (StringExtKt.isNotNullOrEmpty(str)) {
                C21074087h c21074087h = C21074087h.LIZ;
                FeatureInfoResultConfig featureInfoResultConfig = new FeatureInfoResultConfig(true, true, true, false, false, false, true, UserPublishActiveness.INVALID_VALUE);
                c21074087h.getClass();
                jsonObject.addProperty("bach_result", C21074087h.LIZJ(str, featureInfoResultConfig));
            }
            if (!StringExtKt.isNotNullOrEmpty(cloudFeatureResult)) {
                C731250SfY uploadFrameResult2 = c0jx1RecommendFrameService.getUploadFrameResult(new C0SHE(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 255));
                if (uploadFrameResult2 != null && (str2 = uploadFrameResult2.LJFF) != null) {
                    str3 = str2;
                }
                jsonObject.addProperty("cloud_result", str3);
            } else {
                jsonObject.addProperty("cloud_result", cloudFeatureResult);
            }
            return FormatExtensionKtKt.toJSONString(jsonObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.pu.ChallengeParamFactory", "getUnderStandingInfoJsonStr", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static C738400Sr5 LIZJ(IEditDataDelegate model) {
        C737900SqH c737900SqH;
        Intrinsics.checkNotNullParameter(model, "model");
        InterfaceC737870SqE shortVideoContext = model.getShortVideoContext();
        BaseShortVideoContext baseShortVideoContext = null;
        if ((shortVideoContext instanceof C737900SqH) && (c737900SqH = (C737900SqH) shortVideoContext) != null) {
            baseShortVideoContext = c737900SqH.LIZ;
        }
        if (baseShortVideoContext instanceof VideoPublishEditModel) {
            return LJ((VideoPublishEditModel) baseShortVideoContext);
        }
        return LIZIZ(model);
    }

    public static C738400Sr5 LIZLLL(CreationData creationData) throws JSONException {
        String localAlgorithmUri;
        boolean z;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        C738400Sr5 c738400Sr5 = new C738400Sr5();
        c738400Sr5.LIZIZ = CreationReviewerExtKt.LJJIJIIJI(creationData);
        c738400Sr5.LIZ = creationData.getEditorData().getAudioData().getMusicId();
        String str = "";
        c738400Sr5.LIZJ = "";
        String uploadPath = creationData.getEditorData().getAudioData().getMusicModel().getUploadPath();
        if (TextUtils.isEmpty(uploadPath)) {
            uploadPath = (String) ((LinkedHashMap) LIZ).get(creationData.getEditContextModel().getCreationId());
        }
        c738400Sr5.LIZLLL = uploadPath;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("mShootWay", creationData.getEditReportModel().getShootWay());
        jSONObject.put("mIsFromDraft", creationData.fromDraft());
        jSONObject.put("method", "getFromINFProjectData");
        c738400Sr5.LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        String creationId = creationData.getEditContextModel().getCreationId();
        RecommendFrameResult recommendFrameResult = creationData.getEditorData().getRecommendFrameResult();
        if (recommendFrameResult != null) {
            localAlgorithmUri = recommendFrameResult.getLocalAlgorithmUri();
        } else {
            localAlgorithmUri = null;
        }
        c738400Sr5.LJI = LIZ(creationId, "", localAlgorithmUri);
        String str2 = c738400Sr5.LIZLLL;
        if (str2 != null && str2.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        Task.call(new CallableC399301a8(z), MobClickHelper.getExecutorService());
        String strLJFF = LJFF();
        if (strLJFF != null) {
            str = strLJFF;
        }
        c738400Sr5.LJII = str;
        return c738400Sr5;
    }

    public static C738400Sr5 LJ(VideoPublishEditModel videoEditViewModel) throws JSONException {
        boolean z;
        Intrinsics.checkNotNullParameter(videoEditViewModel, "videoEditViewModel");
        C738400Sr5 c738400Sr5 = new C738400Sr5();
        String editEffectList = videoEditViewModel.getEditEffectList();
        Intrinsics.checkNotNullExpressionValue(editEffectList, "getEditEffectList(...)");
        boolean z2 = true;
        if (editEffectList.length() != 0 && !TextUtils.isEmpty(videoEditViewModel.getStickers())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(editEffectList);
            sb.append(',');
            sb.append(videoEditViewModel.getStickers());
            editEffectList = StringBuilderCache.release(sb);
        }
        if (editEffectList.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z && (editEffectList = videoEditViewModel.getStickers()) == null) {
            editEffectList = "";
        }
        c738400Sr5.LIZIZ = editEffectList;
        c738400Sr5.LIZ = videoEditViewModel.musicId;
        c738400Sr5.LIZJ = "";
        String uploadPath = videoEditViewModel.getEditMusicModel().getUploadPath();
        if (TextUtils.isEmpty(uploadPath)) {
            uploadPath = (String) ((LinkedHashMap) LIZ).get(videoEditViewModel.getEditContextModel().getCreationId());
        }
        c738400Sr5.LIZLLL = uploadPath;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("mShootWay", videoEditViewModel.getEditReportModel().getShootWay());
        jSONObject.put("mIsFromDraft", videoEditViewModel.fromDraft());
        jSONObject.put("method", "getFromVideoEditModel");
        c738400Sr5.LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        String creationId = videoEditViewModel.getEditContextModel().getCreationId();
        String str = videoEditViewModel.mBachUploadPath;
        if (str == null) {
            str = "";
        }
        c738400Sr5.LJI = LIZ(creationId, "", str);
        String str2 = c738400Sr5.LIZLLL;
        if (str2 != null && str2.length() != 0) {
            z2 = false;
        }
        Task.call(new CallableC399301a8(z2), MobClickHelper.getExecutorService());
        return c738400Sr5;
    }

    public static C738400Sr5 LIZIZ(IEditDataDelegate editData) throws JSONException {
        String strPf;
        boolean z;
        String strLIZ;
        String strLJIIJJI;
        String strLJIIJJI2;
        String strLJIIJJI3;
        Intrinsics.checkNotNullParameter(editData, "editData");
        C738400Sr5 c738400Sr5 = new C738400Sr5();
        StringBuilder sb = new StringBuilder();
        InterfaceC733940Sjt interfaceC733940SjtLJLJLLL = editData.LJLJLLL();
        String str = "";
        if (interfaceC733940SjtLJLJLLL == null || (strPf = interfaceC733940SjtLJLJLLL.pf()) == null) {
            strPf = "";
        }
        sb.append(strPf);
        boolean z2 = true;
        if (sb.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        String uploadPath = null;
        if (!z) {
            InterfaceC733940Sjt interfaceC733940SjtLJLJLLL2 = editData.LJLJLLL();
            if (interfaceC733940SjtLJLJLLL2 != null) {
                strLJIIJJI2 = interfaceC733940SjtLJLJLLL2.LJIIJJI();
            } else {
                strLJIIJJI2 = null;
            }
            if (!TextUtils.isEmpty(strLJIIJJI2)) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                InterfaceC733940Sjt interfaceC733940SjtLJLJLLL3 = editData.LJLJLLL();
                if (interfaceC733940SjtLJLJLLL3 == null || (strLJIIJJI3 = interfaceC733940SjtLJLJLLL3.LJIIJJI()) == null) {
                    strLJIIJJI3 = "";
                }
                sb.append(strLJIIJJI3);
            }
        }
        if (sb.length() == 0) {
            InterfaceC733940Sjt interfaceC733940SjtLJLJLLL4 = editData.LJLJLLL();
            if (interfaceC733940SjtLJLJLLL4 == null || (strLJIIJJI = interfaceC733940SjtLJLJLLL4.LJIIJJI()) == null) {
                strLJIIJJI = "";
            }
            sb.append(strLJIIJJI);
        }
        c738400Sr5.LIZIZ = sb.toString();
        c738400Sr5.LIZ = editData.LJZL().getMusicId();
        c738400Sr5.LIZJ = "";
        EditMusicModel editMusicModelLJJIFFI = editData.LJZL().LJJIFFI();
        if (editMusicModelLJJIFFI != null) {
            uploadPath = editMusicModelLJJIFFI.getUploadPath();
        }
        if (TextUtils.isEmpty(uploadPath)) {
            uploadPath = (String) ((LinkedHashMap) LIZ).get(editData.getShortVideoContext().getEditContextModel().getCreationId());
        }
        c738400Sr5.LIZLLL = uploadPath;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("mShootWay", editData.getShortVideoContext().getEditReportModel().getShootWay());
        jSONObject.put("mIsFromDraft", editData.LJLLILLLL().LJIJ());
        jSONObject.put("method", "getFromEditDataDelegate");
        c738400Sr5.LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        String creationId = editData.getShortVideoContext().getEditContextModel().getCreationId();
        InterfaceC738410Sr6 interfaceC738410Sr6LJLLI = editData.LJLLI();
        if (interfaceC738410Sr6LJLLI == null || (strLIZ = interfaceC738410Sr6LJLLI.LIZ()) == null) {
            strLIZ = "";
        }
        c738400Sr5.LJI = LIZ(creationId, "", strLIZ);
        String str2 = c738400Sr5.LIZLLL;
        if (str2 != null && str2.length() != 0) {
            z2 = false;
        }
        Task.call(new CallableC399301a8(z2), MobClickHelper.getExecutorService());
        String strLJFF = LJFF();
        if (strLJFF != null) {
            str = strLJFF;
        }
        c738400Sr5.LJII = str;
        return c738400Sr5;
    }

    public static String LIZ(String str, String str2, String str3) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (str == null) {
            str = "";
        }
        jSONObject.put("creation_id", str);
        if (str2 == null) {
            str2 = "";
        }
        jSONObject.put(MiPushMessage.KEY_TITLE, str2);
        if (str3 != null && str3.length() > 0) {
            jSONObject.put("embedding_uri", str3);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }
}
