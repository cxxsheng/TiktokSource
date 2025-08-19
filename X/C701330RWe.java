package X;

import android.content.Intent;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.challenge.IChallengeCenter;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.inspire.model.InspirationMaterialType;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.property.EffectBindFlashMobShootWay;
import com.ss.android.ugc.aweme.property.EnableLivePhoto;
import com.ss.android.ugc.aweme.property.MusicDetailRecordMaxDurationShootWay;
import com.ss.android.ugc.aweme.property.ToolAddScTextRootScene;
import com.ss.android.ugc.aweme.rv.ICategory;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.ComposerPassData;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.PassDataType;
import com.ss.android.ugc.aweme.services.composer.feature.EnableMode;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.FeatureCameraTabMode;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraEncodeSetting;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraFlash;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraRatio;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCameraTab;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.OutputResolution;
import com.ss.android.ugc.aweme.services.composer.flow.result.InfiniIMShareModel;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoSegments;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationModel;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.aweme.shortvideo.record.Ratio;
import com.ss.android.ugc.aweme.shortvideo.tc21.RedPacketInfo;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.tools.extension.SupportedBusiness;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.camera.Feature;
import com.ss.ugc.aweme.creative.RecordInspireModel;
import com.ss.ugc.aweme.creative.RecordSegmentStickerModel;
import com.ss.ugc.aweme.creative.RecordStickerModel;
import com.ss.ugc.aweme.live.LiveModel;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0RWe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C701330RWe {
    public static final boolean LJJIJ(String str) {
        return Intrinsics.areEqual("im_album", str);
    }

    public static final String LJII(String str) {
        if (Intrinsics.areEqual(str, "feed_chorus_video")) {
            return "feed_chorus_video";
        }
        return "chorus_tab";
    }

    public static final boolean LJJJ(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        if (5 == shortVideoContext.x2) {
            return true;
        }
        return false;
    }

    public static final boolean LJJJIL(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        if (26 == shortVideoContext.x2) {
            return true;
        }
        return false;
    }

    public static final String LJJJLIIL(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        return shortVideoContext.getEditReportModel().getShootWay();
    }

    public static final boolean LJFF(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        String shootWay = shortVideoContext.getEditReportModel().getShootWay();
        ArrayList<String> arrayList = EffectBindFlashMobShootWay.LIZ;
        return CollectionsKt___CollectionsKt.contains((ArrayList) EffectBindFlashMobShootWay.LIZIZ.getValue(), shootWay);
    }

    public static final boolean LJIILL(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        ShortVideoSegments shortVideoSegmentsLIZLLL = shortVideoContext.LIZLLL();
        Intrinsics.checkNotNullExpressionValue(shortVideoSegmentsLIZLLL, "getAllShootingSegments(...)");
        return LJIILLIIL(shortVideoSegmentsLIZLLL);
    }

    public static final boolean LJIIZILJ(ShortVideoContext shortVideoContext) {
        List<FeatureCameraTabMode> modeList;
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        FeatureCameraTab featureCameraTabLJIIJ = LJIIJ(shortVideoContext);
        if (featureCameraTabLJIIJ == null || (modeList = featureCameraTabLJIIJ.getModeList()) == null || !(!modeList.isEmpty())) {
            return false;
        }
        return true;
    }

    public static final boolean LJIJJ(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        return Intrinsics.areEqual(shortVideoContext.getEditReportModel().getShootWay(), "shoot_pic_cmt");
    }

    public static final boolean LJIL(ShortVideoContext shortVideoContext) {
        Creation creation;
        DataConfig dataConfig;
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        if (!ToolAddScTextRootScene.LIZ() || (creation = shortVideoContext.U6) == null || (dataConfig = creation.getDataConfig()) == null || dataConfig.getTextConfig() == null) {
            return false;
        }
        return true;
    }

    public static final boolean LJJII(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        if (shortVideoContext.u1 && shortVideoContext.b.z == 1) {
            return true;
        }
        return false;
    }

    public static final boolean LJJIIJZLJL(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        return Intrinsics.areEqual("notification_notice", shortVideoContext.getEditReportModel().getShootWay());
    }

    public static final boolean LJJIIZ(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        if (shortVideoContext.u1 && shortVideoContext.b.z == 0) {
            return true;
        }
        return false;
    }

    public static final boolean LJJIJIIJI(ShortVideoContext shortVideoContext) {
        String shootWay;
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        EditReportModel editReportModel = shortVideoContext.getEditReportModel();
        if (editReportModel != null && (shootWay = editReportModel.getShootWay()) != null) {
            return Intrinsics.areEqual("im_ecommerce_story", shootWay);
        }
        return false;
    }

    public static final boolean LJJIJIIJIL(String str) {
        if (!Intrinsics.areEqual("facial_features_challenge", str) && !Intrinsics.areEqual("facial_features_challenge_my_question_bank", str)) {
            return false;
        }
        return true;
    }

    public static final boolean LJJIJIL(String str) {
        if (!Intrinsics.areEqual("group_ensemble", str) && !Intrinsics.areEqual("chat_group_photo", str)) {
            return false;
        }
        return true;
    }

    public static final boolean LJJJJ(ShortVideoContext shortVideoContext) {
        if (shortVideoContext != null) {
            if (shortVideoContext.x2 == 2 || shortVideoContext.x2 == 26 || shortVideoContext.x2 == 27) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LJJJJI(ShortVideoContext shortVideoContext) {
        String shootWay;
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        EditReportModel editReportModel = shortVideoContext.getEditReportModel();
        if (editReportModel != null && (shootWay = editReportModel.getShootWay()) != null) {
            return LJJJJIZL(shootWay);
        }
        return false;
    }

    public static final boolean LJJJJIZL(String str) {
        if (!Intrinsics.areEqual(str, "comment_page") && !Intrinsics.areEqual(str, "comment_rate")) {
            return false;
        }
        return true;
    }

    public static final boolean LJJJJJL(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        int i = shortVideoContext.x2;
        if (8 != i && 10 != i && 11 != i && 14 != i) {
            return false;
        }
        return true;
    }

    public static final boolean LJJJJL(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        if (LJJLIIIJJI(shortVideoContext) || shortVideoContext.getMusicPath() == null || !shortVideoContext.isMuted()) {
            return false;
        }
        return true;
    }

    public static final void LIZ(ShortVideoContext shortVideoContext) {
        AVExternalServiceImpl.LIZ().publishService().anchorMonitoringMob(shortVideoContext.F, shortVideoContext.getEditReportModel().getEnterFrom(), shortVideoContext.getEditReportModel().getShootWay(), shortVideoContext.L0, shortVideoContext.k4, shortVideoContext.P, shortVideoContext.getEditReportModel().getNonCommerceAnchor(), "start_record");
    }

    public static final String LJ(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        String str = shortVideoContext.F;
        String str2 = C1FEY.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C2268221DjV.LIZ().LJJIJL().LIZIZ(str, DraftResourceType.INFINI_RECORD));
        sb.append(C542850LAq.LJII(".mp4"));
        String strRelease = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullExpressionValue(strRelease, "getInfiniRecordingMp4File(...)");
        return strRelease;
    }

    public static final Integer LJIIIIZZ(Creation creation) {
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        FeatureCameraEncodeSetting encodeSetting;
        OutputResolution configResolution;
        if (creation != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null && (encodeSetting = feature.getEncodeSetting()) != null && (configResolution = encodeSetting.getConfigResolution()) != null) {
            return Integer.valueOf(configResolution.getValue());
        }
        return null;
    }

    public static final Float LJIIIZ(ShortVideoContext shortVideoContext) {
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        FeatureCameraEncodeSetting encodeSetting;
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        Creation creation = shortVideoContext.U6;
        if (creation != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null && (encodeSetting = feature.getEncodeSetting()) != null) {
            return encodeSetting.getConfigRecordBitrate();
        }
        return null;
    }

    public static final FeatureCameraTab LJIIJ(ShortVideoContext shortVideoContext) {
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        Creation creation = shortVideoContext.U6;
        if (creation != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null) {
            return feature.getTab();
        }
        return null;
    }

    public static final InfiniIMShareModel LJIIJJI(ShortVideoContext shortVideoContext) {
        BizData bizData;
        ComposerPassData composerPassData;
        BizDataCompat bizDataCompat;
        Map<PassDataType, ComposerPassData> composerPassData2;
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        Creation creation = shortVideoContext.U6;
        if (creation != null) {
            bizData = creation.getBizData();
        } else {
            bizData = null;
        }
        if ((bizData instanceof BizDataCompat) && (bizDataCompat = (BizDataCompat) bizData) != null && (composerPassData2 = bizDataCompat.getComposerPassData()) != null) {
            composerPassData = composerPassData2.get(PassDataType.IM_SHARE);
        } else {
            composerPassData = null;
        }
        if (!(composerPassData instanceof InfiniIMShareModel)) {
            return null;
        }
        return (InfiniIMShareModel) composerPassData;
    }

    public static final String LJIIL(ShortVideoContext shortVideoContext) {
        List<RecordSegmentStickerModel> segmentStickerModels;
        RecordSegmentStickerModel recordSegmentStickerModel;
        String stickerId;
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        RecordStickerModel recordStickerModelLJIJJLI = shortVideoContext.LJIJJLI();
        if (recordStickerModelLJIJJLI == null || (segmentStickerModels = recordStickerModelLJIJJLI.getSegmentStickerModels()) == null || (recordSegmentStickerModel = (RecordSegmentStickerModel) CollectionsKt___CollectionsKt.last((List) segmentStickerModels)) == null || (stickerId = recordSegmentStickerModel.getStickerId()) == null) {
            return "";
        }
        return stickerId;
    }

    public static final int LJIILIIL(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        int i = shortVideoContext.x2;
        if (i != 10) {
            if (i != 11) {
                if (i != 14) {
                    return (int) (shortVideoContext.X6 / 1000);
                }
                return 180;
            }
            return 60;
        }
        return 15;
    }

    public static final boolean LJIILJJIL(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        try {
            List<InteractStickerStruct> listLJIIJJI = C0TMS.LJIIJJI((MainBusinessContext) GsonUtil.fromJson(shortVideoContext.V3.a, MainBusinessContext.class), 27, InteractTrackPage.TRACK_PAGE_EDIT);
            if (listLJIIJJI != null) {
                if (!listLJIIJJI.isEmpty()) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.sho25", "hamusti", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return false;
        }
    }

    public static final boolean LJIILLIIL(ArrayList<TimeSpeedModelExtension> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
            Iterator<TimeSpeedModelExtension> it = arrayList.iterator();
            while (it.hasNext()) {
                String str = it.next().recordMp4Path;
                if (str != null && str.length() != 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LJIJI(ShortVideoContext shortVideoContext) {
        CameraComposer camera;
        Feature feature;
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        Creation creation = shortVideoContext.U6;
        if (creation != null && (camera = creation.getCamera()) != null && (feature = camera.getFeature()) != null) {
            return Intrinsics.areEqual(feature.getAlbumUiVisible(), Boolean.FALSE);
        }
        return false;
    }

    public static final boolean LJJ(ShortVideoContext shortVideoContext) {
        Creation creation;
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        FeatureCameraFlash flash;
        if (shortVideoContext == null || (creation = shortVideoContext.U6) == null || (featureConfig = creation.getFeatureConfig()) == null || (pageCamera = featureConfig.getPageCamera()) == null || (feature = pageCamera.getFeature()) == null || (flash = feature.getFlash()) == null) {
            return false;
        }
        return Intrinsics.areEqual(flash.getTorchMode(), Boolean.TRUE);
    }

    public static final boolean LJJIIZI(ShortVideoContext shortVideoContext) {
        String shootWay;
        RecordPresetResource recordPresetResource;
        EditReportModel editReportModel;
        if (shortVideoContext != null && (editReportModel = shortVideoContext.getEditReportModel()) != null) {
            shootWay = editReportModel.getShootWay();
        } else {
            shootWay = null;
        }
        if (!TextUtils.equals("direct_shoot", shootWay) || (shortVideoContext != null && (recordPresetResource = shortVideoContext.L1) != null && !recordPresetResource.isEmpty())) {
            return false;
        }
        return true;
    }

    public static final boolean LJJIJL(ShortVideoContext shortVideoContext) {
        BizDataCompat bizDataCompat;
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        if (!LJJIJLIJ(shortVideoContext.getEditReportModel().getShootWay())) {
            return false;
        }
        Creation creation = shortVideoContext.U6;
        BizData bizData = null;
        if (creation != null) {
            bizData = creation.getBizData();
        }
        if ((bizData instanceof BizDataCompat) && (bizDataCompat = (BizDataCompat) bizData) != null && Intrinsics.areEqual(bizDataCompat.isImageTemplateSticker(), Boolean.TRUE)) {
            return false;
        }
        return true;
    }

    public static final boolean LJJJI(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        if (EnableLivePhoto.LIZ(shortVideoContext.X4, shortVideoContext.getEditReportModel().getShootWay()) && shortVideoContext.LJIIJJI().isOpen()) {
            return true;
        }
        return false;
    }

    public static final boolean LJJJJJ(ShortVideoContext shortVideoContext) {
        String shootWay;
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        EditReportModel editReportModel = shortVideoContext.getEditReportModel();
        if (editReportModel != null) {
            shootWay = editReportModel.getShootWay();
        } else {
            shootWay = null;
        }
        if (Intrinsics.areEqual(shootWay, "diary_lite") || Intrinsics.areEqual(shootWay, "diary_lite_midweek") || Intrinsics.areEqual(shootWay, "diary_lite_poi") || (shootWay != null && StringsKt__StringsJVMKt.startsWith$default(shootWay, "diary_lite_", false, 2, null))) {
            return true;
        }
        return false;
    }

    public static final boolean LJJJLL(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        if (!shortVideoContext.LJLLLL() && !shortVideoContext.b.k && !shortVideoContext.LJJIIJ() && !LJJJJI(shortVideoContext) && !LJJIJIIJI(shortVideoContext) && !shortVideoContext.LJJIZ() && AvOutsideServiceImpl.LIZ().abTestService().abAICreationEnable()) {
            return true;
        }
        return false;
    }

    public static final boolean LJJLI(ShortVideoContext shortVideoContext) {
        if (shortVideoContext != null) {
            if ((shortVideoContext.x2 == 2 || shortVideoContext.x2 == 26 || shortVideoContext.x2 == 27) && !LJJJJIZL(shortVideoContext.getEditReportModel().getShootWay()) && C0RE4.LJIJI(shortVideoContext, true)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LJJLIIIJILLIZJL(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        RecordStickerModel recordStickerModelLJIJJLI = shortVideoContext.LJIJJLI();
        if (recordStickerModelLJIJJLI.getSegmentStickerModels().size() <= 0) {
            return false;
        }
        return Intrinsics.areEqual(((RecordSegmentStickerModel) CollectionsKt___CollectionsKt.last((List) recordStickerModelLJIJJLI.getSegmentStickerModels())).getStickerType(), "aigc_multi_slot_prop");
    }

    public static final boolean LJJLIIIJJI(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        ShortVideoSegments shortVideoSegments = shortVideoContext.b.g;
        Intrinsics.checkNotNullExpressionValue(shortVideoSegments, "getDurings(...)");
        if (!(shortVideoSegments instanceof Collection) || !shortVideoSegments.isEmpty()) {
            Iterator<TimeSpeedModelExtension> it = shortVideoSegments.iterator();
            while (it.hasNext()) {
                if (it.next().isAudioGraphOutput()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final void LJIJ(ShortVideoContext shortVideoContext) {
        if (shortVideoContext == null || shortVideoContext.u1) {
            return;
        }
        Triple<Integer, Integer, Pair<List<User>, List<User>>> tripleLoadPrivacySettingFromKeva = ((IExternalService) AsyncService.Companion.from(IExternalService.class).ensureReady()).publishService().loadPrivacySettingFromKeva();
        shortVideoContext.b1 = tripleLoadPrivacySettingFromKeva.getThird().getFirst();
        shortVideoContext.g1 = tripleLoadPrivacySettingFromKeva.getThird().getSecond();
        Integer first = tripleLoadPrivacySettingFromKeva.getFirst();
        Intrinsics.checkNotNullExpressionValue(first, "<get-first>(...)");
        shortVideoContext.p1 = first.intValue();
        Integer second = tripleLoadPrivacySettingFromKeva.getSecond();
        Intrinsics.checkNotNullExpressionValue(second, "<get-second>(...)");
        shortVideoContext.V0 = second.intValue();
    }

    public static final boolean LJIJJLI(ShortVideoContext shortVideoContext) {
        String str;
        Object objFirstOrNull;
        List<String> urlList;
        UrlModel urlModel;
        List<String> urlList2;
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        if (shortVideoContext.p != null && shortVideoContext.q != null) {
            AVMusic aVMusic = C701690RXo.LJ().LIZ;
            Object objFirstOrNull2 = null;
            if (aVMusic != null) {
                str = aVMusic.mid;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, shortVideoContext.q.getMid())) {
                AVMusic aVMusic2 = C701690RXo.LJ().LIZ;
                if (aVMusic2 != null && (urlModel = aVMusic2.playUrl) != null && (urlList2 = urlModel.getUrlList()) != null) {
                    objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) urlList2);
                } else {
                    objFirstOrNull = null;
                }
                UrlModel playUrl = shortVideoContext.q.getPlayUrl();
                if (playUrl != null && (urlList = playUrl.getUrlList()) != null) {
                    objFirstOrNull2 = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) urlList);
                }
                if (Intrinsics.areEqual(objFirstOrNull, objFirstOrNull2)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static final boolean LJJIFFI(ShortVideoContext shortVideoContext) {
        AVMusic aVMusic;
        AVChallenge aVChallenge;
        ArrayList<AVChallenge> nonRedundantChallenges;
        AVChallenge aVChallenge2;
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        if (C701690RXo.LJ().LIZLLL != null || (((aVMusic = C701690RXo.LJ().LIZ) != null && (aVChallenge2 = aVMusic.challenge) != null && aVChallenge2.isCommerce) || ((aVChallenge = C701580RXd.LIZ) != null && aVChallenge.isCommerce))) {
            return true;
        }
        ChallengeCenter challengeCenter = shortVideoContext.P0;
        if (challengeCenter != null && (nonRedundantChallenges = challengeCenter.getNonRedundantChallenges()) != null && !nonRedundantChallenges.isEmpty()) {
            Iterator<AVChallenge> it = nonRedundantChallenges.iterator();
            while (it.hasNext()) {
                if (it.next().isCommerce) {
                    return true;
                }
            }
        }
        if (!C2268221DjV.LIZ().getCommerceService().checkNoCommerceData(shortVideoContext.L0)) {
            return true;
        }
        return false;
    }

    public static final boolean LJJIJLIJ(String str) {
        if (!Intrinsics.areEqual("im_story", str) && !Intrinsics.areEqual("cell", str) && !Intrinsics.areEqual("cell_shortcut", str) && !Intrinsics.areEqual("birthday_card", str) && !Intrinsics.areEqual("im_shoot", str) && !Intrinsics.areEqual("sticker_shoot", str) && !Intrinsics.areEqual("detail_page_sticker_shoot", str) && !Intrinsics.areEqual("im_album", str) && !Intrinsics.areEqual("im_ecommerce_story", str) && !Intrinsics.areEqual("im_mango", str)) {
            return false;
        }
        return true;
    }

    public static final boolean LJJJJLI(Effect effect) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(effect, "<this>");
        try {
            objCreateFailure = Boolean.valueOf(((JsonObject) GsonUtil.getGson().fromJson(C699860RQn.LJIIIIZZ(effect, "tool_music"), JsonObject.class)).get("keep_effect_audio_when_replacing_music").getAsBoolean());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.sho25", "keeefauwhrep17mu", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = bool;
        }
        return ((Boolean) objCreateFailure).booleanValue();
    }

    public static final boolean LJJJLZIJ(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        if (!shortVideoContext.LJLLLL() && !shortVideoContext.b.k && !LJJIJL(shortVideoContext) && !shortVideoContext.LJJIIJ() && !LJJJJI(shortVideoContext) && !LJJIJIIJI(shortVideoContext) && !shortVideoContext.LJJIZ() && IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).imageTemplateService("share_context").enableImageTemplateAnchorInAllPlace()) {
            return true;
        }
        return false;
    }

    public static final boolean LJJJZ(ShortVideoContext shortVideoContext) {
        EnableMode enable;
        Creation creation;
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        FeatureCameraRatio ratio;
        Creation creation2;
        FeatureConfig featureConfig2;
        PageCamera pageCamera2;
        FeatureCamera feature2;
        FeatureCameraRatio ratio2;
        if (shortVideoContext != null && (creation2 = shortVideoContext.U6) != null && (featureConfig2 = creation2.getFeatureConfig()) != null && (pageCamera2 = featureConfig2.getPageCamera()) != null && (feature2 = pageCamera2.getFeature()) != null && (ratio2 = feature2.getRatio()) != null) {
            enable = ratio2.getEnable();
        } else {
            enable = null;
        }
        if (enable == EnableMode.ENABLEMOEE_FORCE_CLOSE || shortVideoContext == null || (creation = shortVideoContext.U6) == null || (featureConfig = creation.getFeatureConfig()) == null || (pageCamera = featureConfig.getPageCamera()) == null || (feature = pageCamera.getFeature()) == null || (ratio = feature.getRatio()) == null || !Intrinsics.areEqual(ratio.getSupport1to1(), Boolean.TRUE)) {
            return false;
        }
        return true;
    }

    public static final boolean LJJL(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        if (Intrinsics.areEqual("challenge", shortVideoContext.getEditReportModel().getShootWay()) || Intrinsics.areEqual("task_platform", shortVideoContext.getEditReportModel().getShootWay())) {
            return false;
        }
        Intrinsics.checkNotNullExpressionValue(shortVideoContext.LJIJI(), "getRecordChallenges(...)");
        if ((!r1.isEmpty()) || C701580RXd.LIZ != null || LJJIFFI(shortVideoContext) || shortVideoContext.n4 || shortVideoContext.LJLLLL() || shortVideoContext.LJJIIJ() || shortVideoContext.LJJIZ() || shortVideoContext.u1 || shortVideoContext.LJJIJIL() || C2268221DjV.LIZ().LJLIIIL().LJFF(shortVideoContext)) {
            return false;
        }
        return true;
    }

    public static final Ratio LJJLIIIIJ(ShortVideoContext shortVideoContext) {
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        FeatureCameraRatio ratio;
        Integer initialRatio;
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        Creation creation = shortVideoContext.U6;
        if (creation == null || (featureConfig = creation.getFeatureConfig()) == null || (pageCamera = featureConfig.getPageCamera()) == null || (feature = pageCamera.getFeature()) == null || (ratio = feature.getRatio()) == null || (initialRatio = ratio.getInitialRatio()) == null) {
            return null;
        }
        int iIntValue = initialRatio.intValue();
        if (iIntValue == com.ss.android.ugc.aweme.services.composer.feature.camera.features.Ratio.RATIO_1_TO_1.getKey()) {
            return Ratio.RATIO_1_TO_1;
        }
        if (iIntValue == com.ss.android.ugc.aweme.services.composer.feature.camera.features.Ratio.RATIO_3_TO_4.getKey()) {
            return Ratio.RATIO_3_TO_4;
        }
        if (iIntValue != com.ss.android.ugc.aweme.services.composer.feature.camera.features.Ratio.RATIO_9_TO_16.getKey()) {
            return null;
        }
        return Ratio.RATIO_9_TO_16;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ba A[PHI: r5
      0x00ba: PHI (r5v2 java.lang.Double) = (r5v0 java.lang.Double), (r5v3 java.lang.Double) binds: [B:15:0x005c, B:32:0x00c2] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.ss.ugc.aweme.creative.AudioAlgorithmModel LIZJ(com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r11) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C701330RWe.LIZJ(com.ss.android.ugc.aweme.shortvideo.ShortVideoContext):com.ss.ugc.aweme.creative.AudioAlgorithmModel");
    }

    public static final AICreationModel LJI(ShortVideoContext shortVideoContext) {
        BizData bizData;
        BizDataCompat bizDataCompat;
        AICreationModel aiCreationModel;
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        Creation creation = shortVideoContext.U6;
        if (creation != null) {
            bizData = creation.getBizData();
        } else {
            bizData = null;
        }
        if (!(bizData instanceof BizDataCompat) || (bizDataCompat = (BizDataCompat) bizData) == null || (aiCreationModel = bizDataCompat.getAiCreationModel()) == null) {
            return null;
        }
        String effectString = aiCreationModel.getEffectString();
        if (effectString != null && effectString.length() != 0) {
            return aiCreationModel.copy(aiCreationModel.isAICreationProp, (Effect) GsonUtil.fromJson(aiCreationModel.getEffectString(), Effect.class), aiCreationModel.effectList, aiCreationModel.keyword, aiCreationModel.effectString, aiCreationModel.aigcCreateWay, aiCreationModel.fromPropId, aiCreationModel.aiCreationEnterFrom, aiCreationModel.presetMusic, aiCreationModel.suiteEffectId, aiCreationModel.aigcMobData, aiCreationModel.aiType, aiCreationModel.rawMediaList, aiCreationModel.coverPath, aiCreationModel.extra, aiCreationModel.aigcFromGroupId, aiCreationModel.fromScenario, aiCreationModel.ugcLoraData, aiCreationModel.aiEntrance, aiCreationModel.loraModel, aiCreationModel.multiPortraitModel, aiCreationModel.aigcRecordParams, aiCreationModel.loraPortraitPic, aiCreationModel.aiCreationQueueInfo, aiCreationModel.newPipelineData, aiCreationModel.aigcInputResource, aiCreationModel.forceDurationMS, aiCreationModel.referenceImageInfoString, aiCreationModel.initInsertTopMusic, aiCreationModel.modelIdList, aiCreationModel.backupEffect, aiCreationModel.aigcGeneratedMode, aiCreationModel.publishModelId, aiCreationModel.publishModelPicPath, aiCreationModel.infiniAvatarList, aiCreationModel.aigcGenerateResourceType, aiCreationModel.retryScene, aiCreationModel.loraRetryContext, aiCreationModel.aigcGenerateLivePhotoList, aiCreationModel.unifyLoadingCover, aiCreationModel.fusionToolsData);
        }
        return aiCreationModel;
    }

    public static final boolean LJJIII(ShortVideoContext shortVideoContext, boolean z) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        return LJJIIJ(shortVideoContext.getEditReportModel().getShootWay(), z);
    }

    public static final void LJJJJZI(Intent intent, ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        intent.putStringArrayListExtra("tts_voice_ids", shortVideoContext.Z6);
        intent.putStringArrayListExtra("tts_voice_ref_ids", shortVideoContext.a7);
        intent.putStringArrayListExtra("vc_voice_ids", shortVideoContext.b7);
        intent.putStringArrayListExtra("vc_voice_ref_ids", shortVideoContext.c7);
    }

    public static final void LIZIZ(Intent intent, ShortVideoContext shortVideoContext) {
        List<String> listSplit$default;
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        Intrinsics.checkNotNullParameter(intent, "intent");
        String stringExtra = intent.getStringExtra("extra_publish_tag_names");
        ChallengeCenter challengeCenter = shortVideoContext.P0;
        if (challengeCenter != null && stringExtra != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) stringExtra, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null) {
            for (String str : listSplit$default) {
                IChallengeCenter.Type type = IChallengeCenter.Type.RECORD;
                IChallengeCenter.Status status = IChallengeCenter.Status.UNKNOWN;
                AVChallenge aVChallenge = new AVChallenge();
                aVChallenge.challengeName = str;
                challengeCenter.offerChallenge(type, status, aVChallenge);
            }
        }
    }

    public static final boolean LJJI(ShortVideoContext shortVideoContext, Effect effect) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        if (effect == null) {
            return false;
        }
        if (!C699860RQn.LJIJJ(effect)) {
            ShortVideoSegments shortVideoSegments = shortVideoContext.b.g;
            Intrinsics.checkNotNullExpressionValue(shortVideoSegments, "getDurings(...)");
            if (!(shortVideoSegments instanceof Collection) || !shortVideoSegments.isEmpty()) {
                Iterator<TimeSpeedModelExtension> it = shortVideoSegments.iterator();
                while (it.hasNext()) {
                    TimeSpeedModelExtension next = it.next();
                    Intrinsics.checkNotNull(next);
                    Intrinsics.checkNotNullParameter(next, "<this>");
                    if (next.getStickerInfo() != null && next.getStickerInfo().isMusicBeatSticker()) {
                        if (C699860RQn.LJIILIIL(effect, "music_beat_allow_cancel_music")) {
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty(effect.getExtra()) || !C699860RQn.LJIILJJIL(effect.getExtra(), "cannot_cancel_music")) {
            }
        } else if (C699860RQn.LJIILIIL(effect, "music_beat_allow_cancel_music")) {
            return !TextUtils.isEmpty(effect.getExtra()) ? false : false;
        }
        return true;
    }

    public static final boolean LJJIIJ(String str, boolean z) {
        boolean z2;
        if (!Intrinsics.areEqual("message_pull_down", str) && !Intrinsics.areEqual("message_icon_click", str) && !Intrinsics.areEqual("click_mask_shoot_button", str) && !Intrinsics.areEqual("click_clear_shoot_button", str) && !Intrinsics.areEqual("click_empty_button", str) && !Intrinsics.areEqual("personal_homepage_tab_button", str) && !Intrinsics.areEqual("online_board", str) && !Intrinsics.areEqual("moments_friends_inner_push", str) && !Intrinsics.areEqual("moments_shoot_inner_push", str) && !Intrinsics.areEqual("notification_notice", str) && !Intrinsics.areEqual("double_click_mask", str)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z) {
            if (!z2 && !Intrinsics.areEqual("widget", str)) {
                return false;
            }
            return true;
        }
        return z2;
    }

    public static final boolean LJJIL(ShortVideoContext shortVideoContext, Effect effect) {
        RecordInspireModel recordInspireModel;
        String materialId;
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        if (effect == null || (recordInspireModel = shortVideoContext.M6) == null || !Intrinsics.areEqual(String.valueOf(InspirationMaterialType.AigcEffect.getType()), recordInspireModel.getMaterialType()) || (materialId = recordInspireModel.getMaterialId()) == null || StringsKt__StringsKt.isBlank(materialId)) {
            return false;
        }
        if (!Intrinsics.areEqual(effect.getOriginal_effect_id(), recordInspireModel.getMaterialId()) && !Intrinsics.areEqual(effect.getEffect_id(), recordInspireModel.getMaterialId())) {
            return false;
        }
        return true;
    }

    public static final boolean LJJIZ(ShortVideoContext shortVideoContext, Effect effect) {
        RecordInspireModel recordInspireModel;
        String materialId;
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        if (effect == null || (recordInspireModel = shortVideoContext.M6) == null || !Intrinsics.areEqual(String.valueOf(InspirationMaterialType.Effect.getType()), recordInspireModel.getMaterialType()) || (materialId = recordInspireModel.getMaterialId()) == null || StringsKt__StringsKt.isBlank(materialId)) {
            return false;
        }
        if (!Intrinsics.areEqual(effect.getOriginal_effect_id(), recordInspireModel.getMaterialId()) && !Intrinsics.areEqual(effect.getEffect_id(), recordInspireModel.getMaterialId())) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v37, types: [T, kotlin.Unit] */
    public static final void LJJJJZ(Intent intent, ShortVideoContext shortVideoContext) {
        String str;
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        C702680RaZ.LJIIIIZZ(intent, shortVideoContext.getEditReportModel());
        intent.putExtra("extra_continue_edit_scene", shortVideoContext.A4);
        intent.putExtra("extra_prop_card_position", shortVideoContext.B4);
        intent.putExtra("activity_video_type", shortVideoContext.X4);
        intent.putExtra("activity_task_token", shortVideoContext.Y4);
        intent.putExtra("conversation_id", shortVideoContext.t5);
        intent.putExtra("to_user_id", shortVideoContext.u5);
        intent.putExtra("creation_id", shortVideoContext.F);
        intent.putExtra("conversation_show_name", shortVideoContext.v5).putExtra("red_packet_open_msg_id", shortVideoContext.w5);
        Parcelable parcelable = shortVideoContext.P;
        Parcelable parcelable2 = null;
        if (!(parcelable instanceof Parcelable)) {
            parcelable = null;
        }
        intent.putExtra("poi_struct_in_tools_line", parcelable);
        int intExtra = intent.getIntExtra("edit_page_button_style", 0);
        if (intExtra != 1 && intExtra != 2) {
            intent.putExtra("edit_page_button_style", shortVideoContext.G);
        }
        intent.putExtra("creation_params_config", shortVideoContext.H);
        String str2 = shortVideoContext.d5;
        if (str2 != null && str2.length() != 0) {
            intent.putExtra("extra_plus_icon_type", shortVideoContext.d5);
        }
        String str3 = shortVideoContext.e5;
        if (str3 != null && str3.length() != 0) {
            intent.putExtra("extra_camera_type", shortVideoContext.e5);
        }
        intent.putExtra("extra_publish_stage", shortVideoContext.z4);
        String str4 = shortVideoContext.m6;
        if (str4 != null && !StringsKt__StringsKt.isBlank(str4)) {
            intent.putExtra("last_group_id", shortVideoContext.m6);
        }
        String str5 = shortVideoContext.n6;
        if (str5 != null && !StringsKt__StringsKt.isBlank(str5)) {
            intent.putExtra("last_gid_id", shortVideoContext.n6);
        }
        String str6 = shortVideoContext.o6;
        if (str6 != null && !StringsKt__StringsKt.isBlank(str6)) {
            intent.putExtra("original_group_id", shortVideoContext.o6);
        }
        int i = shortVideoContext.p6;
        if (i != -1) {
            intent.putExtra("original_gid_distance", i);
        }
        if (shortVideoContext.LJJIJ()) {
            LiveModel liveModel = new LiveModel("live_record", null, "", false, new ArrayList(), null, null, "", "", "", "", null, "", new LinkedHashMap(), "", null, 0, null, null, null, 0, 0, null, null);
            liveModel.setLiveType("live_duet");
            intent.putExtra("live_publish_model", (Parcelable) liveModel);
            intent.putExtra("extra_enter_from_live", true);
        }
        if (shortVideoContext.y6 && (str = shortVideoContext.z6) != null && !StringsKt__StringsKt.isBlank(str)) {
            intent.putExtra("video_remote_vid", shortVideoContext.z6);
            intent.putExtra("video_remote_can_skip_upload", shortVideoContext.y6);
        }
        Parcelable parcelableLJ = shortVideoContext.LJ();
        if (!(parcelableLJ instanceof Parcelable)) {
            parcelableLJ = null;
        }
        intent.putExtra("anchor_monitor_model", parcelableLJ);
        Serializable serializable = shortVideoContext.v4;
        if (!(serializable instanceof Serializable)) {
            serializable = null;
        }
        intent.putExtra("extra_mention_user_model", serializable);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        Parcelable parcelable3 = shortVideoContext.d7;
        if (parcelable3 instanceof Parcelable) {
            parcelable2 = parcelable3;
        }
        intent.putExtra("red_packet_video_info", parcelable2);
        String str7 = shortVideoContext.V3.a;
        if (str7 != null && str7.length() != 0) {
            intent.putExtra(SupportedBusiness.MAIN_BUSINESS.intentKey, shortVideoContext.V3.a);
        }
    }

    public static final long LIZLLL(ShortVideoContext shortVideoContext, long j, boolean z) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("calculateMaxDuration shootMode: ");
        sb.append(shortVideoContext.x2);
        sb.append(", shootWay: ");
        sb.append(shortVideoContext.getEditReportModel().getShootWay());
        sb.append(",applyRecordPresetMusic: ");
        sb.append(shortVideoContext.T1);
        sb.append(", isUserChangeMaxShootingDuration: ");
        sb.append(shortVideoContext.W6);
        sb.append(", isLoopSwitchOn: ");
        sb.append(z);
        C1G59.LJIILIIL(c1339120kqJ, StringBuilderCache.release(sb));
        if (shortVideoContext.x2 == 15 || LJJLI(shortVideoContext)) {
            ArrayList arrayList = (ArrayList) MusicDetailRecordMaxDurationShootWay.LIZIZ.getValue();
            String shootWay = shortVideoContext.getEditReportModel().getShootWay();
            if (shootWay == null) {
                shootWay = "";
            }
            if (arrayList.contains(shootWay) && shortVideoContext.T1 && !shortVideoContext.W6 && !z) {
                return 900000L;
            }
            return j;
        }
        return j;
    }

    public static final void LJJJJLL(boolean z, ShortVideoContext shortVideoContext, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        String stringValue = SettingsManager.getInstance().getStringValue("tools_red_packet_coupon_test", "");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        if (stringValue.length() <= 0) {
            stringValue = str;
        }
        if (!z) {
            C1G59.LJIILIIL(C1339120kqJ.LIZIZ, "mayPutRpInfo: return because showComponentSwitch is false");
            return;
        }
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mayPutRpInfo: create rpInfo because showComponentSwitch: ");
        sb.append(z);
        C1G59.LJIILIIL(c1339120kqJ, StringBuilderCache.release(sb));
        RedPacketInfo redPacketInfo = new RedPacketInfo(false, null, null, null, null, null, null, null, null, false, null, false, null);
        redPacketInfo.setRpType(2);
        redPacketInfo.setCouponId(stringValue);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(shortVideoContext.F);
        sb2.append('_');
        sb2.append(System.currentTimeMillis());
        redPacketInfo.setRedPacketOrderId(StringBuilderCache.release(sb2));
        redPacketInfo.setShowRedPacketComponentSwitch(z);
        redPacketInfo.setBusinessType(str2);
        redPacketInfo.setMgAppId(str3);
        shortVideoContext.d7 = redPacketInfo;
    }

    public static final void LJJLIIIJ(ShortVideoContext shortVideoContext, String str, String type, String id, ICategory iCategory, String str2, String str3) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(id, "id");
        RecordInspireModel recordInspireModel = shortVideoContext.M6;
        String name = null;
        if (recordInspireModel == null) {
            if (iCategory != null) {
                name = iCategory.getName();
            }
            shortVideoContext.M6 = new RecordInspireModel(str, type, id, name, str2, str3);
            return;
        }
        recordInspireModel.setMaterialReqId(str);
        recordInspireModel.setMaterialType(type);
        recordInspireModel.setMaterialId(id);
        if (iCategory != null) {
            name = iCategory.getName();
        }
        recordInspireModel.setCategoryName(name);
        recordInspireModel.setClickPosition(str2);
        recordInspireModel.setSearchTabName(str3);
    }
}
