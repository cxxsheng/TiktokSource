package X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.util.DisplayMetrics;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.creationkit.domainservice.extractor.FeatureExtractorConfig;
import com.bytedance.creationkit.domainservice.extractor.ILAAfterEffectExtractorConfig;
import com.bytedance.creationkit.domainservice.extractor.ILAC1500ExtractorConfig;
import com.bytedance.creationkit.domainservice.extractor.ILAC3300ExtExtractorConfig;
import com.bytedance.creationkit.domainservice.extractor.ILAC3300ExtractorConfig;
import com.bytedance.creationkit.domainservice.extractor.ILAClip12830MExtractorConfig;
import com.bytedance.creationkit.domainservice.extractor.ILAClip128ExtractorConfig;
import com.bytedance.creationkit.domainservice.extractor.ILAFaceExtractorConfig;
import com.bytedance.creationkit.domainservice.extractor.ILAVidaAESExtractorConfig;
import com.bytedance.creationkit.domainservice.extractor.VEExtractorConfig;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.shortvideo.editmodel.MvMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.config.MixMaterialEditOneClickFilmC300Feature;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.config.MixMaterialEditOneClickFilmC300FeatureForce;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.config.MixMaterialEditOneClickFilmClip128Feature;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.config.MixMaterialEditOneClickFilmClip128FeatureForce;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.config.MixMaterialEditOneClickFilmDataCount;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.config.MixMaterialEditOneClickFilmPanelName;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.config.MixMaterialEditOneClickFilmVeFeature;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.config.MixMaterialEditOneClickFilmVeFrameCount;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.config.MixMaterialEditOneClickFilmVeFrameRatio;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ynz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1875840ynz {
    public static final void LIZ(Map<String, Object> map, CreationData creationData, SlideGenericTemplateModel slideGenericTemplateModel) {
        MvMobModel mvMobModel;
        if (!creationData.fromDraft() && slideGenericTemplateModel != null && (mvMobModel = slideGenericTemplateModel.getMvMobModel()) != null) {
            List<String> fromSoftMvIds = mvMobModel.getFromSoftMvIds();
            if (fromSoftMvIds != null && !fromSoftMvIds.isEmpty()) {
                map.put("template_ids", fromSoftMvIds);
            }
            C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("try insert templates,fromSoftMvId:");
            sb.append(mvMobModel.getFromSoftMvIds());
            sb.append(",fromSoftMvSource:");
            sb.append(mvMobModel.getFromSoftMvSource());
            sb.append(",scene:edit_ai_upload");
            ToolsLogUtil.d(c1098190eZi, StringBuilderCache.release(sb));
        }
    }

    public static final C1875260yn3 LIZIZ(Context context, CreationData creationData, SlideGenericTemplateModel slideGenericTemplateModel, Function1<? super Map<String, Object>, Unit> paramsIntercept, boolean z) {
        String str;
        String str2;
        DisplayMetrics displayMetrics;
        int i;
        int i2;
        int i3;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(paramsIntercept, "paramsIntercept");
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        arrayList.add(MixMaterialEditOneClickFilmPanelName.LIZ());
        linkedHashMap.put(MixMaterialEditOneClickFilmPanelName.LIZ(), 0);
        linkedHashMap2.put(MixMaterialEditOneClickFilmPanelName.LIZ(), Integer.valueOf(((Number) MixMaterialEditOneClickFilmDataCount.LIZ.getValue()).intValue()));
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        boolean zLIZ = MixMaterialEditOneClickFilmVeFeature.LIZ();
        linkedHashMap4.put("recommend_feature_with_tag", String.valueOf(zLIZ ? 1 : 0));
        linkedHashMap3.put("recommend_feature_with_tag", Integer.valueOf(zLIZ ? 1 : 0));
        if (C0TRM.LJIJI()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap3.put("need_personal_recommend", str);
        String networkAccessType = NetworkUtils.getNetworkAccessType(context);
        if (!StringUtils.isEmpty(networkAccessType)) {
            linkedHashMap3.put("ac", networkAccessType);
        }
        C2268221DjV.LIZ().getApplicationService().getClass();
        linkedHashMap3.put("app_name", AppContextManager.INSTANCE.getAppName());
        linkedHashMap3.put("app_type", LiveAudienceAvatarConfig.DEFAULT);
        if (z) {
            linkedHashMap3.put("shield_template", GsonUtil.toJson(CollectionsKt__CollectionsJVMKt.listOf("aigc")));
        }
        if (TiktokSkinHelper.isNightMode()) {
            str2 = "dark";
        } else {
            str2 = "light";
        }
        linkedHashMap3.put("app_theme", str2);
        linkedHashMap3.put("device_brand", Build.BRAND);
        Resources resources = context.getResources();
        if (resources != null) {
            displayMetrics = resources.getDisplayMetrics();
        } else {
            displayMetrics = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        if (displayMetrics != null) {
            i = displayMetrics.widthPixels;
        } else {
            i = 0;
        }
        sb.append(i);
        sb.append('*');
        if (displayMetrics != null) {
            i2 = displayMetrics.heightPixels;
        } else {
            i2 = 0;
        }
        sb.append(i2);
        linkedHashMap3.put("resolution", StringBuilderCache.release(sb));
        if (displayMetrics != null) {
            i3 = displayMetrics.densityDpi;
        } else {
            i3 = 0;
        }
        linkedHashMap3.put("dpi", Integer.valueOf(i3));
        linkedHashMap3.put("is_android_pad", Integer.valueOf(PadCommonServiceImpl.LIZJ().isPad() ? 1 : 0));
        LIZ(linkedHashMap3, creationData, slideGenericTemplateModel);
        C1875850yo0.LIZ(linkedHashMap3, creationData);
        paramsIntercept.invoke(linkedHashMap3);
        boolean zLIZ2 = MixMaterialEditOneClickFilmVeFeature.LIZ();
        int iIntValue = ((Number) MixMaterialEditOneClickFilmVeFrameCount.LIZ.getValue()).intValue();
        Lazy lazy = MixMaterialEditOneClickFilmVeFrameRatio.LIZIZ;
        VEExtractorConfig vEExtractorConfig = new VEExtractorConfig(zLIZ2, iIntValue, TuplesKt.to(Integer.valueOf(((C787050UnM) lazy.getValue()).LIZJ()), Integer.valueOf(((C787050UnM) lazy.getValue()).LIZ())), false, false, false);
        Lazy lazy2 = MixMaterialEditOneClickFilmClip128Feature.LIZ;
        if (C0TRM.LJIJI() && ((Boolean) MixMaterialEditOneClickFilmClip128Feature.LIZ.getValue()).booleanValue()) {
            z2 = true;
        } else {
            z2 = false;
        }
        ILAClip128ExtractorConfig iLAClip128ExtractorConfig = new ILAClip128ExtractorConfig(z2, ((Boolean) MixMaterialEditOneClickFilmClip128FeatureForce.LIZ.getValue()).booleanValue());
        Lazy lazy3 = MixMaterialEditOneClickFilmC300Feature.LIZ;
        if (C0TRM.LJIJI() && ((Boolean) MixMaterialEditOneClickFilmC300Feature.LIZ.getValue()).booleanValue()) {
            z3 = true;
        } else {
            z3 = false;
        }
        FeatureExtractorConfig featureExtractorConfig = new FeatureExtractorConfig(vEExtractorConfig, iLAClip128ExtractorConfig, new ILAC3300ExtractorConfig(z3, ((Boolean) MixMaterialEditOneClickFilmC300FeatureForce.LIZ.getValue()).booleanValue()), new ILAClip12830MExtractorConfig(false, true), MapsKt__MapsKt.mutableMapOf(TuplesKt.to(Scene.SCENE_SERVICE, "multi_with_video_filming")), true, new ILAFaceExtractorConfig(false, true), new ILAVidaAESExtractorConfig(false, true), new ILAAfterEffectExtractorConfig(false, true), new ILAC3300ExtExtractorConfig(false, true), new ILAC1500ExtractorConfig(false, true));
        String json = GsonUtil.toJson(arrayList);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        String json2 = GsonUtil.toJson(linkedHashMap);
        Intrinsics.checkNotNullExpressionValue(json2, "toJson(...)");
        String json3 = GsonUtil.toJson(linkedHashMap2);
        Intrinsics.checkNotNullExpressionValue(json3, "toJson(...)");
        return new C1875260yn3(featureExtractorConfig, new C1875270yn4(json, json2, json3, null, linkedHashMap4, linkedHashMap3));
    }
}
