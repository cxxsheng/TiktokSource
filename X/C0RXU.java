package X;

import O.O;
import android.content.Intent;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.challenge.IChallengeCenter;
import com.ss.android.ugc.aweme.filter.StrArray;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionDependScene;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.property.RecordMicrophoneOpt;
import com.ss.android.ugc.aweme.property.RecordTemplateVideoPreviewEnable;
import com.ss.android.ugc.aweme.property.ToolsFixShortVideoContextBuildLocalMusicPath;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.CameraComponentModel;
import com.ss.android.ugc.aweme.shortvideo.ClientCherEffectParam;
import com.ss.android.ugc.aweme.shortvideo.RecordContext;
import com.ss.android.ugc.aweme.shortvideo.RetakeVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoSegments;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoRecordData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.model.CreationParamsConfig;
import com.ss.android.ugc.aweme.shortvideo.model.RecordScene;
import com.ss.android.ugc.aweme.shortvideo.model.SocialAVETParameterManager;
import com.ss.android.ugc.aweme.shortvideo.performance.RecordComponentsPerfExperiment;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.aweme.tools.extension.Scene;
import com.ss.android.ugc.aweme.tools.extension.SupportedBusiness;
import com.ss.android.ugc.aweme.tools.music.MusicExternalServiceImpl;
import com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager;
import com.ss.android.ugc.aweme.videoquality.processor2.SourceStageRecordSceneRenderSizeProcessor;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.ugc.aweme.creative.DemonstrationContent;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.0RXU, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RXU {
    /* JADX WARN: Multi-variable type inference failed */
    public static ShortVideoContext LIZIZ(Intent intent) {
        ShortVideoContext shortVideoContext;
        boolean z;
        int iLJ;
        List<User> listLIZIZ;
        List<User> listLIZLLL;
        boolean z2;
        int privateType;
        List<User> excludeUserList;
        List<User> partSeeUserList;
        RecordScene recordSceneLIZ;
        AVChallenge aVChallenge;
        int intExtra = intent.getIntExtra("restore", 0);
        if (intExtra == 0) {
            return LIZJ(intent);
        }
        if (intExtra != 1) {
            if (intExtra != 2) {
                return LIZJ(intent);
            }
            if (RecordMicrophoneOpt.LIZ()) {
                C701590RXe.LIZ = CreativePermissionManager.LIZLLL(59, AppContextManager.INSTANCE.getApplicationContext());
            }
            ShortVideoContext shortVideoContext2 = new ShortVideoContext(new CameraComponentModel(2, new InterfaceC699050RNk() { // from class: X.0RXY
                @Override // X.InterfaceC699050RNk
                public final boolean LIZ() {
                    if (RecordMicrophoneOpt.LIZ() && C701590RXe.LIZ) {
                        return true;
                    }
                    return false;
                }
            }));
            shortVideoContext2.z4 = 50;
            shortVideoContext2.f12357Y = C702680RaZ.LIZIZ(intent);
            shortVideoContext2.LJJLIL(false);
            shortVideoContext2.x2 = intent.getIntExtra("shoot_mode", 0);
            shortVideoContext2.getEditReportModel().setDraftId(0);
            shortVideoContext2.G = intent.getIntExtra("edit_page_button_style", 0);
            shortVideoContext2.H = (CreationParamsConfig) intent.getSerializableExtra("creation_params_config");
            SocialAVETParameterManager socialAVETParameterManager = SocialAVETParameterManager.INSTANCE;
            int intExtra2 = intent.getIntExtra("is_today_in_past", 0);
            socialAVETParameterManager.getClass();
            SocialAVETParameterManager.LIZIZ(intExtra2);
            shortVideoContext2.b.j = C1FEZ.LIZ();
            shortVideoContext2.A4 = intent.getIntExtra("extra_continue_edit_scene", 0);
            C2268221DjV.LIZ().LJLIIIL().LIZLLL(shortVideoContext2, intent, 1);
            UrlModel urlModelLIZIZ = C2317371Fga.LJII.LIZIZ(intent.getSerializableExtra("music_model"));
            if (urlModelLIZIZ != null) {
                shortVideoContext2.c = urlModelLIZIZ;
            }
            if (intent.hasExtra("extra_bind_mv_id")) {
                shortVideoContext2.t4 = intent.getStringExtra("extra_bind_mv_id");
            }
            shortVideoContext2.b.f12345O = C0RD4.LIZ();
            LJIIIIZZ(shortVideoContext2);
            Effect effect = (Effect) intent.getParcelableExtra("first_sticker");
            shortVideoContext2.m5 = effect != null ? effect.getEffectId() : "";
            shortVideoContext2.o5 = effect != null ? effect.getParentId() : "";
            if (intent.getBooleanExtra("recordscene_from_checkpoint", false)) {
                recordSceneLIZ = C2317371Fga.LJJIII.LJJJJJ().getCheckPointRecordSceneImmediately();
            } else {
                recordSceneLIZ = C0RXV.LIZ();
            }
            shortVideoContext2.b.x = C2268221DjV.LIZ().LJIJJLI().getDurationMode(true);
            if (recordSceneLIZ != null && !recordSceneLIZ.LJIIZILJ()) {
                shortVideoContext2.LJJJJZI(recordSceneLIZ.creationId);
                shortVideoContext2.b.g = new ShortVideoSegments(recordSceneLIZ.videoSegments);
                shortVideoContext2.b.i = TimeSpeedModelExtension.calculateRealTime(r3);
                shortVideoContext2.LJLLI(recordSceneLIZ.musicPath);
                if (!TextUtils.isEmpty(recordSceneLIZ.musicPath)) {
                    shortVideoContext2.b.j.xm(recordSceneLIZ.musicPath);
                }
                int i = recordSceneLIZ.musicStart;
                CameraComponentModel cameraComponentModel = shortVideoContext2.b;
                cameraComponentModel.f12347t = i;
                cameraComponentModel.f = recordSceneLIZ.hardEncode;
                cameraComponentModel.G = recordSceneLIZ.faceBeauty > 0;
                shortVideoContext2.LJJLJ(recordSceneLIZ.maxDuration);
                LIZLLL(shortVideoContext2);
                shortVideoContext2.c = recordSceneLIZ.audioTrack;
                C701690RXo.LJ().LJI(recordSceneLIZ.musicModel, false);
                shortVideoContext2.b.B = recordSceneLIZ.extractFramesModel;
                RecordContext recordContext = new RecordContext(StrArray.from(recordSceneLIZ.filterLabels), StrArray.from(recordSceneLIZ.filterIds), new StrArray(), new StrArray(), new StrArray(), new StrArray());
                CameraComponentModel cameraComponentModel2 = shortVideoContext2.b;
                cameraComponentModel2.N = recordContext;
                shortVideoContext2.P = recordSceneLIZ.poiModel;
                cameraComponentModel2.r = recordSceneLIZ.cherEffectParam;
                cameraComponentModel2.K = recordSceneLIZ.videoRecordMetadata;
                shortVideoContext2.s = recordSceneLIZ.commentVideoModel;
                shortVideoContext2.f12359t = recordSceneLIZ.questionInfoModel;
                C701580RXd.LIZ = recordSceneLIZ.LJ();
                if (recordSceneLIZ.challengeCenter == null) {
                    recordSceneLIZ.challengeCenter = new ChallengeCenter();
                }
                if (recordSceneLIZ.LJ() != null) {
                    recordSceneLIZ.challengeCenter.offerChallenge(IChallengeCenter.Type.RECORD, IChallengeCenter.Status.SHOOT, recordSceneLIZ.LJ());
                } else {
                    AVMusic aVMusic = recordSceneLIZ.musicModel;
                    if (aVMusic != null && (aVChallenge = aVMusic.challenge) != null) {
                        recordSceneLIZ.challengeCenter.offerChallenge(IChallengeCenter.Type.RECORD, IChallengeCenter.Status.SHOOT, aVChallenge);
                    }
                }
                shortVideoContext2.P0 = recordSceneLIZ.challengeCenter;
                shortVideoContext2.setMuted(recordSceneLIZ.micMuted);
                if (!TextUtils.isEmpty(shortVideoContext2.b.j.getMusicPath())) {
                    shortVideoContext2.v6 = true;
                }
                shortVideoContext2.W5 = recordSceneLIZ.recordBGMDelay;
                return shortVideoContext2;
            }
            shortVideoContext2.LJJJJZI(UUID.randomUUID().toString());
            ShortVideoSegments shortVideoSegments = new ShortVideoSegments();
            CameraComponentModel cameraComponentModel3 = shortVideoContext2.b;
            cameraComponentModel3.g = shortVideoSegments;
            cameraComponentModel3.i = 0L;
            boolean zBooleanValue = new C1IAA().LIZ().booleanValue();
            CameraComponentModel cameraComponentModel4 = shortVideoContext2.b;
            cameraComponentModel4.f = zBooleanValue ? 1 : 0;
            cameraComponentModel4.G = true;
            shortVideoContext2.LJJLJ(new C695310R9a().LIZ(shortVideoContext2.LJJJ() ? shortVideoContext2.b.j.getMusicPath() : null));
            shortVideoContext2.P0 = LJ(intent);
            LIZLLL(shortVideoContext2);
            return shortVideoContext2;
        }
        if (intent.hasExtra("video_edit_model")) {
            if (RecordMicrophoneOpt.LIZ()) {
                C701590RXe.LIZ = CreativePermissionManager.LIZLLL(59, AppContextManager.INSTANCE.getApplicationContext());
            }
            CameraComponentModel cameraComponentModel5 = new CameraComponentModel(1, new InterfaceC699050RNk() { // from class: X.0RXa
                @Override // X.InterfaceC699050RNk
                public final boolean LIZ() {
                    if (RecordMicrophoneOpt.LIZ() && C701590RXe.LIZ) {
                        return true;
                    }
                    return false;
                }
            });
            cameraComponentModel5.z = 0;
            shortVideoContext = new ShortVideoContext(cameraComponentModel5);
            shortVideoContext.f12357Y = C702680RaZ.LIZIZ(intent);
            shortVideoContext.G = intent.getIntExtra("edit_page_button_style", 0);
            shortVideoContext.H = (CreationParamsConfig) intent.getSerializableExtra("creation_params_config");
            SocialAVETParameterManager socialAVETParameterManager2 = SocialAVETParameterManager.INSTANCE;
            int intExtra3 = intent.getIntExtra("is_today_in_past", 0);
            socialAVETParameterManager2.getClass();
            SocialAVETParameterManager.LIZIZ(intExtra3);
            Workspace workspace = (Workspace) intent.getParcelableExtra("workspace");
            if (workspace != null) {
                shortVideoContext.b.j = workspace;
                C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("=== MusicStreamDownload: === ShortVideoContextFactory.createFromOldDraft : musicPath:");
                sb.append(workspace.getMusicPath());
                sb.append(" ===");
                ToolsLogUtil.i(c432510Gqs, StringBuilderCache.release(sb));
                InterfaceC2259851DQm interfaceC2259851DQmLJ = MusicExternalServiceImpl.LJIIJJI().LJ();
                String urlKey = C701690RXo.LJ().LIZ != null ? C701690RXo.LJ().LIZ.playUrl.getUrlKey() : "";
                if (workspace.getMusicPath() != null && interfaceC2259851DQmLJ != null && !interfaceC2259851DQmLJ.LIZIZ(workspace.getMusicPath(), urlKey).isEmpty()) {
                    ToolsLogUtil.i(c432510Gqs, "=== MusicStreamDownload: === ShortVideoContextFactory.createFromOldDraft : fileExist:true ===");
                    shortVideoContext.LJLLI(interfaceC2259851DQmLJ.LIZIZ(workspace.getMusicPath(), urlKey));
                }
            } else {
                shortVideoContext.b.j = C1FEZ.LIZ();
            }
            shortVideoContext.a = intent.getIntExtra("draft_to_edit_from", 0);
            if (intent.hasExtra("extra_bind_mv_id")) {
                shortVideoContext.t4 = intent.getStringExtra("extra_bind_mv_id");
            }
            shortVideoContext.b.f12345O = C0RD4.LIZ();
            VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) intent.getSerializableExtra("video_edit_model");
            LJIIIIZZ(shortVideoContext);
            int shootMode = videoPublishEditModel.getEditContextModel().getShootMode();
            if (intent.getBooleanExtra("extra_quick_shoot_continue_record", false)) {
                shootMode = 10;
            }
            String stringExtra = intent.getStringExtra("sticker_id");
            if (!TextUtils.isEmpty(stringExtra) && !TextUtils.equals(stringExtra, "0")) {
                shortVideoContext.C1 = stringExtra;
            }
            shortVideoContext.x2 = shootMode;
            shortVideoContext.f12356X = videoPublishEditModel.getSocialData();
            C0RXV.LJIIJ(shootMode);
            shortVideoContext.b.x = videoPublishEditModel.mDurationMode;
            MultiEditVideoRecordData curMultiEditVideoRecordData = videoPublishEditModel.getCurMultiEditVideoRecordData();
            if (curMultiEditVideoRecordData != null) {
                z2 = curMultiEditVideoRecordData.micMuted;
            } else {
                z2 = !videoPublishEditModel.hasOriginalSound();
            }
            shortVideoContext.setMuted(z2);
            shortVideoContext.LJJJJZI(videoPublishEditModel.getEditContextModel().getCreationId());
            shortVideoContext.H0 = videoPublishEditModel.getRecordModel();
            shortVideoContext.f12357Y = videoPublishEditModel.getEditReportModel();
            C2268221DjV.LIZ().LJLIIIL().LIZLLL(shortVideoContext, intent, 2);
            shortVideoContext.b.s = C0TO8.LIZ(C702560RaN.LJIIIIZZ(intent));
            shortVideoContext.b.N = new RecordContext(StrArray.from(videoPublishEditModel.mCurFilterLabels), StrArray.from(videoPublishEditModel.mCurFilterIds), new StrArray(), new StrArray(), new StrArray(), new StrArray());
            RecordScene recordScene = C701690RXo.LJ().LJIILL;
            if (recordScene != null && !recordScene.LJIIZILJ()) {
                ShortVideoSegments shortVideoSegments2 = new ShortVideoSegments(recordScene.videoSegments);
                shortVideoContext.b.g = shortVideoSegments2;
                long jCalculateRealTime = TimeSpeedModelExtension.calculateRealTime(shortVideoSegments2);
                CameraComponentModel cameraComponentModel6 = shortVideoContext.b;
                cameraComponentModel6.i = jCalculateRealTime;
                cameraComponentModel6.f12347t = recordScene.musicStart;
                cameraComponentModel6.f = recordScene.hardEncode;
                cameraComponentModel6.G = recordScene.faceBeauty > 0;
                shortVideoContext.LJJLJ(recordScene.maxDuration);
                LIZLLL(shortVideoContext);
                shortVideoContext.c = recordScene.audioTrack;
            } else {
                ShortVideoSegments shortVideoSegments3 = new ShortVideoSegments();
                CameraComponentModel cameraComponentModel7 = shortVideoContext.b;
                cameraComponentModel7.g = shortVideoSegments3;
                cameraComponentModel7.i = 0L;
                boolean zBooleanValue2 = new C1IAA().LIZ().booleanValue();
                CameraComponentModel cameraComponentModel8 = shortVideoContext.b;
                cameraComponentModel8.f = zBooleanValue2 ? 1 : 0;
                cameraComponentModel8.G = true;
                shortVideoContext.LJJLJ(new C695310R9a().LIZ(shortVideoContext.LJJJ() ? shortVideoContext.b.j.getMusicPath() : null));
                shortVideoContext.e = (int) shortVideoContext.b.b;
            }
            shortVideoContext.LJJLIL(videoPublishEditModel.getEditMusicModel().getEnableMusicLoop());
            shortVideoContext.Z = videoPublishEditModel.getPublishModel();
            shortVideoContext.H0 = videoPublishEditModel.getRecordModel();
            ChallengeCenter challengeCenter = videoPublishEditModel.getChallengeCenter();
            shortVideoContext.P0 = challengeCenter;
            if (challengeCenter == null) {
                shortVideoContext.P0 = LJ(intent);
            }
            shortVideoContext.v6 = videoPublishEditModel.isOriginUsedMusic;
            shortVideoContext.g = videoPublishEditModel.getEditMusicModel().getSelectedFrom();
            if (videoPublishEditModel.getEditContextModel() == null || videoPublishEditModel.getEditContextModel().getCreationId() == null) {
                privateType = videoPublishEditModel.getEditPermissionModel().getPrivateType();
            } else {
                privateType = C748930TJg.LJ(new C745360T5n(AwemePermissionDependScene.CREATE_FROM_DRAFT, videoPublishEditModel.getEditContextModel().getCreationId()), videoPublishEditModel.getEditPermissionModel());
            }
            shortVideoContext.V0 = privateType;
            if (videoPublishEditModel.getEditContextModel() == null || videoPublishEditModel.getEditContextModel().getCreationId() == null) {
                excludeUserList = videoPublishEditModel.getEditPermissionModel().getExcludeUserList();
            } else {
                excludeUserList = C748930TJg.LIZIZ(new C745360T5n(AwemePermissionDependScene.CREATE_FROM_DRAFT, videoPublishEditModel.getEditContextModel().getCreationId()), videoPublishEditModel.getEditPermissionModel());
            }
            shortVideoContext.b1 = excludeUserList;
            if (videoPublishEditModel.getEditContextModel() == null || videoPublishEditModel.getEditContextModel().getCreationId() == null) {
                partSeeUserList = videoPublishEditModel.getEditPermissionModel().getPartSeeUserList();
            } else {
                partSeeUserList = C748930TJg.LIZLLL(new C745360T5n(AwemePermissionDependScene.CREATE_FROM_DRAFT, videoPublishEditModel.getEditContextModel().getCreationId()), videoPublishEditModel.getEditPermissionModel());
            }
            shortVideoContext.g1 = partSeeUserList;
            shortVideoContext.p1 = videoPublishEditModel.getEditPermissionModel().getAllowRecommend();
            shortVideoContext.q = videoPublishEditModel.getEditMusicModel().getSingleSongMergedMusic();
            shortVideoContext.p = videoPublishEditModel.getEditMusicModel().getSingleSongMusic();
            shortVideoContext.j5 = videoPublishEditModel.publishExternalModel;
            if (!TextUtils.isEmpty(videoPublishEditModel.pic2VideoSource)) {
                String[] strArrSplit = videoPublishEditModel.pic2VideoSource.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                if (strArrSplit.length > 0) {
                    shortVideoContext.P4.addAll(Arrays.asList(strArrSplit));
                }
            }
            shortVideoContext.O4 = 0;
            shortVideoContext.u1 = true;
            C702490RaG.LIZJ(C701730RXs.LIZJ(videoPublishEditModel), new C702450RaC(shortVideoContext), Scene.DRAFT, Scene.RECORD);
            shortVideoContext.b.B = videoPublishEditModel.extractFramesModel;
            shortVideoContext.E4 = videoPublishEditModel.getDraftEditTransferModel();
            shortVideoContext.b.K = videoPublishEditModel.metadataMap;
            shortVideoContext.s = videoPublishEditModel.commentVideoModel;
            shortVideoContext.f12359t = videoPublishEditModel.questionInfoModel;
            if (intent.hasExtra("extra_ve_cher_effect_param")) {
                shortVideoContext.b.r = (ClientCherEffectParam) intent.getParcelableExtra("extra_ve_cher_effect_param");
            }
            int intExtra4 = intent.getIntExtra("retake_shoot_mode", -1);
            if (intExtra4 == 1) {
                LJIIIZ(intent, shortVideoContext);
            } else if (intExtra4 == 2) {
                LJII(intent, shortVideoContext);
            }
            shortVideoContext.W4 = VideoPublishEditModelExtKt.LJJZZI(videoPublishEditModel);
            shortVideoContext.LJL(videoPublishEditModel.getRecordChallenge());
            shortVideoContext.v1 = videoPublishEditModel.isPhotoMvMusic;
            shortVideoContext.l5 = videoPublishEditModel.aspectRatioContext;
            shortVideoContext.m5 = videoPublishEditModel.fromPropEffectId;
            shortVideoContext.n5 = videoPublishEditModel.fromCustomizedPropId;
            shortVideoContext.o5 = videoPublishEditModel.fromPropEffectParentId;
            shortVideoContext.s5 = videoPublishEditModel.getEditMusicModel().isRecommendClip();
            shortVideoContext.z5 = videoPublishEditModel.getEditMusicModel().getEditMusicFrom();
            shortVideoContext.B5 = videoPublishEditModel.getEditMusicModel().getDisableMusicModule();
            shortVideoContext.A5 = videoPublishEditModel.getEditMusicModel().getImportMusicId();
            shortVideoContext.S5 = videoPublishEditModel.multiSegmentPropClipsInfo;
            shortVideoContext.z4 = videoPublishEditModel.publishStage;
            shortVideoContext.W5 = videoPublishEditModel.getRecordBgmDelay();
            shortVideoContext.m6 = videoPublishEditModel.getEditContextModel().getLastGroupId();
            shortVideoContext.n6 = videoPublishEditModel.getEditContextModel().getLastGidId();
            shortVideoContext.o6 = videoPublishEditModel.getEditContextModel().getOriginalGroupId();
            shortVideoContext.p6 = videoPublishEditModel.getEditContextModel().getOriginalGidDistance().intValue();
            shortVideoContext.Y4 = videoPublishEditModel.getEditContextModel().getActivityTaskToken();
            shortVideoContext.X4 = videoPublishEditModel.getEditContextModel().getActivityVideoType();
            shortVideoContext.d7 = videoPublishEditModel.redPacketInfo;
            shortVideoContext.L0 = videoPublishEditModel.getCommerceModel();
            shortVideoContext.k5 = videoPublishEditModel.nearbyModel;
            if (videoPublishEditModel.getEditContextModel().getRecordOrientationType() != null) {
                shortVideoContext.N6 = videoPublishEditModel.getEditContextModel().getRecordOrientationType().intValue();
            }
            if (videoPublishEditModel.getEditContextModel().getTrackerDeviceOrientationType() != null) {
                shortVideoContext.O6 = videoPublishEditModel.getEditContextModel().getTrackerDeviceOrientationType().intValue();
            }
            Serializable serializableExtra = intent.getSerializableExtra("extra_demonstration_content");
            DemonstrationContent demonstrationContent = serializableExtra instanceof DemonstrationContent ? (DemonstrationContent) serializableExtra : null;
            if (RecordTemplateVideoPreviewEnable.LIZ() && demonstrationContent != null && Boolean.TRUE.equals(demonstrationContent.getHasTemplateVideo())) {
                shortVideoContext.h7 = demonstrationContent;
            }
        } else {
            if (RecordMicrophoneOpt.LIZ()) {
                C701590RXe.LIZ = CreativePermissionManager.LIZLLL(59, AppContextManager.INSTANCE.getApplicationContext());
            }
            CameraComponentModel cameraComponentModel9 = new CameraComponentModel(1, new InterfaceC699050RNk() { // from class: X.0RXb
                @Override // X.InterfaceC699050RNk
                public final boolean LIZ() {
                    if (RecordMicrophoneOpt.LIZ() && C701590RXe.LIZ) {
                        return true;
                    }
                    return false;
                }
            });
            cameraComponentModel9.z = 1;
            shortVideoContext = new ShortVideoContext(cameraComponentModel9);
            shortVideoContext.f12357Y = C702680RaZ.LIZIZ(intent);
            shortVideoContext.G = intent.getIntExtra("edit_page_button_style", 0);
            shortVideoContext.H = (CreationParamsConfig) intent.getSerializableExtra("creation_params_config");
            SocialAVETParameterManager socialAVETParameterManager3 = SocialAVETParameterManager.INSTANCE;
            int intExtra5 = intent.getIntExtra("is_today_in_past", 0);
            socialAVETParameterManager3.getClass();
            SocialAVETParameterManager.LIZIZ(intExtra5);
            BaseShortVideoContext baseShortVideoContext = (BaseShortVideoContext) intent.getSerializableExtra("video_edit_model");
            CreationData creationData = (CreationData) intent.getSerializableExtra("video_edit_model_creation_data");
            Workspace workspace2 = (Workspace) intent.getParcelableExtra("workspace");
            if (workspace2 == null) {
                Workspace workspaceLIZ = C1FEZ.LIZ();
                shortVideoContext.b.j = workspaceLIZ;
                if (creationData != null) {
                    if (((Boolean) ToolsFixShortVideoContextBuildLocalMusicPath.LIZ.getValue()).booleanValue()) {
                        String musicFilePath = creationData.getEditorData().getAudioData().getMusicFilePath();
                        if (FileUtils.LIZJ(musicFilePath)) {
                            shortVideoContext.LJLLI(musicFilePath);
                            workspaceLIZ.xm(musicFilePath);
                        } else {
                            C432510Gqs c432510Gqs2 = C432510Gqs.LIZIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("createFromInfiniDraft musicPath 1 ");
                            sb2.append(musicFilePath);
                            sb2.append(", 2 ");
                            sb2.append(creationData.getEditorData().getAudioData().getMusicModel().getMusicPath());
                            ToolsLogUtil.i(c432510Gqs2, StringBuilderCache.release(sb2));
                        }
                    } else {
                        String musicPath = creationData.getEditorData().getAudioData().getMusicModel().getMusicPath();
                        if (musicPath != null && FileUtils.LIZJ(musicPath)) {
                            shortVideoContext.LJLLI(musicPath);
                            workspaceLIZ.xm(musicPath);
                        }
                    }
                }
            } else {
                shortVideoContext.b.j = workspace2;
                if (workspace2.getMusicPath() != null && FileUtils.LIZJ(workspace2.getMusicPath())) {
                    shortVideoContext.LJLLI(workspace2.getMusicPath());
                }
            }
            shortVideoContext.a = intent.getIntExtra("draft_to_edit_from", 0);
            if (intent.hasExtra("extra_bind_mv_id")) {
                shortVideoContext.t4 = intent.getStringExtra("extra_bind_mv_id");
            }
            shortVideoContext.b.f12345O = C0RD4.LIZ();
            final InterfaceC744940T3x interfaceC744940T3xLIZIZ = C2268221DjV.LIZ().LJIIJJI().LIZIZ(baseShortVideoContext, creationData);
            LJIIIIZZ(shortVideoContext);
            int shootMode2 = interfaceC744940T3xLIZIZ.getEditContextModel().getShootMode();
            if (intent.getBooleanExtra("extra_quick_shoot_continue_record", false)) {
                shootMode2 = 10;
            }
            String stringExtra2 = intent.getStringExtra("sticker_id");
            if (!TextUtils.isEmpty(stringExtra2) && !TextUtils.equals(stringExtra2, "0")) {
                shortVideoContext.C1 = stringExtra2;
            }
            shortVideoContext.x2 = shootMode2;
            shortVideoContext.f12356X = interfaceC744940T3xLIZIZ.getSocialData();
            C0RXV.LJIIJ(shootMode2);
            shortVideoContext.b.x = interfaceC744940T3xLIZIZ.Zn();
            MultiEditVideoRecordData multiEditVideoRecordDataFo = interfaceC744940T3xLIZIZ.fo();
            if (multiEditVideoRecordDataFo != null) {
                z = multiEditVideoRecordDataFo.micMuted;
            } else {
                z = !interfaceC744940T3xLIZIZ.ur();
            }
            shortVideoContext.setMuted(z);
            shortVideoContext.LJJJJZI(interfaceC744940T3xLIZIZ.getEditContextModel().getCreationId());
            shortVideoContext.H0 = interfaceC744940T3xLIZIZ.Hq();
            shortVideoContext.f12357Y = interfaceC744940T3xLIZIZ.getEditReportModel();
            C2268221DjV.LIZ().LJLIIIL().LIZLLL(shortVideoContext, intent, 2);
            shortVideoContext.b.s = C0TO8.LIZ(C702560RaN.LJIIIIZZ(intent));
            shortVideoContext.b.N = new RecordContext(StrArray.from(interfaceC744940T3xLIZIZ.cn()), StrArray.from(interfaceC744940T3xLIZIZ.Lr()), new StrArray(), new StrArray(), new StrArray(), new StrArray());
            RecordScene recordScene2 = C701690RXo.LJ().LJIILL;
            if (recordScene2 != null && !recordScene2.LJIIZILJ()) {
                ShortVideoSegments shortVideoSegments4 = new ShortVideoSegments(recordScene2.videoSegments);
                shortVideoContext.b.g = shortVideoSegments4;
                long jCalculateRealTime2 = TimeSpeedModelExtension.calculateRealTime(shortVideoSegments4);
                CameraComponentModel cameraComponentModel10 = shortVideoContext.b;
                cameraComponentModel10.i = jCalculateRealTime2;
                cameraComponentModel10.f12347t = recordScene2.musicStart;
                cameraComponentModel10.f = recordScene2.hardEncode;
                cameraComponentModel10.G = recordScene2.faceBeauty > 0;
                shortVideoContext.LJJLJ(recordScene2.maxDuration);
                LIZLLL(shortVideoContext);
                shortVideoContext.c = recordScene2.audioTrack;
            } else {
                ShortVideoSegments shortVideoSegments5 = new ShortVideoSegments();
                CameraComponentModel cameraComponentModel11 = shortVideoContext.b;
                cameraComponentModel11.g = shortVideoSegments5;
                cameraComponentModel11.i = 0L;
                boolean zBooleanValue3 = new C1IAA().LIZ().booleanValue();
                CameraComponentModel cameraComponentModel12 = shortVideoContext.b;
                cameraComponentModel12.f = zBooleanValue3 ? 1 : 0;
                cameraComponentModel12.G = true;
                shortVideoContext.LJJLJ(new C695310R9a().LIZ(shortVideoContext.LJJJ() ? shortVideoContext.b.j.getMusicPath() : null));
                shortVideoContext.e = (int) shortVideoContext.b.b;
            }
            shortVideoContext.LJJLIL(interfaceC744940T3xLIZIZ.LJJIFFI().getEnableMusicLoop());
            shortVideoContext.Z = interfaceC744940T3xLIZIZ.getPublishModel();
            shortVideoContext.H0 = interfaceC744940T3xLIZIZ.Hq();
            ChallengeCenter challengeCenterLJJIIZ = interfaceC744940T3xLIZIZ.LJJIIZ();
            shortVideoContext.P0 = challengeCenterLJJIIZ;
            if (challengeCenterLJJIIZ == null) {
                shortVideoContext.P0 = LJ(intent);
            }
            shortVideoContext.v6 = interfaceC744940T3xLIZIZ.Wm();
            shortVideoContext.g = interfaceC744940T3xLIZIZ.LJJIFFI().getSelectedFrom();
            interfaceC744940T3xLIZIZ.getEditContextModel();
            C745360T5n c745360T5n = new C745360T5n(AwemePermissionDependScene.CREATE_FROM_DRAFT, interfaceC744940T3xLIZIZ.getEditContextModel().getCreationId());
            if (interfaceC744940T3xLIZIZ.getEditContextModel().getCreationId() == null) {
                iLJ = interfaceC744940T3xLIZIZ.getEditPermissionModel().getPrivateType();
            } else {
                iLJ = C748930TJg.LJ(c745360T5n, interfaceC744940T3xLIZIZ.getEditPermissionModel());
            }
            shortVideoContext.V0 = iLJ;
            if (interfaceC744940T3xLIZIZ.getEditContextModel().getCreationId() == null) {
                listLIZIZ = interfaceC744940T3xLIZIZ.getEditPermissionModel().getExcludeUserList();
            } else {
                listLIZIZ = C748930TJg.LIZIZ(c745360T5n, interfaceC744940T3xLIZIZ.getEditPermissionModel());
            }
            shortVideoContext.b1 = listLIZIZ;
            if (interfaceC744940T3xLIZIZ.getEditContextModel().getCreationId() == null) {
                listLIZLLL = interfaceC744940T3xLIZIZ.getEditPermissionModel().getPartSeeUserList();
            } else {
                listLIZLLL = C748930TJg.LIZLLL(c745360T5n, interfaceC744940T3xLIZIZ.getEditPermissionModel());
            }
            shortVideoContext.g1 = listLIZLLL;
            shortVideoContext.p1 = interfaceC744940T3xLIZIZ.getEditPermissionModel().getAllowRecommend();
            shortVideoContext.q = interfaceC744940T3xLIZIZ.LJJIFFI().getSingleSongMergedMusic();
            shortVideoContext.p = interfaceC744940T3xLIZIZ.LJJIFFI().getSingleSongMusic();
            shortVideoContext.j5 = interfaceC744940T3xLIZIZ.Jo();
            if (!TextUtils.isEmpty(interfaceC744940T3xLIZIZ.br())) {
                String[] strArrSplit2 = interfaceC744940T3xLIZIZ.br().split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                if (strArrSplit2.length > 0) {
                    shortVideoContext.P4.addAll(Arrays.asList(strArrSplit2));
                }
            }
            shortVideoContext.O4 = 0;
            shortVideoContext.u1 = true;
            C702490RaG.LIZJ(new InterfaceC702520RaJ() { // from class: X.0TL5
                @Override // X.InterfaceC702520RaJ
                public final String LIZ(SupportedBusiness supportedBusiness) {
                    int i2 = C702480RaF.LIZ[supportedBusiness.ordinal()];
                    if (i2 != 1) {
                        if (i2 != 3) {
                            if (i2 != 4) {
                                if (i2 != 5) {
                                    if (i2 != 6) {
                                        return null;
                                    }
                                    return interfaceC744940T3xLIZIZ.Ri().globalData;
                                }
                                return interfaceC744940T3xLIZIZ.Ri().techData;
                            }
                            return interfaceC744940T3xLIZIZ.Ri().ugData;
                        }
                        return interfaceC744940T3xLIZIZ.Ri().poiData;
                    }
                    return interfaceC744940T3xLIZIZ.qf();
                }
            }, new C702450RaC(shortVideoContext), Scene.DRAFT, Scene.RECORD);
            shortVideoContext.b.B = interfaceC744940T3xLIZIZ.Oj();
            shortVideoContext.E4 = interfaceC744940T3xLIZIZ.Ri().getDraftEditTransferModel();
            shortVideoContext.b.K = interfaceC744940T3xLIZIZ.Vp();
            shortVideoContext.s = interfaceC744940T3xLIZIZ.getCommentVideoModel();
            shortVideoContext.f12359t = interfaceC744940T3xLIZIZ.pk();
            if (intent.hasExtra("extra_ve_cher_effect_param")) {
                shortVideoContext.b.r = (ClientCherEffectParam) intent.getParcelableExtra("extra_ve_cher_effect_param");
            }
            int intExtra6 = intent.getIntExtra("retake_shoot_mode", -1);
            if (intExtra6 == 1) {
                LJIIIZ(intent, shortVideoContext);
            } else if (intExtra6 == 2) {
                LJII(intent, shortVideoContext);
            }
            shortVideoContext.W4 = interfaceC744940T3xLIZIZ.pp();
            shortVideoContext.LJL(interfaceC744940T3xLIZIZ.getRecordChallenge());
            shortVideoContext.v1 = interfaceC744940T3xLIZIZ.Zi();
            shortVideoContext.l5 = interfaceC744940T3xLIZIZ.LJIJI();
            shortVideoContext.m5 = interfaceC744940T3xLIZIZ.Kl();
            shortVideoContext.o5 = interfaceC744940T3xLIZIZ.mo();
            shortVideoContext.s5 = interfaceC744940T3xLIZIZ.LJJIFFI().isRecommendClip();
            shortVideoContext.z5 = interfaceC744940T3xLIZIZ.LJJIFFI().getEditMusicFrom();
            shortVideoContext.B5 = interfaceC744940T3xLIZIZ.LJJIFFI().getDisableMusicModule();
            shortVideoContext.A5 = interfaceC744940T3xLIZIZ.LJJIFFI().getImportMusicId();
            shortVideoContext.S5 = interfaceC744940T3xLIZIZ.sq();
            shortVideoContext.z4 = interfaceC744940T3xLIZIZ.Go();
            shortVideoContext.W5 = interfaceC744940T3xLIZIZ.Lq();
            shortVideoContext.m6 = interfaceC744940T3xLIZIZ.getEditContextModel().getLastGroupId();
            shortVideoContext.n6 = interfaceC744940T3xLIZIZ.getEditContextModel().getLastGidId();
            shortVideoContext.o6 = interfaceC744940T3xLIZIZ.getEditContextModel().getOriginalGroupId();
            shortVideoContext.p6 = interfaceC744940T3xLIZIZ.getEditContextModel().getOriginalGidDistance() == null ? -1 : interfaceC744940T3xLIZIZ.getEditContextModel().getOriginalGidDistance().intValue();
            shortVideoContext.Y4 = interfaceC744940T3xLIZIZ.getEditContextModel().getActivityTaskToken();
            shortVideoContext.X4 = interfaceC744940T3xLIZIZ.getEditContextModel().getActivityVideoType();
            shortVideoContext.d7 = interfaceC744940T3xLIZIZ.Bn();
            shortVideoContext.L0 = interfaceC744940T3xLIZIZ.getCommerceModel();
            shortVideoContext.k5 = interfaceC744940T3xLIZIZ.yr();
            if (interfaceC744940T3xLIZIZ.getEditContextModel().getRecordOrientationType() != null) {
                shortVideoContext.N6 = interfaceC744940T3xLIZIZ.getEditContextModel().getRecordOrientationType().intValue();
            }
            if (interfaceC744940T3xLIZIZ.getEditContextModel().getTrackerDeviceOrientationType() != null) {
                shortVideoContext.O6 = interfaceC744940T3xLIZIZ.getEditContextModel().getTrackerDeviceOrientationType().intValue();
            }
            if (RecordTemplateVideoPreviewEnable.LIZ() && creationData != null && creationData.getDemonstrationContent() != null) {
                DemonstrationContent demonstrationContent2 = creationData.getDemonstrationContent();
                if (Boolean.TRUE.equals(demonstrationContent2.getHasTemplateVideo())) {
                    shortVideoContext.h7 = demonstrationContent2;
                    return shortVideoContext;
                }
            }
        }
        return shortVideoContext;
    }

    /* JADX WARN: Removed duplicated region for block: B:160:0x05e9  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0635  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0693  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x06a2  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x06cf  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x06e4  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x070a A[LOOP:1: B:192:0x0708->B:193:0x070a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x071b  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x071e  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x077f  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0787  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x07e8  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0828  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0844  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x087b  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x08c4  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x08ec  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0901  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x091c  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0a11  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0a5b  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0a61  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0a7c  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0a97  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0ae4  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0b74  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0bb4  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x0bec  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0c2e  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0c3e  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x0c4e  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x0c76  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0c86  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x0cb2  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x0cc0  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x0cce  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x0cdc  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x0d08  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x0d19  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x0d26  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x0d37  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x0d48  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x0d59  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x0d69  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0d79  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x0d8b  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x0dd0  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x0de6  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x0df3  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x0e00  */
    /* JADX WARN: Removed duplicated region for block: B:441:0x0e73  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x0e7f  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x0eb5  */
    /* JADX WARN: Removed duplicated region for block: B:447:0x0ec1  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x0f09  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.shortvideo.ShortVideoContext LIZJ(android.content.Intent r22) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 3852
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0RXU.LIZJ(android.content.Intent):com.ss.android.ugc.aweme.shortvideo.ShortVideoContext");
    }

    public static ChallengeCenter LJ(Intent intent) {
        if (intent.getParcelableExtra("challenge_center") != null) {
            return (ChallengeCenter) intent.getParcelableExtra("challenge_center");
        }
        return new ChallengeCenter(new ArrayList(), new HashMap());
    }

    public static void LJI(InteractStickerStruct interactStickerStruct) {
        if (interactStickerStruct == null) {
            return;
        }
        NormalTrackTimeStamp normalTrackTimeStampLJ = C0TMS.LJ(interactStickerStruct);
        ArrayList arrayList = new ArrayList();
        if (normalTrackTimeStampLJ != null) {
            normalTrackTimeStampLJ.setX(0.0f);
            normalTrackTimeStampLJ.setY(0.0f);
        }
        arrayList.add(normalTrackTimeStampLJ);
        C739590St0.LIZLLL(interactStickerStruct, arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r6) {
        /*
            X.0kqJ r3 = X.C1339120kqJ.LIZIZ
            java.lang.String r0 = "maxDuration initMaxDuration"
            X.C1G59.LJIILIIL(r3, r0)
            com.ss.android.ugc.aweme.services.composer.common.Creation r0 = r6.U6
            long r4 = X.C0RE4.LJ(r0)
            r1 = 0
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 <= 0) goto L2c
            r6.LJJLJ(r4)
        L16:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r0 = "maxduration is "
            r2.<init>(r0)
            com.ss.android.ugc.aweme.shortvideo.CameraComponentModel r0 = r6.b
            long r0 = r0.b
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            X.C1G59.LJIILIIL(r3, r0)
            return
        L2c:
            boolean r0 = r6.LJLLLL()
            if (r0 == 0) goto L4c
            X.0R9b r0 = new X.0R9b
            com.ss.android.ugc.aweme.shortvideo.CameraComponentModel r0 = r6.b
            com.ss.android.ugc.aweme.shortvideo.DuetContext r0 = r0.s
            java.lang.String r2 = r0.d
            java.lang.String r1 = r0.c
            boolean r0 = X.C0R9W.LIZ(r0)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            long r0 = X.C695320R9b.LIZ(r0, r2, r1)
            r6.LJJLJ(r0)
            goto L16
        L4c:
            X.0R9a r2 = new X.0R9a
            r2.<init>(r6)
            boolean r0 = r6.LJJJ()
            if (r0 == 0) goto L6b
            com.ss.android.ugc.aweme.shortvideo.CameraComponentModel r1 = r6.b
            boolean r0 = r1.E
            if (r0 != 0) goto L6b
            com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace r0 = r1.j
            java.lang.String r0 = r0.getMusicPath()
        L63:
            long r0 = r2.LIZ(r0)
            r6.LJJLJ(r0)
            goto L16
        L6b:
            r0 = 0
            goto L63
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0RXU.LJFF(com.ss.android.ugc.aweme.shortvideo.ShortVideoContext):void");
    }

    public static void LJIIIIZZ(ShortVideoContext shortVideoContext) {
        if (RecordComponentsPerfExperiment.LIZ()) {
            C2317371Fga.LJIILJJIL.LIZ();
            shortVideoContext.b.d = C2382801I9j.LIZ;
            C2317371Fga.LJIILJJIL.LIZ();
            shortVideoContext.b.e = C2382801I9j.LIZIZ;
            return;
        }
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        boolean z = true;
        if (!C0RD4.LIZ() || shortVideoContext.LJLLLL() || !Keva.getRepo("tool_camera_aspect_ratio").contains("camera_aspect_ratio_width")) {
            z = false;
        }
        C2382771I9g c2382771I9gLIZ = new SourceStageRecordSceneRenderSizeProcessor(new C701600RXf(z)).LIZ();
        C2382761I9f c2382761I9f = c2382771I9gLIZ.LIZJ;
        KProperty<?>[] kPropertyArr = C2382771I9g.LIZLLL;
        shortVideoContext.b.d = c2382761I9f.getValue(c2382771I9gLIZ, kPropertyArr[0]).getWidth();
        shortVideoContext.b.e = c2382771I9gLIZ.LIZJ.getValue(c2382771I9gLIZ, kPropertyArr[0]).getHeight();
    }

    public static void LIZ(ShortVideoContext shortVideoContext) {
        boolean z;
        String str;
        boolean z2 = false;
        if (C3159014g.LIZ() == 1 && !C685550Qo2.LIZ(shortVideoContext)) {
            z = false;
        } else {
            z = true;
        }
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShortVideoContextFactory#clearMusic true, ");
        sb.append(z);
        ToolsLogUtil.i(c1339120kqJ, StringBuilderCache.release(sb));
        if (z || shortVideoContext.isMuted()) {
            z2 = true;
        }
        shortVideoContext.setMuted(z2);
        if (!TextUtils.isEmpty(shortVideoContext.b.j.getMusicPath()) && (shortVideoContext.b.k || shortVideoContext.S6)) {
            shortVideoContext.v6 = true;
        }
        shortVideoContext.g = null;
        if (shortVideoContext.LJLLLL()) {
            str = shortVideoContext.b.s.d;
        } else {
            str = null;
        }
        shortVideoContext.LJLLI(str);
        if (!TextUtils.isEmpty(shortVideoContext.b.D)) {
            CameraComponentModel cameraComponentModel = shortVideoContext.b;
            cameraComponentModel.j.xm(cameraComponentModel.D);
        } else {
            shortVideoContext.b.j.V3();
        }
        LJFF(shortVideoContext);
        shortVideoContext.e = (int) shortVideoContext.b.b;
        shortVideoContext.d = null;
        shortVideoContext.c = null;
    }

    public static void LIZLLL(ShortVideoContext shortVideoContext) {
        String urlKey;
        if (shortVideoContext.LJJJ()) {
            C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
            ToolsLogUtil.i(c432510Gqs, O.C("=== MusicStreamDownload: === ShortVideoContextFactory.extractMusicDuration : musicPath:", shortVideoContext.b.j.getMusicPath(), " ==="));
            InterfaceC2259851DQm interfaceC2259851DQmLJ = MusicExternalServiceImpl.LJIIJJI().LJ();
            if (C701690RXo.LJ().LIZ != null) {
                urlKey = C701690RXo.LJ().LIZ.playUrl.getUrlKey();
            } else {
                urlKey = "";
            }
            if (interfaceC2259851DQmLJ != null && interfaceC2259851DQmLJ.LIZIZ(shortVideoContext.b.j.getMusicPath(), urlKey).isEmpty()) {
                ToolsLogUtil.i(c432510Gqs, "=== MusicStreamDownload: === ShortVideoContextFactory.extractMusicDuration : fileExist:false ===");
                shortVideoContext.e = (int) shortVideoContext.b.b;
                return;
            }
            try {
                shortVideoContext.e = FileMetaInfoQueryManager.LJIIJ(17, shortVideoContext.b.j.getMusicPath());
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.sho54", "extmudu", "java/lang/Exception", ProfileManager.VERSION);
                shortVideoContext.e = (int) shortVideoContext.b.b;
                return;
            }
        }
        shortVideoContext.e = (int) shortVideoContext.b.b;
    }

    public static void LJII(Intent intent, ShortVideoContext shortVideoContext) {
        ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("original_segments");
        int intExtra = intent.getIntExtra("original_music_start", 0);
        AVMusic aVMusic = C701690RXo.LJ().LIZ;
        CameraComponentModel cameraComponentModel = shortVideoContext.b;
        cameraComponentModel.f12346m = 0L;
        cameraComponentModel.l = 0L;
        shortVideoContext.P0.clear();
        CameraComponentModel cameraComponentModel2 = shortVideoContext.b;
        cameraComponentModel2.k = false;
        cameraComponentModel2.C = null;
        ShortVideoSegments shortVideoSegments = new ShortVideoSegments(parcelableArrayListExtra);
        shortVideoContext.b.g = shortVideoSegments;
        long jCalculateRealTime = TimeSpeedModelExtension.calculateRealTime(shortVideoSegments);
        CameraComponentModel cameraComponentModel3 = shortVideoContext.b;
        cameraComponentModel3.i = jCalculateRealTime;
        cameraComponentModel3.j.a.Jg(C1FEY.LIZIZ);
        shortVideoContext.S6 = true;
        if (aVMusic != null) {
            String strLJIJJLI = C2268221DjV.LIZ().LJLJLLL().LJIJJLI(aVMusic);
            shortVideoContext.b.j.xm(strLJIJJLI);
            shortVideoContext.LJLLI(strLJIJJLI);
            shortVideoContext.b.f12347t = intExtra;
            return;
        }
        LIZ(shortVideoContext);
    }

    public static void LJIIIZ(Intent intent, ShortVideoContext shortVideoContext) {
        RetakeVideoContext retakeVideoContext = (RetakeVideoContext) intent.getParcelableExtra("retake_video");
        long j = retakeVideoContext.a;
        CameraComponentModel cameraComponentModel = shortVideoContext.b;
        cameraComponentModel.f12346m = j;
        cameraComponentModel.l = 0L;
        cameraComponentModel.k = true;
        if (retakeVideoContext.e != null) {
            shortVideoContext.b.g = new ShortVideoSegments(retakeVideoContext.e.editSegments);
        }
        shortVideoContext.LJI().clear();
        Workspace workspace = shortVideoContext.b.j;
        workspace.a.Jg(retakeVideoContext.f);
        shortVideoContext.b.C = retakeVideoContext;
        MultiEditVideoRecordData multiEditVideoRecordData = retakeVideoContext.e.curMultiEditVideoRecordData;
        String str = multiEditVideoRecordData.musicPath;
        boolean zIsPlaySingleSegmentMusic = multiEditVideoRecordData.isPlaySingleSegmentMusic();
        if (str != null && zIsPlaySingleSegmentMusic) {
            int i = retakeVideoContext.e.curMultiEditVideoRecordData.musicTrimIn;
            CameraComponentModel cameraComponentModel2 = shortVideoContext.b;
            cameraComponentModel2.f12347t = i;
            cameraComponentModel2.j.xm(str);
            shortVideoContext.LJLLI(str);
            return;
        }
        LIZ(shortVideoContext);
    }
}
