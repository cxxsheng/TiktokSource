package X;

import Y.AObjectS190S0200000_18;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.challenge.IChallengeCenter;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.common.BaseShareContext;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.common.VideoImageExtractBean;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.AwemeDraftExtension;
import com.ss.android.ugc.aweme.draft.model.CutSameEditData;
import com.ss.android.ugc.aweme.draft.model.DataTransferHelperKt;
import com.ss.android.ugc.aweme.draft.model.DefaultSelectStickerPoi;
import com.ss.android.ugc.aweme.draft.model.DraftEditTransferModel;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.effect.EffectListModel;
import com.ss.android.ugc.aweme.effect.EffectPointModel;
import com.ss.android.ugc.aweme.effect.MultiSegmentPropExtra;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasExtra;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasFilterParam;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasGesture;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasInteractContext;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasInteractContextV2;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasSegment;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.familiar.canvas.StorySourceType;
import com.ss.android.ugc.aweme.familiar.canvas.UploadContext;
import com.ss.android.ugc.aweme.groot.GrootStickerModel;
import com.ss.android.ugc.aweme.images.ImageAlbumData;
import com.ss.android.ugc.aweme.interactsticker.videoqa.model.QuestionInfoModel;
import com.ss.android.ugc.aweme.ktv.KtvRecordParam;
import com.ss.android.ugc.aweme.ktv.ReverberationData;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.mvtheme.MvNetFileBean;
import com.ss.android.ugc.aweme.mvtheme.MvSourceItemInfo;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.composer.IntentExtKt;
import com.ss.android.ugc.aweme.services.social.composer.slabs.StickerPublishModelWrapper;
import com.ss.android.ugc.aweme.session.pojo.SmartVideoModelSession;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.AVNationalTask;
import com.ss.android.ugc.aweme.shortvideo.AVUploadMiscInfoStruct;
import com.ss.android.ugc.aweme.shortvideo.AppletXiguaPublishSaveInfo;
import com.ss.android.ugc.aweme.shortvideo.ClientCherEffectParam;
import com.ss.android.ugc.aweme.shortvideo.NationalTask;
import com.ss.android.ugc.aweme.shortvideo.PublishExternalModel;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoImageMixFastImportData;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.AudioEffectParam;
import com.ss.android.ugc.aweme.shortvideo.edit.draft.QuickStoryDraftDataParser;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditChallengeModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditDuetModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditGameModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditImportModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditOriginTextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditShareModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.model.CreationParamsConfig;
import com.ss.android.ugc.aweme.shortvideo.model.EditScanModel;
import com.ss.android.ugc.aweme.shortvideo.model.ExtraMentionUserModel;
import com.ss.android.ugc.aweme.shortvideo.model.ExtractFramesModel;
import com.ss.android.ugc.aweme.shortvideo.model.ImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.model.LivePhotoModel;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.model.StoryFestivalModel;
import com.ss.android.ugc.aweme.shortvideo.model.TTSAndVCRefIDsModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.shortvideo.reaction.ReactionParams;
import com.ss.android.ugc.aweme.shortvideo.tc21.RedPacketInfo;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.smartvideo.MvMobData;
import com.ss.android.ugc.aweme.sticker.CustomizedPropInfo;
import com.ss.android.ugc.aweme.sticker.StickerInfo;
import com.ss.android.ugc.aweme.sticker.data.GrootDetailInfoStruct;
import com.ss.android.ugc.aweme.sticker.data.GrootModelResultStruct;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.model.BackgroundVideo;
import com.ss.android.ugc.aweme.tools.extension.SupportedBusiness;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.ugc.aweme.AwemeDraftModel;
import com.ss.ugc.aweme.LiveShareInfoStruct;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.commerce.MicroApp;
import com.ss.ugc.aweme.commerce.NearbyModel;
import com.ss.ugc.aweme.creative.AIGCStickerModel;
import com.ss.ugc.aweme.creative.AdvanceEditorModel;
import com.ss.ugc.aweme.creative.AspectRatioData;
import com.ss.ugc.aweme.creative.AudioAlgorithmModel;
import com.ss.ugc.aweme.creative.AudioModel;
import com.ss.ugc.aweme.creative.BeautyModel;
import com.ss.ugc.aweme.creative.CaptionModel;
import com.ss.ugc.aweme.creative.ChallengeModel;
import com.ss.ugc.aweme.creative.ContextModel;
import com.ss.ugc.aweme.creative.CutSameModel;
import com.ss.ugc.aweme.creative.DemonstrationContent;
import com.ss.ugc.aweme.creative.DraftCherEffectParam;
import com.ss.ugc.aweme.creative.DraftModel;
import com.ss.ugc.aweme.creative.DuetModel;
import com.ss.ugc.aweme.creative.DyLiteParams;
import com.ss.ugc.aweme.creative.EditInsertPropParam;
import com.ss.ugc.aweme.creative.FilterModel;
import com.ss.ugc.aweme.creative.GameModel;
import com.ss.ugc.aweme.creative.ImageBeatModel;
import com.ss.ugc.aweme.creative.ImportModel;
import com.ss.ugc.aweme.creative.LivePhotoDraftModel;
import com.ss.ugc.aweme.creative.MVModel;
import com.ss.ugc.aweme.creative.NonCompileShareInfo;
import com.ss.ugc.aweme.creative.OriginTextModel;
import com.ss.ugc.aweme.creative.PermissionModel;
import com.ss.ugc.aweme.creative.PropModel;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.creative.ReactionModel;
import com.ss.ugc.aweme.creative.RedPacketModel;
import com.ss.ugc.aweme.creative.ReportModel;
import com.ss.ugc.aweme.creative.SecurityModel;
import com.ss.ugc.aweme.creative.ShareModel;
import com.ss.ugc.aweme.creative.ShootModel;
import com.ss.ugc.aweme.creative.SmartMovieModel;
import com.ss.ugc.aweme.creative.SmartScanModel;
import com.ss.ugc.aweme.creative.SmartVideoModel;
import com.ss.ugc.aweme.creative.StoryModel;
import com.ss.ugc.aweme.creative.TemplateParams;
import com.ss.ugc.aweme.creative.TextModeModel;
import com.ss.ugc.aweme.creative.TranscodingModel;
import com.ss.ugc.aweme.creative.VideoModel;
import com.ss.ugc.aweme.global.GlobalModel;
import com.ss.ugc.aweme.imgtemplate.ImageTemplateData;
import com.ss.ugc.aweme.live.LiveModel;
import com.ss.ugc.aweme.poi.POIModel;
import com.ss.ugc.aweme.social.SocialData;
import com.ss.ugc.aweme.social.UnModifyPublishParams;
import com.ss.ugc.aweme.tech.TechModel;
import com.ss.ugc.aweme.ug.UgModel;
import dmt.av.video.SingleImageCoverBitmapData;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0TNw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C750130TNw {
    public static VideoPublishEditModel LJII(Intent intent) {
        ArrayList<MediaModel> parcelableArrayListExtra;
        CanvasVideoData canvasVideoData;
        LivePhotoDraftModel livePhotoDraftModel;
        LivePhotoDraftModel livePhotoDraftModelLIZ;
        ReverberationData reverberationData;
        LiveModel liveModel;
        VideoPublishEditModel videoPublishEditModel = new VideoPublishEditModel();
        videoPublishEditModel.setEditContextModel(C702560RaN.LIZIZ(intent));
        videoPublishEditModel.setCaptionModel(C702560RaN.LJI(intent));
        videoPublishEditModel.setEditImportModel(C702560RaN.LJIIJ(intent));
        videoPublishEditModel.setEditChallengeModel(C702560RaN.LJII(intent));
        LJIIJJI(intent, videoPublishEditModel);
        videoPublishEditModel.setShareModel(C702560RaN.LJIJ(intent));
        videoPublishEditModel.setSmartVideoModel((SmartVideoModel) intent.getParcelableExtra("smart_video_model"));
        videoPublishEditModel.setBeautyModel(C702560RaN.LJFF(intent));
        videoPublishEditModel.setBeautifySegmentInfo(C702560RaN.LJIIL(intent));
        videoPublishEditModel.setEditDuetModel(C702560RaN.LJIIIIZZ(intent));
        Serializable serializableExtra = intent.getSerializableExtra("extra_demonstration_content");
        videoPublishEditModel.setDemonstrationContent(serializableExtra instanceof DemonstrationContent ? (DemonstrationContent) serializableExtra : null);
        EditPermissionModel editPermissionModelLJIILJJIL = C702560RaN.LJIILJJIL(intent);
        AwemePermissionModifierTag awemePermissionModifierTag = AwemePermissionModifierTag.OLD_FROM_INTENT_SET_FOR_PASS;
        videoPublishEditModel.setEditPermissionModel(editPermissionModelLJIILJJIL, awemePermissionModifierTag);
        videoPublishEditModel.isMusicEnable = intent.getBooleanExtra("is_music_enable", true);
        videoPublishEditModel.setEditMusicModel(C702560RaN.LJIIJJI(intent));
        videoPublishEditModel.setEditReportModel(C702680RaZ.LIZIZ(intent));
        videoPublishEditModel.setPublishModel(C702560RaN.LJIILL(intent));
        videoPublishEditModel.setRecordModel(C702560RaN.LJIIZILJ(intent));
        videoPublishEditModel.setAdvanceEditorModel(C702560RaN.LIZLLL(intent));
        videoPublishEditModel.setQuickStoryModel(C702560RaN.LJIILLIIL(intent), awemePermissionModifierTag);
        videoPublishEditModel.setOriginTextModel(C702560RaN.LJIILIIL(intent));
        videoPublishEditModel.setAigcStickerModel(C702560RaN.LIZJ(intent));
        videoPublishEditModel.setAudioAlgoModel(C702560RaN.LJ(intent));
        videoPublishEditModel.setCreation(IntentExtKt.getComposerCreationData(intent));
        if (videoPublishEditModel.getCreation() != null) {
            videoPublishEditModel.getEditReportModel().setCreationModel(C0RE4.LJJIIZ(videoPublishEditModel.getCreation()));
        }
        if (intent.hasExtra("extra_scan_object_data") && intent.getStringExtra("extra_scan_object_data") != null) {
            videoPublishEditModel.setEditScanModel((EditScanModel) GsonProtectorUtils.fromJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), intent.getStringExtra("extra_scan_object_data"), EditScanModel.class));
        }
        videoPublishEditModel.setSocialData((SocialData) intent.getParcelableExtra("extra_social_data"));
        videoPublishEditModel.setCommerceModel(C702680RaZ.LIZLLL(intent));
        videoPublishEditModel.setPOIModel(C702680RaZ.LJI(intent));
        videoPublishEditModel.nearbyModel = C702680RaZ.LJFF(intent);
        if (intent.hasExtra("extra_from_teen_publish")) {
            videoPublishEditModel.isFromTeenPublish = intent.getBooleanExtra("extra_from_teen_publish", false);
        }
        videoPublishEditModel.setNleData(intent.getStringExtra("NLE"));
        if (intent.getStringExtra("enter_from") != null && intent.getBooleanExtra("extra_publish_no_landing", false)) {
            videoPublishEditModel.getEditReportModel().setPublishNoLanding(true);
        }
        videoPublishEditModel.mShootPreviousPage = intent.getStringExtra("shoot_previous_page");
        videoPublishEditModel.plusIconType = intent.hasExtra("extra_plus_icon_type") ? intent.getStringExtra("extra_plus_icon_type") : "";
        videoPublishEditModel.cameraType = intent.hasExtra("extra_camera_type") ? intent.getStringExtra("extra_camera_type") : "";
        videoPublishEditModel.setPreviewInfo((EditPreviewInfo) intent.getParcelableExtra("extra_edit_preview_info"));
        Workspace workspace = (Workspace) intent.getParcelableExtra("workspace");
        videoPublishEditModel.mWorkspace = workspace;
        if (workspace == null) {
            videoPublishEditModel.mWorkspace = C1FEZ.LIZ();
        }
        ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("key_remote_video_resource_id_list");
        if (!CollectionUtils.isEmpty(stringArrayListExtra) && (stringArrayListExtra.get(0) instanceof String)) {
            videoPublishEditModel.setRemoteVideoResourceId(stringArrayListExtra.get(0));
        }
        String stringExtra = intent.getStringExtra("key_origin_video_resource_id");
        if (!TextUtils.isEmpty(stringExtra)) {
            videoPublishEditModel.setOriginVideoResourceId(stringExtra);
        }
        videoPublishEditModel.setRemoteVideoScene(intent.getStringExtra("key_remote_video_scene"));
        LIZIZ(intent, videoPublishEditModel);
        if (intent.getBooleanExtra("key_show_music_choose_scene", false)) {
            videoPublishEditModel.getEditContextModel().setNeedShowChooseMusicScene(Boolean.TRUE);
        }
        String stringExtra2 = intent.getStringExtra("key_publish_model_publish_cover");
        if (!TextUtils.isEmpty(stringExtra2)) {
            videoPublishEditModel.setVideoCoverPath(stringExtra2);
        }
        String stringExtra3 = intent.getStringExtra("key_share_music_id");
        if (!TextUtils.isEmpty(stringExtra3)) {
            videoPublishEditModel.shareToStoryMusicId = stringExtra3;
        }
        if (intent.getBooleanExtra("key_without_save_local", false)) {
            videoPublishEditModel.cloudPublishTaskForceCloseSaveLocal = true;
        }
        if (intent.getBooleanExtra("key_is_quick_share_to_story_publish", false)) {
            videoPublishEditModel.setQuickShareToStoryPublish(true);
        }
        if (intent.hasExtra("key_is_quick_share_video")) {
            videoPublishEditModel.setQuickShareOriginVideo(intent.getBooleanExtra("key_is_quick_share_video", false));
        }
        String stringExtra4 = intent.getStringExtra("key_quick_share_origin_aweme_id");
        if (stringExtra4 != null) {
            videoPublishEditModel.setQuickShareOriginAwemeId(stringExtra4);
        }
        String stringExtra5 = intent.getStringExtra("key_repost_bg_start_color");
        if (stringExtra5 != null) {
            videoPublishEditModel.setQuickShareToStoryBGStartColor(stringExtra5);
        }
        String stringExtra6 = intent.getStringExtra("key_repost_bg_end_color");
        if (stringExtra6 != null) {
            videoPublishEditModel.setQuickShareToStoryBGEndColor(stringExtra6);
        }
        if (intent.getBooleanExtra("key_is_quick_share_to_story_to_edit_page", false)) {
            videoPublishEditModel.setQuickShareToEditPage(true);
        }
        String stringExtra7 = intent.getStringExtra("key_first_quick_share_to_story_creation_id");
        if (!TextUtils.isEmpty(stringExtra7)) {
            videoPublishEditModel.setFirstQuickShareToStoryCreationId(stringExtra7);
        }
        NonCompileShareInfo nonCompileShareInfo = (NonCompileShareInfo) intent.getParcelableExtra("key_non_compile_share_info");
        if (nonCompileShareInfo != null) {
            videoPublishEditModel.getPublishModel().setNonCompileShareInfo(nonCompileShareInfo);
        }
        String stringExtra8 = intent.getStringExtra("dir");
        videoPublishEditModel.mDir = stringExtra8;
        videoPublishEditModel.mDir = TextUtils.isEmpty(stringExtra8) ? C1FEY.LIZ : videoPublishEditModel.mDir;
        videoPublishEditModel.mEncodedAudioOutputFile = videoPublishEditModel.mWorkspace.KR().getPath();
        videoPublishEditModel.mParallelUploadOutputFile = videoPublishEditModel.mWorkspace.Qn().getPath();
        videoPublishEditModel.mRecordVideoSelectedFilterIndex = intent.getIntExtra("extra_record_video_selected_filter_index", 0);
        videoPublishEditModel.mRecordVideoSelectedFilterIntensity = intent.getFloatExtra("extra_record_video_selected_filter_intensity", -1.0f);
        videoPublishEditModel.mCameraPosition = intent.getIntExtra("camera", 0);
        videoPublishEditModel.mCurFilterLabels = intent.getStringExtra("filter_lables");
        videoPublishEditModel.mCurFilterIds = intent.getStringExtra("filter_ids");
        videoPublishEditModel.recordFilterEnterMethod = intent.getStringExtra("record_filter_enter_method");
        videoPublishEditModel.mSmoothSkinLabels = intent.getStringExtra("smooth_skin_labels");
        videoPublishEditModel.mReshapeLabels = intent.getStringExtra("smooth_reshape_labels");
        videoPublishEditModel.mTanningLabels = intent.getStringExtra("smooth_tanning_labels");
        videoPublishEditModel.mEyesLabels = intent.getStringExtra("smooth_eyes_labels");
        videoPublishEditModel.commentVideoModel = (CommentVideoModel) intent.getSerializableExtra("comment_video_model");
        videoPublishEditModel.setPropCardPosition(intent.getIntExtra("extra_prop_card_position", 1));
        videoPublishEditModel.questionInfoModel = (QuestionInfoModel) intent.getSerializableExtra("extra_video_question_answer");
        videoPublishEditModel.videoSpeed = intent.getStringExtra("extra_aweme_speed");
        videoPublishEditModel.cameraIds = intent.getStringExtra("extra_av_camera_ids");
        videoPublishEditModel.metadataMap = C01ZR.LIZ(intent.getStringExtra("extra_video_record_metadata"));
        if (videoPublishEditModel.mWorkspace.getMusicPath() != null) {
            videoPublishEditModel.setMusicPath(videoPublishEditModel.mWorkspace.getMusicPath());
            videoPublishEditModel.mMusicStart = intent.getIntExtra("music_start", 0);
            videoPublishEditModel.mMusicEnd = intent.getIntExtra("extra_music_end", 0);
        }
        if (videoPublishEditModel.isStickPointMode()) {
            videoPublishEditModel.mMusicStart = intent.getIntExtra("music_start", 0);
        }
        AwemePaasTargetUtilsKt.call(new AObjectS190S0200000_18(intent, videoPublishEditModel, 3));
        videoPublishEditModel.mOutputFile = videoPublishEditModel.mWorkspace.NR().getPath();
        videoPublishEditModel.audioTrack = (UrlModel) intent.getSerializableExtra("wav_form");
        if (!videoPublishEditModel.getEditImportModel().getFromCut()) {
            videoPublishEditModel.mVideoSegmentsDesc = intent.getStringExtra("video_segment");
        }
        videoPublishEditModel.mHardEncode = intent.getIntExtra("hard_encode", 0);
        videoPublishEditModel.mStickerPath = intent.getStringExtra("sticker_path");
        videoPublishEditModel.mStickerID = VideoPublishEditModelExt.LJIILLIIL(intent.getStringExtra("sticker_id"));
        videoPublishEditModel.propProvider = intent.getStringExtra("provider");
        videoPublishEditModel.propZipSize = intent.getStringExtra("zip_size");
        videoPublishEditModel.mPropSearchParams = intent.getStringExtra("prop_search_params");
        videoPublishEditModel.mCustomizedPropInfo = (ArrayList) intent.getSerializableExtra("customized_prop_info");
        videoPublishEditModel.mStickerMentions = intent.getStringArrayListExtra("extra_sticker_mention");
        videoPublishEditModel.mStickerTabTypes = intent.getStringExtra("extra_key_sticker_tab_type_mob");
        videoPublishEditModel.fromPropEffectId = intent.getStringExtra("from_prop_effect_id");
        videoPublishEditModel.fromCustomizedPropId = intent.getStringExtra("from_customized_id");
        videoPublishEditModel.fromPropEffectParentId = intent.getStringExtra("from_prop_effect_parent_id");
        if (intent.hasExtra("is_default_prop")) {
            videoPublishEditModel.isDefaultProp = intent.getStringExtra("is_default_prop");
        }
        videoPublishEditModel.isDefaultContent = intent.getStringExtra("is_default_content");
        videoPublishEditModel.isFromDiyProp = intent.getStringExtra("is_from_diy_prop");
        videoPublishEditModel.isAIGCSyncEffectMode = intent.getStringExtra("aigc_sync_effect_mode");
        if (intent.hasExtra("aigc_sync_effect_photo_path")) {
            videoPublishEditModel.aigcSyncEffectPhotoPath = intent.getStringExtra("aigc_sync_effect_photo_path");
        }
        videoPublishEditModel.plusIconType = intent.getStringExtra("extra_plus_icon_type");
        videoPublishEditModel.defaultSelectStickerPoi = (DefaultSelectStickerPoi) intent.getSerializableExtra("default_select_sticker_poi");
        videoPublishEditModel.setStickerInfo((StickerInfo) intent.getSerializableExtra("sticker_info"));
        videoPublishEditModel.isOpenSyncToTTByVideoCut = intent.getBooleanExtra("is_sync_xigua", false);
        videoPublishEditModel.mRestoreType = intent.getIntExtra("restore", 0);
        videoPublishEditModel.setIsUseFilter(videoPublishEditModel.getFilterModel().getFilter() == 0 ? 0 : 1);
        videoPublishEditModel.mWillGoOnShortVideo = intent.getBooleanExtra("com.ss.android.ugc.aweme.intent.extra.RECORD_FILTER", false);
        videoPublishEditModel.setEditGameModel(C702560RaN.LJIIIZ(intent));
        if (LJIIIZ(videoPublishEditModel)) {
            videoPublishEditModel.getEditContextModel().setEditPageBottomButtonStyle(2);
        }
        videoPublishEditModel.setCreationParamsConfig((CreationParamsConfig) intent.getSerializableExtra("creation_params_config"));
        videoPublishEditModel.setFromDraft(intent.getBooleanExtra("isFromDraft", false));
        if (videoPublishEditModel.fromDraft()) {
            videoPublishEditModel.mVideoCanvasWidth = intent.getIntExtra("extra_video_canvas_width", 0);
            videoPublishEditModel.mVideoCanvasHeight = intent.getIntExtra("extra_video_canvas_height", 0);
            videoPublishEditModel.getEditContextModel().setAppliedPropAutoSticker(Boolean.valueOf(intent.getBooleanExtra("extra_sticker_mention_auto_add", true)));
        } else {
            videoPublishEditModel.getEditContextModel().setAppliedPropAutoSticker(Boolean.TRUE);
            TemplateParams templateParams = new TemplateParams();
            templateParams.setAiUploadFromGroupId(C1289670jYY.LIZIZ());
            templateParams.setAiUploadLastGroupId(C0RJG.LIZ());
            templateParams.setAiUploadFromTemplateId(C1289670jYY.LIZ());
            videoPublishEditModel.getEditReportModel().setTemplateParams(templateParams);
        }
        videoPublishEditModel.mEffectList = intent.getParcelableArrayListExtra("effectList");
        videoPublishEditModel.mTimeEffect = (EffectPointModel) intent.getParcelableExtra("time_effect");
        videoPublishEditModel.nationalTaskId = intent.getStringExtra("task_id");
        videoPublishEditModel.tagId = intent.getStringExtra("tag_id");
        videoPublishEditModel.ccVid = intent.getStringExtra("cc_vid");
        videoPublishEditModel.voiceVolume = videoPublishEditModel.isMuted ? 0.0f : videoPublishEditModel.voiceVolume;
        videoPublishEditModel.voiceVolume = videoPublishEditModel.hasOriginalSound() ? 1.0f : videoPublishEditModel.voiceVolume;
        if (intent.hasExtra("extra_import_video_voice_volume")) {
            videoPublishEditModel.voiceVolume = intent.getFloatExtra("extra_import_video_voice_volume", videoPublishEditModel.voiceVolume);
        }
        float floatExtra = intent.getFloatExtra("music_volume", -1.0f);
        if (floatExtra == -1.0f) {
            videoPublishEditModel.musicVolume = LJIIJ(videoPublishEditModel) ? 1.0f : videoPublishEditModel.isMusic();
        } else {
            videoPublishEditModel.musicVolume = floatExtra;
        }
        videoPublishEditModel.mDurationMode = intent.getBooleanExtra("duration_mode", false);
        videoPublishEditModel.autoEnhanceType = intent.getIntExtra("extra_auto_enhance_type", 0);
        videoPublishEditModel.autoEnhanceOn = intent.getBooleanExtra("extra_auto_enhance_state", false);
        C0TL4 c0tl4LIZIZ = C701730RXs.LIZIZ(videoPublishEditModel);
        for (SupportedBusiness supportedBusiness : SupportedBusiness.values()) {
            c0tl4LIZIZ.LIZ(supportedBusiness, intent.getStringExtra(supportedBusiness.intentKey));
        }
        videoPublishEditModel.reactionParams = (ReactionParams) intent.getParcelableExtra("reaction_params");
        videoPublishEditModel.isMuted = intent.getBooleanExtra("is_muted", false);
        if (intent.getBooleanExtra("is_image_beat", false)) {
            if (videoPublishEditModel.getEditImportModel().getImageBeatModel() == null) {
                videoPublishEditModel.getEditImportModel().setImageBeatModel(new ImageBeatModel(3));
            }
            videoPublishEditModel.setIsImageEditMode(true);
        }
        videoPublishEditModel.microAppId = intent.getStringExtra("micro_app_id");
        videoPublishEditModel.microAppModel = (MicroAppModel) intent.getSerializableExtra("micro_app_info");
        VideoPublishEditModel videoPublishEditModel2 = (VideoPublishEditModel) intent.getSerializableExtra("args");
        if (videoPublishEditModel2 != null) {
            videoPublishEditModel.microAppExtraInfo = videoPublishEditModel2.microAppExtraInfo;
        }
        videoPublishEditModel.extractFramesModel = (ExtractFramesModel) intent.getSerializableExtra("extract_model");
        videoPublishEditModel.infoStickerModel = (InfoStickerModel) intent.getParcelableExtra("infosticker_model");
        if (intent.hasExtra("extra_interact_area")) {
            videoPublishEditModel.extraInteractArea = (List) intent.getSerializableExtra("extra_interact_area");
            if (intent.getBooleanExtra("extra_interact_area_silent_publish", false)) {
                VideoPublishEditModelExt.LJJJLL(videoPublishEditModel, videoPublishEditModel.extraInteractArea);
            }
        }
        videoPublishEditModel.md5 = intent.getStringExtra("md5");
        videoPublishEditModel.storyFestivalModel = (StoryFestivalModel) intent.getParcelableExtra("story_festival_model");
        videoPublishEditModel.conversationId = intent.getStringExtra("conversation_id");
        videoPublishEditModel.imStoryToUserId = intent.getStringExtra("to_user_id");
        videoPublishEditModel.isAiTextStickerOpen = intent.getBooleanExtra("extra_show_ai_text", false);
        if (intent.hasExtra("extra_ai_effect_text_sticker_model")) {
            videoPublishEditModel.aiEffectCaptionModelList = intent.getParcelableArrayListExtra("extra_ai_effect_text_sticker_model");
        }
        videoPublishEditModel.imStoryToUserNickname = intent.getStringExtra("im_to_user_nick_name");
        videoPublishEditModel.isIMForceConvertToImage = intent.getBooleanExtra("im_is_force_convert_to_image", false);
        if (intent.hasExtra("extra_import_video_info_list")) {
            videoPublishEditModel.importInfoList = intent.getParcelableArrayListExtra("extra_import_video_info_list");
        }
        videoPublishEditModel.fromAlbumSingleChoiceMode = intent.getBooleanExtra("extra_is_album_single_choice_mode", false);
        videoPublishEditModel.sendToUserHead = (UrlModel) intent.getSerializableExtra("send_to_user_head");
        videoPublishEditModel.conversationName = intent.getStringExtra("conversation_show_name");
        videoPublishEditModel.redPacketMsgId = intent.getStringExtra("red_packet_open_msg_id");
        videoPublishEditModel.isTextMode = intent.getBooleanExtra("extra_text_mode", false);
        videoPublishEditModel.isPhotoMvMode1080p = intent.getBooleanExtra("extra_photo_mv_mode_1080p", false);
        videoPublishEditModel.isPhotoMvMusic = intent.getBooleanExtra("is_photo_mv_music", false);
        videoPublishEditModel.needCleanMusicWhenBackToRecord = intent.getBooleanExtra("key_need_clean_music_when_back", false);
        videoPublishEditModel.autoAddText = intent.getStringExtra("auto_add_text");
        videoPublishEditModel.mediaWidth = intent.getIntExtra("media_width", 0);
        videoPublishEditModel.mediaHeight = intent.getIntExtra("media_height", 0);
        videoPublishEditModel.classicsMvModeResolution = intent.getIntExtra("extra_classics_mv_mode_resolution", 0);
        videoPublishEditModel.audioAecDelayTime = intent.getLongExtra("extra_audio_aec_delay_time", -1L);
        if (intent.hasExtra("extra_share_context")) {
            ShareContext shareContext = (ShareContext) intent.getSerializableExtra("extra_share_context");
            if (shareContext != null) {
                C703290RbY.LIZ(videoPublishEditModel, shareContext);
                if (shareContext.getEnterIntoType() == BaseShareContext.EnterIntoType.ENTER_INTO_PUBLISH) {
                    videoPublishEditModel.isFromShareLink = true;
                }
                videoPublishEditModel.shareLinkAppName = shareContext.mAppName;
            }
            MainBusinessContext mainBusinessContext = new MainBusinessContext();
            mainBusinessContext.setShareContext(shareContext);
            videoPublishEditModel.setMainBusinessContext(mainBusinessContext);
            if (shareContext != null && shareContext.mExtras != null) {
                try {
                    String strOptString = new JSONObject(shareContext.mExtras).optString("aweme_callback_params");
                    if (!TextUtils.isEmpty(strOptString)) {
                        JSONObject jSONObject = new JSONObject(strOptString);
                        MvMobData mvMobData = new MvMobData();
                        mvMobData.setMvSource(jSONObject.optString("mv_source"));
                        mvMobData.setVideocutGroupId(jSONObject.optString("videocut_group_id"));
                        videoPublishEditModel.mvMobData = mvMobData;
                        String strOptString2 = jSONObject.optString("activity_mob_json");
                        if (!TextUtils.isEmpty(strOptString2)) {
                            videoPublishEditModel.getEditReportModel().setActivityMobJson(strOptString2);
                        }
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.vid125", "fint2", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
        if (intent.hasExtra("extra_mention_user_model")) {
            videoPublishEditModel.mentionUserModel = (ExtraMentionUserModel) intent.getSerializableExtra("extra_mention_user_model");
        }
        if (intent.hasExtra("extra_ar_text")) {
            videoPublishEditModel.arTextList = intent.getStringArrayListExtra("extra_ar_text");
        }
        if (intent.hasExtra("extra_sticker_text")) {
            videoPublishEditModel.messageBubbleTexts = intent.getStringArrayListExtra("extra_sticker_text");
        }
        if (intent.hasExtra("extra_background_video")) {
            videoPublishEditModel.backgroundVideo = (BackgroundVideo) intent.getParcelableExtra("extra_background_video");
        }
        if (intent.hasExtra("extra_countdown_mode")) {
            videoPublishEditModel.countDownModes = intent.getIntegerArrayListExtra("extra_countdown_mode");
        }
        if (intent.hasExtra("extra_draft_to_edit_from_record_dialog")) {
            videoPublishEditModel.isFromDraftRemindDialog = intent.getBooleanExtra("extra_draft_to_edit_from_record_dialog", false);
        }
        if (intent.hasExtra("extra_draft_transform_model")) {
            videoPublishEditModel.setDraftEditTransferModel((DraftEditTransferModel) intent.getParcelableExtra("extra_draft_transform_model"));
        }
        if (intent.hasExtra("av_upload_struct")) {
            videoPublishEditModel.uploadMiscInfoStruct = (AVUploadMiscInfoStruct) intent.getSerializableExtra("av_upload_struct");
        }
        videoPublishEditModel.supportRetake = intent.getBooleanExtra("support_retake", true);
        videoPublishEditModel.getAdvanceEditorModel().setReshootIsFromAdvancedEdit(intent.getBooleanExtra("extra_retake_from_advanced", false));
        if (intent.hasExtra("extra_multi_edit_video_data")) {
            videoPublishEditModel.multiEditVideoRecordData = (MultiEditVideoStatusRecordData) intent.getParcelableExtra("extra_multi_edit_video_data");
        }
        videoPublishEditModel.setVideoCoverStartTimeInMilliseconds((int) (intent.getFloatExtra("videoCoverStartTm", 0.0f) * 1000.0f));
        videoPublishEditModel.videoSegments = (List) intent.getParcelableExtra("extra_video_segment");
        videoPublishEditModel.setDiskManageMode(intent.getBooleanExtra("is_disk_manage_mode", false));
        videoPublishEditModel.publishExternalModel = (PublishExternalModel) intent.getParcelableExtra("EXTRA_PUBLISH_EXTERNAL_MODEL");
        if (intent.hasExtra("extra_image_edit_data")) {
            videoPublishEditModel.setImageAlbumData((ImageAlbumData) intent.getSerializableExtra("extra_image_edit_data"));
        }
        if (intent.getBooleanExtra("extra_is_movie_studio_mode", false) || intent.hasExtra("key_mv_theme_data")) {
            if (!videoPublishEditModel.fromDraft()) {
                parcelableArrayListExtra = intent.getParcelableArrayListExtra("key_choose_media_data");
            } else {
                parcelableArrayListExtra = intent.getParcelableArrayListExtra("smart_movie_selected_media");
            }
            if (!CollectionUtils.isEmpty(parcelableArrayListExtra)) {
                videoPublishEditModel.smartMovieSelectedMedia = parcelableArrayListExtra;
            }
        }
        if (intent.hasExtra("extra_mv_entrance")) {
            videoPublishEditModel.mvEntrance = intent.getStringExtra("extra_mv_entrance");
        }
        if (intent.hasExtra("mv_mob_data")) {
            videoPublishEditModel.mvMobData = (MvMobData) intent.getSerializableExtra("mv_mob_data");
        }
        if (intent.getBooleanExtra("is_multi_photo_mode", false)) {
            videoPublishEditModel.setVideoEditorType(12);
        } else if (intent.getBooleanExtra("extra_is_movie_studio_mode", false)) {
            videoPublishEditModel.nleDraftPath = intent.getStringExtra("extra_nledraft_path");
            videoPublishEditModel.setVideoEditorType(15);
        } else if (intent.hasExtra("ktv_record_param")) {
            KtvRecordParam ktvRecordParam = (KtvRecordParam) intent.getSerializableExtra("ktv_record_param");
            videoPublishEditModel.musicVolume = ktvRecordParam.getSubTrack() != null ? ktvRecordParam.getSubTrack().getVolume() : 0.5f;
            if (ktvRecordParam.getRecordMode() == 0) {
                videoPublishEditModel.setVideoEditorType(6);
            } else {
                if (intent.hasExtra("key_mv_theme_data")) {
                    videoPublishEditModel.mvCreateVideoData = (MvCreateVideoData) intent.getSerializableExtra("key_mv_theme_data");
                } else {
                    MvCreateVideoData mvCreateVideoData = new MvCreateVideoData();
                    if (ktvRecordParam.getMvMode() == 0) {
                        mvCreateVideoData.mvResUnzipPath = ktvRecordParam.getMvVideoEffectPath();
                    } else {
                        mvCreateVideoData.mvResUnzipPath = ktvRecordParam.getMvImageEffectPath();
                    }
                    mvCreateVideoData.srcSelectMediaListTypes = ktvRecordParam.getMvFileTypes();
                    mvCreateVideoData.selectMediaList = ktvRecordParam.getMvFilePaths();
                    mvCreateVideoData.srcSelectMediaList = ktvRecordParam.getMvFilePaths();
                    mvCreateVideoData.mvDurations = ktvRecordParam.getMvFileDurations();
                    List<EditVideoSegment> videoList = videoPublishEditModel.getPreviewInfo().getVideoList();
                    String[] strArr = new String[videoList.size()];
                    int[] iArr = new int[videoList.size()];
                    for (int i = 0; i < videoList.size(); i++) {
                        EditVideoSegment editVideoSegment = videoList.get(i);
                        strArr[i] = editVideoSegment.getAudioPath();
                        iArr[i] = (int) editVideoSegment.getVideoFileInfo().getDuration();
                    }
                    mvCreateVideoData.ktvAudioPaths = strArr;
                    mvCreateVideoData.ktvAudioDurations = iArr;
                    videoPublishEditModel.mvCreateVideoData = mvCreateVideoData;
                }
                videoPublishEditModel.setVideoEditorType(2);
            }
        } else if (intent.hasExtra("key_mv_theme_data")) {
            videoPublishEditModel.mvCreateVideoData = (MvCreateVideoData) intent.getSerializableExtra("key_mv_theme_data");
            videoPublishEditModel.mvCreateVideoPicGenMode = intent.getIntExtra("key_pic_mv_gen_mode", 0);
            MvCreateVideoData mvCreateVideoData2 = videoPublishEditModel.mvCreateVideoData;
            if (mvCreateVideoData2 != null) {
                if (mvCreateVideoData2.mvType == 1) {
                    videoPublishEditModel.setVideoEditorType(3);
                } else {
                    videoPublishEditModel.setVideoEditorType(2);
                }
            }
        } else if (videoPublishEditModel.isStickPointMode()) {
            videoPublishEditModel.setVideoEditorType(4);
        } else if (videoPublishEditModel.supportCutVideo()) {
            CanvasVideoData canvasVideoData2 = (CanvasVideoData) intent.getSerializableExtra("extra_photo_canvas_data");
            if (canvasVideoData2 != null) {
                videoPublishEditModel.canvasVideoData = canvasVideoData2;
                videoPublishEditModel.setVideoEditorType(11);
                if (canvasVideoData2.getExtra() != null && canvasVideoData2.getExtra().isFromVideoComposer()) {
                    videoPublishEditModel.mVideoCanvasWidth = intent.getIntExtra("extra_video_canvas_width", 0);
                    videoPublishEditModel.mVideoCanvasHeight = intent.getIntExtra("extra_video_canvas_height", 0);
                    videoPublishEditModel.getEditContextModel().setVideoComposerCreation(true);
                }
                if (intent.getBooleanExtra("KEY_NEED_EXPAND_VIDEO_SIZE", false) && (canvasVideoData = videoPublishEditModel.canvasVideoData) != null) {
                    canvasVideoData.setNeedExpandVideoSize(true);
                }
            } else {
                videoPublishEditModel.setVideoEditorType(10);
            }
        } else if (videoPublishEditModel.isMultiVideoEdit()) {
            videoPublishEditModel.setVideoEditorType(6);
        } else if (videoPublishEditModel.isStaticImageVideo()) {
            videoPublishEditModel.setVideoEditorType(8);
        } else if (intent.hasExtra("extra_photo_canvas_data")) {
            CanvasVideoData canvasVideoData3 = (CanvasVideoData) intent.getSerializableExtra("extra_photo_canvas_data");
            if (canvasVideoData3 != null) {
                videoPublishEditModel.canvasVideoData = canvasVideoData3;
                videoPublishEditModel.setVideoEditorType(11);
                if (canvasVideoData3.getExtra() != null && canvasVideoData3.getExtra().isFromVideoComposer()) {
                    videoPublishEditModel.mVideoCanvasWidth = intent.getIntExtra("extra_video_canvas_width", 0);
                    videoPublishEditModel.mVideoCanvasHeight = intent.getIntExtra("extra_video_canvas_height", 0);
                    videoPublishEditModel.getEditContextModel().setVideoComposerCreation(true);
                }
            }
        } else if (!TextUtils.isEmpty(videoPublishEditModel.getSmartVideoModel().getSvSelectedTemplate())) {
            videoPublishEditModel.setVideoEditorType(13);
        }
        if (!intent.hasExtra("extra_photo_canvas_data")) {
            videoPublishEditModel.canvasVideoData = null;
        }
        videoPublishEditModel.unmodifierPublishParams = (UnModifyPublishParams) intent.getSerializableExtra("unmodifiable_publish_params");
        videoPublishEditModel.setPublishTrackJson((Map) GsonProtectorUtils.fromJson(CreativeNetworkFactory.LIZLLL(), intent.getStringExtra("publish_track_json"), Map.class));
        videoPublishEditModel.setNeedUploadAudioFrame(intent.getBooleanExtra("need_upload_audio_frames", false));
        videoPublishEditModel.categoryDa = intent.getIntExtra("extra_category_da", 0);
        videoPublishEditModel.isNewComerVideo = videoPublishEditModel.getSocialData().getExtraSocialExpressType() == 2;
        if (intent.hasExtra("extra_ve_cher_effect_param")) {
            videoPublishEditModel.veCherEffectParam = (ClientCherEffectParam) intent.getParcelableExtra("extra_ve_cher_effect_param");
        }
        if (intent.hasExtra("extra_ve_audio_effect_param")) {
            videoPublishEditModel.veAudioEffectParam = (AudioEffectParam) intent.getParcelableExtra("extra_ve_audio_effect_param");
        }
        if (intent.hasExtra("groot_model_result")) {
            videoPublishEditModel.grootStickerModel.setGrootModelResultStruct((GrootModelResultStruct) intent.getSerializableExtra("groot_model_result"));
        }
        videoPublishEditModel.pic2VideoSource = intent.getStringExtra("picture_source");
        if (intent.hasExtra("live_publish_model")) {
            videoPublishEditModel.livePublishModel = (LiveModel) intent.getSerializableExtra("live_publish_model");
            if (videoPublishEditModel.fromDraft() && (liveModel = videoPublishEditModel.livePublishModel) != null) {
                liveModel.setPublishChannel(0);
            }
        }
        C740240Su3.LIZ(intent, videoPublishEditModel);
        videoPublishEditModel.nleContentPath = intent.getStringExtra("nle_content_path");
        videoPublishEditModel.cameraLensInfo = intent.getStringArrayListExtra("extra_camera_lens_info");
        videoPublishEditModel.setCutSameEditData((CutSameEditData) intent.getParcelableExtra("cutsame_data"));
        videoPublishEditModel.setCutSameResolutionFlag(intent.getIntExtra("cutsame_resolution_flag", 0));
        if ("lv_sync".equals(videoPublishEditModel.getEditReportModel().getShootWay())) {
            videoPublishEditModel.getEditMusicModel().setSelectedFrom("lv_sync");
        }
        if (intent.hasExtra("music_rec_type")) {
            videoPublishEditModel.getEditMusicModel().setMMusicRecType(intent.getIntExtra("music_rec_type", -1));
        }
        if (intent.hasExtra("extra_force_aweme_type")) {
            videoPublishEditModel.getEditReportModel().setForceAwemeType(Integer.valueOf(intent.getIntExtra("extra_force_aweme_type", -1)));
        }
        if (intent.hasExtra("scan_reality_id")) {
            videoPublishEditModel.getEditScanModel().setScanId(intent.getStringExtra("scan_reality_id"));
        }
        if (intent.hasExtra("scan_picture_tos_id")) {
            videoPublishEditModel.getEditScanModel().setSrcImageTosId(intent.getStringExtra("scan_picture_tos_id"));
        }
        if (intent.hasExtra("scan_reality_crops")) {
            videoPublishEditModel.getEditScanModel().setScanCrops(intent.getParcelableArrayListExtra("scan_reality_crops"));
        }
        if (intent.hasExtra("scan_type")) {
            videoPublishEditModel.getEditScanModel().setScanType(intent.getStringExtra("scan_type"));
        }
        if (intent.hasExtra("scan_enter_from")) {
            videoPublishEditModel.getEditScanModel().setScanEnterFrom(intent.getStringExtra("scan_enter_from"));
        }
        if (videoPublishEditModel.getMusicPath() == null) {
            String stringExtra9 = intent.getStringExtra("extra_av_music_path_mv");
            if (!TextUtils.isEmpty(stringExtra9) && videoPublishEditModel.isCutSameVideoType() && videoPublishEditModel.getEditMusicModel() != null) {
                videoPublishEditModel.musicVolume = 1.0f;
                videoPublishEditModel.voiceVolume = 0.0f;
            }
            videoPublishEditModel.setMusicPath(stringExtra9);
            videoPublishEditModel.musicId = intent.getStringExtra("extra_av_music_id_mv");
        }
        if (intent.getBooleanExtra("enable_music_path_check", true) && videoPublishEditModel.getMusicPath() == null) {
            C701690RXo.LJ().LIZ(null);
        }
        if (intent.hasExtra("extra_has_smart_video_hot_music")) {
            videoPublishEditModel.hasSmartVideoHotMusic = intent.getBooleanExtra("extra_has_smart_video_hot_music", false);
        }
        if (intent.hasExtra("extra_edit_page_slide_effect")) {
            videoPublishEditModel.setEditPageSlideEffectMobModel((EditPageSlideEffectMobModel) intent.getParcelableExtra("extra_edit_page_slide_effect"));
        }
        if (intent.hasExtra("extra_edit_page_slide_image_template")) {
            videoPublishEditModel.setSlideImageTemplateModel((SlideImageTemplateModel) intent.getParcelableExtra("extra_edit_page_slide_image_template"));
        }
        if (intent.hasExtra("extra_edit_page_slide_generic_template")) {
            videoPublishEditModel.setSlideGenericTemplateModel((SlideGenericTemplateModel) intent.getParcelableExtra("extra_edit_page_slide_generic_template"));
        }
        Serializable serializableExtra2 = intent.getSerializableExtra("moment_music");
        if (serializableExtra2 instanceof MusicModel) {
            MusicModel musicModel = (MusicModel) serializableExtra2;
            C701690RXo.LJ().LIZ(C2268221DjV.LIZ().LJLJLLL().LJJII(musicModel));
            HashMap map = new HashMap(videoPublishEditModel.getSmartVideoModel().getSvExtra());
            map.put("single_song_music_id", musicModel.getMusicId());
            videoPublishEditModel.getSmartVideoModel().setSvExtra(map);
        }
        videoPublishEditModel.contributionHotSpot = intent.getStringExtra("contribution_hot_spot");
        videoPublishEditModel.isSimpleShootMode = intent.getBooleanExtra("extra_is_simple_shoot_mode", false);
        videoPublishEditModel.singleImageCoverBitmapData = (SingleImageCoverBitmapData) intent.getParcelableExtra("key_choose_media_item_cover_bitmap_data");
        videoPublishEditModel.aspectRatioContext = (AspectRatioData) intent.getParcelableExtra("extra_aspect_ratio_data");
        videoPublishEditModel.musicSyncMusicList = (List) intent.getSerializableExtra("extra_stickpoint_music_list");
        videoPublishEditModel.redPacketInfo = (RedPacketInfo) intent.getParcelableExtra("red_packet_video_info");
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoPublishEditModelBridge redPacketInfo=");
        sb.append(videoPublishEditModel.redPacketInfo);
        C1G59.LJIILJJIL(c1776250wDM, "redpacket", StringBuilderCache.release(sb));
        if (intent.hasExtra("is_own_video")) {
            videoPublishEditModel.isOwnVideo = intent.getBooleanExtra("is_own_video", false);
        }
        videoPublishEditModel.multiSegmentPropClipsInfo = (MultiSegmentPropExtra) intent.getParcelableExtra("extra_multi_segment_prop_clips_info");
        if (videoPublishEditModel.getCreationParamsConfig() != null && (videoPublishEditModel.isUploadVideo() || !VideoPublishEditModelExtKt.LJJZZI(videoPublishEditModel))) {
            videoPublishEditModel.getCreationParamsConfig().setPhotoExtractOriginFramePath(null);
        }
        if (!TextUtils.isEmpty(videoPublishEditModel.getMusicPath()) && videoPublishEditModel.getMusicPath().startsWith("http")) {
            C1G59.LIZJ(c1776250wDM, "music path is URL");
        }
        videoPublishEditModel.publishStage = intent.getIntExtra("extra_publish_stage", 0);
        if (intent.hasExtra("extra_xigua_partner_info")) {
            videoPublishEditModel.appletXiguaPublishSaveInfo = (AppletXiguaPublishSaveInfo) intent.getSerializableExtra("extra_xigua_partner_info");
        }
        LJFF(videoPublishEditModel);
        if (intent.hasExtra("ai_upload_entrance")) {
            videoPublishEditModel.aiUploadEntrance = intent.getStringExtra("ai_upload_entrance");
        }
        if (videoPublishEditModel.isDuetSing() && (reverberationData = (ReverberationData) intent.getSerializableExtra("tuning_reverberation_data")) != null) {
            videoPublishEditModel.getEditDuetModel().setTuningData(VideoPublishEditModelExt.LJI(videoPublishEditModel, reverberationData));
        }
        if (intent.hasExtra("extra_sticker_publish_model")) {
            VideoPublishEditModelExt.LJJJLZIJ(videoPublishEditModel, ((StickerPublishModelWrapper) intent.getSerializableExtra("extra_sticker_publish_model")).getList());
        }
        if (intent.hasExtra("video_remote_vid")) {
            videoPublishEditModel.setVideoRemoteVid(intent.getStringExtra("video_remote_vid"));
        }
        if (intent.hasExtra("video_remote_can_skip_upload")) {
            videoPublishEditModel.setRemoteVideoCanSkipUpload(intent.getBooleanExtra("video_remote_can_skip_upload", false));
        }
        if (intent.hasExtra("dynamic_record_activity_info")) {
            videoPublishEditModel.setDynamicRecordActivityInfo(intent.getStringExtra("dynamic_record_activity_info"));
        }
        if (intent.hasExtra("dynamic_record_activity_id")) {
            videoPublishEditModel.setDynamicRecordActivityId(intent.getStringExtra("dynamic_record_activity_id"));
        }
        if (intent.hasExtra("dynamic_record_schema_mode_id")) {
            videoPublishEditModel.setDynamicRecordSchemaModeId(intent.getStringExtra("dynamic_record_schema_mode_id"));
        }
        if (!videoPublishEditModel.isCutSameVideoType() && !TextUtils.isEmpty(videoPublishEditModel.getMusicPath())) {
            videoPublishEditModel.isOriginUsedMusic = true;
            videoPublishEditModel.getEditMusicModel().setVoiceVolumeDisable(videoPublishEditModel.isMuted);
        }
        if (intent.hasExtra("showed_effects_ids_in_record_page")) {
            videoPublishEditModel.setShowedEffectIdsInRecordPage(intent.getStringArrayListExtra("showed_effects_ids_in_record_page"));
        }
        videoPublishEditModel.setTtsVoiceIDs(intent.getStringArrayListExtra("tts_voice_ids"));
        videoPublishEditModel.setTtsVoiceRefIDs(intent.getStringArrayListExtra("tts_voice_ref_ids"));
        videoPublishEditModel.setVcVoiceIDs(intent.getStringArrayListExtra("vc_voice_ids"));
        videoPublishEditModel.setVcVoiceRefIDs(intent.getStringArrayListExtra("vc_voice_ref_ids"));
        videoPublishEditModel.getEditContextModel().setEnableOptimizedRatioMask(VideoPublishEditModelExt.LJJIJIIJI(videoPublishEditModel) ? 1 : 0);
        if (intent.hasExtra("extra_live_photo_model") && (livePhotoDraftModelLIZ = C0TWZ.LIZ((LivePhotoModel) intent.getParcelableExtra("extra_live_photo_model"))) != null) {
            videoPublishEditModel.setLivePhotoDraftModel(livePhotoDraftModelLIZ);
            videoPublishEditModel.setVideoEditorType(16);
        }
        if (intent.hasExtra("extra_live_photo_draft_model") && (livePhotoDraftModel = (LivePhotoDraftModel) intent.getParcelableExtra("extra_live_photo_draft_model")) != null) {
            videoPublishEditModel.setLivePhotoDraftModel(livePhotoDraftModel);
            videoPublishEditModel.setVideoEditorType(16);
        }
        if (intent.hasExtra("edit_page_insert_prop")) {
            videoPublishEditModel.setEditInsertPropParam((EditInsertPropParam) intent.getParcelableExtra("edit_page_insert_prop"));
        }
        if (intent.hasExtra("extra_demonstration_content")) {
            videoPublishEditModel.setDemonstrationContent((DemonstrationContent) intent.getParcelableExtra("extra_demonstration_content"));
        }
        return videoPublishEditModel;
    }

    /* JADX WARN: Type inference failed for: r2v82, types: [X.0TKN] */
    /* JADX WARN: Type inference failed for: r3v31, types: [X.0TNn] */
    /* JADX WARN: Type inference failed for: r3v33, types: [X.0TVn] */
    /* JADX WARN: Type inference failed for: r3v35, types: [X.0TOC] */
    /* JADX WARN: Type inference failed for: r3v38, types: [X.0TOB] */
    /* JADX WARN: Type inference failed for: r3v40, types: [X.0TNd] */
    /* JADX WARN: Type inference failed for: r3v43, types: [X.0TOP] */
    /* JADX WARN: Type inference failed for: r3v44, types: [X.0TOJ] */
    /* JADX WARN: Type inference failed for: r3v52, types: [X.0TNA] */
    /* JADX WARN: Type inference failed for: r3v55, types: [X.0Rj9] */
    /* JADX WARN: Type inference failed for: r3v56, types: [X.0TMO] */
    /* JADX WARN: Type inference failed for: r3v58, types: [X.0RG7] */
    /* JADX WARN: Type inference failed for: r3v59, types: [X.0TOg] */
    /* JADX WARN: Type inference failed for: r3v60, types: [X.0TN0] */
    /* JADX WARN: Type inference failed for: r3v66, types: [X.0TPc] */
    /* JADX WARN: Type inference failed for: r3v68, types: [X.0TWX] */
    /* JADX WARN: Type inference failed for: r3v69, types: [X.0TOe] */
    /* JADX WARN: Type inference failed for: r4v7, types: [X.0TO3] */
    public static VideoPublishEditModel LIZJ(final AwemeDraft awemeDraft, VideoPublishEditModel videoPublishEditModel) {
        AudioEffectParam audioEffectParam;
        ArrayList<TimeSpeedModelExtension> arrayList;
        final VideoPublishEditModel videoPublishEditModel2 = videoPublishEditModel;
        if (videoPublishEditModel2 == null) {
            videoPublishEditModel2 = new VideoPublishEditModel();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("convertFromDraft creationId = ");
        sb.append(awemeDraft.LJJIII());
        sb.append("   title = ");
        sb.append(awemeDraft.LJLJLJ().getText());
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
        final AwemeDraftModel awemeDraftModelLJJIJ = awemeDraft.LJJIJ();
        if (awemeDraftModelLJJIJ != null) {
            C0TP1 c0tp1 = new C0TP1(videoPublishEditModel2);
            ContextModel context = awemeDraftModelLJJIJ.getContext();
            if (context != null) {
                c0tp1.LIZ.setEditContextModel((EditContextModel) GsonUtil.fromJson(GsonUtil.toJson(context), EditContextModel.class));
            }
            C0TP6 c0tp6 = new C0TP6(videoPublishEditModel2);
            DuetModel duet = awemeDraftModelLJJIJ.getDuet();
            if (duet == null) {
                c0tp6.LIZ.setEditDuetModel(null);
            } else {
                c0tp6.LIZ.setEditDuetModel((EditDuetModel) GsonUtil.fromJson(GsonUtil.toJson(duet), EditDuetModel.class));
            }
            new InterfaceC749250TKm<RedPacketModel>(videoPublishEditModel2) { // from class: X.0TNn
                public final VideoPublishEditModel LIZ;

                {
                    Intrinsics.checkNotNullParameter(videoPublishEditModel2, "model");
                    this.LIZ = videoPublishEditModel2;
                }

                @Override // X.InterfaceC749250TKm
                /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
                public final void LJ(RedPacketModel redPacketModel) {
                    if (redPacketModel == null) {
                        return;
                    }
                    this.LIZ.redPacketInfo = redPacketModel.getRedPacketInfo();
                    C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("convertFromDraft redPacketInfo=");
                    sb2.append(this.LIZ.redPacketInfo);
                    sb2.append(" stack=");
                    sb2.append(Log.getStackTraceString(new Throwable("redpacket")));
                    C1G59.LJIILJJIL(c1776250wDM, "redpacket", StringBuilderCache.release(sb2));
                }
            }.LJ(awemeDraftModelLJJIJ.getRedPacket());
            final VideoModel video = awemeDraftModelLJJIJ.getVideo();
            final ContextModel context2 = awemeDraftModelLJJIJ.getContext();
            new InterfaceC749250TKm<ImportModel>(videoPublishEditModel2, awemeDraft, video, context2) { // from class: X.0TO3
                public final VideoPublishEditModel LIZ;
                public final AwemeDraft LIZIZ;
                public final VideoModel LIZJ;
                public final ContextModel LIZLLL;

                @Override // X.InterfaceC749250TKm
                /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
                public final void LJ(ImportModel importModel) {
                    boolean z;
                    boolean z2;
                    boolean z3;
                    ImportModel importModel2;
                    if (importModel == null) {
                        return;
                    }
                    this.LIZ.setEditImportModel((EditImportModel) C2325508x8.LIZ(C2325508x8.LIZJ(importModel), EditImportModel.class));
                    List<AVMusic> listLJLJLJ = null;
                    if (!importModel.isStickPointMode()) {
                        this.LIZ.getEditImportModel().setAiCutData(null);
                    }
                    EditImportModel editImportModel = this.LIZ.getEditImportModel();
                    if (importModel.getFrom() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    editImportModel.setFromCut(z);
                    EditImportModel editImportModel2 = this.LIZ.getEditImportModel();
                    if (importModel.getFrom() == 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    editImportModel2.setFromMultiCut(z2);
                    if (importModel.getVideoImageMixFastImportData() != null && this.LIZ.getEditImportModel().isFastImport() && importModel.getVideoCount() > 0 && importModel.getPhotoCount() > 0) {
                        EditImportModel editImportModel3 = this.LIZ.getEditImportModel();
                        VideoImageMixFastImportData videoImageMixFastImportData = importModel.getVideoImageMixFastImportData();
                        Intrinsics.checkNotNull(videoImageMixFastImportData);
                        editImportModel3.setVideoImageMixFastImportData(videoImageMixFastImportData);
                    }
                    EditImportModel editImportModel4 = this.LIZ.getEditImportModel();
                    if (this.LIZIZ.LLJJIJIIJIL() && (importModel2 = this.LIZIZ.LJJIJ().getImport()) != null && importModel2.getEnableDraftReSync()) {
                        String str = C1900810zSG.LIZ;
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    editImportModel4.setEnableMusicSyncMode(z3);
                    VideoPublishEditModel videoPublishEditModel3 = this.LIZ;
                    C750150TNy c750150TNyLJJJJI = this.LIZIZ.LJJJJI();
                    if (c750150TNyLJJJJI != null) {
                        listLJLJLJ = c750150TNyLJJJJI.LJLJLJ();
                    }
                    videoPublishEditModel3.musicSyncMusicList = listLJLJLJ;
                    this.LIZ.setImageAlbumData(importModel.getImageData());
                    VideoModel videoModel = this.LIZJ;
                    if (videoModel != null && videoModel.isFastImportVideo()) {
                        this.LIZ.getEditImportModel().setFastImport(true);
                    }
                    ContextModel contextModel = this.LIZLLL;
                    if (contextModel != null && Intrinsics.areEqual(contextModel.getEnableMusicSync(), Boolean.TRUE)) {
                        this.LIZ.getEditImportModel().setEnableDraftReSync(true);
                    }
                    ContextModel contextModel2 = this.LIZLLL;
                    if (contextModel2 != null && Intrinsics.areEqual(contextModel2.getMusicSyncMode(), Boolean.TRUE)) {
                        this.LIZ.getEditImportModel().setMusicSyncMode(true);
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(videoPublishEditModel2, "model");
                    Intrinsics.checkNotNullParameter(awemeDraft, "draft");
                    this.LIZ = videoPublishEditModel2;
                    this.LIZIZ = awemeDraft;
                    this.LIZJ = video;
                    this.LIZLLL = context2;
                }
            }.LJ(awemeDraftModelLJJIJ.getImport());
            new InterfaceC749250TKm<MVModel>(videoPublishEditModel2) { // from class: X.0TVn
                public final VideoPublishEditModel LIZ;

                {
                    Intrinsics.checkNotNullParameter(videoPublishEditModel2, "model");
                    this.LIZ = videoPublishEditModel2;
                }

                @Override // X.InterfaceC749250TKm
                /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
                public final void LJ(MVModel mVModel) {
                    if (mVModel == null) {
                        return;
                    }
                    this.LIZ.uploadMiscInfoStruct = mVModel.getMiscInfo();
                    this.LIZ.isPhotoMvMusic = mVModel.isPhotoMvMusic();
                    this.LIZ.isPhotoMvMode1080p = mVModel.isPhotoMvMode1080p();
                    this.LIZ.classicsMvModeResolution = mVModel.getClassicsMvModeResolution();
                    this.LIZ.mvCreateVideoData = mVModel.getMvCreateVideoData();
                    this.LIZ.mvEntrance = mVModel.getMvEntrance();
                    VideoPublishEditModel videoPublishEditModel3 = this.LIZ;
                    MvMobData mvMobData = new MvMobData(null, null, null, null, null, null);
                    mvMobData.setMvSource(mVModel.getMvSource());
                    mvMobData.setMvLocation(mVModel.getMvLocation());
                    mvMobData.setMvTab(mVModel.getMvTab());
                    mvMobData.setMvRequestId(mVModel.getMvRequestId());
                    mvMobData.setVideocutGroupId(mVModel.getVideocutGroupId());
                    videoPublishEditModel3.mvMobData = mvMobData;
                }
            }.LJ(awemeDraftModelLJJIJ.getMv());
            new C0TO6(videoPublishEditModel2, awemeDraftModelLJJIJ.getVideo()).LJ(awemeDraftModelLJJIJ.getMusic());
            C750350TOs c750350TOs = new C750350TOs(videoPublishEditModel2);
            CutSameModel cutsame = awemeDraftModelLJJIJ.getCutsame();
            if (cutsame != null) {
                c750350TOs.LIZ.setCutSameResolutionFlag(cutsame.getCutsameResolutionFlag());
                c750350TOs.LIZ.setCutSameEditData(AwemeDraftExtension.LJJIII(cutsame));
            }
            new InterfaceC749250TKm<SecurityModel>(videoPublishEditModel2) { // from class: X.0TOC
                public final VideoPublishEditModel LIZ;

                {
                    Intrinsics.checkNotNullParameter(videoPublishEditModel2, "model");
                    this.LIZ = videoPublishEditModel2;
                }

                @Override // X.InterfaceC749250TKm
                /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
                public final void LJ(SecurityModel securityModel) {
                    boolean zBooleanValue;
                    CreationParamsConfig creationParamsConfig;
                    if (securityModel == null) {
                        return;
                    }
                    String strLIZIZ = C2268221DjV.LIZ().LJJIJL().LIZIZ(this.LIZ.getEditContextModel().getCreationId(), null);
                    if (this.LIZ.getCreationParamsConfig() == null) {
                        this.LIZ.setCreationParamsConfig(new CreationParamsConfig());
                    }
                    CreationParamsConfig creationParamsConfig2 = this.LIZ.getCreationParamsConfig();
                    if (creationParamsConfig2 != null) {
                        creationParamsConfig2.setPhotoExtractOriginFramePath(securityModel.getShootPhotoFramePath());
                    }
                    this.LIZ.extractFramesModel = securityModel.getExtractFramesModel();
                    VideoPublishEditModel videoPublishEditModel3 = this.LIZ;
                    Boolean needUploadAudioFrames = securityModel.getNeedUploadAudioFrames();
                    if (needUploadAudioFrames != null) {
                        zBooleanValue = needUploadAudioFrames.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    videoPublishEditModel3.setNeedUploadAudioFrame(zBooleanValue);
                    String secondShootPhotoFramePath = securityModel.getSecondShootPhotoFramePath();
                    if (secondShootPhotoFramePath != null && secondShootPhotoFramePath.length() != 0 && (creationParamsConfig = this.LIZ.getCreationParamsConfig()) != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(strLIZIZ);
                        sb2.append(securityModel.getSecondShootPhotoFramePath());
                        creationParamsConfig.setPhotoExtractOriginSubFramePath(StringBuilderCache.release(sb2));
                    }
                }
            }.LJ(awemeDraftModelLJJIJ.getSecurity());
            C750470TPe c750470TPe = new C750470TPe(videoPublishEditModel2);
            FilterModel filter = awemeDraftModelLJJIJ.getFilter();
            if (filter != null) {
                c750470TPe.LIZ.setFilterModel(filter);
            }
            C750530TPk c750530TPk = new C750530TPk(videoPublishEditModel2);
            LiveModel live = awemeDraftModelLJJIJ.getLive();
            if (live != null) {
                c750530TPk.LIZ.livePublishModel = live;
            }
            final LiveModel live2 = awemeDraftModelLJJIJ.getLive();
            new InterfaceC749250TKm<CommerceModel>(videoPublishEditModel2, live2) { // from class: X.0TOB
                public final VideoPublishEditModel LIZ;
                public final LiveModel LIZIZ;

                @Override // X.InterfaceC749250TKm
                /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
                public final void LJ(CommerceModel commerceModel) {
                    String publicMissionParam;
                    if (commerceModel == null) {
                        return;
                    }
                    String commerceData = commerceModel.getCommerceData();
                    if (commerceData != null && commerceData.length() != 0) {
                        this.LIZ.setCommerceModel(C2268221DjV.LIZ().getCommerceService().buildCommerceModel(commerceModel.getCommerceData(), this.LIZIZ));
                        return;
                    }
                    LiveModel liveModel = this.LIZIZ;
                    if (liveModel != null && (publicMissionParam = liveModel.getPublicMissionParam()) != null && publicMissionParam.length() != 0) {
                        try {
                            LiveModel liveModel2 = this.LIZIZ;
                            Intrinsics.checkNotNull(liveModel2);
                            JSONObject jSONObject = new JSONObject(liveModel2.getPublicMissionParam());
                            String strOptString = jSONObject.optString("nationalTask");
                            String strOptString2 = jSONObject.optString("avChallenge");
                            if (TextUtils.isEmpty(strOptString) && TextUtils.isEmpty(strOptString2)) {
                                this.LIZ.setCommerceModel(C2268221DjV.LIZ().getCommerceService().buildCommerceModel(this.LIZIZ.getPublicMissionParam(), null));
                                return;
                            } else {
                                this.LIZ.setCommerceModel(C757470Tgk.LIZIZ(strOptString, strOptString2, commerceModel));
                                return;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.dr.com288", "rec20foldr", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            return;
                        }
                    }
                    this.LIZ.setCommerceModel(commerceModel);
                }

                {
                    Intrinsics.checkNotNullParameter(videoPublishEditModel2, "model");
                    this.LIZ = videoPublishEditModel2;
                    this.LIZIZ = live2;
                }
            }.LJ(awemeDraftModelLJJIJ.getCommerce());
            new C750490TPg(videoPublishEditModel2).LIZ.setSmartVideoModel(awemeDraftModelLJJIJ.getSmartVideo());
            new InterfaceC749250TKm<VideoModel>(videoPublishEditModel2) { // from class: X.0TNd
                public final VideoPublishEditModel LIZ;

                {
                    Intrinsics.checkNotNullParameter(videoPublishEditModel2, "model");
                    this.LIZ = videoPublishEditModel2;
                }

                @Override // X.InterfaceC749250TKm
                /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
                public final void LJ(VideoModel videoModel) {
                    if (videoModel == null) {
                        return;
                    }
                    this.LIZ.isMuted = videoModel.getVideoMuted();
                    this.LIZ.autoEnhanceOn = videoModel.getAutoEnhanceOn();
                    this.LIZ.aspectRatioContext = videoModel.getAspectRatioData();
                    this.LIZ.autoEnhanceType = videoModel.getAutoEnhanceType();
                    this.LIZ.audioAecDelayTime = videoModel.getAudioAecDelayTime();
                    this.LIZ.duration = Long.valueOf(videoModel.getDuration());
                    this.LIZ.setVideoLength((int) videoModel.getVideoLength());
                    VideoPublishEditModel videoPublishEditModel3 = this.LIZ;
                    boolean z = true;
                    if (!videoModel.isNewComerVideo()) {
                        z = false;
                    }
                    videoPublishEditModel3.isNewComerVideo = z;
                    this.LIZ.setDynamicRecorder(videoModel.isDynamicRecorder());
                    Workspace workspaceLIZ = C749730TMi.LIZ(this.LIZ);
                    this.LIZ.mEncodedAudioOutputFile = videoModel.getEncodeAudioOutputFile();
                    this.LIZ.mOutputFile = videoModel.getOutputFile();
                    this.LIZ.mParallelUploadOutputFile = videoModel.getParallelUploadOutputFile();
                    if (TextUtils.isEmpty(this.LIZ.mEncodedAudioOutputFile)) {
                        this.LIZ.mEncodedAudioOutputFile = workspaceLIZ.KR().getPath();
                    }
                    if (TextUtils.isEmpty(this.LIZ.mOutputFile)) {
                        this.LIZ.mOutputFile = workspaceLIZ.NR().getPath();
                    }
                    if (TextUtils.isEmpty(this.LIZ.mParallelUploadOutputFile)) {
                        this.LIZ.mParallelUploadOutputFile = workspaceLIZ.Qn().getPath();
                    }
                    this.LIZ.mDurationMode = Intrinsics.areEqual(videoModel.getDurationmode(), Boolean.TRUE);
                    this.LIZ.mHardEncode = videoModel.getHardEncode();
                    if (videoModel.getVideoPartMetadata() != null) {
                        try {
                            this.LIZ.metadataMap = (Map) CreativeNetworkFactory.LIZLLL().fromJson(videoModel.getVideoPartMetadata(), new TypeToken<ConcurrentHashMap<String, Object>>() { // from class: X.0ArK
                            }.getType());
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.dr.vid229", "con1fdr", "java/lang/Exception", ProfileManager.VERSION);
                            CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
                            EnsureManager.ensureNotReachHere(e, "error happend when loading videoPartMetadata");
                        }
                    }
                }
            }.LJ(awemeDraftModelLJJIJ.getVideo());
            C747960TFn c747960TFn = new C747960TFn(videoPublishEditModel2);
            PermissionModel permission = awemeDraftModelLJJIJ.getPermission();
            if (permission != null) {
                c747960TFn.LIZ.setEditPermissionModel((EditPermissionModel) GsonUtil.fromJson(GsonUtil.toJson(permission), EditPermissionModel.class), AwemePermissionModifierTag.OLD_DRAFT_INIT);
            }
            C0TN5 c0tn5 = new C0TN5(videoPublishEditModel2);
            GameModel game = awemeDraftModelLJJIJ.getGame();
            if (game != null) {
                EditGameModel editGameModel = c0tn5.LIZ.getEditGameModel();
                editGameModel.setGame(game.isGame());
                editGameModel.setScore(game.getScore());
            }
            awemeDraftModelLJJIJ.getCutsame();
            C0TKS c0tks = new C0TKS(videoPublishEditModel2);
            ShareModel share = awemeDraftModelLJJIJ.getShare();
            if (share != null) {
                c0tks.LIZ.setShareModel((EditShareModel) C2325508x8.LIZ(C2325508x8.LIZJ(share), EditShareModel.class));
            }
            new InterfaceC749250TKm<POIModel>(videoPublishEditModel2) { // from class: X.0TOP
                public final VideoPublishEditModel LIZ;

                {
                    Intrinsics.checkNotNullParameter(videoPublishEditModel2, "model");
                    this.LIZ = videoPublishEditModel2;
                }

                @Override // X.InterfaceC749250TKm
                /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
                public final void LJ(POIModel pOIModel) {
                    if (pOIModel == null) {
                        return;
                    }
                    String poiId = pOIModel.getPoiId();
                    if (poiId != null && poiId.length() != 0) {
                        this.LIZ.setPOIModel(C2268221DjV.LIZ().getPoiService().LJIIL(pOIModel, pOIModel.getPoiId()));
                    } else if (!C20832416Xf.LJFF(pOIModel)) {
                        this.LIZ.setPOIModel(pOIModel);
                    }
                    this.LIZ.savedLocation = pOIModel.getSaveLocation();
                    if (C0TRM.LJII()) {
                        this.LIZ.poiData = pOIModel.getPoiData();
                    } else {
                        this.LIZ.poiData = "";
                    }
                }
            }.LJ(awemeDraftModelLJJIJ.getPoi());
            new InterfaceC749250TKm<ChallengeModel>(awemeDraft, videoPublishEditModel2) { // from class: X.0TOJ
                public final AwemeDraft LIZ;
                public final VideoPublishEditModel LIZIZ;

                @Override // X.InterfaceC749250TKm
                /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
                public final void LJ(ChallengeModel challengeModel) {
                    ChallengeModel challenge;
                    ChallengeCenter challengeCenter;
                    List<AVChallenge> challenges;
                    AVChallenge aVChallengeApply;
                    String taskId;
                    NationalTask nationalTask;
                    Challenge recordChallenge;
                    AVChallenge aVChallengeApply2;
                    if (challengeModel == null) {
                        return;
                    }
                    VideoPublishEditModel videoPublishEditModel3 = this.LIZIZ;
                    EditChallengeModel editChallengeModel = new EditChallengeModel();
                    editChallengeModel.setChallengeList(challengeModel.getChallengeList());
                    editChallengeModel.setStickerChallenge(challengeModel.getStickerChallenge());
                    if (challengeModel.getRecordChallenge() != null) {
                        C1346840l2l c1346840l2l = C1346840l2l.a;
                        Challenge recordChallenge2 = challengeModel.getRecordChallenge();
                        if (recordChallenge2 != null) {
                            aVChallengeApply2 = c1346840l2l.apply(recordChallenge2);
                        } else {
                            aVChallengeApply2 = null;
                        }
                        editChallengeModel.setChallengeFromChallengePage(aVChallengeApply2);
                    }
                    AwemeDraft awemeDraft2 = this.LIZ;
                    if (awemeDraft2 != null) {
                        if (!TextUtils.equals(awemeDraft2.LJLZ(), "challenge") && !TextUtils.equals(awemeDraft2.LJLZ(), "openDynamicRecord") && !TextUtils.equals(awemeDraft2.LJLZ(), "challenge_detail")) {
                            C701580RXd.LIZ = null;
                        } else if (awemeDraft2.LJJIJ() != null && awemeDraft2.LJJIJ().getChallenge() != null) {
                            C1346840l2l c1346840l2l2 = C1346840l2l.a;
                            ChallengeModel challenge2 = awemeDraft2.LJJIJ().getChallenge();
                            if (((challenge2 != null && (recordChallenge = challenge2.getRecordChallenge()) != null && (aVChallengeApply = c1346840l2l2.apply(recordChallenge)) != null) || ((challenge = awemeDraft2.LJJIJ().getChallenge()) != null && (challengeCenter = challenge.getChallengeCenter()) != null && (challenges = challengeCenter.getChallenges()) != null && (aVChallengeApply = (AVChallenge) CollectionsKt___CollectionsKt.firstOrNull((List) challenges)) != null)) && C701580RXd.LIZ == null && aVChallengeApply.isCommerce) {
                                Serializable serializable = aVChallengeApply.getExtras().get("extra_key_national_task");
                                if ((serializable instanceof NationalTask) && (nationalTask = (NationalTask) serializable) != null) {
                                    taskId = nationalTask.getTaskId();
                                } else {
                                    taskId = null;
                                }
                                if (!TextUtils.isEmpty(taskId)) {
                                    C701580RXd.LIZ = aVChallengeApply;
                                }
                            }
                        }
                    }
                    if (challengeModel.getChallengeCenter() == null) {
                        editChallengeModel.setChallengeCenter(new ChallengeCenter(new ArrayList(), new HashMap()));
                        ChallengeCenter challengeCenter2 = editChallengeModel.getChallengeCenter();
                        Intrinsics.checkNotNull(challengeCenter2);
                        challengeCenter2.offerChallenges(IChallengeCenter.Type.UNKNOWN, IChallengeCenter.Status.UNKNOWN, null);
                    } else {
                        editChallengeModel.setChallengeCenter(challengeModel.getChallengeCenter());
                    }
                    videoPublishEditModel3.setEditChallengeModel(editChallengeModel);
                }

                {
                    Intrinsics.checkNotNullParameter(awemeDraft, "draft");
                    Intrinsics.checkNotNullParameter(videoPublishEditModel2, "model");
                    this.LIZ = awemeDraft;
                    this.LIZIZ = videoPublishEditModel2;
                }
            }.LJ(awemeDraftModelLJJIJ.getChallenge());
            C0TNG c0tng = new C0TNG(videoPublishEditModel2);
            TranscodingModel transcoding = awemeDraftModelLJJIJ.getTranscoding();
            if (transcoding != null) {
                c0tng.LIZ.setTranscodingModel(transcoding);
            }
            C0TPL c0tpl = new C0TPL(videoPublishEditModel2);
            AudioModel audio = awemeDraftModelLJJIJ.getAudio();
            if (audio != null) {
                c0tpl.LIZ.audioTrack = audio.getAudioTrack();
            }
            C750410TOy c750410TOy = new C750410TOy(videoPublishEditModel2);
            StoryModel story = awemeDraftModelLJJIJ.getStory();
            if (story != null) {
                c750410TOy.LIZ.texts = story.getTexts();
                c750410TOy.LIZ.usePaint = Intrinsics.areEqual(story.getUsepaint(), Boolean.TRUE);
            }
            C750320TOp c750320TOp = new C750320TOp(videoPublishEditModel2);
            MicroApp microApp = awemeDraftModelLJJIJ.getMicroApp();
            if (microApp != null) {
                c750320TOp.LIZ.microAppId = microApp.getMicroAppId();
                c750320TOp.LIZ.microAppModel = microApp.getMicroAppModel();
                c750320TOp.LIZ.microAppExtraInfo = microApp.getMicroAppExtraInfo();
            }
            C0TPQ c0tpq = new C0TPQ(videoPublishEditModel2);
            UgModel ug = awemeDraftModelLJJIJ.getUg();
            if (ug != null) {
                c0tpq.LIZ.ugData = ug.getUgData();
            }
            C0TPS c0tps = new C0TPS(videoPublishEditModel2);
            SocialData social = awemeDraftModelLJJIJ.getSocial();
            if (social != null) {
                c0tps.LIZ.setSocialData(social);
            }
            C0TPN c0tpn = new C0TPN(videoPublishEditModel2);
            TechModel tech = awemeDraftModelLJJIJ.getTech();
            if (tech != null) {
                c0tpn.LIZ.techData = tech.getTechData();
            }
            C0TPM c0tpm = new C0TPM(videoPublishEditModel2);
            GlobalModel global = awemeDraftModelLJJIJ.getGlobal();
            if (global != null) {
                c0tpm.LIZ.globalData = global.getGlobalData();
            }
            C0TPO c0tpo = new C0TPO(videoPublishEditModel2);
            ReactionModel reactionModel = awemeDraftModelLJJIJ.getReactionModel();
            if (reactionModel != null) {
                c0tpo.LIZ.reactionParams = reactionModel.getReactionparams();
            }
            new InterfaceC749250TKm<BeautyModel>(videoPublishEditModel2) { // from class: X.0TNA
                public final VideoPublishEditModel LIZ;

                {
                    Intrinsics.checkNotNullParameter(videoPublishEditModel2, "model");
                    this.LIZ = videoPublishEditModel2;
                }

                @Override // X.InterfaceC749250TKm
                /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
                public final void LJ(BeautyModel beautyModel) {
                    BeautyModel beautyModel2 = beautyModel;
                    VideoPublishEditModel videoPublishEditModel3 = this.LIZ;
                    if (beautyModel2 == null) {
                        beautyModel2 = new BeautyModel(null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), null, new ArrayList(), 0, 0, -1, new ArrayList(), null);
                    }
                    videoPublishEditModel3.setBeautyModel(beautyModel2);
                }
            }.LJ(awemeDraftModelLJJIJ.getBeauty());
            C0TPX c0tpx = new C0TPX(videoPublishEditModel2);
            NearbyModel nearby = awemeDraftModelLJJIJ.getNearby();
            if (nearby != null) {
                c0tpx.LIZ.nearbyModel = nearby;
            }
            C0TPZ c0tpz = new C0TPZ(videoPublishEditModel2);
            TextModeModel textmode = awemeDraftModelLJJIJ.getTextmode();
            if (textmode != null) {
                c0tpz.LIZ.isTextMode = textmode.isTextMode();
            }
            final DraftModel draft = awemeDraftModelLJJIJ.getDraft();
            new InterfaceC749250TKm<ReportModel>(videoPublishEditModel2, draft) { // from class: X.0Rj9
                public final VideoPublishEditModel LIZ;
                public final DraftModel LIZIZ;

                @Override // X.InterfaceC749250TKm
                /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
                public final void LJ(ReportModel reportModel) {
                    int draftId;
                    Integer draftIdForReport;
                    if (reportModel == null) {
                        return;
                    }
                    EditReportModel editReportModel = (EditReportModel) GsonUtil.fromJson(GsonUtil.toJson(reportModel), EditReportModel.class);
                    String contentSource = reportModel.getContentSource();
                    if (contentSource == null) {
                        contentSource = "shoot";
                    }
                    editReportModel.setContentSource(contentSource);
                    String contentType = reportModel.getContentType();
                    if (contentType == null) {
                        contentType = UGCMonitor.TYPE_VIDEO;
                    }
                    editReportModel.setContentType(contentType);
                    editReportModel.setShootEnterFrom(reportModel.getShootEnterFrom());
                    DraftModel draftModel = this.LIZIZ;
                    if (draftModel != null && draftModel.getDraftIdForReport() != null && ((draftIdForReport = this.LIZIZ.getDraftIdForReport()) == null || draftIdForReport.intValue() != 0)) {
                        Integer draftIdForReport2 = this.LIZIZ.getDraftIdForReport();
                        Intrinsics.checkNotNull(draftIdForReport2);
                        draftId = draftIdForReport2.intValue();
                    } else {
                        draftId = editReportModel.getDraftId();
                    }
                    editReportModel.setDraftId(draftId);
                    String nonCommerceAnchorStr = reportModel.getNonCommerceAnchorStr();
                    if (nonCommerceAnchorStr != null && !StringsKt__StringsKt.isBlank(nonCommerceAnchorStr)) {
                        editReportModel.setNonCommerceAnchor((Anchor) GsonUtil.fromJson(reportModel.getNonCommerceAnchorStr(), Anchor.class));
                    }
                    editReportModel.setTemplateParams(reportModel.getTemplateParams());
                    editReportModel.setPublishTrackJson(reportModel.getPublishTrackJson());
                    Intrinsics.checkNotNull(editReportModel);
                    EditReportModel editReportModel2 = this.LIZ.getEditReportModel();
                    Intrinsics.checkNotNullExpressionValue(editReportModel2, "getEditReportModel(...)");
                    if (TextUtils.isEmpty(editReportModel.getEnterMethod()) && !TextUtils.isEmpty(editReportModel2.getEnterMethod())) {
                        editReportModel.setEnterMethod(editReportModel2.getEnterMethod());
                    }
                    this.LIZ.setEditReportModel(editReportModel);
                }

                {
                    Intrinsics.checkNotNullParameter(videoPublishEditModel2, "model");
                    this.LIZ = videoPublishEditModel2;
                    this.LIZIZ = draft;
                }
            }.LJ(awemeDraftModelLJJIJ.getReport());
            new InterfaceC749250TKm<PropModel>(videoPublishEditModel2) { // from class: X.0TMO
                public final VideoPublishEditModel LIZ;

                {
                    Intrinsics.checkNotNullParameter(videoPublishEditModel2, "model");
                    this.LIZ = videoPublishEditModel2;
                }

                @Override // X.InterfaceC749250TKm
                /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
                public final void LJ(PropModel propModel) {
                    int iIntValue;
                    String[] strArr;
                    double[] doubleArray;
                    List<Boolean> segUserCher;
                    List<Double> duration;
                    List<String> matrix;
                    if (propModel == null) {
                        return;
                    }
                    this.LIZ.fromPropEffectId = propModel.getFromPropId();
                    VideoPublishEditModel videoPublishEditModel3 = this.LIZ;
                    String strIsDefaultProp = propModel.isDefaultProp();
                    String str = "0";
                    if (strIsDefaultProp == null) {
                        strIsDefaultProp = "0";
                    }
                    videoPublishEditModel3.isDefaultProp = strIsDefaultProp;
                    this.LIZ.multiSegmentPropClipsInfo = propModel.getMultiSegmentPropClipsInfo();
                    if (propModel.getCherEffectParam() != null) {
                        VideoPublishEditModel videoPublishEditModel4 = this.LIZ;
                        boolean[] booleanArray = null;
                        ClientCherEffectParam clientCherEffectParam = new ClientCherEffectParam(null, null, null);
                        DraftCherEffectParam cherEffectParam = propModel.getCherEffectParam();
                        if (cherEffectParam != null && (matrix = cherEffectParam.getMatrix()) != null) {
                            strArr = (String[]) matrix.toArray(new String[0]);
                        } else {
                            strArr = null;
                        }
                        clientCherEffectParam.setMatrix(strArr);
                        DraftCherEffectParam cherEffectParam2 = propModel.getCherEffectParam();
                        if (cherEffectParam2 != null && (duration = cherEffectParam2.getDuration()) != null) {
                            doubleArray = CollectionsKt___CollectionsKt.toDoubleArray(duration);
                        } else {
                            doubleArray = null;
                        }
                        clientCherEffectParam.setDuration(doubleArray);
                        DraftCherEffectParam cherEffectParam3 = propModel.getCherEffectParam();
                        if (cherEffectParam3 != null && (segUserCher = cherEffectParam3.getSegUserCher()) != null) {
                            booleanArray = CollectionsKt___CollectionsKt.toBooleanArray(segUserCher);
                        }
                        clientCherEffectParam.setSegUseCher(booleanArray);
                        videoPublishEditModel4.veCherEffectParam = clientCherEffectParam;
                    }
                    this.LIZ.fromPropEffectParentId = propModel.getFromPropEffectParentId();
                    this.LIZ.setStickerInfo(propModel.getStickerinfo());
                    VideoPublishEditModel videoPublishEditModel5 = this.LIZ;
                    Integer propCardPosition = propModel.getPropCardPosition();
                    if (propCardPosition != null) {
                        iIntValue = propCardPosition.intValue();
                    } else {
                        iIntValue = 1;
                    }
                    videoPublishEditModel5.setPropCardPosition(iIntValue);
                    VideoPublishEditModel videoPublishEditModel6 = this.LIZ;
                    String strIsDefaultContent = propModel.isDefaultContent();
                    if (strIsDefaultContent == null) {
                        strIsDefaultContent = "0";
                    }
                    videoPublishEditModel6.isDefaultContent = strIsDefaultContent;
                    VideoPublishEditModel videoPublishEditModel7 = this.LIZ;
                    String strIsFromDiyProp = propModel.isFromDiyProp();
                    if (strIsFromDiyProp == null) {
                        strIsFromDiyProp = "0";
                    }
                    videoPublishEditModel7.isFromDiyProp = strIsFromDiyProp;
                    this.LIZ.fromCustomizedPropId = propModel.getFromCustomizedId();
                    this.LIZ.plusIconType = propModel.getStoryGuidePlusIconType();
                    this.LIZ.propProvider = propModel.getPropProvider();
                    VideoPublishEditModel videoPublishEditModel8 = this.LIZ;
                    String propZipSize = propModel.getPropZipSize();
                    if (propZipSize != null) {
                        str = propZipSize;
                    }
                    videoPublishEditModel8.propZipSize = str;
                    this.LIZ.setEditInsertPropParam(propModel.getEditInsertPropParam());
                }
            }.LJ(awemeDraftModelLJJIJ.getProp());
            C750360TOt c750360TOt = new C750360TOt(videoPublishEditModel2);
            SmartMovieModel smartMovieModel = awemeDraftModelLJJIJ.getSmartMovieModel();
            if (smartMovieModel != null) {
                c750360TOt.LIZ.smartMovieSelectedMedia = new ArrayList<>(smartMovieModel.getSmSelectedMedia());
                c750360TOt.LIZ.nleDraftPath = smartMovieModel.getNleDraftPath();
            }
            C0TPY c0tpy = new C0TPY(videoPublishEditModel2);
            SmartScanModel smartScanModel = awemeDraftModelLJJIJ.getSmartScanModel();
            if (smartScanModel != null) {
                c0tpy.LIZ.isSmartScan = smartScanModel.isSmartScan();
            }
            new InterfaceC749250TKm<DyLiteParams>(videoPublishEditModel2) { // from class: X.0RG7
                public final VideoPublishEditModel LIZ;

                {
                    Intrinsics.checkNotNullParameter(videoPublishEditModel2, "model");
                    this.LIZ = videoPublishEditModel2;
                }

                @Override // X.InterfaceC749250TKm
                /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
                public final void LJ(DyLiteParams dyLiteParams) {
                    if (dyLiteParams == null) {
                        return;
                    }
                    VideoPublishEditModel videoPublishEditModel3 = this.LIZ;
                    DyLiteParams dyLiteParams2 = new DyLiteParams(null, null, null);
                    dyLiteParams2.setThemeRecord(dyLiteParams.isThemeRecord());
                    dyLiteParams2.setThemeName(dyLiteParams.getThemeName());
                    dyLiteParams2.setLiteRedPacketTabType(dyLiteParams.getLiteRedPacketTabType());
                    videoPublishEditModel3.dyliteParamsImpl = dyLiteParams2;
                }
            }.LJ(awemeDraftModelLJJIJ.getDyLiteParams());
            new InterfaceC749250TKm<List<? extends ImageTemplateData>>(videoPublishEditModel2) { // from class: X.0TOg
                public final VideoPublishEditModel LIZ;

                {
                    Intrinsics.checkNotNullParameter(videoPublishEditModel2, "model");
                    this.LIZ = videoPublishEditModel2;
                }

                @Override // X.InterfaceC749250TKm
                /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
                public final void LJ(List<? extends ImageTemplateData> t2) {
                    Intrinsics.checkNotNullParameter(t2, "t");
                    if (t2.isEmpty()) {
                        this.LIZ.setImageTemplateModel(null);
                        return;
                    }
                    VideoPublishEditModel videoPublishEditModel3 = this.LIZ;
                    ImageTemplateData imageTemplateData = (ImageTemplateData) CollectionsKt___CollectionsKt.first((List) t2);
                    videoPublishEditModel3.setImageTemplateModel(new ImageTemplateModel(imageTemplateData.getImageTemplateId(), imageTemplateData.getMediaId(), imageTemplateData.getOriginImgPath(), imageTemplateData.getUniqueid(), imageTemplateData.getEditDataPath(), null));
                }
            }.LJ(awemeDraftModelLJJIJ.getImageTemplateData());
            new InterfaceC749250TKm<ShootModel>(videoPublishEditModel2, awemeDraftModelLJJIJ) { // from class: X.0TN0
                public final VideoPublishEditModel LIZ;

                @Override // X.InterfaceC749250TKm
                /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
                public final void LJ(ShootModel shootModel) {
                    boolean zBooleanValue;
                    if (shootModel == null) {
                        return;
                    }
                    this.LIZ.mVideoSegmentsDesc = shootModel.getVideoSegmentsdesc();
                    this.LIZ.pic2VideoSource = shootModel.getPic2videoSource();
                    this.LIZ.mCurFilterIds = shootModel.getCurFilterIds();
                    this.LIZ.mCurFilterLabels = shootModel.getCurFilerLabels();
                    VideoPublishEditModel videoPublishEditModel3 = this.LIZ;
                    Boolean supportRetake = shootModel.getSupportRetake();
                    if (supportRetake != null) {
                        zBooleanValue = supportRetake.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    videoPublishEditModel3.supportRetake = zBooleanValue;
                    this.LIZ.countDownModes = new ArrayList<>(shootModel.getCountDownModes());
                    this.LIZ.cameraIds = shootModel.getCameraIds();
                    this.LIZ.mCameraPosition = shootModel.getLastCameraPosition();
                    this.LIZ.mStickerID = VideoPublishEditModelExt.LJIILLIIL(shootModel.getStickerId());
                    this.LIZ.videoSpeed = shootModel.getVideoSpeed();
                    this.LIZ.cameraLensInfo = new ArrayList<>(shootModel.getCameraLensInfo());
                    this.LIZ.messageBubbleTexts = new ArrayList<>(shootModel.getMessageBubbleText());
                    this.LIZ.arTextList = new ArrayList<>(shootModel.getArText());
                    if (shootModel.getCustomizedPropId() != null && (!StringsKt__StringsKt.isBlank(r0))) {
                        CustomizedPropInfo customizedPropInfo = new CustomizedPropInfo();
                        customizedPropInfo.setTemplatePropId(shootModel.getTemplatePropId());
                        customizedPropInfo.setCustomizedPropId(shootModel.getCustomizedPropId());
                        customizedPropInfo.setCustomizedPropIconPath(shootModel.getCustomizedPropIconPath());
                        customizedPropInfo.setCustomizedPropPath(shootModel.getCustomizedPropPath());
                        customizedPropInfo.setDiyType(shootModel.getDiyType());
                        customizedPropInfo.setBusinessExtra(shootModel.getCustomizedBusinessExtra());
                        this.LIZ.mCustomizedPropInfo = CollectionsKt__CollectionsKt.arrayListOf(customizedPropInfo);
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(videoPublishEditModel2, "model");
                    Intrinsics.checkNotNullParameter(awemeDraftModelLJJIJ, "draftModel");
                    this.LIZ = videoPublishEditModel2;
                }
            }.LJ(awemeDraftModelLJJIJ.getShoot());
            C0TP3 c0tp3 = new C0TP3(videoPublishEditModel2);
            AdvanceEditorModel advanceEditorModel = awemeDraftModelLJJIJ.getAdvanceEditorModel();
            if (advanceEditorModel == null) {
                c0tp3.LIZ.setAdvanceEditorModel(null);
            } else {
                c0tp3.LIZ.setAdvanceEditorModel((AdvanceEditorModel) GsonUtil.fromJson(GsonUtil.toJson(advanceEditorModel), AdvanceEditorModel.class));
            }
            new QuickStoryDraftDataParser(videoPublishEditModel2).LJ(awemeDraftModelLJJIJ.getQuickStory());
            new C747840TFb(videoPublishEditModel2).LIZ.setRecordModel(awemeDraftModelLJJIJ.getRecordModel());
            C0TPJ c0tpj = new C0TPJ(videoPublishEditModel2);
            AudioAlgorithmModel audioAlgorithm = awemeDraftModelLJJIJ.getAudioAlgorithm();
            VideoPublishEditModel videoPublishEditModel3 = c0tpj.LIZ;
            if (audioAlgorithm == null) {
                audioAlgorithm = new AudioAlgorithmModel(null, null, 0);
            }
            videoPublishEditModel3.setAudioAlgoModel(audioAlgorithm);
            new InterfaceC749250TKm<OriginTextModel>(videoPublishEditModel2) { // from class: X.0TPc
                public final VideoPublishEditModel LIZ;

                {
                    Intrinsics.checkNotNullParameter(videoPublishEditModel2, "model");
                    this.LIZ = videoPublishEditModel2;
                }

                @Override // X.InterfaceC749250TKm
                /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
                public final void LJ(OriginTextModel originTextModel) {
                    if (originTextModel == null) {
                        this.LIZ.setOriginTextModel(null);
                        return;
                    }
                    VideoPublishEditModel videoPublishEditModel4 = this.LIZ;
                    EditOriginTextModel originTextModel2 = videoPublishEditModel4.getOriginTextModel();
                    if (originTextModel2 == null) {
                        originTextModel2 = new EditOriginTextModel();
                    }
                    originTextModel2.setBgColor(originTextModel.getBgColor());
                    originTextModel2.setTextColor(originTextModel.getTextColor());
                    originTextModel2.setContent(originTextModel.getContent());
                    originTextModel2.setBgEffectId(originTextModel.getBgEffectId());
                    originTextModel2.setInitType(originTextModel.getInitType());
                    originTextModel2.setHashtagText(originTextModel.getHashtagText());
                    originTextModel2.setPlaceholderText(originTextModel.getPlaceholderText());
                    originTextModel2.setTabType(originTextModel.getTabType());
                    videoPublishEditModel4.setOriginTextModel(originTextModel2);
                }
            }.LJ(awemeDraftModelLJJIJ.getOriginTextModel());
            C0TP0 c0tp0 = new C0TP0(videoPublishEditModel2);
            CaptionModel caption = awemeDraftModelLJJIJ.getCaption();
            if (caption != null) {
                c0tp0.LIZ.setCaptionModel((CaptionModel) GsonUtil.fromJson(GsonUtil.toJson(caption), CaptionModel.class));
            }
            new InterfaceC749250TKm<LivePhotoDraftModel>(videoPublishEditModel2) { // from class: X.0TWX
                public final VideoPublishEditModel LIZ;

                {
                    Intrinsics.checkNotNullParameter(videoPublishEditModel2, "model");
                    this.LIZ = videoPublishEditModel2;
                }

                @Override // X.InterfaceC749250TKm
                /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
                public final void LJ(LivePhotoDraftModel livePhotoDraftModel) {
                    if (livePhotoDraftModel == null) {
                        return;
                    }
                    LivePhotoDraftModel livePhotoDraftModel2 = (LivePhotoDraftModel) GsonUtil.fromJson(GsonUtil.toJson(livePhotoDraftModel), LivePhotoDraftModel.class);
                    if (this.LIZ.getLivePhotoDraftModel() == null) {
                        this.LIZ.setLivePhotoDraftModel(new LivePhotoDraftModel(0, "", "", "", "", null, null));
                    }
                    LivePhotoDraftModel livePhotoDraftModel3 = this.LIZ.getLivePhotoDraftModel();
                    Intrinsics.checkNotNull(livePhotoDraftModel3);
                    livePhotoDraftModel3.setImageSource(livePhotoDraftModel2.getImageSource());
                    livePhotoDraftModel3.setVideoSource(livePhotoDraftModel2.getVideoSource());
                    livePhotoDraftModel3.setEffectId(livePhotoDraftModel2.getEffectId());
                    livePhotoDraftModel3.setEffectPath(livePhotoDraftModel2.getEffectPath());
                    livePhotoDraftModel3.setMode(livePhotoDraftModel2.getMode());
                }
            }.LJ(awemeDraftModelLJJIJ.getLivePhotoDraftModel());
            new InterfaceC749250TKm<AIGCStickerModel>(videoPublishEditModel2) { // from class: X.0TOe
                public final VideoPublishEditModel LIZ;

                {
                    Intrinsics.checkNotNullParameter(videoPublishEditModel2, "model");
                    this.LIZ = videoPublishEditModel2;
                }

                @Override // X.InterfaceC749250TKm
                /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
                public final void LJ(AIGCStickerModel aIGCStickerModel) {
                    if (aIGCStickerModel == null) {
                        return;
                    }
                    AIGCStickerModel aIGCStickerModel2 = (AIGCStickerModel) GsonUtil.fromJson(GsonUtil.toJson(aIGCStickerModel), AIGCStickerModel.class);
                    VideoPublishEditModel videoPublishEditModel4 = this.LIZ;
                    if (videoPublishEditModel4.aigcStickerModel == null) {
                        videoPublishEditModel4.aigcStickerModel = new AIGCStickerModel("", 0, "", null, null, null, null, null, null, null, null, null);
                    }
                    AIGCStickerModel aIGCStickerModel3 = this.LIZ.aigcStickerModel;
                    if (aIGCStickerModel3 != null) {
                        Intrinsics.checkNotNull(aIGCStickerModel2);
                        C2313071FZe.LIZJ(aIGCStickerModel3, aIGCStickerModel2);
                    }
                }
            }.LJ(awemeDraftModelLJJIJ.getAigcStickerModel());
            C0TP5 c0tp5 = new C0TP5(videoPublishEditModel2);
            DemonstrationContent demonstrationContent = awemeDraftModelLJJIJ.getDemonstrationContent();
            if (demonstrationContent != null) {
                c0tp5.LIZ.setDemonstrationContent((DemonstrationContent) GsonUtil.fromJson(GsonUtil.toJson(demonstrationContent), DemonstrationContent.class));
            }
        }
        if (awemeDraft.LJJJJI() == null) {
            awemeDraft.LLLIL(new C750150TNy(0, 3, UUID.randomUUID().toString(), "", 0, false, false, 0, 0, null, null, false, "original", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, 0, null, 0, null, false, 0, null, null, null, null, null, null, false, false, "720*1280", null, null, null, 0, 0, 0, 0, 0, null, 0, null, null, -1, null, null, null, null, false, null, null, null, null, null, 0, 0, -1.0f, "", 0, false, true, null, false, null, null, null, null, null, null, true, 0, null, null, false, null, null, null, null, false, false, false, false, null, null, null, false, null, null, null, 0, false, -1, null, null, -1, null, false, false, null, null, null, 0, 0, null, null, false, 0, null, false, false, null, null, null, 0, 0, null, false, null, new C708660RkD("", "", 0, 0, "", 0, ""), null, 0, 0L, -1.0f, null, null, null, null, null, null, null, -1, false, null, -1, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, DraftSaveFrom.UNKNOWN.getUniqueCode(), false, false, null, null, null, null, null, null, null, null, null, null, false, null, null));
        }
        videoPublishEditModel2.nleContentPath = awemeDraft.LJLIL();
        videoPublishEditModel2.setNleData(awemeDraft.LJLILLLLZI());
        videoPublishEditModel2.setDraftEditTransferModel(new DraftEditTransferModel(awemeDraft.LJJIJIIJI(), AwemeDraftExtension.LJIIJJI(awemeDraft)));
        C750150TNy c750150TNyLJJJJI = awemeDraft.LJJJJI();
        Intrinsics.checkNotNull(c750150TNyLJJJJI);
        videoPublishEditModel2.isFromAppletPublish = Boolean.valueOf(c750150TNyLJJJJI.LJJLI());
        if (videoPublishEditModel2.getDraftSaveFrom() == -2) {
            videoPublishEditModel2.setDraftSaveFrom(awemeDraft.LJJIJIIJIL());
        }
        C750150TNy c750150TNyLJJJJI2 = awemeDraft.LJJJJI();
        Intrinsics.checkNotNull(c750150TNyLJJJJI2);
        videoPublishEditModel2.appletXiguaPublishSaveInfo = c750150TNyLJJJJI2.LLJZIJLIL();
        videoPublishEditModel2.publishStage = awemeDraft.LJLJLLL();
        videoPublishEditModel2.setKtvRecordParam(awemeDraft.LJJLIIIJLJLI());
        if (videoPublishEditModel2.isDuetSing()) {
            EditDuetModel editDuetModel = videoPublishEditModel2.getEditDuetModel();
            C750150TNy c750150TNyLJJJJI3 = awemeDraft.LJJJJI();
            Intrinsics.checkNotNull(c750150TNyLJJJJI3);
            editDuetModel.setTuningData(c750150TNyLJJJJI3.LLJJIJIIJIL());
        }
        videoPublishEditModel2.setNewVersion(awemeDraft.LJLIIL());
        videoPublishEditModel2.getEditReportModel().setDraftId(awemeDraft.LJJIIZI());
        videoPublishEditModel2.defaultSelectStickerPoi = awemeDraft.LJJIIZ();
        videoPublishEditModel2.setDiskManageMode(awemeDraft.LLIZLLLIL());
        C750150TNy c750150TNyLJJJJI4 = awemeDraft.LJJJJI();
        videoPublishEditModel2.setImageTemplateId(c750150TNyLJJJJI4 != null ? c750150TNyLJJJJI4.LJJLIL() : null);
        EditReportModel editReportModel = videoPublishEditModel2.getEditReportModel();
        C750150TNy c750150TNyLJJJJI5 = awemeDraft.LJJJJI();
        editReportModel.setRecordDowngradeResolution(c750150TNyLJJJJI5 != null ? c750150TNyLJJJJI5.LLIIII() : null);
        C750150TNy c750150TNyLJJJJI6 = awemeDraft.LJJJJI();
        videoPublishEditModel2.setDynamicRecorderNeedUploadAudio(c750150TNyLJJJJI6 != null ? c750150TNyLJJJJI6.LLLFF() : false);
        C750150TNy c750150TNyLJJJJI7 = awemeDraft.LJJJJI();
        videoPublishEditModel2.setDynamicRecorderNeedUploadVideo(c750150TNyLJJJJI7 != null ? c750150TNyLJJJJI7.LLLFFI() : false);
        C750150TNy c750150TNyLJJJJI8 = awemeDraft.LJJJJI();
        videoPublishEditModel2.setDynamicRecorderLastItemId(c750150TNyLJJJJI8 != null ? c750150TNyLJJJJI8.LJJJJ() : null);
        C750150TNy c750150TNyLJJJJI9 = awemeDraft.LJJJJI();
        videoPublishEditModel2.setDynamicRecorderPoiId(c750150TNyLJJJJI9 != null ? c750150TNyLJJJJI9.LJJJJI() : null);
        C750150TNy c750150TNyLJJJJI10 = awemeDraft.LJJJJI();
        videoPublishEditModel2.setDynamicRecordActivityInfo(c750150TNyLJJJJI10 != null ? c750150TNyLJJJJI10.LJJJIL() : null);
        C750150TNy c750150TNyLJJJJI11 = awemeDraft.LJJJJI();
        videoPublishEditModel2.setEditPageSlideEffectMobModel(c750150TNyLJJJJI11 != null ? c750150TNyLJJJJI11.LJJJJJ() : null);
        C750150TNy c750150TNyLJJJJI12 = awemeDraft.LJJJJI();
        videoPublishEditModel2.setSlideImageTemplateModel(c750150TNyLJJJJI12 != null ? c750150TNyLJJJJI12.LLILII() : null);
        C750150TNy c750150TNyLJJJJI13 = awemeDraft.LJJJJI();
        videoPublishEditModel2.setBeautifySegmentInfo(c750150TNyLJJJJI13 != null ? c750150TNyLJJJJI13.LJIIIIZZ() : null);
        EditReportModel editReportModel2 = videoPublishEditModel2.getEditReportModel();
        C750150TNy c750150TNyLJJJJI14 = awemeDraft.LJJJJI();
        editReportModel2.setRealFromDraft(c750150TNyLJJJJI14 != null ? c750150TNyLJJJJI14.LJJLIIIIJ() : false);
        C750150TNy c750150TNyLJJJJI15 = awemeDraft.LJJJJI();
        videoPublishEditModel2.aiEffectCaptionModelList = c750150TNyLJJJJI15 != null ? c750150TNyLJJJJI15.LIZIZ() : null;
        C750150TNy c750150TNyLJJJJI16 = awemeDraft.LJJJJI();
        videoPublishEditModel2.setSlideGenericTemplateModel(c750150TNyLJJJJI16 != null ? c750150TNyLJJJJI16.LLIL() : null);
        if (awemeDraft.LJJJI() != null) {
            videoPublishEditModel2.mEffectList = awemeDraft.LJJJI().LIZ();
        }
        videoPublishEditModel2.effectPoiStyleList = awemeDraft.LJJJIL();
        videoPublishEditModel2.selectedEffectPoiStyle = awemeDraft.LJLLL();
        int iLJJJ = awemeDraft.LJJJ();
        if (iLJJJ != 0) {
            EffectPointModel effectPointModel = new EffectPointModel();
            videoPublishEditModel2.mTimeEffect = effectPointModel;
            effectPointModel.setKey(String.valueOf(iLJJJ));
            videoPublishEditModel2.mTimeEffect.setStartPoint(awemeDraft.LLIIIILZ());
            videoPublishEditModel2.mTimeEffect.setEndPoint(awemeDraft.LLF());
        }
        if (awemeDraft.LJJJJI() != null && awemeDraft.LJJIJL() != null) {
            C0TO9 c0to9LJJIJL = awemeDraft.LJJIJL();
            String strLJIJI = c0to9LJJIJL.LJIJI();
            int iLJIJ = c0to9LJJIJL.LJIJ();
            int iLJIIZILJ = c0to9LJJIJL.LJIIZILJ();
            String strLJIIL = c0to9LJJIJL.LJIIL();
            String strLJIILIIL = c0to9LJJIJL.LJIILIIL();
            int iLJIILL = c0to9LJJIJL.LJIILL();
            int iLJIILLIIL = c0to9LJJIJL.LJIILLIIL();
            AVChallenge aVChallengeLJIIJJI = c0to9LJJIJL.LJIIJJI();
            int iLJIJJLI = c0to9LJJIJL.LJIJJLI();
            String strLJIJJ = c0to9LJJIJL.LJIJJ();
            String strLJIILJJIL = c0to9LJJIJL.LJIILJJIL();
            if (strLJIJI == null) {
                strLJIJI = "";
            }
            Intrinsics.checkNotNull(strLJIIL);
            Intrinsics.checkNotNull(strLJIILIIL);
            audioEffectParam = new AudioEffectParam(strLJIJI, iLJIJ, iLJIIZILJ, strLJIIL, strLJIILIIL, iLJIILL, iLJIILLIIL, null, aVChallengeLJIIJJI, iLJIJJLI, strLJIJJ, strLJIILJJIL);
        } else {
            audioEffectParam = null;
        }
        videoPublishEditModel2.veAudioEffectParam = audioEffectParam;
        if (awemeDraft.LJIJJ() != null) {
            videoPublishEditModel2.canvasVideoData = awemeDraft.LJIJJ();
        }
        if (videoPublishEditModel2.canvasVideoData != null && (videoPublishEditModel2.categoryDa == 6 || videoPublishEditModel2.isSocialExpressUploadFrame())) {
            CanvasVideoData canvasVideoData = videoPublishEditModel2.canvasVideoData;
            Intrinsics.checkNotNull(canvasVideoData);
            if (canvasVideoData.getSourceInfo() != null) {
                CanvasVideoData canvasVideoData2 = videoPublishEditModel2.canvasVideoData;
                Intrinsics.checkNotNull(canvasVideoData2);
                List<CanvasSegment> sourceInfo = canvasVideoData2.getSourceInfo();
                Intrinsics.checkNotNull(sourceInfo);
                if (sourceInfo.size() > 0) {
                    CanvasVideoData canvasVideoData3 = videoPublishEditModel2.canvasVideoData;
                    Intrinsics.checkNotNull(canvasVideoData3);
                    CanvasExtra extra = canvasVideoData3.getExtra();
                    if (extra == null) {
                        extra = new CanvasExtra(0, 0, 0, 0, 0, 0.25f, 10.0f, false, null, null, null, new CanvasGesture(true, true, true, true, 2), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), null);
                    }
                    CanvasVideoData canvasVideoData4 = videoPublishEditModel2.canvasVideoData;
                    Intrinsics.checkNotNull(canvasVideoData4);
                    List<CanvasFilterParam> transformInfo = canvasVideoData4.getTransformInfo();
                    SocialData socialData = videoPublishEditModel2.getSocialData();
                    int extraSocialExpressType = socialData != null ? socialData.getExtraSocialExpressType() : extra.getSocialExpressType();
                    int fromRecordType = extra.getFromRecordType();
                    int width = extra.getWidth();
                    int height = extra.getHeight();
                    int duration = extra.getDuration();
                    float scaleMinLimit = extra.getScaleMinLimit();
                    float scaleMaxLimit = extra.getScaleMaxLimit();
                    boolean enableInteract = extra.getEnableInteract();
                    CanvasInteractContext interactContext = extra.getInteractContext();
                    CanvasInteractContextV2 interactContextV2 = extra.getInteractContextV2();
                    UploadContext uploadContext = extra.getUploadContext();
                    CanvasGesture canvasGesture = extra.getCanvasGesture();
                    List<String> extraUploadFrames = extra.getExtraUploadFrames();
                    List<VideoImageExtractBean> extraUploadMedia = extra.getExtraUploadMedia();
                    Map<Integer, List<String>> extraUploadText = extra.getExtraUploadText();
                    CanvasExtra canvasExtra = extra;
                    CanvasExtra canvasExtraCopy = canvasExtra.copy(extraSocialExpressType, fromRecordType, width, height, duration, scaleMinLimit, scaleMaxLimit, enableInteract, interactContext, interactContextV2, uploadContext, canvasGesture, extraUploadFrames, extraUploadMedia, extraUploadText);
                    canvasExtraCopy.copyProperties(canvasExtra);
                    CanvasVideoData canvasVideoData5 = videoPublishEditModel2.canvasVideoData;
                    Intrinsics.checkNotNull(canvasVideoData5);
                    CanvasVideoData canvasVideoData6 = videoPublishEditModel2.canvasVideoData;
                    Intrinsics.checkNotNull(canvasVideoData6);
                    List<CanvasSegment> sourceInfo2 = canvasVideoData6.getSourceInfo();
                    CanvasVideoData canvasVideoData7 = videoPublishEditModel2.canvasVideoData;
                    Intrinsics.checkNotNull(canvasVideoData7);
                    CanvasVideoData canvasVideoDataCopy = canvasVideoData5.copy(sourceInfo2, canvasVideoData7.getBackground(), canvasExtraCopy, canvasVideoData5.externalTracks, canvasVideoData5.needExpandVideoSize, canvasVideoData5.uniqueImageTemplateId);
                    CanvasVideoData canvasVideoData8 = videoPublishEditModel2.canvasVideoData;
                    Intrinsics.checkNotNull(canvasVideoData8);
                    canvasVideoDataCopy.setContainsDynamicInteractSticker(canvasVideoData8.isContainsDynamicInteractSticker());
                    videoPublishEditModel2.canvasVideoData = canvasVideoDataCopy;
                    if (transformInfo != null) {
                        for (CanvasFilterParam canvasFilterParam : transformInfo) {
                            CanvasVideoData canvasVideoData9 = videoPublishEditModel2.canvasVideoData;
                            Intrinsics.checkNotNull(canvasVideoData9);
                            canvasVideoData9.putTransform(canvasFilterParam);
                        }
                    }
                }
            }
        }
        videoPublishEditModel2.mVideoCanvasWidth = awemeDraft.LLIIL();
        videoPublishEditModel2.mVideoCanvasHeight = awemeDraft.LLIIJLIL();
        videoPublishEditModel2.setPreviewInfo(AwemeDraftExtension.LJIIIZ(awemeDraft));
        videoPublishEditModel2.importInfoList = awemeDraft.LJJLI();
        MultiEditVideoStatusRecordData multiEditVideoStatusRecordDataLJJLJLI = awemeDraft.LJJLJLI();
        videoPublishEditModel2.multiEditVideoRecordData = multiEditVideoStatusRecordDataLJJLJLI;
        if (multiEditVideoStatusRecordDataLJJLJLI != null) {
            MultiEditVideoRecordData multiEditVideoRecordData = multiEditVideoStatusRecordDataLJJLJLI.curMultiEditVideoRecordData;
            if (multiEditVideoRecordData != null) {
                multiEditVideoRecordData.fromCut = videoPublishEditModel2.clipSupportCut();
            }
            MultiEditVideoRecordData multiEditVideoRecordData2 = videoPublishEditModel2.multiEditVideoRecordData.originMultiEditRecordData;
            if (multiEditVideoRecordData2 != null) {
                multiEditVideoRecordData2.fromCut = videoPublishEditModel2.clipSupportCut();
            }
            MultiEditVideoRecordData multiEditVideoRecordData3 = videoPublishEditModel2.multiEditVideoRecordData.restoreMultiEditVideoRecordData;
            if (multiEditVideoRecordData3 != null) {
                multiEditVideoRecordData3.fromCut = videoPublishEditModel2.clipSupportCut();
            }
            MultiEditVideoRecordData multiEditVideoRecordData4 = videoPublishEditModel2.multiEditVideoRecordData.singleRestoreMultiEditRecordData;
            if (multiEditVideoRecordData4 != null) {
                multiEditVideoRecordData4.fromCut = videoPublishEditModel2.clipSupportCut();
            }
            MultiEditVideoStatusRecordData multiEditVideoRecordData5 = videoPublishEditModel2.multiEditVideoRecordData;
            Intrinsics.checkNotNullExpressionValue(multiEditVideoRecordData5, "multiEditVideoRecordData");
            if (multiEditVideoRecordData5.version < 1) {
                multiEditVideoRecordData5.version = 1;
                MultiEditVideoRecordData multiEditVideoRecordData6 = multiEditVideoRecordData5.curMultiEditVideoRecordData;
                if (multiEditVideoRecordData6 != null) {
                    C0S71.LJII(multiEditVideoRecordData6.segmentDataList);
                    Intrinsics.checkNotNull(multiEditVideoRecordData6);
                    long j = multiEditVideoRecordData6.endTime;
                    long j2 = multiEditVideoRecordData6.startTime;
                    C0S71.LJI(multiEditVideoRecordData6, j2, j);
                    multiEditVideoRecordData6.startTime = 0L;
                    multiEditVideoRecordData6.endTime = j - j2;
                }
                MultiEditVideoRecordData multiEditVideoRecordData7 = multiEditVideoRecordData5.originMultiEditRecordData;
                if (multiEditVideoRecordData7 != null) {
                    C0S71.LJII(multiEditVideoRecordData7.segmentDataList);
                }
                MultiEditVideoRecordData multiEditVideoRecordData8 = multiEditVideoRecordData5.restoreMultiEditVideoRecordData;
                if (multiEditVideoRecordData8 != null) {
                    C0S71.LJII(multiEditVideoRecordData8.segmentDataList);
                    Intrinsics.checkNotNull(multiEditVideoRecordData8);
                    long j3 = multiEditVideoRecordData8.endTime;
                    long j4 = multiEditVideoRecordData8.startTime;
                    C0S71.LJI(multiEditVideoRecordData8, j4, j3);
                    multiEditVideoRecordData8.startTime = 0L;
                    multiEditVideoRecordData8.endTime = j3 - j4;
                }
                MultiEditVideoRecordData multiEditVideoRecordData9 = multiEditVideoRecordData5.singleRestoreMultiEditRecordData;
                if (multiEditVideoRecordData9 != null) {
                    C0S71.LJII(multiEditVideoRecordData9.segmentDataList);
                }
            }
        }
        MultiEditVideoStatusRecordData multiEditVideoStatusRecordData = videoPublishEditModel2.multiEditVideoRecordData;
        if (multiEditVideoStatusRecordData != null && (arrayList = multiEditVideoStatusRecordData.editSegments) != null && (!arrayList.isEmpty())) {
            ArrayList<CustomizedPropInfo> arrayList2 = new ArrayList<>(videoPublishEditModel2.multiEditVideoRecordData.editSegments.size());
            Iterator<TimeSpeedModelExtension> it = videoPublishEditModel2.multiEditVideoRecordData.editSegments.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                TimeSpeedModelExtension next = it.next();
                CustomizedPropInfo customizedPropInfo = new CustomizedPropInfo();
                customizedPropInfo.setTemplatePropId(next.getTemplatePropId());
                customizedPropInfo.setCustomizedPropId(next.getCustomizedPropId());
                customizedPropInfo.setCustomizedPropIconPath(next.getCustomizedPropIconPath());
                customizedPropInfo.setCustomizedPropPath(next.getCustomizedPropPath());
                customizedPropInfo.setDiyType(next.getDiyType());
                customizedPropInfo.setBusinessExtra(next.getCustomizedBuzExtra());
                arrayList2.add(customizedPropInfo);
            }
            videoPublishEditModel2.mCustomizedPropInfo = arrayList2;
        }
        C750470TPe c750470TPe2 = new C750470TPe(videoPublishEditModel2);
        c750470TPe2.LIZ.getFilterModel().setEditFilterId(awemeDraft.LJLLLL());
        c750470TPe2.LIZ.getFilterModel().setFilterIntensity(Float.valueOf(awemeDraft.LJJJJLI()));
        videoPublishEditModel2.infoStickerModel = awemeDraft.LJJLIIIJ();
        videoPublishEditModel2.setMainBusinessData(awemeDraft.LJJLIIJ());
        GrootStickerModel grootStickerModel = videoPublishEditModel2.grootStickerModel;
        if (grootStickerModel != null) {
            grootStickerModel.setGrootModelResultStruct(awemeDraft.LJJJLL());
        }
        videoPublishEditModel2.commentVideoModel = awemeDraft.LJIL();
        videoPublishEditModel2.questionInfoModel = awemeDraft.LJLL();
        C0TO6 c0to6 = new C0TO6(videoPublishEditModel2, null);
        c0to6.LIZ.mMusicStart = awemeDraft.LJJZZIII();
        c0to6.LIZ.mMusicEnd = awemeDraft.LJJLL();
        c0to6.LIZ.setMusicPath(awemeDraft.LJJZZI());
        if (awemeDraft.LJLIIL() == 3) {
            c0to6.LIZ.voiceVolume = (awemeDraft.LLILLIZIL() * 2.0f) / 100.0f;
            c0to6.LIZ.musicVolume = (awemeDraft.LJL() * 2.0f) / 100.0f;
        } else {
            VideoPublishEditModel videoPublishEditModel4 = c0to6.LIZ;
            videoPublishEditModel4.voiceVolume = videoPublishEditModel4.hasOriginalSound() ? 1.0f : 0.0f;
            VideoPublishEditModel videoPublishEditModel5 = c0to6.LIZ;
            videoPublishEditModel5.musicVolume = videoPublishEditModel5.isMusic() <= 0 ? 0.0f : 1.0f;
        }
        VideoPublishEditModel videoPublishEditModel6 = c0to6.LIZ;
        videoPublishEditModel6.voiceVolume = videoPublishEditModel6.isMuted ? 0.0f : videoPublishEditModel6.voiceVolume;
        videoPublishEditModel6.music = awemeDraft.LJJZ();
        c0to6.LIZ.musicId = C722610SGa.LIZ(awemeDraft.LJJZ());
        if (c0to6.LIZ.music != null) {
            C2268221DjV.LIZ().getBridgeService().getClass();
        }
        if (awemeDraft.LJJZ() != null && awemeDraft.LJJZ().musicType == 0 && !FileUtils.LIZ(c0to6.LIZ.getMusicPath())) {
            VideoPublishEditModel videoPublishEditModel7 = c0to6.LIZ;
            videoPublishEditModel7.music = null;
            videoPublishEditModel7.mMusicStart = 0;
            videoPublishEditModel7.mMusicEnd = 0;
            videoPublishEditModel7.isMuted = false;
            videoPublishEditModel7.setMusicPath(null);
            c0to6.LIZ.musicVolume = 0.0f;
        }
        VideoModel video2 = awemeDraft.LJJIJ().getVideo();
        if (video2 != null && video2.isDynamicRecorder()) {
            videoPublishEditModel2.setVideoEditorType(0);
        } else if (awemeDraft.LLJJJJJIL().booleanValue()) {
            videoPublishEditModel2.setVideoEditorType(15);
        } else if (awemeDraft.LJIJJ() != null) {
            AwemeDraftModel awemeDraftModelLJJIJ2 = awemeDraft.LJJIJ();
            if (awemeDraftModelLJJIJ2 != null && awemeDraftModelLJJIJ2.getLivePhotoDraftModel() != null) {
                videoPublishEditModel2.setVideoEditorType(16);
            } else {
                videoPublishEditModel2.setVideoEditorType(11);
            }
        } else if (awemeDraft.LLJILJILJ()) {
            videoPublishEditModel2.setVideoEditorType(12);
        } else if (awemeDraft.LLJJJ()) {
            MvCreateVideoData mvCreateVideoData = videoPublishEditModel2.mvCreateVideoData;
            if (mvCreateVideoData != null && mvCreateVideoData.mvType == 1) {
                videoPublishEditModel2.setVideoEditorType(3);
            } else {
                videoPublishEditModel2.setVideoEditorType(2);
            }
        } else if (videoPublishEditModel2.isStickPointMode()) {
            videoPublishEditModel2.setVideoEditorType(4);
        } else if (videoPublishEditModel2.supportCutVideo()) {
            videoPublishEditModel2.setVideoEditorType(10);
        } else if (videoPublishEditModel2.isMultiVideoEdit()) {
            videoPublishEditModel2.setVideoEditorType(6);
        } else if (videoPublishEditModel2.isStaticImageVideo()) {
            videoPublishEditModel2.setVideoEditorType(8);
        } else if (!TextUtils.isEmpty(awemeDraft.LLFZ())) {
            videoPublishEditModel2.setVideoEditorType(13);
        }
        new InterfaceC749250TKm<PublishModel>(videoPublishEditModel2) { // from class: X.0TKN
            public final VideoPublishEditModel LIZ;

            {
                Intrinsics.checkNotNullParameter(videoPublishEditModel2, "model");
                this.LIZ = videoPublishEditModel2;
            }

            @Override // X.InterfaceC749250TKm
            /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
            public final void LJ(PublishModel publishModel) {
                if (publishModel == null) {
                    return;
                }
                this.LIZ.setPublishModel(publishModel);
                C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("publish model convert from draft publishRepoModel, ");
                sb2.append(publishModel.toString());
                ToolsLogUtil.i(c1339120kqJ, "PublishModel", StringBuilderCache.release(sb2));
                this.LIZ.setVideoCoverStartTimeInMilliseconds((int) (publishModel.getCoverTsp() * 1000));
                this.LIZ.hotSpotTag = publishModel.getHotSpotWord();
                this.LIZ.hotSpotSentence = publishModel.getHotSpotWord();
                this.LIZ.categoryDa = publishModel.getCategoryDa();
                this.LIZ.unmodifierPublishParams = publishModel.getUnmodifiablePublishParams();
                this.LIZ.isCurrentPublishCompileFinish = publishModel.getPublishPhaseIsAfterSynthesis();
                this.LIZ.synthesisFileHash = publishModel.getSynthesisProductHash();
            }
        }.LJ(awemeDraft.LJLJLJ());
        TTSAndVCRefIDsModel tTSAndVCRefIDsModelLLII = awemeDraft.LLII();
        videoPublishEditModel2.setTtsVoiceIDs(tTSAndVCRefIDsModelLLII != null ? tTSAndVCRefIDsModelLLII.getTtsVoiceIDs() : null);
        TTSAndVCRefIDsModel tTSAndVCRefIDsModelLLII2 = awemeDraft.LLII();
        videoPublishEditModel2.setTtsVoiceRefIDs(tTSAndVCRefIDsModelLLII2 != null ? tTSAndVCRefIDsModelLLII2.getTtsVoiceRefIDs() : null);
        TTSAndVCRefIDsModel tTSAndVCRefIDsModelLLII3 = awemeDraft.LLII();
        videoPublishEditModel2.setVcVoiceIDs(tTSAndVCRefIDsModelLLII3 != null ? tTSAndVCRefIDsModelLLII3.getVcVoiceIDs() : null);
        TTSAndVCRefIDsModel tTSAndVCRefIDsModelLLII4 = awemeDraft.LLII();
        videoPublishEditModel2.setVcVoiceRefIDs(tTSAndVCRefIDsModelLLII4 != null ? tTSAndVCRefIDsModelLLII4.getVcVoiceRefIDs() : null);
        return videoPublishEditModel2;
    }

    public static AwemeDraft LIZLLL(VideoPublishEditModel videoPublishEditModel) {
        return LJ(videoPublishEditModel, "");
    }

    public static boolean LJIIJ(VideoPublishEditModel videoPublishEditModel) {
        return videoPublishEditModel.getEditContextModel().isClassicMvMode();
    }

    public static void LIZ(VideoPublishEditModel videoPublishEditModel) {
        if (videoPublishEditModel.getChallenges() != null && !videoPublishEditModel.getChallenges().isEmpty() && videoPublishEditModel.getChallengeCenter() != null) {
            for (AVChallenge aVChallenge : videoPublishEditModel.getChallenges()) {
                if (!videoPublishEditModel.getChallengeCenter().hasChallenge(aVChallenge)) {
                    videoPublishEditModel.getChallengeCenter().offerChallenge(IChallengeCenter.Type.RECORD, IChallengeCenter.Status.SHOOT, aVChallenge);
                }
            }
        }
    }

    public static VideoPublishEditModel LJIIIIZZ(Intent intent) {
        float floatExtra;
        VideoPublishEditModel videoPublishEditModelLJII = LJII(intent);
        if (videoPublishEditModelLJII.isMuted) {
            floatExtra = 0.0f;
        } else {
            floatExtra = intent.getFloatExtra("voice_volume", 1.0f);
        }
        videoPublishEditModelLJII.voiceVolume = floatExtra;
        if ((videoPublishEditModelLJII.isFastImport() && videoPublishEditModelLJII.isStickPointMode()) || (videoPublishEditModelLJII.isCutSameVideoType() && !TextUtils.isEmpty(videoPublishEditModelLJII.getMusicPath()) && !videoPublishEditModelLJII.isRealDraft())) {
            videoPublishEditModelLJII.voiceVolume = 0.0f;
        }
        if (videoPublishEditModelLJII.isCanvasPhoto() && !videoPublishEditModelLJII.isRealDraft()) {
            videoPublishEditModelLJII.getEditMusicModel().setVoiceVolumeDisable(true);
            videoPublishEditModelLJII.voiceVolume = 0.0f;
        }
        return videoPublishEditModelLJII;
    }

    public static void LJFF(VideoPublishEditModel videoPublishEditModel) {
        StorySourceType storySourceType;
        UnModifyPublishParams unModifyPublishParams = videoPublishEditModel.unmodifierPublishParams;
        if (unModifyPublishParams != null && unModifyPublishParams.getStorySourceType() != null) {
            int iIntValue = unModifyPublishParams.getStorySourceType().intValue();
            C750620TPt c750620TPt = StorySourceType.Companion;
            c750620TPt.getClass();
            if (iIntValue >= StorySourceType.SHARE_MUSIC.getType()) {
                int iIntValue2 = unModifyPublishParams.getStorySourceType().intValue();
                c750620TPt.getClass();
                if (iIntValue2 <= StorySourceType.NEW_USER_STORY.getType()) {
                    return;
                }
            }
        }
        if (videoPublishEditModel.getSocialData().getExtraSocialExpressType() == 5) {
            StorySourceType.Companion.getClass();
            storySourceType = StorySourceType.SHARE_MUSIC;
        } else if (videoPublishEditModel.getSocialData().getExtraSocialExpressType() == 6) {
            StorySourceType.Companion.getClass();
            storySourceType = StorySourceType.SHARE_SELF_VIDEO;
        } else if (videoPublishEditModel.getSocialData().getExtraSocialExpressType() == 7) {
            StorySourceType.Companion.getClass();
            storySourceType = StorySourceType.SHARE_OTHERS_VIDEO;
        } else if (videoPublishEditModel.isTravelStory()) {
            StorySourceType.Companion.getClass();
            storySourceType = StorySourceType.TRAVEL_STORY;
        } else if (videoPublishEditModel.isBirthdayBlessMv()) {
            StorySourceType.Companion.getClass();
            storySourceType = StorySourceType.BIRTHDAY_STORY;
        } else if (videoPublishEditModel.isBackgroundStory()) {
            StorySourceType.Companion.getClass();
            storySourceType = StorySourceType.BACKGROUND_STORY;
        } else if (videoPublishEditModel.isAvatarStory()) {
            StorySourceType.Companion.getClass();
            storySourceType = StorySourceType.AVATAR_STORY;
        } else if (videoPublishEditModel.isSignatureStory()) {
            StorySourceType.Companion.getClass();
            storySourceType = StorySourceType.SIGNATURE_STORY;
        } else if (videoPublishEditModel.isNewComerVideo) {
            StorySourceType.Companion.getClass();
            storySourceType = StorySourceType.NEW_USER_STORY;
        } else if (videoPublishEditModel.getSocialData().getExtraSocialExpressType() == 9) {
            StorySourceType.Companion.getClass();
            storySourceType = StorySourceType.SHARE_OTHERS_VIDEO;
        } else {
            if (!VideoPublishEditModelExt.LJJIJIL(videoPublishEditModel)) {
                return;
            }
            StorySourceType.Companion.getClass();
            storySourceType = StorySourceType.SHARE_COMMODITY_TYPE;
        }
        if (storySourceType != null) {
            UnModifyPublishParams unModifyPublishParams2 = videoPublishEditModel.unmodifierPublishParams;
            if (unModifyPublishParams2 == null) {
                unModifyPublishParams2 = new UnModifyPublishParams();
            }
            unModifyPublishParams2.setStorySourceType(Integer.valueOf(storySourceType.getType()));
            videoPublishEditModel.unmodifierPublishParams = unModifyPublishParams2;
        }
    }

    public static void LJI(VideoPublishEditModel videoPublishEditModel) {
        String nickname;
        if (TextUtils.isEmpty(videoPublishEditModel.getPublishModel().getText()) && videoPublishEditModel.publishFromLiveScreenCapture() && !videoPublishEditModel.isSelfLive()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("@");
            User liveAuthor = videoPublishEditModel.livePublishModel.getLiveAuthor();
            if (liveAuthor == null || (nickname = liveAuthor.getNickname()) == null) {
                nickname = "";
            }
            sb.append(nickname);
            String strRelease = StringBuilderCache.release(sb);
            String string = C2268221DjV.LIZIZ().getString(R.string.__res_0x7f1121cb, strRelease);
            if (string.endsWith(strRelease)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(string);
                sb2.append(" ");
                string = StringBuilderCache.release(sb2);
            }
            int iIndexOf = string.indexOf(strRelease);
            int length = strRelease.length() + iIndexOf;
            ArrayList arrayList = new ArrayList();
            if (videoPublishEditModel.livePublishModel.getLiveAuthor() != null) {
                String uid = videoPublishEditModel.livePublishModel.getLiveAuthor().getUid();
                TextExtraStruct textExtraStruct = new TextExtraStruct();
                textExtraStruct.setAtUserType("");
                textExtraStruct.setType(0);
                textExtraStruct.setStart(iIndexOf);
                textExtraStruct.setEnd(length);
                textExtraStruct.setUserId(uid);
                textExtraStruct.setAwemeId("");
                arrayList.add(textExtraStruct);
                videoPublishEditModel.getPublishModel().setTextExtra(arrayList);
            }
            videoPublishEditModel.getPublishModel().setText(string);
        }
    }

    public static boolean LJIIIZ(VideoPublishEditModel videoPublishEditModel) {
        String activityExtraJson = videoPublishEditModel.getEditReportModel().getActivityExtraJson();
        if (TextUtils.isEmpty(activityExtraJson) && videoPublishEditModel.getCreation() != null && videoPublishEditModel.getCreation().getBizData() != null && videoPublishEditModel.getCreation().getBizData().getActivity() != null && videoPublishEditModel.getCreation().getBizData().getActivity().getActivityExtraJson() != null) {
            activityExtraJson = videoPublishEditModel.getCreation().getBizData().getActivity().getActivityExtraJson();
        }
        if (TextUtils.isEmpty(activityExtraJson)) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(activityExtraJson);
            if (!jSONObject.has("life_scene_type")) {
                return false;
            }
            if (!"life_publish_tool".equals(jSONObject.get("life_scene_type"))) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.vid125", "isloclifpubtoosce2", "java/lang/Exception", ProfileManager.VERSION);
            CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
            EnsureManager.ensureNotReachHere(e, "");
            return false;
        }
    }

    public static void LIZIZ(Intent intent, VideoPublishEditModel videoPublishEditModel) {
        long longExtra = intent.getLongExtra("key_room_id", -1001L);
        boolean booleanExtra = intent.getBooleanExtra("is_first_living", false);
        if (longExtra == -1001) {
            return;
        }
        InteractStickerStruct interactStickerStruct = new InteractStickerStruct();
        interactStickerStruct.setType(25);
        LiveShareInfoStruct liveShareInfoStruct = new LiveShareInfoStruct();
        liveShareInfoStruct.roomId = longExtra;
        if (booleanExtra) {
            liveShareInfoStruct.status = 1000;
        }
        interactStickerStruct.liveShareInfo = liveShareInfoStruct;
        videoPublishEditModel.setLiveTagStruct(interactStickerStruct);
    }

    public static void LJIIJJI(Intent intent, VideoPublishEditModel videoPublishEditModel) {
        BaseShareContext baseShareContext;
        AVChallenge aVChallenge = (AVChallenge) intent.getParcelableExtra("extra_open_record_challenge");
        if (aVChallenge != null && CollectionUtils.isEmpty(videoPublishEditModel.getChallenges()) && aVChallenge.isCommerce) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(aVChallenge);
            videoPublishEditModel.setChallenges(arrayList);
            videoPublishEditModel.offerRecordChallengeIntoChallengeCenter(aVChallenge);
        }
        if (intent.hasExtra("extra_share_context") && (baseShareContext = (BaseShareContext) intent.getSerializableExtra("extra_share_context")) != null && baseShareContext.getHashTags() != null && baseShareContext.getHashTags().size() > 0) {
            ArrayList arrayList2 = new ArrayList(videoPublishEditModel.getChallenges());
            for (int i = 0; i < baseShareContext.getHashTags().size(); i++) {
                AVChallenge aVChallenge2 = new AVChallenge();
                aVChallenge2.challengeName = baseShareContext.getHashTags().get(i);
                arrayList2.add(aVChallenge2);
            }
            videoPublishEditModel.setChallenges(arrayList2);
        }
        LIZ(videoPublishEditModel);
    }

    /* JADX WARN: Type inference failed for: r3v15, types: [X.0TOD] */
    /* JADX WARN: Type inference failed for: r3v20, types: [X.0TMN] */
    /* JADX WARN: Type inference failed for: r3v22, types: [X.0RjA] */
    /* JADX WARN: Type inference failed for: r3v26, types: [X.0TOk] */
    /* JADX WARN: Type inference failed for: r3v3, types: [X.0TNm] */
    /* JADX WARN: Type inference failed for: r3v34, types: [X.0TOc] */
    /* JADX WARN: Type inference failed for: r3v36, types: [X.0TWj] */
    /* JADX WARN: Type inference failed for: r3v38, types: [X.0TN2] */
    /* JADX WARN: Type inference failed for: r3v40, types: [X.0TNe] */
    /* JADX WARN: Type inference failed for: r3v45, types: [X.0TOU] */
    /* JADX WARN: Type inference failed for: r3v50, types: [X.0TKP] */
    /* JADX WARN: Type inference failed for: r3v59, types: [X.0TKO] */
    /* JADX WARN: Type inference failed for: r4v17, types: [X.16Xe] */
    /* JADX WARN: Type inference failed for: r4v19, types: [X.0TOi] */
    /* JADX WARN: Type inference failed for: r4v33, types: [X.0TOo] */
    /* JADX WARN: Type inference failed for: r4v47, types: [X.0TOb] */
    /* JADX WARN: Type inference failed for: r4v61, types: [X.0TWa] */
    /* JADX WARN: Type inference failed for: r4v68, types: [X.0TP4] */
    /* JADX WARN: Type inference failed for: r4v8, types: [X.0TOm] */
    public static AwemeDraft LJ(final VideoPublishEditModel videoPublishEditModel, String str) {
        AIGCStickerModel aIGCStickerModelLIZ;
        String selectVoiceTab;
        C0TO9 c0to9;
        float fFloatValue;
        AVNationalTask aVNationalTask;
        C750150TNy c750150TNyLJJJJI;
        C750150TNy c750150TNyLJJJJI2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("convertToDraft creationId = ");
        sb.append(videoPublishEditModel.getEditContextModel().getCreationId());
        sb.append("  model.title = ");
        sb.append(videoPublishEditModel.getPublishModel().getText());
        sb.append("  form = ");
        sb.append(str);
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
        AwemeDraft awemeDraft = new AwemeDraft();
        GrootModelResultStruct<GrootDetailInfoStruct> grootModelResultStruct = null;
        AwemeDraftModel awemeDraftModel = new AwemeDraftModel(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, new ArrayList(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        awemeDraftModel.setDuet(new C750510TPi(videoPublishEditModel).LIZ.getEditDuetModel());
        awemeDraftModel.setRedPacket(new InterfaceC749240TKl<RedPacketModel>(videoPublishEditModel) { // from class: X.0TNm
            public final VideoPublishEditModel LIZ;

            @Override // X.InterfaceC749240TKl
            /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
            public final RedPacketModel LIZJ() {
                RedPacketModel redPacketModel = new RedPacketModel(null, null);
                redPacketModel.setRedPacketInfo(this.LIZ.redPacketInfo);
                C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("convertToDraft redPacketInfo=");
                sb2.append(redPacketModel.getRedPacketInfo());
                sb2.append(" stack=");
                sb2.append(Log.getStackTraceString(new Throwable("redpacket")));
                C1G59.LJIILJJIL(c1776250wDM, "redpacket", StringBuilderCache.release(sb2));
                return redPacketModel;
            }

            {
                Intrinsics.checkNotNullParameter(videoPublishEditModel, "model");
                this.LIZ = videoPublishEditModel;
            }
        }.LIZJ());
        awemeDraftModel.setBeauty(new C750120TNv(videoPublishEditModel).LIZ.getBeautyModel());
        awemeDraftModel.setMusic(new C750500TPh(videoPublishEditModel).LIZ.getEditMusicModel());
        LiveModel liveModel = new C750520TPj(videoPublishEditModel).LIZ.livePublishModel;
        if (liveModel == null) {
            liveModel = null;
        }
        awemeDraftModel.setLive(liveModel);
        awemeDraftModel.setSecurity(new InterfaceC749240TKl<SecurityModel>(videoPublishEditModel) { // from class: X.0TOD
            public final VideoPublishEditModel LIZ;

            @Override // X.InterfaceC749240TKl
            /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
            public final SecurityModel LIZJ() {
                String photoExtractOriginFramePath;
                String photoExtractOriginSubFramePath;
                String strSubstringAfter$default = null;
                String strLIZIZ = C2268221DjV.LIZ().LJJIJL().LIZIZ(this.LIZ.getEditContextModel().getCreationId(), null);
                SecurityModel securityModel = new SecurityModel(null, null, null, null, null, new ArrayList(), null, null, null, new ArrayList());
                CreationParamsConfig creationParamsConfig = this.LIZ.getCreationParamsConfig();
                if (creationParamsConfig != null) {
                    photoExtractOriginFramePath = creationParamsConfig.getPhotoExtractOriginFramePath();
                } else {
                    photoExtractOriginFramePath = null;
                }
                securityModel.setShootPhotoFramePath(photoExtractOriginFramePath);
                securityModel.setExtractFramesModel(this.LIZ.cloneExtractFramesModel());
                securityModel.setNeedUploadAudioFrames(Boolean.valueOf(this.LIZ.isNeedUploadAudioFrame()));
                CreationParamsConfig creationParamsConfig2 = this.LIZ.getCreationParamsConfig();
                if (creationParamsConfig2 != null && (photoExtractOriginSubFramePath = creationParamsConfig2.getPhotoExtractOriginSubFramePath()) != null) {
                    strSubstringAfter$default = StringsKt__StringsKt.substringAfter$default(photoExtractOriginSubFramePath, strLIZIZ, (String) null, 2, (Object) null);
                }
                securityModel.setSecondShootPhotoFramePath(strSubstringAfter$default);
                return securityModel;
            }

            {
                Intrinsics.checkNotNullParameter(videoPublishEditModel, "model");
                this.LIZ = videoPublishEditModel;
            }
        }.LIZJ());
        C0TPP c0tpp = new C0TPP(videoPublishEditModel);
        TextModeModel textModeModel = new TextModeModel(false);
        textModeModel.setTextMode(c0tpp.LIZ.isTextMode);
        awemeDraftModel.setTextmode(textModeModel);
        awemeDraftModel.setProp(new InterfaceC749240TKl<PropModel>(videoPublishEditModel) { // from class: X.0TMN
            public final VideoPublishEditModel LIZ;

            @Override // X.InterfaceC749240TKl
            /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
            public final PropModel LIZJ() {
                List<String> arrayList;
                List<Double> arrayList2;
                List<Boolean> arrayList3;
                DraftCherEffectParam draftCherEffectParam = null;
                PropModel propModel = new PropModel(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
                propModel.setFromPropId(this.LIZ.fromPropEffectId);
                propModel.setDefaultProp(this.LIZ.isDefaultProp);
                propModel.setMultiSegmentPropClipsInfo(this.LIZ.multiSegmentPropClipsInfo);
                VideoPublishEditModel videoPublishEditModel2 = this.LIZ;
                if (videoPublishEditModel2 != null && videoPublishEditModel2.veCherEffectParam != null) {
                    draftCherEffectParam = new DraftCherEffectParam(new ArrayList(), new ArrayList(), new ArrayList());
                    String[] matrix = videoPublishEditModel2.veCherEffectParam.getMatrix();
                    if (matrix == null || (arrayList = ArraysKt___ArraysKt.toMutableList(matrix)) == null) {
                        arrayList = new ArrayList<>();
                    }
                    draftCherEffectParam.setMatrix(arrayList);
                    double[] duration = videoPublishEditModel2.veCherEffectParam.getDuration();
                    if (duration == null || (arrayList2 = ArraysKt___ArraysKt.toMutableList(duration)) == null) {
                        arrayList2 = new ArrayList<>();
                    }
                    draftCherEffectParam.setDuration(arrayList2);
                    boolean[] segUseCher = videoPublishEditModel2.veCherEffectParam.getSegUseCher();
                    if (segUseCher == null || (arrayList3 = ArraysKt___ArraysKt.toMutableList(segUseCher)) == null) {
                        arrayList3 = new ArrayList<>();
                    }
                    draftCherEffectParam.setSegUserCher(arrayList3);
                }
                propModel.setCherEffectParam(draftCherEffectParam);
                propModel.setFromPropEffectParentId(this.LIZ.fromPropEffectParentId);
                propModel.setStickerinfo(this.LIZ.getStickerInfo());
                propModel.setPropCardPosition(Integer.valueOf(this.LIZ.getPropCardPosition()));
                propModel.setFromCustomizedId(this.LIZ.fromCustomizedPropId);
                propModel.setDefaultContent(this.LIZ.isDefaultContent);
                propModel.setFromDiyProp(this.LIZ.isFromDiyProp);
                propModel.setStoryGuidePlusIconType(this.LIZ.plusIconType);
                propModel.setPropProvider(this.LIZ.propProvider);
                propModel.setPropZipSize(this.LIZ.propZipSize);
                propModel.setEditInsertPropParam(this.LIZ.getEditInsertPropParam());
                return propModel;
            }

            {
                Intrinsics.checkNotNullParameter(videoPublishEditModel, "model");
                this.LIZ = videoPublishEditModel;
            }
        }.LIZJ());
        awemeDraftModel.setReport(new InterfaceC749240TKl<ReportModel>(videoPublishEditModel) { // from class: X.0RjA
            public final VideoPublishEditModel LIZ;

            @Override // X.InterfaceC749240TKl
            /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
            public final ReportModel LIZJ() {
                EditReportModel editReportModel = this.LIZ.getEditReportModel();
                if (TextUtils.isEmpty(editReportModel.getShootWay())) {
                    editReportModel.setShootWay("edit_draft");
                }
                editReportModel.setLastItemId(this.LIZ.getEditContextModel().getLastGroupId());
                editReportModel.setShootEnterFrom(this.LIZ.getEditReportModel().getShootEnterFrom());
                if (this.LIZ.getEditReportModel().getNonCommerceAnchor() != null) {
                    editReportModel.setNonCommerceAnchorStr(GsonUtil.toJson(this.LIZ.getEditReportModel().getNonCommerceAnchor()));
                }
                editReportModel.setPublishTrackJson(this.LIZ.getEditReportModel().getPublishTrackJson());
                editReportModel.setContentType(VideoPublishEditModelExtKt.LJIL(this.LIZ));
                editReportModel.setContentSource(VideoPublishEditModelExtKt.LJIJJ(this.LIZ));
                return editReportModel;
            }

            {
                Intrinsics.checkNotNullParameter(videoPublishEditModel, "model");
                this.LIZ = videoPublishEditModel;
            }
        }.LIZJ());
        awemeDraftModel.setFilter(new C0TOY(videoPublishEditModel).LIZJ());
        awemeDraftModel.setCutsame(new InterfaceC749240TKl<CutSameModel>(videoPublishEditModel) { // from class: X.0TOk
            public final VideoPublishEditModel LIZ;

            @Override // X.InterfaceC749240TKl
            /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
            public final CutSameModel LIZJ() {
                if (this.LIZ.getCutSameEditData() == null) {
                    return null;
                }
                CutSameEditData cutSameEditData = this.LIZ.getCutSameEditData();
                Intrinsics.checkNotNullExpressionValue(cutSameEditData, "getCutSameEditData(...)");
                CutSameModel cutSameModelLIZLLL = AwemeDraftExtension.LIZLLL(cutSameEditData);
                cutSameModelLIZLLL.setCutsameResolutionFlag(this.LIZ.getCutSameResolutionFlag());
                return cutSameModelLIZLLL;
            }

            {
                Intrinsics.checkNotNullParameter(videoPublishEditModel, "model");
                this.LIZ = videoPublishEditModel;
            }
        }.LIZJ());
        awemeDraftModel.setNearby(new C750430TPa(videoPublishEditModel).LIZ.nearbyModel);
        awemeDraftModel.setCommerce(new C0TPV(videoPublishEditModel).LIZ.getCommerceModel());
        awemeDraftModel.setImport(new InterfaceC749240TKl<ImportModel>(videoPublishEditModel) { // from class: X.0TOc
            public final VideoPublishEditModel LIZ;

            @Override // X.InterfaceC749240TKl
            /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
            public final EditImportModel LIZJ() {
                EditImportModel editImportModel = this.LIZ.getEditImportModel();
                if (editImportModel.getFrom() == -1) {
                    editImportModel.setFrom();
                }
                editImportModel.setEnableDraftReSync(this.LIZ.supportReStickDraft());
                editImportModel.setImageData(this.LIZ.getImageAlbumData());
                return editImportModel;
            }

            {
                Intrinsics.checkNotNullParameter(videoPublishEditModel, "model");
                this.LIZ = videoPublishEditModel;
            }
        }.LIZJ());
        awemeDraftModel.setMv(new InterfaceC749240TKl<MVModel>(videoPublishEditModel) { // from class: X.0TWj
            public final VideoPublishEditModel LIZ;

            @Override // X.InterfaceC749240TKl
            /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
            public final MVModel LIZJ() {
                String str2;
                String mvSource;
                Integer mvLocation;
                String mvTab;
                List<String> arrayList;
                String str3;
                String mvRequestId = null;
                MVModel mVModel = new MVModel(null, 0, null, new ArrayList(), new ArrayList(), new ArrayList(), 0, false, false, null, null, 0, new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), null, null, null, null, null, null, false, null, false, null, 0, null, new ArrayList(), null, null, null, null, new ArrayList(), null, null, null, null, null, null);
                mVModel.setMiscInfo(this.LIZ.uploadMiscInfoStruct);
                AVUploadMiscInfoStruct aVUploadMiscInfoStruct = this.LIZ.uploadMiscInfoStruct;
                String videocutGroupId = null;
                if (aVUploadMiscInfoStruct != null) {
                    str2 = aVUploadMiscInfoStruct.mvThemeId;
                } else {
                    str2 = null;
                }
                mVModel.setMvId(str2);
                if (this.LIZ.getEditContextModel().isPhotoMvMode()) {
                    AVUploadMiscInfoStruct aVUploadMiscInfoStruct2 = this.LIZ.uploadMiscInfoStruct;
                    if (aVUploadMiscInfoStruct2 != null) {
                        str3 = aVUploadMiscInfoStruct2.mvThemeId;
                    } else {
                        str3 = null;
                    }
                    mVModel.setSlideshowMvId(str3);
                }
                mVModel.setPhotoMvMusic(this.LIZ.isPhotoMvMusic);
                mVModel.setPhotoMvMode1080p(this.LIZ.isPhotoMvMode1080p);
                mVModel.setClassicsMvModeResolution(this.LIZ.classicsMvModeResolution);
                mVModel.setMvEntrance(this.LIZ.mvEntrance);
                MvMobData mvMobData = this.LIZ.mvMobData;
                if (mvMobData != null) {
                    mvSource = mvMobData.getMvSource();
                } else {
                    mvSource = null;
                }
                mVModel.setMvSource(mvSource);
                MvMobData mvMobData2 = this.LIZ.mvMobData;
                if (mvMobData2 != null) {
                    mvLocation = mvMobData2.getMvLocation();
                } else {
                    mvLocation = null;
                }
                mVModel.setMvLocation(mvLocation);
                MvMobData mvMobData3 = this.LIZ.mvMobData;
                if (mvMobData3 != null) {
                    mvTab = mvMobData3.getMvTab();
                } else {
                    mvTab = null;
                }
                mVModel.setMvTab(mvTab);
                MvMobData mvMobData4 = this.LIZ.mvMobData;
                if (mvMobData4 != null) {
                    mvRequestId = mvMobData4.getMvRequestId();
                }
                mVModel.setMvRequestId(mvRequestId);
                MvMobData mvMobData5 = this.LIZ.mvMobData;
                if (mvMobData5 != null) {
                    videocutGroupId = mvMobData5.getVideocutGroupId();
                }
                mVModel.setVideocutGroupId(videocutGroupId);
                MvCreateVideoData mvCreateVideoData = this.LIZ.mvCreateVideoData;
                if (mvCreateVideoData != null) {
                    mVModel.setTemplateType(mvCreateVideoData.mvType);
                    List<String> list = mvCreateVideoData.musicIds;
                    if (list == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) == null) {
                        arrayList = new ArrayList<>();
                    }
                    mVModel.setMusicIds(arrayList);
                    ArrayList arrayList2 = new ArrayList();
                    List<MvSourceItemInfo> sourceItemList = mVModel.getSourceItemList();
                    if (sourceItemList != null && !sourceItemList.isEmpty()) {
                        for (MvSourceItemInfo mvSourceItemInfo : mVModel.getSourceItemList()) {
                            if (!Intrinsics.areEqual(mvSourceItemInfo.getType(), "audio")) {
                                arrayList2.add(mvSourceItemInfo.getSource());
                            }
                        }
                    } else {
                        arrayList2.addAll(mVModel.getSelectMediaList());
                    }
                    mVModel.setMaterials(arrayList2);
                    ArrayList<MvNetFileBean> arrayList3 = mvCreateVideoData.newMaskFileData;
                    if (arrayList3 != null && !arrayList3.isEmpty()) {
                        ArrayList<MvNetFileBean> newMaskFileData = mvCreateVideoData.newMaskFileData;
                        Intrinsics.checkNotNullExpressionValue(newMaskFileData, "newMaskFileData");
                        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(newMaskFileData, 10));
                        Iterator<MvNetFileBean> it = newMaskFileData.iterator();
                        while (it.hasNext()) {
                            MvNetFileBean next = it.next();
                            Intrinsics.checkNotNull(next);
                            arrayList4.add(DataTransferHelperKt.LJI(next));
                        }
                        mVModel.setServerMaterialData(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList4));
                    }
                    mVModel.setUseRgbaMode(Boolean.valueOf(this.LIZ.mvCreateVideoData.isUseRGBAMode));
                    mVModel.setRgbaModeResRatio(this.LIZ.mvCreateVideoData.resRatio);
                    ArrayList<MvSourceItemInfo> arrayList5 = this.LIZ.mvCreateVideoData.sourceItemList;
                    if (arrayList5 == null) {
                        arrayList5 = new ArrayList<>();
                    }
                    mVModel.setSourceItemList(arrayList5);
                    ArrayList<String> arrayList6 = this.LIZ.mvCreateVideoData.selectMediaList;
                    if (arrayList6 == null) {
                        arrayList6 = new ArrayList<>();
                    }
                    mVModel.setSelectMediaList(arrayList6);
                    ArrayList<String> arrayList7 = this.LIZ.mvCreateVideoData.localAlgorithmMaterials;
                    if (arrayList7 == null) {
                        arrayList7 = new ArrayList<>();
                    }
                    mVModel.setLocalAlgorithmMaterials(arrayList7);
                    ArrayList<String> arrayList8 = this.LIZ.mvCreateVideoData.srcSelectMediaList;
                    if (arrayList8 == null) {
                        arrayList8 = new ArrayList<>();
                    }
                    mVModel.setSelectSrcMediaList(arrayList8);
                    ArrayList<String> photoToSave = this.LIZ.mvCreateVideoData.photoToSave;
                    Intrinsics.checkNotNullExpressionValue(photoToSave, "photoToSave");
                    mVModel.setPhotoToSave(photoToSave);
                    mVModel.setMvVideoCover(this.LIZ.mvCreateVideoData.videoCoverImgPath);
                    mVModel.setMvVideoCoverStartTime(Integer.valueOf(this.LIZ.mvCreateVideoData.videoCoverStartTime));
                    mVModel.setMvContactVideoPath(this.LIZ.mvCreateVideoData.contactVideoPath);
                    mVModel.setMvVideoResUnzipPath(this.LIZ.mvCreateVideoData.mvResUnzipPath);
                    mVModel.setMvAutoSaveToast(this.LIZ.mvCreateVideoData.mvAutoSaveToast);
                    mVModel.setUploadSticker(Boolean.valueOf(this.LIZ.mvCreateVideoData.isUploadSticker));
                    mVModel.setBeatMv(this.LIZ.mvCreateVideoData.isBeatMv);
                    mVModel.setBeatMvBitInfo(this.LIZ.mvCreateVideoData.beatMvInfo);
                    mVModel.setRedPacketMv(this.LIZ.mvCreateVideoData.isRedPacketMv);
                    mVModel.setBirthdayBlessMvParam(this.LIZ.mvCreateVideoData.birthdayBlessMvParam);
                    mVModel.setOriginMvId(mvCreateVideoData.originMvId);
                    mVModel.setMediaTemplate(Boolean.valueOf(mvCreateVideoData.isMediaTemplate));
                    mVModel.setMvCreateVideoData(this.LIZ.mvCreateVideoData);
                }
                return mVModel;
            }

            {
                Intrinsics.checkNotNullParameter(videoPublishEditModel, "model");
                this.LIZ = videoPublishEditModel;
            }
        }.LIZJ());
        awemeDraftModel.setShoot(new InterfaceC749240TKl<ShootModel>(videoPublishEditModel) { // from class: X.0TN2
            public final VideoPublishEditModel LIZ;

            @Override // X.InterfaceC749240TKl
            /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
            public final ShootModel LIZJ() {
                CustomizedPropInfo customizedPropInfo;
                String customizedPropId;
                ShootModel shootModel = new ShootModel(new ArrayList(), null, 0, null, null, new ArrayList(), null, null, new ArrayList(), null, null, null, null, new ArrayList(), new ArrayList(), null, null, null, null, null, null);
                shootModel.setVideoSegmentsdesc(this.LIZ.mVideoSegmentsDesc);
                shootModel.setLastCameraPosition(this.LIZ.mCameraPosition);
                ArrayList<String> arrayList = this.LIZ.messageBubbleTexts;
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                shootModel.setMessageBubbleText(arrayList);
                ArrayList<String> arrayList2 = this.LIZ.arTextList;
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>();
                }
                shootModel.setArText(arrayList2);
                shootModel.setStickerId(this.LIZ.getStickers());
                shootModel.setPic2videoSource(this.LIZ.pic2VideoSource);
                shootModel.setSupportRetake(Boolean.valueOf(this.LIZ.supportRetake));
                ArrayList<Integer> arrayList3 = this.LIZ.countDownModes;
                if (arrayList3 == null) {
                    arrayList3 = new ArrayList<>();
                }
                shootModel.setCountDownModes(arrayList3);
                shootModel.setCurFilerLabels(this.LIZ.mCurFilterLabels);
                shootModel.setCurFilterIds(this.LIZ.mCurFilterIds);
                shootModel.setVideoSpeed(this.LIZ.videoSpeed);
                shootModel.setCameraIds(this.LIZ.cameraIds);
                ArrayList<String> arrayList4 = this.LIZ.cameraLensInfo;
                if (arrayList4 == null) {
                    arrayList4 = new ArrayList<>();
                }
                shootModel.setCameraLensInfo(arrayList4);
                if (this.LIZ.mCustomizedPropInfo != null && (!r0.isEmpty()) && (customizedPropId = (customizedPropInfo = this.LIZ.mCustomizedPropInfo.get(0)).getCustomizedPropId()) != null && (!StringsKt__StringsKt.isBlank(customizedPropId))) {
                    shootModel.setTemplatePropId(customizedPropInfo.getTemplatePropId());
                    shootModel.setCustomizedPropId(customizedPropInfo.getCustomizedPropId());
                    shootModel.setCustomizedPropIconPath(customizedPropInfo.getCustomizedPropIconPath());
                    shootModel.setCustomizedPropPath(customizedPropInfo.getCustomizedPropPath());
                    shootModel.setDiyType(customizedPropInfo.getDiyType());
                    shootModel.setCustomizedBusinessExtra(customizedPropInfo.getBusinessExtra());
                }
                return shootModel;
            }

            {
                Intrinsics.checkNotNullParameter(videoPublishEditModel, "model");
                this.LIZ = videoPublishEditModel;
            }
        }.LIZJ());
        awemeDraftModel.setVideo(new InterfaceC749240TKl<VideoModel>(videoPublishEditModel) { // from class: X.0TNe
            public final VideoPublishEditModel LIZ;

            @Override // X.InterfaceC749240TKl
            /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
            public final VideoModel LIZJ() {
                int iLongValue;
                long previewVideoLength;
                String json;
                VideoModel videoModel = new VideoModel(false, false, false, null, null, null, null, null, 0, 0L, 0, false, null, false, null, null, null, 0, null, false, 0L, false);
                videoModel.setVideoMuted(this.LIZ.isMuted);
                videoModel.setAutoEnhanceOn(this.LIZ.autoEnhanceOn);
                videoModel.setAspectRatioData(this.LIZ.aspectRatioContext);
                videoModel.setAutoEnhanceType(this.LIZ.autoEnhanceType);
                videoModel.setAudioAecDelayTime(this.LIZ.audioAecDelayTime);
                Long l = this.LIZ.duration;
                if (l != null) {
                    iLongValue = (int) l.longValue();
                } else {
                    iLongValue = 0;
                }
                videoModel.setDuration(iLongValue);
                EditPreviewInfo previewInfo = this.LIZ.getPreviewInfo();
                if (previewInfo != null) {
                    previewVideoLength = previewInfo.getPreviewVideoLength();
                } else {
                    previewVideoLength = 0;
                }
                videoModel.setVideoLength(previewVideoLength);
                videoModel.setNewComerVideo(this.LIZ.isNewComerVideo);
                videoModel.setDynamicRecorder(this.LIZ.isDynamicRecorder());
                videoModel.setEncodeAudioOutputFile(this.LIZ.mEncodedAudioOutputFile);
                videoModel.setOutputFile(this.LIZ.mOutputFile);
                videoModel.setParallelUploadOutputFile(this.LIZ.mParallelUploadOutputFile);
                videoModel.setDurationmode(Boolean.valueOf(this.LIZ.mDurationMode));
                videoModel.setCanvasEnableGesture(!this.LIZ.disableCanvasGesture());
                videoModel.setHardEncode(this.LIZ.mHardEncode);
                try {
                    if (this.LIZ.metadataMap != null) {
                        json = CreativeNetworkFactory.LIZLLL().toJson(this.LIZ.metadataMap);
                    } else {
                        json = CreativeNetworkFactory.LIZLLL().toJson(C1763920vtT.LIZJ());
                    }
                    videoModel.setVideoPartMetadata(json);
                    return videoModel;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.dr.vid158", "con1tdr", "java/lang/Exception", ProfileManager.VERSION);
                    CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
                    EnsureManager.ensureNotReachHere(e, "error happend when saving videoPartMetadata");
                    return videoModel;
                }
            }

            {
                Intrinsics.checkNotNullParameter(videoPublishEditModel, "model");
                this.LIZ = videoPublishEditModel;
            }
        }.LIZJ());
        EditPermissionModel editPermissionModel = new C0TP8(videoPublishEditModel).LIZ.getEditPermissionModel();
        Intrinsics.checkNotNullExpressionValue(editPermissionModel, "getEditPermissionModel(...)");
        awemeDraftModel.setPermission(editPermissionModel);
        awemeDraftModel.setContext(new InterfaceC749240TKl<ContextModel>(videoPublishEditModel) { // from class: X.0TOU
            public final VideoPublishEditModel LIZ;

            @Override // X.InterfaceC749240TKl
            /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
            public final ContextModel LIZJ() {
                EditContextModel editContextModel = this.LIZ.getEditContextModel();
                editContextModel.setDraftType(this.LIZ.getDraftType());
                editContextModel.setCreateAppVersion(String.valueOf(((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LJFF()));
                return editContextModel;
            }

            {
                Intrinsics.checkNotNullParameter(videoPublishEditModel, "model");
                this.LIZ = videoPublishEditModel;
            }
        }.LIZJ());
        EditGameModel editGameModel = new C0TN6(videoPublishEditModel).LIZ.getEditGameModel();
        Intrinsics.checkNotNullExpressionValue(editGameModel, "getEditGameModel(...)");
        awemeDraftModel.setGame(editGameModel);
        awemeDraftModel.setShare(new InterfaceC749240TKl<ShareModel>(videoPublishEditModel) { // from class: X.0TKP
            public final VideoPublishEditModel LIZ;

            @Override // X.InterfaceC749240TKl
            /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
            public final ShareModel LIZJ() throws JSONException {
                CutSameEditData cutSameEditData;
                EditShareModel shareModel = this.LIZ.getShareModel();
                String descriptionByUpload = this.LIZ.getDescriptionByUpload();
                if (descriptionByUpload == null || descriptionByUpload.length() == 0) {
                    descriptionByUpload = C0T69.LIZ(this.LIZ);
                }
                if (this.LIZ.isCutSameVideoType() && this.LIZ.getSmartVideoType() != 3 && (cutSameEditData = this.LIZ.getCutSameEditData()) != null && cutSameEditData.isH5From()) {
                    descriptionByUpload = this.LIZ.getShareModel().getFromH5SourceInfoString(this.LIZ.getCutSameEditData().getMusicId(), this.LIZ.getCutSameEditData().getCutSameMvId());
                }
                if (descriptionByUpload == null) {
                    descriptionByUpload = "";
                }
                shareModel.setSourceInfo(descriptionByUpload);
                return shareModel;
            }

            {
                Intrinsics.checkNotNullParameter(videoPublishEditModel, "model");
                this.LIZ = videoPublishEditModel;
            }
        }.LIZJ());
        C750280TOl c750280TOl = new C750280TOl(videoPublishEditModel);
        EditChallengeModel editChallengeModel = c750280TOl.LIZ.getEditChallengeModel();
        editChallengeModel.setRecordChallenge(C1346870l2o.LIZ(c750280TOl.LIZ.getRecordChallenge()));
        awemeDraftModel.setChallenge(editChallengeModel);
        TranscodingModel transcodingModel = new C0TLK(videoPublishEditModel).LIZ.getTranscodingModel();
        Intrinsics.checkNotNullExpressionValue(transcodingModel, "getTranscodingModel(...)");
        awemeDraftModel.setTranscoding(transcodingModel);
        awemeDraftModel.setPublish(new InterfaceC749240TKl<PublishModel>(videoPublishEditModel) { // from class: X.0TKO
            public final VideoPublishEditModel LIZ;

            @Override // X.InterfaceC749240TKl
            /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
            public final PublishModel LIZJ() {
                PublishModel publishModel = this.LIZ.getPublishModel();
                publishModel.setCoverTsp(this.LIZ.getVideoCoverStartTimeInSeconds());
                publishModel.setHotSpotWord(this.LIZ.hotSpotTag);
                publishModel.setCategoryDa(this.LIZ.categoryDa);
                publishModel.setUnmodifiablePublishParams(this.LIZ.unmodifierPublishParams);
                publishModel.setPublishPhaseIsAfterSynthesis(this.LIZ.isCurrentPublishCompileFinish);
                publishModel.setSynthesisProductHash(this.LIZ.synthesisFileHash);
                return publishModel;
            }

            {
                Intrinsics.checkNotNullParameter(videoPublishEditModel, "model");
                this.LIZ = videoPublishEditModel;
            }
        }.LIZJ());
        C0TP2 c0tp2 = new C0TP2(videoPublishEditModel);
        AudioModel audioModel = new AudioModel(null, null);
        audioModel.setAudioTrack(c0tp2.LIZ.audioTrack);
        awemeDraftModel.setAudio(audioModel);
        awemeDraftModel.setStory(new InterfaceC749240TKl<StoryModel>(videoPublishEditModel) { // from class: X.0TOm
            public final VideoPublishEditModel LIZ;

            @Override // X.InterfaceC749240TKl
            /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
            public final StoryModel LIZJ() {
                StoryModel storyModel = new StoryModel(new ArrayList(), null);
                List<String> arrayList = this.LIZ.texts;
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                storyModel.setTexts(arrayList);
                storyModel.setUsepaint(Boolean.valueOf(this.LIZ.usePaint));
                return storyModel;
            }

            {
                Intrinsics.checkNotNullParameter(videoPublishEditModel, "model");
                this.LIZ = videoPublishEditModel;
            }
        }.LIZJ());
        SmartVideoModelSession smartVideoModelSessionDataSnapshot = new C0TNH(videoPublishEditModel).LIZ.getSmartVideoModel().dataSnapshot();
        Intrinsics.checkNotNullExpressionValue(smartVideoModelSessionDataSnapshot, "dataSnapshot(...)");
        awemeDraftModel.setSmartVideo(smartVideoModelSessionDataSnapshot);
        C0TPB c0tpb = new C0TPB(videoPublishEditModel);
        ReactionModel reactionModel = new ReactionModel(null);
        reactionModel.setReactionparams(c0tpb.LIZ.reactionParams);
        awemeDraftModel.setReactionModel(reactionModel);
        awemeDraftModel.setPoi(new InterfaceC749240TKl<POIModel>(videoPublishEditModel) { // from class: X.16Xe
            public final VideoPublishEditModel LIZ;

            @Override // X.InterfaceC749240TKl
            /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
            public final POIModel LIZJ() {
                POIModel pOIModel;
                Long activityId;
                POIModel pOIModel2 = this.LIZ.getPOIModel();
                if (pOIModel2 == null) {
                    pOIModel = new POIModel(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0L, null, null, null, null, null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), null, null);
                } else {
                    pOIModel = new POIModel(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0L, null, null, null, null, null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), null, null);
                    pOIModel.setSourcePoiId(pOIModel2.getSourcePoiId());
                    pOIModel.setSourcePoiName(pOIModel2.getSourcePoiName());
                    pOIModel.setSelectPoiId(pOIModel2.getSelectPoiId());
                    pOIModel.setSelectPoiName(pOIModel2.getSelectPoiName());
                    pOIModel.setPoiRatingId(pOIModel2.getPoiRatingId());
                    pOIModel.setPoiRatingGrade(pOIModel2.getPoiRatingGrade());
                    pOIModel.setPoiRatingDesc(pOIModel2.getPoiRatingDesc());
                    pOIModel.setActivityId(pOIModel2.getActivityId());
                    pOIModel.setActivityTitle(pOIModel2.getActivityTitle());
                    pOIModel.setPoiTag(pOIModel2.getPoiTag());
                    pOIModel.setPoiIndirect(pOIModel2.getPoiIndirect());
                    pOIModel.setPoiLatitude(pOIModel2.getPoiLatitude());
                    pOIModel.setPoiLongitude(pOIModel2.getPoiLongitude());
                    pOIModel.setSaveLocation(pOIModel2.getSaveLocation());
                    pOIModel.setPoiData(pOIModel2.getPoiData());
                    pOIModel.setPoiId(pOIModel2.getPoiId());
                    pOIModel.setPoiBackendType(pOIModel2.getPoiBackendType());
                    pOIModel.setPoiAddress(pOIModel2.getPoiAddress());
                    pOIModel.setPoiCpsInfo(pOIModel2.getPoiCpsInfo());
                    pOIModel.setPoiTabId(pOIModel2.getPoiTabId());
                    pOIModel.setPoiListInfo(pOIModel2.getPoiListInfo());
                    pOIModel.setPoiVideoType(pOIModel2.getPoiVideoType());
                    pOIModel.setSearchRegionType(pOIModel2.getSearchRegionType());
                    pOIModel.setPoiContentExtra(pOIModel2.getPoiContentExtra());
                    pOIModel.setExtra(new HashMap(pOIModel2.getExtra()));
                    pOIModel.setPublishParams(new HashMap(pOIModel2.getPublishParams()));
                    pOIModel.setPoiSelectParams(new HashMap(pOIModel2.getPoiSelectParams()));
                    pOIModel.setDisableSync(pOIModel2.getDisableSync());
                }
                POIModel pOIModel3 = this.LIZ.getPOIModel();
                String activityTitle = null;
                if (pOIModel3 != null) {
                    activityId = pOIModel3.getActivityId();
                } else {
                    activityId = null;
                }
                pOIModel.setActivityId(activityId);
                POIModel pOIModel4 = this.LIZ.getPOIModel();
                if (pOIModel4 != null) {
                    activityTitle = pOIModel4.getActivityTitle();
                }
                pOIModel.setActivityTitle(activityTitle);
                pOIModel.setSaveLocation(this.LIZ.savedLocation);
                pOIModel.setPoiData(this.LIZ.poiData);
                return pOIModel;
            }

            {
                Intrinsics.checkNotNullParameter(videoPublishEditModel, "model");
                this.LIZ = videoPublishEditModel;
            }
        }.LIZJ());
        awemeDraftModel.setMicroApp(new InterfaceC749240TKl<MicroApp>(videoPublishEditModel) { // from class: X.0TOi
            public final VideoPublishEditModel LIZ;

            @Override // X.InterfaceC749240TKl
            /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
            public final MicroApp LIZJ() {
                MicroApp microApp = new MicroApp(null, null, null);
                microApp.setMicroAppId(this.LIZ.microAppId);
                microApp.setMicroAppModel(this.LIZ.microAppModel);
                microApp.setMicroAppExtraInfo(this.LIZ.microAppExtraInfo);
                return microApp;
            }

            {
                Intrinsics.checkNotNullParameter(videoPublishEditModel, "model");
                this.LIZ = videoPublishEditModel;
            }
        }.LIZJ());
        awemeDraftModel.setSocial(new C0TPR(videoPublishEditModel).LIZ.getSocialData());
        C0TPC c0tpc = new C0TPC(videoPublishEditModel);
        UgModel ugModel = new UgModel(null);
        ugModel.setUgData(c0tpc.LIZ.ugData);
        awemeDraftModel.setUg(ugModel);
        C0TPA c0tpa = new C0TPA(videoPublishEditModel);
        TechModel techModel = new TechModel(null);
        techModel.setTechData(c0tpa.LIZ.techData);
        awemeDraftModel.setTech(techModel);
        C0TP9 c0tp9 = new C0TP9(videoPublishEditModel);
        GlobalModel globalModel = new GlobalModel(null);
        globalModel.setGlobalData(c0tp9.LIZ.globalData);
        awemeDraftModel.setGlobal(globalModel);
        awemeDraftModel.setSmartMovieModel(new InterfaceC749240TKl<SmartMovieModel>(videoPublishEditModel) { // from class: X.0TOo
            public final VideoPublishEditModel LIZ;

            @Override // X.InterfaceC749240TKl
            /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
            public final SmartMovieModel LIZJ() {
                SmartMovieModel smartMovieModel = new SmartMovieModel(null, null, new ArrayList());
                smartMovieModel.setNleDraftPath(this.LIZ.nleDraftPath);
                smartMovieModel.setSmartMovieMode(Boolean.valueOf(this.LIZ.isSmartMovieType()));
                ArrayList<MediaModel> smartMovieSelectedMedia = this.LIZ.smartMovieSelectedMedia;
                Intrinsics.checkNotNullExpressionValue(smartMovieSelectedMedia, "smartMovieSelectedMedia");
                smartMovieModel.setSmSelectedMedia(smartMovieSelectedMedia);
                return smartMovieModel;
            }

            {
                Intrinsics.checkNotNullParameter(videoPublishEditModel, "model");
                this.LIZ = videoPublishEditModel;
            }
        }.LIZJ());
        C0TPK c0tpk = new C0TPK(videoPublishEditModel);
        SmartScanModel smartScanModel = new SmartScanModel(false);
        smartScanModel.setSmartScan(c0tpk.LIZ.isSmartScan);
        awemeDraftModel.setSmartScanModel(smartScanModel);
        awemeDraftModel.setDyLiteParams(new C0TNL(videoPublishEditModel).LIZ.dyliteParamsImpl);
        awemeDraftModel.setAdvanceEditorModel(new C750460TPd(videoPublishEditModel).LIZ.getAdvanceEditorModel());
        awemeDraftModel.setQuickStory(new C0TPU(videoPublishEditModel).LIZ.getQuickStoryModel());
        awemeDraftModel.setImageTemplateData(new InterfaceC749240TKl<List<ImageTemplateData>>(videoPublishEditModel) { // from class: X.0TOb
            public final VideoPublishEditModel LIZ;

            @Override // X.InterfaceC749240TKl
            /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
            public final List<ImageTemplateData> LIZJ() {
                ArrayList arrayList = new ArrayList();
                ImageTemplateModel imageTemplateModel = this.LIZ.getImageTemplateModel();
                if (imageTemplateModel != null) {
                    String originImagePath = imageTemplateModel.getOriginImagePath();
                    Intrinsics.checkNotNull(originImagePath);
                    String mediaId = imageTemplateModel.getMediaId();
                    Intrinsics.checkNotNull(mediaId);
                    String uniqueId = imageTemplateModel.getUniqueId();
                    Intrinsics.checkNotNull(uniqueId);
                    String templateId = imageTemplateModel.getTemplateId();
                    Intrinsics.checkNotNull(templateId);
                    String prevEditDataPath = imageTemplateModel.getPrevEditDataPath();
                    Intrinsics.checkNotNull(prevEditDataPath);
                    arrayList.add(new ImageTemplateData(uniqueId, originImagePath, prevEditDataPath, templateId, mediaId));
                }
                return arrayList;
            }

            {
                Intrinsics.checkNotNullParameter(videoPublishEditModel, "model");
                this.LIZ = videoPublishEditModel;
            }
        }.LIZJ());
        awemeDraftModel.setRecordModel(new C0TPW(videoPublishEditModel).LIZ.getRecordModel());
        awemeDraftModel.setAudioAlgorithm(new C750480TPf(videoPublishEditModel).LIZ.getAudioAlgoModel());
        awemeDraftModel.setOriginTextModel(new C750440TPb(videoPublishEditModel).LIZ.getOriginTextModel());
        awemeDraftModel.setCaption(new C0TPT(videoPublishEditModel).LIZ.getCaptionModel());
        awemeDraftModel.setLivePhotoDraftModel(new InterfaceC749240TKl<LivePhotoDraftModel>(videoPublishEditModel) { // from class: X.0TWa
            public final VideoPublishEditModel LIZ;

            @Override // X.InterfaceC749240TKl
            /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
            public final LivePhotoDraftModel LIZJ() {
                LivePhotoDraftModel livePhotoDraftModel = this.LIZ.getLivePhotoDraftModel();
                if (livePhotoDraftModel != null) {
                    LivePhotoDraftModel livePhotoDraftModel2 = new LivePhotoDraftModel(0, "", "", "", "", null, null);
                    livePhotoDraftModel2.setMode(livePhotoDraftModel.getMode());
                    livePhotoDraftModel2.setVideoSource(livePhotoDraftModel.getVideoSource());
                    livePhotoDraftModel2.setImageSource(livePhotoDraftModel.getImageSource());
                    livePhotoDraftModel2.setEffectId(livePhotoDraftModel.getEffectId());
                    livePhotoDraftModel2.setEffectPath(livePhotoDraftModel.getEffectPath());
                    return livePhotoDraftModel2;
                }
                return null;
            }

            {
                Intrinsics.checkNotNullParameter(videoPublishEditModel, "model");
                this.LIZ = videoPublishEditModel;
            }
        }.LIZJ());
        AIGCStickerModel aIGCStickerModel = new C0TP7(videoPublishEditModel).LIZ.aigcStickerModel;
        if (aIGCStickerModel != null) {
            aIGCStickerModelLIZ = C2313071FZe.LIZ(aIGCStickerModel);
        } else {
            aIGCStickerModelLIZ = null;
        }
        awemeDraftModel.setAigcStickerModel(aIGCStickerModelLIZ);
        awemeDraftModel.setDemonstrationContent(new InterfaceC749240TKl<DemonstrationContent>(videoPublishEditModel) { // from class: X.0TP4
            public final VideoPublishEditModel LIZ;

            @Override // X.InterfaceC749240TKl
            /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
            public final DemonstrationContent LIZJ() {
                DemonstrationContent demonstrationContent = this.LIZ.getDemonstrationContent();
                if (demonstrationContent != null && Intrinsics.areEqual(demonstrationContent.getHasTemplateVideo(), Boolean.FALSE)) {
                    return null;
                }
                return this.LIZ.getDemonstrationContent();
            }

            {
                Intrinsics.checkNotNullParameter(videoPublishEditModel, "model");
                this.LIZ = videoPublishEditModel;
            }
        }.LIZJ());
        awemeDraft.LLLI(awemeDraftModel);
        awemeDraft.LLLLLJLJLL(videoPublishEditModel.nleContentPath);
        awemeDraft.LLLLLL(videoPublishEditModel.getNleData());
        if (videoPublishEditModel.getDraftEditTransferModel() != null) {
            awemeDraft.LJIIIIZZ(videoPublishEditModel.getDraftEditTransferModel().getPrimaryKey());
            if (videoPublishEditModel.getDraftEditTransferModel().getVideoSegmentsCopy() != null) {
                List<EditVideoSegment> videoSegmentsCopy = videoPublishEditModel.getDraftEditTransferModel().getVideoSegmentsCopy();
                if (videoSegmentsCopy == null) {
                    videoSegmentsCopy = CollectionsKt__CollectionsKt.emptyList();
                }
                awemeDraft.LLLLLLLLLL(videoSegmentsCopy);
            }
        }
        videoPublishEditModel.setDraftEditTransferModel(new DraftEditTransferModel(awemeDraft.LJJIJIIJI(), AwemeDraftExtension.LJIIJJI(awemeDraft)));
        awemeDraft.LLLII(videoPublishEditModel.getDraftSaveFrom());
        String creationId = videoPublishEditModel.getEditContextModel().getCreationId();
        if (creationId != null && !StringsKt__StringsKt.isBlank(creationId) && (c750150TNyLJJJJI2 = awemeDraft.LJJJJI()) != null) {
            c750150TNyLJJJJI2.LLLLIIL(creationId);
        }
        C750150TNy c750150TNyLJJJJI3 = awemeDraft.LJJJJI();
        if (c750150TNyLJJJJI3 != null) {
            Boolean isFromAppletPublish = videoPublishEditModel.isFromAppletPublish;
            Intrinsics.checkNotNullExpressionValue(isFromAppletPublish, "isFromAppletPublish");
            c750150TNyLJJJJI3.LLLLLLL(isFromAppletPublish.booleanValue());
        }
        C750150TNy c750150TNyLJJJJI4 = awemeDraft.LJJJJI();
        if (c750150TNyLJJJJI4 != null) {
            c750150TNyLJJJJI4.LLZLLLL(videoPublishEditModel.appletXiguaPublishSaveInfo);
        }
        awemeDraft.LLLLIIL(videoPublishEditModel.getKtvRecordParam());
        if (videoPublishEditModel.isDuetSing() && (c750150TNyLJJJJI = awemeDraft.LJJJJI()) != null) {
            c750150TNyLJJJJI.LLZL(videoPublishEditModel.getTuningData());
        }
        C750150TNy c750150TNyLJJJJI5 = awemeDraft.LJJJJI();
        if (c750150TNyLJJJJI5 != null) {
            c750150TNyLJJJJI5.LLZLI();
        }
        awemeDraft.LJIIJJI(C2268221DjV.LIZ().getAccountService().getCurrentUserID());
        awemeDraft.LJIIJ(System.currentTimeMillis());
        awemeDraft.LLLLLJIL(videoPublishEditModel.getNewVersion());
        awemeDraft.LLLFZ(videoPublishEditModel.getEditReportModel().getDraftId());
        awemeDraft.LLLFF(videoPublishEditModel.defaultSelectStickerPoi);
        awemeDraft.LLLFFI(videoPublishEditModel.isDiskManageMode());
        C750150TNy c750150TNyLJJJJI6 = awemeDraft.LJJJJI();
        if (c750150TNyLJJJJI6 != null) {
            c750150TNyLJJJJI6.LLLLZI(videoPublishEditModel.musicSyncMusicList);
        }
        C750150TNy c750150TNyLJJJJI7 = awemeDraft.LJJJJI();
        if (c750150TNyLJJJJI7 != null) {
            c750150TNyLJJJJI7.LLLLLLLZIL(videoPublishEditModel.getImageTemplateId());
        }
        C750150TNy c750150TNyLJJJJI8 = awemeDraft.LJJJJI();
        if (c750150TNyLJJJJI8 != null) {
            c750150TNyLJJJJI8.LLLZIL(videoPublishEditModel.getEditReportModel().getRecordDowngradeResolution());
        }
        C750150TNy c750150TNyLJJJJI9 = awemeDraft.LJJJJI();
        if (c750150TNyLJJJJI9 != null) {
            c750150TNyLJJJJI9.LLLLJI(videoPublishEditModel.isDynamicRecorderNeedUploadAudio());
        }
        C750150TNy c750150TNyLJJJJI10 = awemeDraft.LJJJJI();
        if (c750150TNyLJJJJI10 != null) {
            c750150TNyLJJJJI10.LLLLL(videoPublishEditModel.isDynamicRecorderNeedUploadVideo());
        }
        C750150TNy c750150TNyLJJJJI11 = awemeDraft.LJJJJI();
        if (c750150TNyLJJJJI11 != null) {
            c750150TNyLJJJJI11.LLLLJ(videoPublishEditModel.getDynamicRecorderLastItemId());
        }
        C750150TNy c750150TNyLJJJJI12 = awemeDraft.LJJJJI();
        if (c750150TNyLJJJJI12 != null) {
            c750150TNyLJJJJI12.LLLLLIL(videoPublishEditModel.getDynamicRecorderPoiId());
        }
        String dynamicRecordActivityInfo = videoPublishEditModel.getDynamicRecordActivityInfo();
        if (dynamicRecordActivityInfo == null && ((aVNationalTask = C701690RXo.LJ().LIZLLL) == null || (dynamicRecordActivityInfo = aVNationalTask.getDynamicRecordActivityInfo()) == null)) {
            AVChallenge aVChallenge = C701580RXd.LIZ;
            if (aVChallenge != null) {
                dynamicRecordActivityInfo = aVChallenge.dynamicRecordActivityInfo;
            } else {
                dynamicRecordActivityInfo = null;
            }
        }
        C750150TNy c750150TNyLJJJJI13 = awemeDraft.LJJJJI();
        if (c750150TNyLJJJJI13 != null) {
            c750150TNyLJJJJI13.LLLLILI(dynamicRecordActivityInfo);
        }
        C750150TNy c750150TNyLJJJJI14 = awemeDraft.LJJJJI();
        if (c750150TNyLJJJJI14 != null) {
            c750150TNyLJJJJI14.LLLLLILLIL(videoPublishEditModel.getEditPageSlideEffectMobModel());
        }
        C750150TNy c750150TNyLJJJJI15 = awemeDraft.LJJJJI();
        if (c750150TNyLJJJJI15 != null) {
            c750150TNyLJJJJI15.LLZIL(videoPublishEditModel.getSlideImageTemplateModel());
        }
        C750150TNy c750150TNyLJJJJI16 = awemeDraft.LJJJJI();
        if (c750150TNyLJJJJI16 != null) {
            c750150TNyLJJJJI16.LLLL(videoPublishEditModel.getBeautifySegmentInfo());
        }
        C750150TNy c750150TNyLJJJJI17 = awemeDraft.LJJJJI();
        if (c750150TNyLJJJJI17 != null) {
            c750150TNyLJJJJI17.LLLLLLLLL(videoPublishEditModel.getEditReportModel().getRealFromDraft());
        }
        C750150TNy c750150TNyLJJJJI18 = awemeDraft.LJJJJI();
        if (c750150TNyLJJJJI18 != null) {
            c750150TNyLJJJJI18.LLLJL(videoPublishEditModel.aiEffectCaptionModelList);
        }
        C750150TNy c750150TNyLJJJJI19 = awemeDraft.LJJJJI();
        if (c750150TNyLJJJJI19 != null) {
            c750150TNyLJJJJI19.LLZ(videoPublishEditModel.getSlideGenericTemplateModel());
        }
        EffectListModel effectListModel = new EffectListModel();
        effectListModel.LIZIZ(videoPublishEditModel.mEffectList);
        awemeDraft.LLLIIL(effectListModel);
        awemeDraft.LLLIILIL(videoPublishEditModel.effectPoiStyleList);
        awemeDraft.LLLLZI(videoPublishEditModel.selectedEffectPoiStyle);
        awemeDraft.LLLIIIL(videoPublishEditModel.getEffect());
        awemeDraft.LLLZI(videoPublishEditModel.getTimeEffectStartPoint());
        awemeDraft.LLLLZLL(videoPublishEditModel.getSpecialPoints());
        AudioEffectParam audioEffectParam = videoPublishEditModel.veAudioEffectParam;
        if (audioEffectParam == null) {
            c0to9 = null;
        } else {
            Intrinsics.checkNotNull(audioEffectParam);
            AVChallenge challenge = audioEffectParam.getChallenge();
            AudioEffectParam audioEffectParam2 = videoPublishEditModel.veAudioEffectParam;
            if (audioEffectParam2 != null) {
                selectVoiceTab = audioEffectParam2.getSelectVoiceTab();
            } else {
                selectVoiceTab = "";
            }
            AudioEffectParam audioEffectParam3 = videoPublishEditModel.veAudioEffectParam;
            Intrinsics.checkNotNull(audioEffectParam3);
            String uploadId = audioEffectParam3.getUploadId();
            AudioEffectParam audioEffectParam4 = videoPublishEditModel.veAudioEffectParam;
            Intrinsics.checkNotNull(audioEffectParam4);
            int trackType = audioEffectParam4.getTrackType();
            AudioEffectParam audioEffectParam5 = videoPublishEditModel.veAudioEffectParam;
            Intrinsics.checkNotNull(audioEffectParam5);
            int trackIndex = audioEffectParam5.getTrackIndex();
            AudioEffectParam audioEffectParam6 = videoPublishEditModel.veAudioEffectParam;
            Intrinsics.checkNotNull(audioEffectParam6);
            String effectPath = audioEffectParam6.getEffectPath();
            AudioEffectParam audioEffectParam7 = videoPublishEditModel.veAudioEffectParam;
            Intrinsics.checkNotNull(audioEffectParam7);
            String effectTag = audioEffectParam7.getEffectTag();
            AudioEffectParam audioEffectParam8 = videoPublishEditModel.veAudioEffectParam;
            Intrinsics.checkNotNull(audioEffectParam8);
            int seqIn = audioEffectParam8.getSeqIn();
            AudioEffectParam audioEffectParam9 = videoPublishEditModel.veAudioEffectParam;
            Intrinsics.checkNotNull(audioEffectParam9);
            int seqOut = audioEffectParam9.getSeqOut();
            AudioEffectParam audioEffectParam10 = videoPublishEditModel.veAudioEffectParam;
            Intrinsics.checkNotNull(audioEffectParam10);
            int iIsVoiceConversion = audioEffectParam10.isVoiceConversion();
            AudioEffectParam audioEffectParam11 = videoPublishEditModel.veAudioEffectParam;
            Intrinsics.checkNotNull(audioEffectParam11);
            c0to9 = new C0TO9(uploadId, trackType, trackIndex, effectPath, effectTag, seqIn, seqOut, challenge, iIsVoiceConversion, audioEffectParam11.getVoiceConversionAudioPath(), selectVoiceTab);
        }
        awemeDraft.LLLIIII(c0to9);
        if (videoPublishEditModel.isCanvas()) {
            awemeDraft.LLJZ(videoPublishEditModel.canvasVideoData);
        }
        awemeDraft.LLLZLZ(videoPublishEditModel.mVideoCanvasWidth);
        awemeDraft.LLLZLL(videoPublishEditModel.mVideoCanvasHeight);
        awemeDraft.LLLLLLLLL(videoPublishEditModel.getPreviewInfo());
        awemeDraft.LLLL(videoPublishEditModel.importInfoList);
        awemeDraft.LLLLILI(videoPublishEditModel.multiEditVideoRecordData);
        C0TOY c0toy = new C0TOY(videoPublishEditModel);
        awemeDraft.LLLLZIL(c0toy.LIZ.getFilterModel().getEditFilterId());
        Float filterIntensity = c0toy.LIZ.getFilterModel().getFilterIntensity();
        if (filterIntensity != null) {
            fFloatValue = filterIntensity.floatValue();
        } else {
            fFloatValue = -1.0f;
        }
        awemeDraft.LLLILZLLLI(fFloatValue);
        awemeDraft.LLLLIIIILLL(videoPublishEditModel.infoStickerModel);
        awemeDraft.LLLLIILLL(videoPublishEditModel.getMainBusinessData());
        GrootStickerModel grootStickerModel = videoPublishEditModel.grootStickerModel;
        if (grootStickerModel != null) {
            grootModelResultStruct = grootStickerModel.getGrootModelResultStruct();
        }
        awemeDraft.LLLJIL(grootModelResultStruct);
        awemeDraft.LLJZIJLIL(videoPublishEditModel.commentVideoModel);
        awemeDraft.LLLLLLZZ(videoPublishEditModel.questionInfoModel);
        C750500TPh c750500TPh = new C750500TPh(videoPublishEditModel);
        awemeDraft.LLLLL(c750500TPh.LIZ.getMusicPath());
        awemeDraft.LLLLLIL(c750500TPh.LIZ.mMusicStart);
        awemeDraft.LLLLJ(c750500TPh.LIZ.mMusicEnd);
        if (c750500TPh.LIZ.getNewVersion() == 3) {
            float f = 100;
            awemeDraft.LLLLLILLIL((int) ((c750500TPh.LIZ.musicVolume / 2.0f) * f));
            awemeDraft.LLZIL((int) ((c750500TPh.LIZ.voiceVolume / 2.0f) * f));
        }
        awemeDraft.LLLLJI(C701690RXo.LJ().LIZ);
        awemeDraft.LLLZ(new TTSAndVCRefIDsModel(videoPublishEditModel.getTtsVoiceIDs(), videoPublishEditModel.getTtsVoiceRefIDs(), videoPublishEditModel.getVcVoiceIDs(), videoPublishEditModel.getVcVoiceRefIDs()));
        return awemeDraft;
    }
}
