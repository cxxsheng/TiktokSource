package X;

import android.content.Intent;
import android.os.Parcelable;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.infosticker.StickerChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.beauty.BeautifySegmentInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditChallengeModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditDuetModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditGameModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditImportModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditOriginTextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditShareModel;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.creative.AIGCStickerModel;
import com.ss.ugc.aweme.creative.AdvanceEditorModel;
import com.ss.ugc.aweme.creative.AudioAlgorithmModel;
import com.ss.ugc.aweme.creative.BeautyModel;
import com.ss.ugc.aweme.creative.CaptionModel;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.creative.QuickStoryModel;
import com.ss.ugc.aweme.creative.RecordModel;
import com.ss.ugc.aweme.creative.SmartVideoModel;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RaN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C702560RaN {
    public static final AdvanceEditorModel LIZLLL(Intent intent) {
        if (intent == null) {
            return null;
        }
        return (AdvanceEditorModel) intent.getParcelableExtra("extra_advance_editor_model");
    }

    public static final AudioAlgorithmModel LJ(Intent intent) {
        if (intent == null) {
            return null;
        }
        return (AudioAlgorithmModel) intent.getParcelableExtra("extra_audio_algorithm_data");
    }

    public static final EditOriginTextModel LJIILIIL(Intent intent) {
        if (intent == null) {
            return null;
        }
        return (EditOriginTextModel) intent.getSerializableExtra("extra_origin_text_model");
    }

    public static final QuickStoryModel LJIILLIIL(Intent intent) {
        if (intent == null) {
            return null;
        }
        return (QuickStoryModel) intent.getParcelableExtra("extra_quick_story_model");
    }

    public static final AIGCStickerModel LIZJ(Intent intent) {
        if (intent == null) {
            return null;
        }
        Serializable serializableExtra = intent.getSerializableExtra("extra_aigc_model");
        if (!(serializableExtra instanceof AIGCStickerModel)) {
            return null;
        }
        return (AIGCStickerModel) serializableExtra;
    }

    public static final BeautyModel LJFF(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Serializable serializableExtra = intent.getSerializableExtra("extra_edit_beauty_model");
        if (serializableExtra instanceof BeautyModel) {
            return (BeautyModel) serializableExtra;
        }
        return null;
    }

    public static final CaptionModel LJI(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Serializable serializableExtra = intent.getSerializableExtra("EXTRA_EDIT_CAPTION_MODEL");
        if (serializableExtra instanceof CaptionModel) {
            return (CaptionModel) serializableExtra;
        }
        return null;
    }

    public static final EditDuetModel LJIIIIZZ(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Serializable serializableExtra = intent.getSerializableExtra("extra_edit_duet_model");
        if (serializableExtra instanceof EditDuetModel) {
            return (EditDuetModel) serializableExtra;
        }
        return null;
    }

    public static final EditGameModel LJIIIZ(Intent intent) {
        EditGameModel editGameModel;
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Serializable serializableExtra = intent.getSerializableExtra("extra_edit_game_model");
        if (!(serializableExtra instanceof EditGameModel) || (editGameModel = (EditGameModel) serializableExtra) == null) {
            return new EditGameModel();
        }
        return editGameModel;
    }

    public static final EditImportModel LJIIJ(Intent intent) {
        EditImportModel editImportModel;
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Serializable serializableExtra = intent.getSerializableExtra("extra_edit_import_model");
        if (!(serializableExtra instanceof EditImportModel) || (editImportModel = (EditImportModel) serializableExtra) == null) {
            return new EditImportModel();
        }
        return editImportModel;
    }

    public static final BeautifySegmentInfo LJIIL(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Serializable serializableExtra = intent.getSerializableExtra("extra_record_beauty_new_model");
        if (serializableExtra instanceof BeautifySegmentInfo) {
            return (BeautifySegmentInfo) serializableExtra;
        }
        return null;
    }

    public static final EditPermissionModel LJIILJJIL(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Serializable serializableExtra = intent.getSerializableExtra("extra_edit_permission_model");
        if (serializableExtra instanceof EditPermissionModel) {
            return (EditPermissionModel) serializableExtra;
        }
        return null;
    }

    public static final RecordModel LJIIZILJ(Intent intent) {
        RecordModel recordModel;
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Parcelable parcelableExtra = intent.getParcelableExtra("extra_record_model");
        if (!(parcelableExtra instanceof RecordModel) || (recordModel = (RecordModel) parcelableExtra) == null) {
            return new RecordModel(null, null, null);
        }
        return recordModel;
    }

    public static final EditShareModel LJIJ(Intent intent) {
        EditShareModel editShareModel;
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Serializable serializableExtra = intent.getSerializableExtra("extra_edit_share_model");
        if (!(serializableExtra instanceof EditShareModel) || (editShareModel = (EditShareModel) serializableExtra) == null) {
            return new EditShareModel();
        }
        return editShareModel;
    }

    public static final EditContextModel LIZIZ(Intent intent) {
        EditContextModel editContextModel;
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (intent.getSerializableExtra("EXTRA_EDIT_CONTEXT_MODEL") != null) {
            Serializable serializableExtra = intent.getSerializableExtra("EXTRA_EDIT_CONTEXT_MODEL");
            Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel");
            editContextModel = (EditContextModel) serializableExtra;
        } else {
            editContextModel = new EditContextModel();
        }
        LIZ(intent, editContextModel);
        return editContextModel;
    }

    public static final EditMusicModel LJIIJJI(Intent intent) {
        EditMusicModel editMusicModel;
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Serializable serializableExtra = intent.getSerializableExtra("extra_edit_music_model");
        if (!(serializableExtra instanceof EditMusicModel) || (editMusicModel = (EditMusicModel) serializableExtra) == null) {
            editMusicModel = new EditMusicModel();
        }
        String stringExtra = intent.getStringExtra("music_origin");
        if (stringExtra != null && stringExtra.length() != 0) {
            editMusicModel.setSelectedFrom(stringExtra);
        }
        if (intent.hasExtra("default_origin_voice_volume")) {
            editMusicModel.setVoiceVolume(intent.getDoubleExtra("album_default_choose_tab_name", 1.0d));
        }
        return editMusicModel;
    }

    public static final EditChallengeModel LJII(Intent intent) {
        EditChallengeModel editChallengeModel;
        StickerChallenge stickerChallenge;
        ChallengeCenter challengeCenter;
        AVChallenge aVChallenge;
        AVChallenge aVChallenge2;
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Serializable serializableExtra = intent.getSerializableExtra("extra_edit_challenge_model");
        if (!(serializableExtra instanceof EditChallengeModel) || (editChallengeModel = (EditChallengeModel) serializableExtra) == null) {
            editChallengeModel = new EditChallengeModel();
        }
        Parcelable parcelableExtra = intent.getParcelableExtra("challenge");
        if ((parcelableExtra instanceof AVChallenge) && (aVChallenge2 = (AVChallenge) parcelableExtra) != null) {
            editChallengeModel.setChallengeFromChallengePage(aVChallenge2);
        }
        Parcelable parcelableExtra2 = intent.getParcelableExtra("extra_open_record_challenge");
        if ((parcelableExtra2 instanceof AVChallenge) && (aVChallenge = (AVChallenge) parcelableExtra2) != null) {
            editChallengeModel.setChallengeFromChallengePage(aVChallenge);
        }
        Parcelable parcelableExtra3 = intent.getParcelableExtra("challenge_center");
        if ((parcelableExtra3 instanceof ChallengeCenter) && (challengeCenter = (ChallengeCenter) parcelableExtra3) != null) {
            editChallengeModel.setChallengeCenter(challengeCenter);
        }
        Parcelable parcelableExtra4 = intent.getParcelableExtra("sticker_challenge");
        if ((parcelableExtra4 instanceof StickerChallenge) && (stickerChallenge = (StickerChallenge) parcelableExtra4) != null) {
            editChallengeModel.setStickerChallenge(stickerChallenge);
        }
        return editChallengeModel;
    }

    public static final PublishModel LJIILL(Intent intent) {
        PublishModel publishModel;
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Parcelable parcelableExtra = intent.getParcelableExtra("extra_publish_model");
        if (!(parcelableExtra instanceof PublishModel) || (publishModel = (PublishModel) parcelableExtra) == null) {
            return new PublishModel(null, 0.0f, null, null, null, false, null, 0.0f, 0.0f, null, new ArrayList(), null, null, false, false, 0, 0, null, null, new ArrayList(), new ArrayList(), false, null, null, null, null, new ArrayList(), null, false, false, null, false, null, null, null, null, null, null, null, null, null, null, null, new ArrayList(), false, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        }
        return publishModel;
    }

    public static final void LJIJI(Intent intent, BeautyModel beautyModel) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        if (beautyModel != null) {
            intent.putExtra("extra_edit_beauty_model", beautyModel);
        }
    }

    public static final void LJIJJ(Intent intent, EditChallengeModel editChallengeModel) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        if (editChallengeModel != null) {
            intent.putExtra("extra_edit_challenge_model", editChallengeModel);
        }
    }

    public static final void LJIJJLI(Intent intent, EditDuetModel editDuetModel) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        if (editDuetModel != null) {
            intent.putExtra("extra_edit_duet_model", editDuetModel);
        }
    }

    public static final void LJIL(Intent intent, EditContextModel editContextModel) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (editContextModel != null) {
            intent.putExtra("EXTRA_EDIT_CONTEXT_MODEL", editContextModel);
        }
    }

    public static final void LJJ(Intent intent, EditGameModel editGameModel) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        if (editGameModel != null) {
            intent.putExtra("extra_edit_game_model", editGameModel);
        }
    }

    public static final void LJJI(Intent intent, EditImportModel editImportModel) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        if (editImportModel != null) {
            intent.putExtra("extra_edit_import_model", editImportModel);
        }
    }

    public static final void LJJIFFI(Intent intent, EditMusicModel editMusicModel) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        if (editMusicModel != null) {
            intent.putExtra("extra_edit_music_model", editMusicModel);
        }
    }

    public static final void LJJII(Intent intent, BeautifySegmentInfo beautifySegmentInfo) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        if (beautifySegmentInfo != null) {
            intent.putExtra("extra_record_beauty_new_model", (Serializable) beautifySegmentInfo);
        }
    }

    public static final void LJJIII(Intent intent, EditPermissionModel editPermissionModel) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Intrinsics.checkNotNullParameter(editPermissionModel, "editPermissionModel");
        intent.putExtra("extra_edit_permission_model", editPermissionModel);
    }

    public static final void LJJIIJ(Intent intent, PublishModel publishModel) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        if (publishModel != null) {
            intent.putExtra("extra_publish_model", (Parcelable) publishModel);
        }
    }

    public static final void LJJIIJZLJL(Intent intent, RecordModel recordModel) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        if (recordModel != null) {
            intent.putExtra("extra_record_model", (Parcelable) recordModel);
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, kotlin.Unit] */
    public static final void LJJIIZ(Intent intent, SmartVideoModel smartVideoModel) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        if (smartVideoModel != null) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            intent.putExtra("smart_video_model", (Parcelable) smartVideoModel);
        }
    }

    public static final void LIZ(Intent intent, EditContextModel editContextModel) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(editContextModel, "editContextModel");
        if (intent.hasExtra("creation_id")) {
            editContextModel.setCreationId(intent.getStringExtra("creation_id"));
        }
        if (intent.hasExtra("shoot_mode")) {
            editContextModel.setShootMode(intent.getIntExtra("shoot_mode", 0));
        }
        if (intent.hasExtra("activity_video_type")) {
            editContextModel.setActivityVideoType(intent.getIntExtra("activity_video_type", -1));
        }
        if (intent.hasExtra("activity_task_token")) {
            editContextModel.setActivityTaskToken(intent.getStringExtra("activity_task_token"));
        }
        if (intent.hasExtra("origin")) {
            editContextModel.setOrigin(intent.getIntExtra("origin", 0));
        }
        if (intent.hasExtra("record_mode")) {
            editContextModel.setRecordMode(intent.getIntExtra("record_mode", 0));
        }
        if (intent.hasExtra("extra_origin_avatar_uri")) {
            editContextModel.setOriginAvatarUri(intent.getStringExtra("extra_origin_avatar_uri"));
        }
        if (intent.hasExtra("draft_type")) {
            editContextModel.setDraftType(intent.getIntExtra("draft_type", -1));
        }
        if (intent.hasExtra("extra_classics_mv_mode")) {
            editContextModel.setClassicMvMode(intent.getBooleanExtra("extra_classics_mv_mode", false));
        }
        if (intent.hasExtra("max_duration")) {
            editContextModel.setMaxDuration(intent.getLongExtra("max_duration", 15000L));
        }
        if (intent.hasExtra("contain_backgroundvideo")) {
            editContextModel.setContainbackgroundvideo(intent.getBooleanExtra("contain_backgroundvideo", false));
        }
        if (intent.hasExtra("extra_current_zoom_value")) {
            editContextModel.setCurrentZoomValue(Float.valueOf(intent.getFloatExtra("extra_current_zoom_value", -1.0f)));
        }
        if (intent.hasExtra("disable_add_thumbnail")) {
            editContextModel.setDisableAddThumbnail(Boolean.valueOf(intent.getBooleanExtra("disable_add_thumbnail", false)));
        }
        if (intent.hasExtra("extra_photo_mv_mode")) {
            editContextModel.setPhotoMvMode(intent.getBooleanExtra("extra_photo_mv_mode", false));
        }
        if (intent.hasExtra("extra_record_to_edit_frame_optimize")) {
            editContextModel.setDontMergeVideoSegments(intent.getBooleanExtra("extra_record_to_edit_frame_optimize", false));
        }
        if (intent.hasExtra("last_group_id") && !TextUtils.isEmpty("last_group_id")) {
            editContextModel.setLastGroupId(intent.getStringExtra("last_group_id"));
        }
        if (intent.hasExtra("last_gid_id") && !TextUtils.isEmpty("last_gid_id")) {
            editContextModel.setLastGidId(intent.getStringExtra("last_gid_id"));
        }
        if (intent.hasExtra("original_group_id") && !TextUtils.isEmpty("original_group_id")) {
            editContextModel.setOriginalGroupId(intent.getStringExtra("original_group_id"));
        }
        if (intent.hasExtra("original_gid_distance")) {
            editContextModel.setOriginalGidDistance(Integer.valueOf(intent.getIntExtra("original_gid_distance", -1)));
        }
        if (intent.hasExtra("edit_page_button_style")) {
            editContextModel.setEditPageBottomButtonStyle(intent.getIntExtra("edit_page_button_style", 0));
        }
        if (intent.hasExtra("extra_continue_edit_scene")) {
            editContextModel.setContinueEditScene(intent.getIntExtra("extra_continue_edit_scene", 0));
        }
        if (intent.hasExtra("open_filter_panel")) {
            editContextModel.setOpenFilterPanel(intent.getBooleanExtra("open_filter_panel", false));
        }
        if (intent.hasExtra("open_edit_thumbnail")) {
            editContextModel.setEditingThumbnailOpen(intent.getBooleanExtra("open_edit_thumbnail", false));
        }
        if (intent.hasExtra("open_music_beats")) {
            editContextModel.setOpenMusicBeats(Boolean.valueOf(intent.getBooleanExtra("open_music_beats", false)));
        }
    }
}
