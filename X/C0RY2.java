package X;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.interactsticker.videoqa.model.QuestionInfoModel;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.services.composer.IntentExtKt;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.ImportVideoInfo;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointMobEventHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditChallengeModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditGameModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditImportModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.model.AnchorNoteModel;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.tools.extension.Scene;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.creative.EditInsertPropParam;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.social.SocialData;
import com.ss.ugc.aweme.social.UnModifyPublishParams;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0RY2, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RY2 {
    public static final /* synthetic */ int LIZ = 0;

    public static Intent LIZ(Context context, Intent startIntent, EditImportModel editImportModel, Workspace workspace, List videoSegment, long j, ShortVideoContext shortVideoContext) {
        long jCurrentTimeMillis;
        boolean z;
        boolean z2;
        String appId;
        boolean z3;
        boolean z4;
        int i;
        boolean z5;
        boolean z6;
        String musicId;
        String mid;
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(startIntent, "startIntent");
        Intrinsics.checkNotNullParameter(editImportModel, "editImportModel");
        Intrinsics.checkNotNullParameter(workspace, "workspace");
        Intrinsics.checkNotNullParameter(videoSegment, "videoSegment");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        startIntent.getBooleanExtra("from_music_detail", false);
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        Iterator it = videoSegment.iterator();
        while (it.hasNext()) {
            VideoSegment videoSegment2 = (VideoSegment) it.next();
            int[] iArrLIZLLL = videoSegment2.LIZLLL();
            arrayList.add(new ImportVideoInfo(iArrLIZLLL[0], iArrLIZLLL[1], videoSegment2.LIZIZ(), videoSegment2.LIZJ(), videoSegment2.LJI(true), videoSegment2.c, videoSegment2.LJ() - videoSegment2.LJIIIIZZ(), videoSegment2.x, videoSegment2.y, videoSegment2.z, videoSegment2.A, videoSegment2.LJFF(), videoSegment2.LJII(), videoSegment2.LJI(false), videoSegment2.C, videoSegment2.E));
        }
        String stringExtra = startIntent.getStringExtra("creation_id");
        String stringExtra2 = startIntent.getStringExtra("cc_vid");
        String stringExtra3 = startIntent.getStringExtra("task_id");
        ArrayList<String> stringArrayListExtra = startIntent.getStringArrayListExtra("challenge_names");
        List list = (List) startIntent.getSerializableExtra("task_mentioned_users");
        Serializable serializableExtra = startIntent.getSerializableExtra("comment_video_model");
        if (!(serializableExtra instanceof CommentVideoModel)) {
            serializableExtra = null;
        }
        Serializable serializableExtra2 = startIntent.getSerializableExtra("extra_video_question_answer");
        if (!(serializableExtra2 instanceof QuestionInfoModel)) {
            serializableExtra2 = null;
        }
        Serializable serializableExtra3 = startIntent.getSerializableExtra("flash_mob_model");
        if (!(serializableExtra3 instanceof InteractStickerStruct)) {
            serializableExtra3 = null;
        }
        Intent intent = new Intent();
        UnModifyPublishParams unModifyPublishParams = shortVideoContext.k;
        if (!(unModifyPublishParams instanceof Parcelable)) {
            unModifyPublishParams = null;
        }
        intent.putExtra("unmodifiable_publish_params", (Parcelable) unModifyPublishParams);
        intent.putExtra("tools_intent_session_start_time", System.currentTimeMillis());
        intent.putExtra("workspace", workspace);
        long[] jArr = {-1, -1};
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : videoSegment) {
            if (!((VideoSegment) obj).j) {
                arrayList2.add(obj);
            }
        }
        EditPreviewInfo editPreviewInfoLIZ = C0SB9.LIZ(true, workspace, arrayList2, jArr);
        Intrinsics.checkNotNull(editPreviewInfoLIZ, "null cannot be cast to non-null type android.os.Parcelable");
        intent.putExtra("extra_edit_preview_info", (Parcelable) editPreviewInfoLIZ);
        intent.putExtra("extra_start_enter_edit_page", j);
        if (j > 0) {
            jCurrentTimeMillis = System.currentTimeMillis() - j;
        } else {
            jCurrentTimeMillis = -1;
        }
        intent.putExtra("extra_import_compile_cost_time", jCurrentTimeMillis);
        intent.putExtra("EXTRA_PUBLISH_EXTERNAL_MODEL", startIntent.getSerializableExtra("EXTRA_PUBLISH_EXTERNAL_MODEL"));
        intent.putExtra("EXTRA_PUBLISH_NEARBY_MODEL", startIntent.getSerializableExtra("EXTRA_PUBLISH_NEARBY_MODEL"));
        if (!arrayList.isEmpty()) {
            intent.putParcelableArrayListExtra("extra_import_video_info_list", arrayList);
        }
        intent.putExtra("send_to_user_head", startIntent.getSerializableExtra("send_to_user_head"));
        intent.putExtra("conversation_id", startIntent.getStringExtra("conversation_id"));
        intent.putExtra("to_user_id", startIntent.getStringExtra("to_user_id"));
        intent.putExtra("contribution_hot_spot", startIntent.getStringExtra("contribution_hot_spot"));
        intent.putExtra("conversation_show_name", startIntent.getStringExtra("conversation_show_name"));
        intent.putExtra("red_packet_open_msg_id", startIntent.getStringExtra("red_packet_open_msg_id"));
        intent.putExtra("extra_mention_user_model", startIntent.getSerializableExtra("extra_mention_user_model"));
        Parcelable parcelableExtra = startIntent.getParcelableExtra("red_packet_video_info");
        if (!(parcelableExtra instanceof Parcelable)) {
            parcelableExtra = null;
        }
        intent.putExtra("red_packet_video_info", parcelableExtra);
        intent.putExtra("dir", C1FEY.LIZ);
        intent.putExtra("comment_video_model", serializableExtra);
        if (serializableExtra3 != null && C0L8U.LIZ()) {
            intent.putExtra("flash_mob_model", serializableExtra3);
        }
        intent.putExtra("extra_video_question_answer", serializableExtra2);
        intent.putExtra("task_id", stringExtra3);
        intent.putExtra("enable_music_path_check", false);
        intent.putExtra("cc_vid", stringExtra2);
        Parcelable parcelableExtra2 = startIntent.getParcelableExtra("poi_struct_in_tools_line");
        if (!(parcelableExtra2 instanceof Parcelable)) {
            parcelableExtra2 = null;
        }
        intent.putExtra("poi_struct_in_tools_line", parcelableExtra2);
        intent.putExtra("edit_publish_session_end_together", startIntent.getBooleanExtra("edit_publish_session_end_together", false));
        intent.putExtra("story_mediaType", 1);
        Serializable serializableExtra4 = startIntent.getSerializableExtra("extra_share_context");
        if (serializableExtra4 != null) {
            intent.putExtra("extra_share_context", serializableExtra4);
        }
        intent.putExtra("extra_share_app_name", startIntent.getStringExtra("extra_share_app_name"));
        if (shortVideoContext.k4 != null) {
            z = true;
        } else {
            z = false;
        }
        intent.putExtra("back_to_main_after_publish", !z);
        if (!shortVideoContext.l4 && shortVideoContext.k4 == null) {
            z2 = false;
        } else {
            z2 = true;
        }
        intent.putExtra("enter_record_from_other_platform", z2);
        MicroAppModel microAppModel = shortVideoContext.k4;
        if (microAppModel != null) {
            appId = microAppModel.getAppId();
        } else {
            appId = null;
        }
        intent.putExtra("micro_app_id", appId);
        intent.putExtra("micro_app_info", shortVideoContext.k4);
        intent.putExtra("auto_add_text", (String) null);
        intent.putExtra("media_width", 0);
        intent.putExtra("media_height", 0);
        SocialData socialData = shortVideoContext.getSocialData();
        if (!(socialData instanceof Parcelable)) {
            socialData = null;
        }
        intent.putExtra("extra_social_data", (Parcelable) socialData);
        Parcelable parcelableExtra3 = startIntent.getParcelableExtra("game_red_pack");
        if (parcelableExtra3 != null) {
            intent.putExtra("game_red_pack", parcelableExtra3);
        }
        intent.putExtra("is_show_red_pack_sticker", shortVideoContext.g6);
        int i2 = shortVideoContext.b.f12347t;
        if (i2 > 0) {
            intent.putExtra("music_start", i2);
        }
        EditGameModel editGameModelLJIIIZ = C702560RaN.LJIIIZ(startIntent);
        if (editGameModelLJIIIZ.isGame() && editGameModelLJIIIZ.getBackToMiniGameAfterPublish() && TextUtils.equals(editGameModelLJIIIZ.getMiniGameLaunchFrom(), "kuaipai")) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            intent.putExtra("extra_request_code", -1);
        }
        StringBuilder sb = new StringBuilder();
        Iterator it2 = videoSegment.iterator();
        while (it2.hasNext()) {
            VideoSegment videoSegment3 = (VideoSegment) it2.next();
            if (!TextUtils.isEmpty(videoSegment3.o)) {
                sb.append(videoSegment3.o);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (!TextUtils.isEmpty(string)) {
            String strSubstring = string.substring(0, string.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            intent.putExtra("md5", strSubstring);
        }
        intent.putExtra("extra_stickpoint_music_list", startIntent.getSerializableExtra("extra_stickpoint_music_list"));
        intent.putExtra("extra_plus_icon_type", shortVideoContext.d5);
        String stringExtra4 = startIntent.getStringExtra("sticker_id_from_im");
        if (StringExtKt.isNotNullOrEmpty(stringExtra4)) {
            intent.putExtra("sticker_id", stringExtra4);
        }
        intent.putExtra("extra_camera_type", shortVideoContext.e5);
        AnchorNoteModel anchorNoteModelLJ = shortVideoContext.LJ();
        if (!(anchorNoteModelLJ instanceof Parcelable)) {
            anchorNoteModelLJ = null;
        }
        intent.putExtra("anchor_monitor_model", (Parcelable) anchorNoteModelLJ);
        String str2 = shortVideoContext.B6;
        if (str2 != null && str2.length() != 0) {
            intent.putExtra("image_template_id", shortVideoContext.B6);
        }
        SlideImageTemplateModel slideImageTemplateModel = shortVideoContext.h;
        if (slideImageTemplateModel != null) {
            Intrinsics.checkNotNull(slideImageTemplateModel, "null cannot be cast to non-null type android.os.Parcelable");
            intent.putExtra("extra_edit_page_slide_image_template", (Parcelable) slideImageTemplateModel);
        }
        SlideGenericTemplateModel slideGenericTemplateModel = shortVideoContext.i;
        if (slideGenericTemplateModel != null) {
            Intrinsics.checkNotNull(slideGenericTemplateModel, "null cannot be cast to non-null type android.os.Parcelable");
            intent.putExtra("extra_edit_page_slide_generic_template", (Parcelable) slideGenericTemplateModel);
        }
        C702490RaG.LIZIZ(startIntent, intent, Scene.CUT, Scene.EDIT);
        StringBuilder sb2 = new StringBuilder();
        Iterator it3 = videoSegment.iterator();
        while (it3.hasNext()) {
            VideoSegment videoSegment4 = (VideoSegment) it3.next();
            if (!TextUtils.isEmpty(videoSegment4.n)) {
                sb2.append(videoSegment4.n);
                sb2.append(";");
            }
        }
        String string2 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        if (!TextUtils.isEmpty(string2)) {
            z4 = false;
            String strSubstring2 = string2.substring(0, string2.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            intent.putExtra("poi_data_in_tools_line", strSubstring2);
        } else {
            z4 = false;
        }
        intent.putExtra("source_is_hdr", startIntent.getBooleanExtra("source_is_hdr", z4));
        if (shortVideoContext.y6 && (str = shortVideoContext.z6) != null && !StringsKt__StringsKt.isBlank(str)) {
            intent.putExtra("video_remote_vid", shortVideoContext.z6);
            intent.putExtra("video_remote_can_skip_upload", shortVideoContext.y6);
        }
        C702680RaZ.LJII(intent, shortVideoContext.L0);
        C702560RaN.LJJ(intent, C702560RaN.LJIIIZ(startIntent));
        C702560RaN.LJJIIZ(intent, shortVideoContext.LJJIFFI());
        EditMusicModel editMusicModel = new EditMusicModel();
        if (editImportModel.getEnableMusicSyncMode()) {
            editMusicModel.setSelectedFrom("sync_page_recommend");
        }
        editMusicModel.setDisableMusicModule(shortVideoContext.B5);
        editMusicModel.setImportMusicId(shortVideoContext.A5);
        if (editMusicModel.getSelectedFrom() == null) {
            editMusicModel.setSelectedFrom(shortVideoContext.g);
        }
        if (shortVideoContext.p != null && shortVideoContext.q != null) {
            AVMusic aVMusic = C701690RXo.LJ().LIZ;
            if (aVMusic != null) {
                musicId = aVMusic.getMusicId();
            } else {
                musicId = null;
            }
            Music music = shortVideoContext.q;
            if (music != null) {
                mid = music.getMid();
            } else {
                mid = null;
            }
            if (Intrinsics.areEqual(musicId, mid)) {
                editMusicModel.setSingleSongMusic(shortVideoContext.p);
                editMusicModel.setSingleSongMergedMusic(shortVideoContext.q);
            }
        }
        if (!TextUtils.isEmpty(shortVideoContext.r)) {
            editMusicModel.setSimilarMusicId(shortVideoContext.r);
        }
        C702560RaN.LJJIFFI(intent, editMusicModel);
        EditChallengeModel editChallengeModel = new EditChallengeModel();
        editChallengeModel.setChallengeCenter(shortVideoContext.P0);
        editChallengeModel.setChallengeList(C701500RWv.LIZ(shortVideoContext));
        editChallengeModel.setChallengeFromChallengePage(C701500RWv.LIZIZ(shortVideoContext));
        C702560RaN.LJIJJ(intent, editChallengeModel);
        C702560RaN.LJJIIJZLJL(intent, shortVideoContext.LJIJJ());
        intent.putExtra("creation_params_config", shortVideoContext.H);
        editImportModel.setFastImport(true);
        if (videoSegment.isEmpty()) {
            i = 0;
        } else {
            Iterator it4 = videoSegment.iterator();
            i = 0;
            while (it4.hasNext()) {
                if (((VideoSegment) it4.next()).B && (i = i + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        editImportModel.setPhotoCount(i);
        editImportModel.setVideoCount(videoSegment.size() - i);
        if (videoSegment.size() > 1) {
            z5 = true;
        } else {
            z5 = false;
        }
        editImportModel.setMultiVideoUpload(z5);
        editImportModel.setFromCut(true);
        if (videoSegment.size() > 1) {
            z6 = true;
        } else {
            z6 = false;
        }
        editImportModel.setFromMultiCut(z6);
        editImportModel.setFastImportResolution(C02D8.LIZ());
        C702560RaN.LJJI(intent, editImportModel);
        EditContextModel editContextModel = new EditContextModel();
        editContextModel.setOrigin(0);
        editContextModel.setCreationId(stringExtra);
        editContextModel.setShootMode(startIntent.getIntExtra("shoot_mode", -1));
        editContextModel.setActivityVideoType(shortVideoContext.X4);
        editContextModel.setActivityTaskToken(shortVideoContext.Y4);
        String str3 = shortVideoContext.m6;
        if (str3 != null && !StringsKt__StringsKt.isBlank(str3)) {
            editContextModel.setLastGroupId(shortVideoContext.m6);
        }
        String str4 = shortVideoContext.n6;
        if (str4 != null && !StringsKt__StringsKt.isBlank(str4)) {
            editContextModel.setLastGidId(shortVideoContext.n6);
        }
        String str5 = shortVideoContext.o6;
        if (str5 != null && !StringsKt__StringsKt.isBlank(str5)) {
            editContextModel.setOriginalGroupId(shortVideoContext.o6);
        }
        int i3 = shortVideoContext.p6;
        if (i3 != -1) {
            editContextModel.setOriginalGidDistance(Integer.valueOf(i3));
        }
        C702560RaN.LJIL(intent, editContextModel);
        EditReportModel editReportModel = shortVideoContext.getEditReportModel();
        editReportModel.setContentSource("upload");
        editReportModel.setContentType(StickPointMobEventHelper.LIZIZ(false));
        C702680RaZ.LJIIIIZZ(intent, editReportModel);
        PublishModel publishModel = shortVideoContext.getPublishModel();
        Intrinsics.checkNotNullExpressionValue(publishModel, "getPublishModel(...)");
        C755540Tdd c755540Tdd = new C755540Tdd(publishModel);
        c755540Tdd.LJ(shortVideoContext.k4);
        c755540Tdd.LIZJ(null, stringArrayListExtra);
        c755540Tdd.LJFF(list);
        c755540Tdd.LIZLLL(shortVideoContext.s);
        C702560RaN.LJJIIJ(intent, c755540Tdd.LIZ());
        IntentExtKt.putComposerCreationData(intent, shortVideoContext.U6);
        EditInsertPropParam editInsertPropParam = shortVideoContext.Y6;
        if (editInsertPropParam != null) {
            intent.putExtra("edit_page_insert_prop", (Parcelable) editInsertPropParam);
        }
        return intent;
    }
}
