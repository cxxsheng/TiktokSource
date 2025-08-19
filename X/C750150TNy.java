package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.creative.CreativeSuppressCheck;
import com.ss.android.ugc.aweme.draft.DraftTransMark;
import com.ss.android.ugc.aweme.draft.model.CutSameEditData;
import com.ss.android.ugc.aweme.draft.model.DefaultSelectStickerPoi;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.draft.model.DraftVideoSegment;
import com.ss.android.ugc.aweme.editSticker.model.CoverPublishModel;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.effect.AIEffectCaptionModel;
import com.ss.android.ugc.aweme.effect.MultiSegmentPropExtra;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.familiar.canvas.OldCanvasVideoData;
import com.ss.android.ugc.aweme.images.ImageAlbumData;
import com.ss.android.ugc.aweme.infosticker.StickerChallenge;
import com.ss.android.ugc.aweme.interactsticker.videoqa.model.QuestionInfoModel;
import com.ss.android.ugc.aweme.ktv.KtvRecordParam;
import com.ss.android.ugc.aweme.ktv.TuningData;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.AVUploadMiscInfoStruct;
import com.ss.android.ugc.aweme.shortvideo.AppletXiguaPublishSaveInfo;
import com.ss.android.ugc.aweme.shortvideo.ImportVideoInfo;
import com.ss.android.ugc.aweme.shortvideo.PublishExternalModel;
import com.ss.android.ugc.aweme.shortvideo.beauty.BeautifySegmentInfo;
import com.ss.android.ugc.aweme.shortvideo.beauty.BeautyMetadata;
import com.ss.android.ugc.aweme.shortvideo.beauty.EditBeautifySegmentInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.LivePublishModel;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoImageMixFastImportData;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.model.AVUploadSaveModel;
import com.ss.android.ugc.aweme.shortvideo.model.ExtractFramesModel;
import com.ss.android.ugc.aweme.shortvideo.model.SocialModel;
import com.ss.android.ugc.aweme.shortvideo.reaction.ReactionParams;
import com.ss.android.ugc.aweme.shortvideo.tc21.RedPacketInfo;
import com.ss.android.ugc.aweme.smartvideo.SVMediaItem;
import com.ss.android.ugc.aweme.staticimage.StaticImageVideoContext;
import com.ss.android.ugc.aweme.sticker.StickerInfo;
import com.ss.android.ugc.aweme.sticker.data.GrootDetailInfoStruct;
import com.ss.android.ugc.aweme.sticker.data.GrootModelResultStruct;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.creative.AspectRatioData;
import com.ss.ugc.aweme.creative.ImportAICutData;
import com.ss.ugc.aweme.social.UnModifyPublishParams;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TNy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C750150TNy {

    @SerializedName("shootMode")
    public int LIZ;

    @SerializedName("from")
    public int LIZIZ;

    @SerializedName("creationId")
    public String LIZJ;

    @SerializedName("shootWay")
    public String LIZLLL;

    @SerializedName("draftId")
    public int LJ;

    @SerializedName("isMultiVideo")
    public boolean LJFF;

    @SerializedName("durationMode")
    public boolean LJI;

    @SerializedName("recordMode")
    public int LJII;

    @SerializedName("gameScore")
    public int LJIIIIZZ;

    @SerializedName("reactionParams")
    @CreativeSuppressCheck
    public ReactionParams LJIIIZ;

    @SerializedName("microAppId")
    public String LJIIJ;

    @SerializedName("isMuted")
    public boolean LJIIJJI;

    @SerializedName("musicOrigin")
    public String LJIIL;

    @SerializedName("mainBusinessData")
    public String LJIILIIL;

    @SerializedName("socialData")
    public String LJIILJJIL;

    @SerializedName("poiData")
    public String LJIILL;

    @SerializedName("savedLocation")
    public String LJIILLIIL;

    @SerializedName("commerceData")
    public String LJIIZILJ;

    @SerializedName("ugData")
    public String LJIJ;

    @SerializedName("techData")
    public String LJIJI;

    @SerializedName("globalData")
    public String LJIJJ;

    @SerializedName("poiId")
    public String LJIJJLI;

    @SerializedName("extractFramesModel")
    @CreativeSuppressCheck
    public ExtractFramesModel LJIL;

    @SerializedName("filterId")
    public String LJJ;

    @SerializedName("selectedFilterId")
    public String LJJI;

    @SerializedName("selectedFilterResId")
    public String LJJIFFI;

    @SerializedName("uploadSaveModel")
    @CreativeSuppressCheck
    public AVUploadSaveModel LJJII;

    @SerializedName("infoStickerModel")
    @CreativeSuppressCheck
    public InfoStickerModel LJJIII;

    @SerializedName("autoEnhanceOn")
    public boolean LJJIIJ;

    @SerializedName("autoEnhanceType")
    public int LJJIIJZLJL;

    @SerializedName("micro_app_info")
    @CreativeSuppressCheck
    public MicroAppModel LJJIIZ;

    @SerializedName("video_type")
    public int LJJIIZI;

    @SerializedName("texts")
    public List<String> LJJIJ;

    @SerializedName("usePaint")
    public boolean LJJIJIIJI;

    @SerializedName("commentSetting")
    public int LJJIJIIJIL;

    @CreativeSuppressCheck
    public final SocialModel LJJIJIL;

    @SerializedName("firstStickerMusicIds")
    public String LJJIJL;

    @CreativeSuppressCheck
    public DefaultSelectStickerPoi LJJIJLIJ;

    @SerializedName("mv_theme_create_video")
    @DraftTransMark
    @CreativeSuppressCheck
    public MvCreateVideoData LJJIL;

    @SerializedName("video_image_mix_fast_import_data")
    @DraftTransMark
    @CreativeSuppressCheck
    public VideoImageMixFastImportData LJJIZ;

    @SerializedName("av_upload_misc_struct")
    @CreativeSuppressCheck
    public AVUploadMiscInfoStruct LJJJ;

    @SerializedName("is_fast_import")
    public boolean LJJJI;

    @SerializedName("is_fast_import_for_log")
    public boolean LJJJIL;

    @SerializedName("fast_import_resolution")
    public String LJJJJ;

    @SerializedName("draft_video_path")
    public String LJJJJI;

    @SerializedName("videoCoverPath")
    @DraftTransMark(absolute2Relative = false)
    public String LJJJJIZL;

    @SerializedName("cher_effect_param")
    @CreativeSuppressCheck
    public C757530Tgq LJJJJJ;

    @SerializedName("videoOutWidth")
    public int LJJJJJL;

    @SerializedName("videoOutHeight")
    public int LJJJJL;

    @SerializedName("videoCanvasWidth")
    public int LJJJJLI;

    @SerializedName("videoCanvasHeight")
    public int LJJJJLL;

    @CreativeSuppressCheck
    public int LJJJJZ;

    @SerializedName("draft_ve_audio_effect_param")
    @CreativeSuppressCheck
    public C0TO9 LJJJJZI;

    @SerializedName("draft_time_effect_start_point")
    public Integer LJJJLIIL;

    @SerializedName("filter_local_path")
    public String LJJJLL;

    @SerializedName("camera_ids")
    public String LJJJLZIJ;

    @SerializedName("beauty_type")
    public int LJJJZ;

    @SerializedName("import_video_infos")
    @DraftTransMark
    @CreativeSuppressCheck
    public ArrayList<ImportVideoInfo> LJJL;

    @SerializedName("sticker_challenge")
    @CreativeSuppressCheck
    public StickerChallenge LJJLI;

    @SerializedName("groot_model_result")
    @CreativeSuppressCheck
    public GrootModelResultStruct<GrootDetailInfoStruct> LJJLIIIIJ;

    @SerializedName("video_part_metadata")
    public Map<String, ? extends Object> LJJLIIIJ;

    @SerializedName("is_stickpoint_mode")
    public boolean LJJLIIIJILLIZJL;

    @SerializedName("upload_path")
    public String LJJLIIIJJI;

    @SerializedName("draft_preview_configure")
    public C0SKL LJJLIIIJJIZ;

    @SerializedName("video_segments_copy")
    @CreativeSuppressCheck
    public List<DraftVideoSegment> LJJLIIIJL;

    @SerializedName("preview_info")
    @DraftTransMark
    @CreativeSuppressCheck
    public EditPreviewInfo LJJLIIIJLJLI;

    @SerializedName("preview_video_list_copy")
    @DraftTransMark
    @CreativeSuppressCheck
    public List<EditVideoSegment> LJJLIIIJLLLLLLLZ;

    @SerializedName("videoCount")
    public int LJJLIIJ;

    @SerializedName("photoCount")
    public int LJJLIL;

    @SerializedName("filter_intensity")
    public float LJJLJ;

    @SerializedName("pic2VideoSource")
    public String LJJLJLI;

    @SerializedName("downloadSetting")
    public int LJJLL;

    @SerializedName("useMusicBeforeEdit")
    public boolean LJJZ;

    @SerializedName("support_retake")
    public boolean LJJZZI;

    @SerializedName("multi_edit_video_data")
    @DraftTransMark
    @CreativeSuppressCheck
    public MultiEditVideoStatusRecordData LJJZZIII;

    @SerializedName("containBackgroundVideo")
    public boolean LJL;

    @SerializedName("stick_point_data")
    @CreativeSuppressCheck
    public ImportAICutData LJLI;

    @SerializedName("backGroundVideoDraftDir")
    public String LJLIIIL;

    @SerializedName("sticker_info")
    @CreativeSuppressCheck
    public StickerInfo LJLIIL;

    @SerializedName("comment_sticker_model")
    @CreativeSuppressCheck
    public CommentVideoModel LJLIL;

    @SerializedName("video_qa_sticker_model")
    @CreativeSuppressCheck
    public QuestionInfoModel LJLILLLLZI;

    @SerializedName("beauty_metadata")
    @CreativeSuppressCheck
    public ArrayList<BeautyMetadata> LJLJI;

    @SerializedName("update_info_stickers")
    public boolean LJLJJI;

    @SerializedName("stick_point_type")
    public int LJLJJL;

    @SerializedName("duet_layout")
    public String LJLJJLL;

    @SerializedName("live_publish_model")
    @DraftTransMark
    @CreativeSuppressCheck
    public LivePublishModel LJLJL;

    @SerializedName("is_commerce_music")
    public boolean LJLJLJ;

    @SerializedName("green_screen_default_image")
    public String LJLJLLL;

    @SerializedName("effect_poi_style_list")
    @CreativeSuppressCheck
    public ArrayList<Effect> LJLL;

    @SerializedName("selected_effect_poi_style")
    @CreativeSuppressCheck
    public Effect LJLLI;

    @SerializedName("camera_lens_info")
    public ArrayList<String> LJLLILLLL;

    @SerializedName("is_photo_mv_mode")
    public boolean LJLLJ;

    @SerializedName("is_text_mode")
    public boolean LJLLL;

    @SerializedName("is_game_mode")
    public boolean LJLLLL;

    @SerializedName("is_new_comer_video")
    public boolean LJLLLLLL;

    @SerializedName("is_sound_loop")
    public String LJLZ;

    @SerializedName("cutsame_data")
    @DraftTransMark
    @CreativeSuppressCheck
    public CutSameEditData LJZ;

    @SerializedName("cover_publish_model")
    @DraftTransMark
    @CreativeSuppressCheck
    public CoverPublishModel LJZI;

    @SerializedName("clip_support_cut")
    public boolean LJZL;

    @SerializedName("exclude_user_list")
    @CreativeSuppressCheck
    public List<? extends User> LL;

    @SerializedName("item_duet")
    public String LLD;

    @SerializedName("download_type")
    public String LLF;

    @SerializedName("allow_recommend")
    public int LLFF;

    @SerializedName("is_from_short_cut_publish")
    public boolean LLFFF;

    @SerializedName("is_video_record_to_editframe_optimized")
    public int LLFII;

    @SerializedName("new_selected_method")
    public String LLFZ;

    @SerializedName("shoot_enter_from")
    public String LLI;

    @SerializedName("origin_type")
    public int LLIFFJFJJ;

    @SerializedName("message_bubble_texts")
    public List<String> LLII;

    @SerializedName("is_photo_mv_music")
    public boolean LLIIII;

    @SerializedName("is_photo_mv_mode_1080p")
    public boolean LLIIIILZ;

    @SerializedName("static_image_video_context")
    @DraftTransMark
    @CreativeSuppressCheck
    public StaticImageVideoContext LLIIIJ;

    @SerializedName("origin_avatar_uri")
    public String LLIIIL;

    @SerializedName("unmodifiable_publish_params")
    @CreativeSuppressCheck
    public UnModifyPublishParams LLIIIZ;

    @SerializedName("category_da")
    public int LLIIJI;

    @SerializedName("social_express_type")
    public Integer LLIIJLIL;

    @SerializedName("mention_sticker_texts")
    public List<String> LLIIL;

    @SerializedName("hashtag_sticker_texts")
    public List<String> LLIILII;

    @SerializedName("is_classics_mv_mode")
    public boolean LLIILZL;

    @SerializedName("classics_mv_mode_resolution")
    public int LLIIZ;

    @SerializedName("aspect_ratio_data")
    @CreativeSuppressCheck
    public AspectRatioData LLIL;

    @SerializedName("music_sync_mode")
    public boolean LLILII;

    @SerializedName("enable_music_sync")
    public boolean LLILIL;

    @SerializedName("from_prop_effect_id")
    public String LLILL;

    @SerializedName("from_prop_effect_parent_id")
    public String LLILLIZIL;

    @SerializedName("is_default_prop")
    public String LLILLJJLI;

    @SerializedName("cutsame_resolution_flag")
    public int LLILLL;

    @SerializedName("moment_resolution_flag")
    public int LLILZ;

    @SerializedName("publish_external_model")
    @CreativeSuppressCheck
    public PublishExternalModel LLILZIL;

    @SerializedName("is_recommend_clip")
    public boolean LLILZLL;

    @SerializedName("music_edited_from")
    public String LLIZ;

    @SerializedName("duet_extra_info")
    @DraftTransMark
    @CreativeSuppressCheck
    public C708660RkD LLIZLLLIL;

    @SerializedName("red_packet_info")
    public RedPacketInfo LLJ;

    @SerializedName("publish_stage")
    public int LLJI;

    @SerializedName("audio_aec_delay_time")
    public long LLJIJIL;

    @SerializedName("current_zoom_value")
    public float LLJILJIL;

    @SerializedName("local_hashtag_info")
    @CreativeSuppressCheck
    public C782302uo LLJILJILJ;

    @SerializedName("sv_selected_media")
    @CreativeSuppressCheck
    public ArrayList<MediaModel> LLJILLL;

    @SerializedName("sv_extra")
    public HashMap<String, String> LLJJ;

    @SerializedName("sv_recommend_template_list")
    public String LLJJI;

    @SerializedName("sv_selected_template")
    public String LLJJIII;

    @SerializedName("sv_selected_template_media_item_list")
    @CreativeSuppressCheck
    public ArrayList<SVMediaItem> LLJJIJI;

    @SerializedName("sv_selected_template_text_item_list")
    public String LLJJIJIIJIL;

    @SerializedName("smart_video_type")
    public int LLJJIJIL;

    @SerializedName("smart_video_music_has_changed")
    public boolean LLJJJ;

    @SerializedName("countdown_list")
    public ArrayList<Integer> LLJJJIL;

    @SerializedName("draft_type")
    public int LLJJJJ;

    @SerializedName("photo_canvas_data")
    @CreativeSuppressCheck
    public OldCanvasVideoData LLJJJJJIL;

    @SerializedName("photo_canvas_data_v2")
    @DraftTransMark
    @CreativeSuppressCheck
    public CanvasVideoData LLJJJJLIIL;

    @SerializedName("edit_page_beauty_info")
    public String LLJJL;

    @SerializedName("image_data")
    @CreativeSuppressCheck
    public ImageAlbumData LLJJLIIIJLLLLLLLZ;

    @SerializedName("encode_audio_output_file")
    public String LLJL;

    @SerializedName("output_file")
    public String LLJLIL;

    @SerializedName("parallel_upload_output_file")
    public String LLJLILLLLZIIL;

    @SerializedName("last_group_id")
    public String LLJLL;

    @SerializedName("last_gid_id")
    public String LLJLLIL;

    @SerializedName("original_group_id")
    public String LLJLLL;

    @SerializedName("original_gid_distance")
    public int LLJZ;

    @SerializedName("last_item_id")
    public String LLJZIJLIL;

    @SerializedName("original_from_music_id")
    public String LLL;

    @SerializedName("original_from_mv_id")
    public String LLLF;

    @SerializedName("multi_segment_prop_clips_info")
    @CreativeSuppressCheck
    public MultiSegmentPropExtra LLLFF;

    @SerializedName("photo_extract_origin_frame_path")
    @DraftTransMark
    public String LLLFFI;

    @SerializedName("delivered_music_id")
    public String LLLFZ;

    @SerializedName("hot_spot_tag")
    public String LLLI;

    @SerializedName("from_applet_publish")
    public boolean LLLII;

    @SerializedName("applet_xigua_publish_info")
    @CreativeSuppressCheck
    public AppletXiguaPublishSaveInfo LLLIIII;

    @SerializedName("content_type")
    public String LLLIIIIL;

    @SerializedName("content_source")
    public String LLLIIIL;

    @SerializedName("source_info")
    public String LLLIIL;

    @SerializedName("karaoke_info")
    @DraftTransMark
    @CreativeSuppressCheck
    public KtvRecordParam LLLIILIL;

    @SerializedName("music_sync_music_list")
    @CreativeSuppressCheck
    public List<? extends AVMusic> LLLIL;

    @SerializedName("nleData")
    public String LLLILZ;

    @SerializedName("image_template_id")
    public String LLLILZJ;

    @SerializedName("tuning_data")
    @DraftTransMark
    @CreativeSuppressCheck
    public TuningData LLLILZLLLI;

    @SerializedName("record_downgrade_resolution")
    @CreativeSuppressCheck
    public String LLLIZZ;

    @SerializedName("save_from")
    public int LLLJ;

    @SerializedName("dynamic_recorder_need_upload_audio")
    public boolean LLLJIL;

    @SerializedName("dynamic_recorder_need_upload_video")
    public boolean LLLJL;

    @SerializedName("dynamic_recorder_last_item_id")
    public String LLLL;

    @SerializedName("dynamic_recorder_poi_id")
    public String LLLLII;

    @SerializedName("dynamic_activity_info")
    public String LLLLIIIILLL;

    @SerializedName("infini_data_path")
    public String LLLLIIL;

    @SerializedName("infini_video_cover_path")
    public String LLLLIILL;

    @SerializedName("edit_page_slide_effect_info")
    public EditPageSlideEffectMobModel LLLLIILLL;

    @SerializedName("slide_image_template_model")
    public SlideImageTemplateModel LLLLIL;

    @SerializedName("slide_generic_template_model")
    public SlideGenericTemplateModel LLLLILI;

    @SerializedName("shoot_beauty_segment_info")
    public BeautifySegmentInfo LLLLJ;

    @SerializedName("edit_beauty_segment_info")
    public EditBeautifySegmentInfo LLLLJI;

    @SerializedName("from_draft")
    public boolean LLLLL;

    @SerializedName("ai_effect_caption_model_list")
    public ArrayList<AIEffectCaptionModel> LLLLLIL;

    @SerializedName("notice_comment_id")
    public String LLLLLILLIL;

    public final void LLLLLLJ() {
        this.LIZIZ = 3;
    }

    public final void LLLLZLLIL() {
        this.LLJJJJJIL = null;
    }

    public final void LLZLI() {
        this.LJLJJI = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C750150TNy)) {
            return false;
        }
        C750150TNy c750150TNy = (C750150TNy) obj;
        return this.LIZ == c750150TNy.LIZ && this.LIZIZ == c750150TNy.LIZIZ && Intrinsics.areEqual(this.LIZJ, c750150TNy.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c750150TNy.LIZLLL) && this.LJ == c750150TNy.LJ && this.LJFF == c750150TNy.LJFF && this.LJI == c750150TNy.LJI && this.LJII == c750150TNy.LJII && this.LJIIIIZZ == c750150TNy.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c750150TNy.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c750150TNy.LJIIJ) && this.LJIIJJI == c750150TNy.LJIIJJI && Intrinsics.areEqual(this.LJIIL, c750150TNy.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c750150TNy.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c750150TNy.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c750150TNy.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c750150TNy.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c750150TNy.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c750150TNy.LJIJ) && Intrinsics.areEqual(this.LJIJI, c750150TNy.LJIJI) && Intrinsics.areEqual(this.LJIJJ, c750150TNy.LJIJJ) && Intrinsics.areEqual(this.LJIJJLI, c750150TNy.LJIJJLI) && Intrinsics.areEqual(this.LJIL, c750150TNy.LJIL) && Intrinsics.areEqual(this.LJJ, c750150TNy.LJJ) && Intrinsics.areEqual(this.LJJI, c750150TNy.LJJI) && Intrinsics.areEqual(this.LJJIFFI, c750150TNy.LJJIFFI) && Intrinsics.areEqual(this.LJJII, c750150TNy.LJJII) && Intrinsics.areEqual(this.LJJIII, c750150TNy.LJJIII) && this.LJJIIJ == c750150TNy.LJJIIJ && this.LJJIIJZLJL == c750150TNy.LJJIIJZLJL && Intrinsics.areEqual(this.LJJIIZ, c750150TNy.LJJIIZ) && this.LJJIIZI == c750150TNy.LJJIIZI && Intrinsics.areEqual(this.LJJIJ, c750150TNy.LJJIJ) && this.LJJIJIIJI == c750150TNy.LJJIJIIJI && this.LJJIJIIJIL == c750150TNy.LJJIJIIJIL && Intrinsics.areEqual(this.LJJIJIL, c750150TNy.LJJIJIL) && Intrinsics.areEqual(this.LJJIJL, c750150TNy.LJJIJL) && Intrinsics.areEqual(this.LJJIJLIJ, c750150TNy.LJJIJLIJ) && Intrinsics.areEqual(this.LJJIL, c750150TNy.LJJIL) && Intrinsics.areEqual(this.LJJIZ, c750150TNy.LJJIZ) && Intrinsics.areEqual(this.LJJJ, c750150TNy.LJJJ) && this.LJJJI == c750150TNy.LJJJI && this.LJJJIL == c750150TNy.LJJJIL && Intrinsics.areEqual(this.LJJJJ, c750150TNy.LJJJJ) && Intrinsics.areEqual(this.LJJJJI, c750150TNy.LJJJJI) && Intrinsics.areEqual(this.LJJJJIZL, c750150TNy.LJJJJIZL) && Intrinsics.areEqual(this.LJJJJJ, c750150TNy.LJJJJJ) && this.LJJJJJL == c750150TNy.LJJJJJL && this.LJJJJL == c750150TNy.LJJJJL && this.LJJJJLI == c750150TNy.LJJJJLI && this.LJJJJLL == c750150TNy.LJJJJLL && this.LJJJJZ == c750150TNy.LJJJJZ && Intrinsics.areEqual(this.LJJJJZI, c750150TNy.LJJJJZI) && Intrinsics.areEqual(this.LJJJLIIL, c750150TNy.LJJJLIIL) && Intrinsics.areEqual(this.LJJJLL, c750150TNy.LJJJLL) && Intrinsics.areEqual(this.LJJJLZIJ, c750150TNy.LJJJLZIJ) && this.LJJJZ == c750150TNy.LJJJZ && Intrinsics.areEqual(this.LJJL, c750150TNy.LJJL) && Intrinsics.areEqual(this.LJJLI, c750150TNy.LJJLI) && Intrinsics.areEqual(this.LJJLIIIIJ, c750150TNy.LJJLIIIIJ) && Intrinsics.areEqual(this.LJJLIIIJ, c750150TNy.LJJLIIIJ) && this.LJJLIIIJILLIZJL == c750150TNy.LJJLIIIJILLIZJL && Intrinsics.areEqual(this.LJJLIIIJJI, c750150TNy.LJJLIIIJJI) && Intrinsics.areEqual(this.LJJLIIIJJIZ, c750150TNy.LJJLIIIJJIZ) && Intrinsics.areEqual(this.LJJLIIIJL, c750150TNy.LJJLIIIJL) && Intrinsics.areEqual(this.LJJLIIIJLJLI, c750150TNy.LJJLIIIJLJLI) && Intrinsics.areEqual(this.LJJLIIIJLLLLLLLZ, c750150TNy.LJJLIIIJLLLLLLLZ) && this.LJJLIIJ == c750150TNy.LJJLIIJ && this.LJJLIL == c750150TNy.LJJLIL && Float.compare(this.LJJLJ, c750150TNy.LJJLJ) == 0 && Intrinsics.areEqual(this.LJJLJLI, c750150TNy.LJJLJLI) && this.LJJLL == c750150TNy.LJJLL && this.LJJZ == c750150TNy.LJJZ && this.LJJZZI == c750150TNy.LJJZZI && Intrinsics.areEqual(this.LJJZZIII, c750150TNy.LJJZZIII) && this.LJL == c750150TNy.LJL && Intrinsics.areEqual(this.LJLI, c750150TNy.LJLI) && Intrinsics.areEqual(this.LJLIIIL, c750150TNy.LJLIIIL) && Intrinsics.areEqual(this.LJLIIL, c750150TNy.LJLIIL) && Intrinsics.areEqual(this.LJLIL, c750150TNy.LJLIL) && Intrinsics.areEqual(this.LJLILLLLZI, c750150TNy.LJLILLLLZI) && Intrinsics.areEqual(this.LJLJI, c750150TNy.LJLJI) && this.LJLJJI == c750150TNy.LJLJJI && this.LJLJJL == c750150TNy.LJLJJL && Intrinsics.areEqual(this.LJLJJLL, c750150TNy.LJLJJLL) && Intrinsics.areEqual(this.LJLJL, c750150TNy.LJLJL) && this.LJLJLJ == c750150TNy.LJLJLJ && Intrinsics.areEqual(this.LJLJLLL, c750150TNy.LJLJLLL) && Intrinsics.areEqual(this.LJLL, c750150TNy.LJLL) && Intrinsics.areEqual(this.LJLLI, c750150TNy.LJLLI) && Intrinsics.areEqual(this.LJLLILLLL, c750150TNy.LJLLILLLL) && this.LJLLJ == c750150TNy.LJLLJ && this.LJLLL == c750150TNy.LJLLL && this.LJLLLL == c750150TNy.LJLLLL && this.LJLLLLLL == c750150TNy.LJLLLLLL && Intrinsics.areEqual(this.LJLZ, c750150TNy.LJLZ) && Intrinsics.areEqual(this.LJZ, c750150TNy.LJZ) && Intrinsics.areEqual(this.LJZI, c750150TNy.LJZI) && this.LJZL == c750150TNy.LJZL && Intrinsics.areEqual(this.LL, c750150TNy.LL) && Intrinsics.areEqual(this.LLD, c750150TNy.LLD) && Intrinsics.areEqual(this.LLF, c750150TNy.LLF) && this.LLFF == c750150TNy.LLFF && this.LLFFF == c750150TNy.LLFFF && this.LLFII == c750150TNy.LLFII && Intrinsics.areEqual(this.LLFZ, c750150TNy.LLFZ) && Intrinsics.areEqual(this.LLI, c750150TNy.LLI) && this.LLIFFJFJJ == c750150TNy.LLIFFJFJJ && Intrinsics.areEqual(this.LLII, c750150TNy.LLII) && this.LLIIII == c750150TNy.LLIIII && this.LLIIIILZ == c750150TNy.LLIIIILZ && Intrinsics.areEqual(this.LLIIIJ, c750150TNy.LLIIIJ) && Intrinsics.areEqual(this.LLIIIL, c750150TNy.LLIIIL) && Intrinsics.areEqual(this.LLIIIZ, c750150TNy.LLIIIZ) && this.LLIIJI == c750150TNy.LLIIJI && Intrinsics.areEqual(this.LLIIJLIL, c750150TNy.LLIIJLIL) && Intrinsics.areEqual(this.LLIIL, c750150TNy.LLIIL) && Intrinsics.areEqual(this.LLIILII, c750150TNy.LLIILII) && this.LLIILZL == c750150TNy.LLIILZL && this.LLIIZ == c750150TNy.LLIIZ && Intrinsics.areEqual(this.LLIL, c750150TNy.LLIL) && this.LLILII == c750150TNy.LLILII && this.LLILIL == c750150TNy.LLILIL && Intrinsics.areEqual(this.LLILL, c750150TNy.LLILL) && Intrinsics.areEqual(this.LLILLIZIL, c750150TNy.LLILLIZIL) && Intrinsics.areEqual(this.LLILLJJLI, c750150TNy.LLILLJJLI) && this.LLILLL == c750150TNy.LLILLL && this.LLILZ == c750150TNy.LLILZ && Intrinsics.areEqual(this.LLILZIL, c750150TNy.LLILZIL) && this.LLILZLL == c750150TNy.LLILZLL && Intrinsics.areEqual(this.LLIZ, c750150TNy.LLIZ) && Intrinsics.areEqual(this.LLIZLLLIL, c750150TNy.LLIZLLLIL) && Intrinsics.areEqual(this.LLJ, c750150TNy.LLJ) && this.LLJI == c750150TNy.LLJI && this.LLJIJIL == c750150TNy.LLJIJIL && Float.compare(this.LLJILJIL, c750150TNy.LLJILJIL) == 0 && Intrinsics.areEqual(this.LLJILJILJ, c750150TNy.LLJILJILJ) && Intrinsics.areEqual(this.LLJILLL, c750150TNy.LLJILLL) && Intrinsics.areEqual(this.LLJJ, c750150TNy.LLJJ) && Intrinsics.areEqual(this.LLJJI, c750150TNy.LLJJI) && Intrinsics.areEqual(this.LLJJIII, c750150TNy.LLJJIII) && Intrinsics.areEqual(this.LLJJIJI, c750150TNy.LLJJIJI) && Intrinsics.areEqual(this.LLJJIJIIJIL, c750150TNy.LLJJIJIIJIL) && this.LLJJIJIL == c750150TNy.LLJJIJIL && this.LLJJJ == c750150TNy.LLJJJ && Intrinsics.areEqual(this.LLJJJIL, c750150TNy.LLJJJIL) && this.LLJJJJ == c750150TNy.LLJJJJ && Intrinsics.areEqual(this.LLJJJJJIL, c750150TNy.LLJJJJJIL) && Intrinsics.areEqual(this.LLJJJJLIIL, c750150TNy.LLJJJJLIIL) && Intrinsics.areEqual(this.LLJJL, c750150TNy.LLJJL) && Intrinsics.areEqual(this.LLJJLIIIJLLLLLLLZ, c750150TNy.LLJJLIIIJLLLLLLLZ) && Intrinsics.areEqual(this.LLJL, c750150TNy.LLJL) && Intrinsics.areEqual(this.LLJLIL, c750150TNy.LLJLIL) && Intrinsics.areEqual(this.LLJLILLLLZIIL, c750150TNy.LLJLILLLLZIIL) && Intrinsics.areEqual(this.LLJLL, c750150TNy.LLJLL) && Intrinsics.areEqual(this.LLJLLIL, c750150TNy.LLJLLIL) && Intrinsics.areEqual(this.LLJLLL, c750150TNy.LLJLLL) && this.LLJZ == c750150TNy.LLJZ && Intrinsics.areEqual(this.LLJZIJLIL, c750150TNy.LLJZIJLIL) && Intrinsics.areEqual(this.LLL, c750150TNy.LLL) && Intrinsics.areEqual(this.LLLF, c750150TNy.LLLF) && Intrinsics.areEqual(this.LLLFF, c750150TNy.LLLFF) && Intrinsics.areEqual(this.LLLFFI, c750150TNy.LLLFFI) && Intrinsics.areEqual(this.LLLFZ, c750150TNy.LLLFZ) && Intrinsics.areEqual(this.LLLI, c750150TNy.LLLI) && this.LLLII == c750150TNy.LLLII && Intrinsics.areEqual(this.LLLIIII, c750150TNy.LLLIIII) && Intrinsics.areEqual(this.LLLIIIIL, c750150TNy.LLLIIIIL) && Intrinsics.areEqual(this.LLLIIIL, c750150TNy.LLLIIIL) && Intrinsics.areEqual(this.LLLIIL, c750150TNy.LLLIIL) && Intrinsics.areEqual(this.LLLIILIL, c750150TNy.LLLIILIL) && Intrinsics.areEqual(this.LLLIL, c750150TNy.LLLIL) && Intrinsics.areEqual(this.LLLILZ, c750150TNy.LLLILZ) && Intrinsics.areEqual(this.LLLILZJ, c750150TNy.LLLILZJ) && Intrinsics.areEqual(this.LLLILZLLLI, c750150TNy.LLLILZLLLI) && Intrinsics.areEqual(this.LLLIZZ, c750150TNy.LLLIZZ) && this.LLLJ == c750150TNy.LLLJ && this.LLLJIL == c750150TNy.LLLJIL && this.LLLJL == c750150TNy.LLLJL && Intrinsics.areEqual(this.LLLL, c750150TNy.LLLL) && Intrinsics.areEqual(this.LLLLII, c750150TNy.LLLLII) && Intrinsics.areEqual(this.LLLLIIIILLL, c750150TNy.LLLLIIIILLL) && Intrinsics.areEqual(this.LLLLIIL, c750150TNy.LLLLIIL) && Intrinsics.areEqual(this.LLLLIILL, c750150TNy.LLLLIILL) && Intrinsics.areEqual(this.LLLLIILLL, c750150TNy.LLLLIILLL) && Intrinsics.areEqual(this.LLLLIL, c750150TNy.LLLLIL) && Intrinsics.areEqual(this.LLLLILI, c750150TNy.LLLLILI) && Intrinsics.areEqual(this.LLLLJ, c750150TNy.LLLLJ) && Intrinsics.areEqual(this.LLLLJI, c750150TNy.LLLLJI) && this.LLLLL == c750150TNy.LLLLL && Intrinsics.areEqual(this.LLLLLIL, c750150TNy.LLLLLIL) && Intrinsics.areEqual(this.LLLLLILLIL, c750150TNy.LLLLLILLIL);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode2 = (((((((((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LJ) * 31) + C750660TPx.LIZ(this.LJFF)) * 31) + C750660TPx.LIZ(this.LJI)) * 31) + this.LJII) * 31) + this.LJIIIIZZ) * 31;
        ReactionParams reactionParams = this.LJIIIZ;
        int iHashCode3 = (iHashCode2 + (reactionParams == null ? 0 : reactionParams.hashCode())) * 31;
        String str3 = this.LJIIJ;
        int iHashCode4 = (((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + C750660TPx.LIZ(this.LJIIJJI)) * 31;
        String str4 = this.LJIIL;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIILIIL;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIILJJIL;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIILL;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIILLIIL;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIIZILJ;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.LJIJ;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.LJIJI;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.LJIJJ;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.LJIJJLI;
        int iHashCode14 = (iHashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31;
        ExtractFramesModel extractFramesModel = this.LJIL;
        int iHashCode15 = (iHashCode14 + (extractFramesModel == null ? 0 : extractFramesModel.hashCode())) * 31;
        String str14 = this.LJJ;
        int iHashCode16 = (iHashCode15 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.LJJI;
        int iHashCode17 = (iHashCode16 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.LJJIFFI;
        int iHashCode18 = (iHashCode17 + (str16 == null ? 0 : str16.hashCode())) * 31;
        AVUploadSaveModel aVUploadSaveModel = this.LJJII;
        int iHashCode19 = (iHashCode18 + (aVUploadSaveModel == null ? 0 : aVUploadSaveModel.hashCode())) * 31;
        InfoStickerModel infoStickerModel = this.LJJIII;
        int iHashCode20 = (((((iHashCode19 + (infoStickerModel == null ? 0 : infoStickerModel.hashCode())) * 31) + C750660TPx.LIZ(this.LJJIIJ)) * 31) + this.LJJIIJZLJL) * 31;
        MicroAppModel microAppModel = this.LJJIIZ;
        int iHashCode21 = (((iHashCode20 + (microAppModel == null ? 0 : microAppModel.hashCode())) * 31) + this.LJJIIZI) * 31;
        List<String> list = this.LJJIJ;
        int iHashCode22 = (((((iHashCode21 + (list == null ? 0 : list.hashCode())) * 31) + C750660TPx.LIZ(this.LJJIJIIJI)) * 31) + this.LJJIJIIJIL) * 31;
        SocialModel socialModel = this.LJJIJIL;
        int iHashCode23 = (iHashCode22 + (socialModel == null ? 0 : socialModel.hashCode())) * 31;
        String str17 = this.LJJIJL;
        int iHashCode24 = (iHashCode23 + (str17 == null ? 0 : str17.hashCode())) * 31;
        DefaultSelectStickerPoi defaultSelectStickerPoi = this.LJJIJLIJ;
        int iHashCode25 = (iHashCode24 + (defaultSelectStickerPoi == null ? 0 : defaultSelectStickerPoi.hashCode())) * 31;
        MvCreateVideoData mvCreateVideoData = this.LJJIL;
        int iHashCode26 = (iHashCode25 + (mvCreateVideoData == null ? 0 : mvCreateVideoData.hashCode())) * 31;
        VideoImageMixFastImportData videoImageMixFastImportData = this.LJJIZ;
        int iHashCode27 = (iHashCode26 + (videoImageMixFastImportData == null ? 0 : videoImageMixFastImportData.hashCode())) * 31;
        AVUploadMiscInfoStruct aVUploadMiscInfoStruct = this.LJJJ;
        int iHashCode28 = (((((iHashCode27 + (aVUploadMiscInfoStruct == null ? 0 : aVUploadMiscInfoStruct.hashCode())) * 31) + C750660TPx.LIZ(this.LJJJI)) * 31) + C750660TPx.LIZ(this.LJJJIL)) * 31;
        String str18 = this.LJJJJ;
        int iHashCode29 = (iHashCode28 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.LJJJJI;
        int iHashCode30 = (iHashCode29 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.LJJJJIZL;
        int iHashCode31 = (iHashCode30 + (str20 == null ? 0 : str20.hashCode())) * 31;
        C757530Tgq c757530Tgq = this.LJJJJJ;
        int iHashCode32 = (((((((((((iHashCode31 + (c757530Tgq == null ? 0 : c757530Tgq.hashCode())) * 31) + this.LJJJJJL) * 31) + this.LJJJJL) * 31) + this.LJJJJLI) * 31) + this.LJJJJLL) * 31) + this.LJJJJZ) * 31;
        C0TO9 c0to9 = this.LJJJJZI;
        int iHashCode33 = (iHashCode32 + (c0to9 == null ? 0 : c0to9.hashCode())) * 31;
        Integer num = this.LJJJLIIL;
        int iHashCode34 = (iHashCode33 + (num == null ? 0 : num.hashCode())) * 31;
        String str21 = this.LJJJLL;
        int iHashCode35 = (iHashCode34 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.LJJJLZIJ;
        int iHashCode36 = (((iHashCode35 + (str22 == null ? 0 : str22.hashCode())) * 31) + this.LJJJZ) * 31;
        ArrayList<ImportVideoInfo> arrayList = this.LJJL;
        int iHashCode37 = (iHashCode36 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        StickerChallenge stickerChallenge = this.LJJLI;
        int iHashCode38 = (iHashCode37 + (stickerChallenge == null ? 0 : stickerChallenge.hashCode())) * 31;
        GrootModelResultStruct<GrootDetailInfoStruct> grootModelResultStruct = this.LJJLIIIIJ;
        int iHashCode39 = (iHashCode38 + (grootModelResultStruct == null ? 0 : grootModelResultStruct.hashCode())) * 31;
        Map<String, ? extends Object> map = this.LJJLIIIJ;
        int iHashCode40 = (((iHashCode39 + (map == null ? 0 : map.hashCode())) * 31) + C750660TPx.LIZ(this.LJJLIIIJILLIZJL)) * 31;
        String str23 = this.LJJLIIIJJI;
        int iHashCode41 = (iHashCode40 + (str23 == null ? 0 : str23.hashCode())) * 31;
        C0SKL c0skl = this.LJJLIIIJJIZ;
        int iHashCode42 = (iHashCode41 + (c0skl == null ? 0 : c0skl.hashCode())) * 31;
        List<DraftVideoSegment> list2 = this.LJJLIIIJL;
        int iHashCode43 = (iHashCode42 + (list2 == null ? 0 : list2.hashCode())) * 31;
        EditPreviewInfo editPreviewInfo = this.LJJLIIIJLJLI;
        int iHashCode44 = (iHashCode43 + (editPreviewInfo == null ? 0 : editPreviewInfo.hashCode())) * 31;
        List<EditVideoSegment> list3 = this.LJJLIIIJLLLLLLLZ;
        int iHashCode45 = (((((((((((((((iHashCode44 + (list3 == null ? 0 : list3.hashCode())) * 31) + this.LJJLIIJ) * 31) + this.LJJLIL) * 31) + Float.floatToIntBits(this.LJJLJ)) * 31) + this.LJJLJLI.hashCode()) * 31) + this.LJJLL) * 31) + C750660TPx.LIZ(this.LJJZ)) * 31) + C750660TPx.LIZ(this.LJJZZI)) * 31;
        MultiEditVideoStatusRecordData multiEditVideoStatusRecordData = this.LJJZZIII;
        int iHashCode46 = (((iHashCode45 + (multiEditVideoStatusRecordData == null ? 0 : multiEditVideoStatusRecordData.hashCode())) * 31) + C750660TPx.LIZ(this.LJL)) * 31;
        ImportAICutData importAICutData = this.LJLI;
        int iHashCode47 = (iHashCode46 + (importAICutData == null ? 0 : importAICutData.hashCode())) * 31;
        String str24 = this.LJLIIIL;
        int iHashCode48 = (iHashCode47 + (str24 == null ? 0 : str24.hashCode())) * 31;
        StickerInfo stickerInfo = this.LJLIIL;
        int iHashCode49 = (iHashCode48 + (stickerInfo == null ? 0 : stickerInfo.hashCode())) * 31;
        CommentVideoModel commentVideoModel = this.LJLIL;
        int iHashCode50 = (iHashCode49 + (commentVideoModel == null ? 0 : commentVideoModel.hashCode())) * 31;
        QuestionInfoModel questionInfoModel = this.LJLILLLLZI;
        int iHashCode51 = (iHashCode50 + (questionInfoModel == null ? 0 : questionInfoModel.hashCode())) * 31;
        ArrayList<BeautyMetadata> arrayList2 = this.LJLJI;
        int iHashCode52 = (((((iHashCode51 + (arrayList2 == null ? 0 : arrayList2.hashCode())) * 31) + C750660TPx.LIZ(this.LJLJJI)) * 31) + this.LJLJJL) * 31;
        String str25 = this.LJLJJLL;
        int iHashCode53 = (iHashCode52 + (str25 == null ? 0 : str25.hashCode())) * 31;
        LivePublishModel livePublishModel = this.LJLJL;
        int iHashCode54 = (((iHashCode53 + (livePublishModel == null ? 0 : livePublishModel.hashCode())) * 31) + C750660TPx.LIZ(this.LJLJLJ)) * 31;
        String str26 = this.LJLJLLL;
        int iHashCode55 = (iHashCode54 + (str26 == null ? 0 : str26.hashCode())) * 31;
        ArrayList<Effect> arrayList3 = this.LJLL;
        int iHashCode56 = (iHashCode55 + (arrayList3 == null ? 0 : arrayList3.hashCode())) * 31;
        Effect effect = this.LJLLI;
        int iHashCode57 = (iHashCode56 + (effect == null ? 0 : effect.hashCode())) * 31;
        ArrayList<String> arrayList4 = this.LJLLILLLL;
        int iHashCode58 = (((((((((iHashCode57 + (arrayList4 == null ? 0 : arrayList4.hashCode())) * 31) + C750660TPx.LIZ(this.LJLLJ)) * 31) + C750660TPx.LIZ(this.LJLLL)) * 31) + C750660TPx.LIZ(this.LJLLLL)) * 31) + C750660TPx.LIZ(this.LJLLLLLL)) * 31;
        String str27 = this.LJLZ;
        int iHashCode59 = (iHashCode58 + (str27 == null ? 0 : str27.hashCode())) * 31;
        CutSameEditData cutSameEditData = this.LJZ;
        int iHashCode60 = (iHashCode59 + (cutSameEditData == null ? 0 : cutSameEditData.hashCode())) * 31;
        CoverPublishModel coverPublishModel = this.LJZI;
        int iHashCode61 = (((iHashCode60 + (coverPublishModel == null ? 0 : coverPublishModel.hashCode())) * 31) + C750660TPx.LIZ(this.LJZL)) * 31;
        List<? extends User> list4 = this.LL;
        int iHashCode62 = (iHashCode61 + (list4 == null ? 0 : list4.hashCode())) * 31;
        String str28 = this.LLD;
        int iHashCode63 = (iHashCode62 + (str28 == null ? 0 : str28.hashCode())) * 31;
        String str29 = this.LLF;
        int iHashCode64 = (((((((iHashCode63 + (str29 == null ? 0 : str29.hashCode())) * 31) + this.LLFF) * 31) + C750660TPx.LIZ(this.LLFFF)) * 31) + this.LLFII) * 31;
        String str30 = this.LLFZ;
        int iHashCode65 = (iHashCode64 + (str30 == null ? 0 : str30.hashCode())) * 31;
        String str31 = this.LLI;
        int iHashCode66 = (((iHashCode65 + (str31 == null ? 0 : str31.hashCode())) * 31) + this.LLIFFJFJJ) * 31;
        List<String> list5 = this.LLII;
        int iHashCode67 = (((((iHashCode66 + (list5 == null ? 0 : list5.hashCode())) * 31) + C750660TPx.LIZ(this.LLIIII)) * 31) + C750660TPx.LIZ(this.LLIIIILZ)) * 31;
        StaticImageVideoContext staticImageVideoContext = this.LLIIIJ;
        int iHashCode68 = (iHashCode67 + (staticImageVideoContext == null ? 0 : staticImageVideoContext.hashCode())) * 31;
        String str32 = this.LLIIIL;
        int iHashCode69 = (iHashCode68 + (str32 == null ? 0 : str32.hashCode())) * 31;
        UnModifyPublishParams unModifyPublishParams = this.LLIIIZ;
        int iHashCode70 = (((iHashCode69 + (unModifyPublishParams == null ? 0 : unModifyPublishParams.hashCode())) * 31) + this.LLIIJI) * 31;
        Integer num2 = this.LLIIJLIL;
        int iHashCode71 = (iHashCode70 + (num2 == null ? 0 : num2.hashCode())) * 31;
        List<String> list6 = this.LLIIL;
        int iHashCode72 = (iHashCode71 + (list6 == null ? 0 : list6.hashCode())) * 31;
        List<String> list7 = this.LLIILII;
        int iHashCode73 = (((((iHashCode72 + (list7 == null ? 0 : list7.hashCode())) * 31) + C750660TPx.LIZ(this.LLIILZL)) * 31) + this.LLIIZ) * 31;
        AspectRatioData aspectRatioData = this.LLIL;
        int iHashCode74 = (((((iHashCode73 + (aspectRatioData == null ? 0 : aspectRatioData.hashCode())) * 31) + C750660TPx.LIZ(this.LLILII)) * 31) + C750660TPx.LIZ(this.LLILIL)) * 31;
        String str33 = this.LLILL;
        int iHashCode75 = (iHashCode74 + (str33 == null ? 0 : str33.hashCode())) * 31;
        String str34 = this.LLILLIZIL;
        int iHashCode76 = (iHashCode75 + (str34 == null ? 0 : str34.hashCode())) * 31;
        String str35 = this.LLILLJJLI;
        int iHashCode77 = (((((iHashCode76 + (str35 == null ? 0 : str35.hashCode())) * 31) + this.LLILLL) * 31) + this.LLILZ) * 31;
        PublishExternalModel publishExternalModel = this.LLILZIL;
        int iHashCode78 = (((iHashCode77 + (publishExternalModel == null ? 0 : publishExternalModel.hashCode())) * 31) + C750660TPx.LIZ(this.LLILZLL)) * 31;
        String str36 = this.LLIZ;
        int iHashCode79 = (((iHashCode78 + (str36 == null ? 0 : str36.hashCode())) * 31) + this.LLIZLLLIL.hashCode()) * 31;
        RedPacketInfo redPacketInfo = this.LLJ;
        int iHashCode80 = (((((((iHashCode79 + (redPacketInfo == null ? 0 : redPacketInfo.hashCode())) * 31) + this.LLJI) * 31) + C750670TPy.LIZ(this.LLJIJIL)) * 31) + Float.floatToIntBits(this.LLJILJIL)) * 31;
        C782302uo c782302uo = this.LLJILJILJ;
        int iHashCode81 = (iHashCode80 + (c782302uo == null ? 0 : c782302uo.hashCode())) * 31;
        ArrayList<MediaModel> arrayList5 = this.LLJILLL;
        int iHashCode82 = (iHashCode81 + (arrayList5 == null ? 0 : arrayList5.hashCode())) * 31;
        HashMap<String, String> map2 = this.LLJJ;
        int iHashCode83 = (iHashCode82 + (map2 == null ? 0 : map2.hashCode())) * 31;
        String str37 = this.LLJJI;
        int iHashCode84 = (iHashCode83 + (str37 == null ? 0 : str37.hashCode())) * 31;
        String str38 = this.LLJJIII;
        int iHashCode85 = (iHashCode84 + (str38 == null ? 0 : str38.hashCode())) * 31;
        ArrayList<SVMediaItem> arrayList6 = this.LLJJIJI;
        int iHashCode86 = (iHashCode85 + (arrayList6 == null ? 0 : arrayList6.hashCode())) * 31;
        String str39 = this.LLJJIJIIJIL;
        int iHashCode87 = (((((iHashCode86 + (str39 == null ? 0 : str39.hashCode())) * 31) + this.LLJJIJIL) * 31) + C750660TPx.LIZ(this.LLJJJ)) * 31;
        ArrayList<Integer> arrayList7 = this.LLJJJIL;
        int iHashCode88 = (((iHashCode87 + (arrayList7 == null ? 0 : arrayList7.hashCode())) * 31) + this.LLJJJJ) * 31;
        OldCanvasVideoData oldCanvasVideoData = this.LLJJJJJIL;
        int iHashCode89 = (iHashCode88 + (oldCanvasVideoData == null ? 0 : oldCanvasVideoData.hashCode())) * 31;
        CanvasVideoData canvasVideoData = this.LLJJJJLIIL;
        int iHashCode90 = (iHashCode89 + (canvasVideoData == null ? 0 : canvasVideoData.hashCode())) * 31;
        String str40 = this.LLJJL;
        int iHashCode91 = (iHashCode90 + (str40 == null ? 0 : str40.hashCode())) * 31;
        ImageAlbumData imageAlbumData = this.LLJJLIIIJLLLLLLLZ;
        int iHashCode92 = (iHashCode91 + (imageAlbumData == null ? 0 : imageAlbumData.hashCode())) * 31;
        String str41 = this.LLJL;
        int iHashCode93 = (iHashCode92 + (str41 == null ? 0 : str41.hashCode())) * 31;
        String str42 = this.LLJLIL;
        int iHashCode94 = (iHashCode93 + (str42 == null ? 0 : str42.hashCode())) * 31;
        String str43 = this.LLJLILLLLZIIL;
        int iHashCode95 = (iHashCode94 + (str43 == null ? 0 : str43.hashCode())) * 31;
        String str44 = this.LLJLL;
        int iHashCode96 = (iHashCode95 + (str44 == null ? 0 : str44.hashCode())) * 31;
        String str45 = this.LLJLLIL;
        int iHashCode97 = (iHashCode96 + (str45 == null ? 0 : str45.hashCode())) * 31;
        String str46 = this.LLJLLL;
        int iHashCode98 = (((iHashCode97 + (str46 == null ? 0 : str46.hashCode())) * 31) + this.LLJZ) * 31;
        String str47 = this.LLJZIJLIL;
        int iHashCode99 = (iHashCode98 + (str47 == null ? 0 : str47.hashCode())) * 31;
        String str48 = this.LLL;
        int iHashCode100 = (iHashCode99 + (str48 == null ? 0 : str48.hashCode())) * 31;
        String str49 = this.LLLF;
        int iHashCode101 = (iHashCode100 + (str49 == null ? 0 : str49.hashCode())) * 31;
        MultiSegmentPropExtra multiSegmentPropExtra = this.LLLFF;
        int iHashCode102 = (iHashCode101 + (multiSegmentPropExtra == null ? 0 : multiSegmentPropExtra.hashCode())) * 31;
        String str50 = this.LLLFFI;
        int iHashCode103 = (iHashCode102 + (str50 == null ? 0 : str50.hashCode())) * 31;
        String str51 = this.LLLFZ;
        int iHashCode104 = (iHashCode103 + (str51 == null ? 0 : str51.hashCode())) * 31;
        String str52 = this.LLLI;
        int iHashCode105 = (((iHashCode104 + (str52 == null ? 0 : str52.hashCode())) * 31) + C750660TPx.LIZ(this.LLLII)) * 31;
        AppletXiguaPublishSaveInfo appletXiguaPublishSaveInfo = this.LLLIIII;
        int iHashCode106 = (iHashCode105 + (appletXiguaPublishSaveInfo == null ? 0 : appletXiguaPublishSaveInfo.hashCode())) * 31;
        String str53 = this.LLLIIIIL;
        int iHashCode107 = (iHashCode106 + (str53 == null ? 0 : str53.hashCode())) * 31;
        String str54 = this.LLLIIIL;
        int iHashCode108 = (iHashCode107 + (str54 == null ? 0 : str54.hashCode())) * 31;
        String str55 = this.LLLIIL;
        int iHashCode109 = (iHashCode108 + (str55 == null ? 0 : str55.hashCode())) * 31;
        KtvRecordParam ktvRecordParam = this.LLLIILIL;
        int iHashCode110 = (iHashCode109 + (ktvRecordParam == null ? 0 : ktvRecordParam.hashCode())) * 31;
        List<? extends AVMusic> list8 = this.LLLIL;
        int iHashCode111 = (iHashCode110 + (list8 == null ? 0 : list8.hashCode())) * 31;
        String str56 = this.LLLILZ;
        int iHashCode112 = (iHashCode111 + (str56 == null ? 0 : str56.hashCode())) * 31;
        String str57 = this.LLLILZJ;
        int iHashCode113 = (iHashCode112 + (str57 == null ? 0 : str57.hashCode())) * 31;
        TuningData tuningData = this.LLLILZLLLI;
        int iHashCode114 = (iHashCode113 + (tuningData == null ? 0 : tuningData.hashCode())) * 31;
        String str58 = this.LLLIZZ;
        int iHashCode115 = (((((((iHashCode114 + (str58 == null ? 0 : str58.hashCode())) * 31) + this.LLLJ) * 31) + C750660TPx.LIZ(this.LLLJIL)) * 31) + C750660TPx.LIZ(this.LLLJL)) * 31;
        String str59 = this.LLLL;
        int iHashCode116 = (iHashCode115 + (str59 == null ? 0 : str59.hashCode())) * 31;
        String str60 = this.LLLLII;
        int iHashCode117 = (iHashCode116 + (str60 == null ? 0 : str60.hashCode())) * 31;
        String str61 = this.LLLLIIIILLL;
        int iHashCode118 = (iHashCode117 + (str61 == null ? 0 : str61.hashCode())) * 31;
        String str62 = this.LLLLIIL;
        int iHashCode119 = (iHashCode118 + (str62 == null ? 0 : str62.hashCode())) * 31;
        String str63 = this.LLLLIILL;
        int iHashCode120 = (iHashCode119 + (str63 == null ? 0 : str63.hashCode())) * 31;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel = this.LLLLIILLL;
        int iHashCode121 = (iHashCode120 + (editPageSlideEffectMobModel == null ? 0 : editPageSlideEffectMobModel.hashCode())) * 31;
        SlideImageTemplateModel slideImageTemplateModel = this.LLLLIL;
        int iHashCode122 = (iHashCode121 + (slideImageTemplateModel == null ? 0 : slideImageTemplateModel.hashCode())) * 31;
        SlideGenericTemplateModel slideGenericTemplateModel = this.LLLLILI;
        int iHashCode123 = (iHashCode122 + (slideGenericTemplateModel == null ? 0 : slideGenericTemplateModel.hashCode())) * 31;
        BeautifySegmentInfo beautifySegmentInfo = this.LLLLJ;
        int iHashCode124 = (iHashCode123 + (beautifySegmentInfo == null ? 0 : beautifySegmentInfo.hashCode())) * 31;
        EditBeautifySegmentInfo editBeautifySegmentInfo = this.LLLLJI;
        int iHashCode125 = (((iHashCode124 + (editBeautifySegmentInfo == null ? 0 : editBeautifySegmentInfo.hashCode())) * 31) + C750660TPx.LIZ(this.LLLLL)) * 31;
        ArrayList<AIEffectCaptionModel> arrayList8 = this.LLLLLIL;
        int iHashCode126 = (iHashCode125 + (arrayList8 == null ? 0 : arrayList8.hashCode())) * 31;
        String str64 = this.LLLLLILLIL;
        return iHashCode126 + (str64 != null ? str64.hashCode() : 0);
    }

    public final String toString() {
        return "AVDraftExtras(shootMode=" + this.LIZ + ", from=" + this.LIZIZ + ", creationId=" + this.LIZJ + ", shootWay=" + this.LIZLLL + ", draftId=" + this.LJ + ", isMultiVideo=" + this.LJFF + ", durationMode=" + this.LJI + ", recordMode=" + this.LJII + ", gameScore=" + this.LJIIIIZZ + ", reactionParams=" + this.LJIIIZ + ", microAppId=" + this.LJIIJ + ", isMuted=" + this.LJIIJJI + ", musicOrigin=" + this.LJIIL + ", mainBusinessData=" + this.LJIILIIL + ", socialData=" + this.LJIILJJIL + ", poiData=" + this.LJIILL + ", savedLocation=" + this.LJIILLIIL + ", commerceData=" + this.LJIIZILJ + ", ugData=" + this.LJIJ + ", techData=" + this.LJIJI + ", globalData=" + this.LJIJJ + ", poiId=" + this.LJIJJLI + ", extractFramesModel=" + this.LJIL + ", filterId=" + this.LJJ + ", selectedFilterId=" + this.LJJI + ", selectedFilterResId=" + this.LJJIFFI + ", uploadSaveModel=" + this.LJJII + ", infoStickerModel=" + this.LJJIII + ", autoEnhanceOn=" + this.LJJIIJ + ", autoEnhanceType=" + this.LJJIIJZLJL + ", microAppInfo=" + this.LJJIIZ + ", videoType=" + this.LJJIIZI + ", texts=" + this.LJJIJ + ", usePaint=" + this.LJJIJIIJI + ", commentSetting=" + this.LJJIJIIJIL + ", socialModel=" + this.LJJIJIL + ", firstStickerMusicIds=" + this.LJJIJL + ", defaultSelectStickerPoi=" + this.LJJIJLIJ + ", mvCreateVideoData=" + this.LJJIL + ", videoImageMixFastImportData=" + this.LJJIZ + ", avUploadMiscInfoStruct=" + this.LJJJ + ", isFastImport=" + this.LJJJI + ", isFastImportForLog=" + this.LJJJIL + ", fastImportResolution=" + this.LJJJJ + ", draftVideoPath=" + this.LJJJJI + ", videoCoverPath=" + this.LJJJJIZL + ", draftCherEffectParam=" + this.LJJJJJ + ", videoOutWidth=" + this.LJJJJJL + ", videoOutHeight=" + this.LJJJJL + ", videoCanvasWidth=" + this.LJJJJLI + ", videoCanvasHeight=" + this.LJJJJLL + ", musicEnd=" + this.LJJJJZ + ", draftVEAudioEffectParam=" + this.LJJJJZI + ", timeEffectStartPoint=" + this.LJJJLIIL + ", filterLocalPath=" + this.LJJJLL + ", cameraIds=" + this.LJJJLZIJ + ", beautyType=" + this.LJJJZ + ", importVideoInfos=" + this.LJJL + ", stickerChallenge=" + this.LJJLI + ", grootModelResultStruct=" + this.LJJLIIIIJ + ", videoPartMetadata=" + this.LJJLIIIJ + ", isStickPointMode=" + this.LJJLIIIJILLIZJL + ", uploadPath=" + this.LJJLIIIJJI + ", previewConfigure=" + this.LJJLIIIJJIZ + ", videoSegmentsCopy=" + this.LJJLIIIJL + ", previewInfo=" + this.LJJLIIIJLJLI + ", previewVideoListCopy=" + this.LJJLIIIJLLLLLLLZ + ", videoCount=" + this.LJJLIIJ + ", photoCount=" + this.LJJLIL + ", filterIntensity=" + this.LJJLJ + ", pic2VideoSource=" + this.LJJLJLI + ", downloadSetting=" + this.LJJLL + ", useMusicBeforeEdit=" + this.LJJZ + ", supportRetake=" + this.LJJZZI + ", multiEditVideoData=" + this.LJJZZIII + ", containBackgroundVideo=" + this.LJL + ", stickPointData=" + this.LJLI + ", backgroundVideoDraftDir=" + this.LJLIIIL + ", stickerInfo=" + this.LJLIIL + ", commentVideoModel=" + this.LJLIL + ", questionInfoModel=" + this.LJLILLLLZI + ", beautyMetadata=" + this.LJLJI + ", isUpdateInfoStickers=" + this.LJLJJI + ", stickPointType=" + this.LJLJJL + ", duetLayout=" + this.LJLJJLL + ", livePublishModel=" + this.LJLJL + ", commerceMusic=" + this.LJLJLJ + ", greenScreenDefaultImage=" + this.LJLJLLL + ", effectPoiStyleList=" + this.LJLL + ", selectedEffectPoiStyle=" + this.LJLLI + ", cameraLensInfo=" + this.LJLLILLLL + ", isPhotoMvMode=" + this.LJLLJ + ", isTextMode=" + this.LJLLL + ", isGameMode=" + this.LJLLLL + ", isNewComerVideo=" + this.LJLLLLLL + ", isSoundLoop=" + this.LJLZ + ", cutSameData=" + this.LJZ + ", coverPublishModel=" + this.LJZI + ", clipSupportCut=" + this.LJZL + ", excludeUserList=" + this.LL + ", duetType=" + this.LLD + ", downloadType=" + this.LLF + ", allowRecommend=" + this.LLFF + ", isFromShortCutPublish=" + this.LLFFF + ", isVideoRecordToEditFrameOptimized=" + this.LLFII + ", newSelectedMethod=" + this.LLFZ + ", shootEnterFrom=" + this.LLI + ", activityVideoType=" + this.LLIFFJFJJ + ", messageBubbleTexts=" + this.LLII + ", isPhotoMvMusic=" + this.LLIIII + ", isPhotoMvMode1080p=" + this.LLIIIILZ + ", staticImageVideoContext=" + this.LLIIIJ + ", originAvatarUri=" + this.LLIIIL + ", unmodifiablePublishParams=" + this.LLIIIZ + ", categoryDa=" + this.LLIIJI + ", socialExpressType=" + this.LLIIJLIL + ", mentionTextList=" + this.LLIIL + ", hashTagTextList=" + this.LLIILII + ", isClassicsMvMode=" + this.LLIILZL + ", classicsMvModeResolution=" + this.LLIIZ + ", aspectRatioData=" + this.LLIL + ", musicSyncMode=" + this.LLILII + ", enableMusicSync=" + this.LLILIL + ", fromPropEffectId=" + this.LLILL + ", fromPropEffectParentId=" + this.LLILLIZIL + ", isDefaultProp=" + this.LLILLJJLI + ", cutSameResolutionFlag=" + this.LLILLL + ", momentResolutionFlag=" + this.LLILZ + ", publishExternalModel=" + this.LLILZIL + ", isRecommendClip=" + this.LLILZLL + ", musicEditedFrom=" + this.LLIZ + ", duetExtraInfo=" + this.LLIZLLLIL + ", redPacketInfo=" + this.LLJ + ", publishStage=" + this.LLJI + ", audioAecDelayTime=" + this.LLJIJIL + ", currentZoomValue=" + this.LLJILJIL + ", localHashtagInfo=" + this.LLJILJILJ + ", svSelectedMedia=" + this.LLJILLL + ", svExtra=" + this.LLJJ + ", svRecommendTemplateList=" + this.LLJJI + ", svSelectedTemplate=" + this.LLJJIII + ", svSelectedTemplateMediaItemList=" + this.LLJJIJI + ", svSelectedTemplateTextItemList=" + this.LLJJIJIIJIL + ", smartVideoType=" + this.LLJJIJIL + ", smartVideoMusicHasChanged=" + this.LLJJJ + ", countdownList=" + this.LLJJJIL + ", draftType=" + this.LLJJJJ + ", oldCanvasVideoData=" + this.LLJJJJJIL + ", canvasVideoData=" + this.LLJJJJLIIL + ", editPageBeautyInfo=" + this.LLJJL + ", imageAlbumData=" + this.LLJJLIIIJLLLLLLLZ + ", encodedAudioOutputFile=" + this.LLJL + ", outputFile=" + this.LLJLIL + ", parallelUploadOutputFile=" + this.LLJLILLLLZIIL + ", lastGroupId=" + this.LLJLL + ", lastGidId=" + this.LLJLLIL + ", originalGroupId=" + this.LLJLLL + ", originalGidDistance=" + this.LLJZ + ", lastItemId=" + this.LLJZIJLIL + ", originalFromMusicId=" + this.LLL + ", originalFromMvId=" + this.LLLF + ", multiSegmentPropClipsInfo=" + this.LLLFF + ", photoExtractOriginFramePath=" + this.LLLFFI + ", deliveredMusicId=" + this.LLLFZ + ", hotSpotTag=" + this.LLLI + ", fromAppletPublish=" + this.LLLII + ", xiguaPublishInfo=" + this.LLLIIII + ", contentType=" + this.LLLIIIIL + ", contentSource=" + this.LLLIIIL + ", sourceInfo=" + this.LLLIIL + ", ktvParam=" + this.LLLIILIL + ", musicSyncMusicList=" + this.LLLIL + ", nleData=" + this.LLLILZ + ", imageTemplateId=" + this.LLLILZJ + ", tuningData=" + this.LLLILZLLLI + ", recordDowngradeResolution=" + this.LLLIZZ + ", saveFrom=" + this.LLLJ + ", isDynamicRecorderNeedUploadAudio=" + this.LLLJIL + ", isDynamicRecorderNeedUploadVideo=" + this.LLLJL + ", dynamicRecorderLastItemId=" + this.LLLL + ", dynamicRecorderPoiId=" + this.LLLLII + ", dynamicActivityInfo=" + this.LLLLIIIILLL + ", infiniLiteDataPath=" + this.LLLLIIL + ", infiniVideoCoverUrl=" + this.LLLLIILL + ", editPageSlideEffectMobModel=" + this.LLLLIILLL + ", slideImageTemplateModel=" + this.LLLLIL + ", slideGenericTemplateModel=" + this.LLLLILI + ", beautifySegmentInfo=" + this.LLLLJ + ", editBeautifySegmentInfo=" + this.LLLLJI + ", fromDraft=" + this.LLLLL + ", aiEffectCaptionModelList=" + this.LLLLLIL + ", noticeCommentId=" + this.LLLLLILLIL + ')';
    }

    public final int LIZ() {
        return this.LLIFFJFJJ;
    }

    public final ArrayList<AIEffectCaptionModel> LIZIZ() {
        return this.LLLLLIL;
    }

    public final int LIZJ() {
        return this.LLFF;
    }

    public final AspectRatioData LIZLLL() {
        return this.LLIL;
    }

    public final long LJ() {
        return this.LLJIJIL;
    }

    public final boolean LJFF() {
        return this.LJJIIJ;
    }

    public final int LJI() {
        return this.LJJIIJZLJL;
    }

    public final AVUploadMiscInfoStruct LJII() {
        return this.LJJJ;
    }

    public final BeautifySegmentInfo LJIIIIZZ() {
        return this.LLLLJ;
    }

    public final ArrayList<BeautyMetadata> LJIIIZ() {
        return this.LJLJI;
    }

    public final int LJIIJ() {
        return this.LJJJZ;
    }

    public final String LJIIJJI() {
        return this.LJJJLZIJ;
    }

    public final ArrayList<String> LJIIL() {
        return this.LJLLILLLL;
    }

    public final CanvasVideoData LJIILIIL() {
        return this.LLJJJJLIIL;
    }

    public final int LJIILJJIL() {
        return this.LLIIJI;
    }

    public final int LJIILL() {
        return this.LLIIZ;
    }

    public final boolean LJIILLIIL() {
        return this.LJZL;
    }

    public final int LJIIZILJ() {
        return this.LJJIJIIJIL;
    }

    public final CommentVideoModel LJIJ() {
        return this.LJLIL;
    }

    public final String LJIJI() {
        return this.LJIIZILJ;
    }

    public final boolean LJIJJ() {
        return this.LJLJLJ;
    }

    public final boolean LJIJJLI() {
        return this.LJL;
    }

    public final String LJIL() {
        return this.LLLIIIL;
    }

    public final String LJJ() {
        return this.LLLIIIIL;
    }

    public final ArrayList<Integer> LJJI() {
        return this.LLJJJIL;
    }

    public final CoverPublishModel LJJIFFI() {
        return this.LJZI;
    }

    public final String LJJII() {
        return this.LIZJ;
    }

    public final float LJJIII() {
        return this.LLJILJIL;
    }

    public final CutSameEditData LJJIIJ() {
        return this.LJZ;
    }

    public final int LJJIIJZLJL() {
        return this.LLILLL;
    }

    public final String LJJIIZ() {
        return this.LLLFZ;
    }

    public final int LJJIIZI() {
        return this.LJJLL;
    }

    public final String LJJIJ() {
        return this.LLF;
    }

    public final C757530Tgq LJJIJIIJI() {
        return this.LJJJJJ;
    }

    public final int LJJIJIIJIL() {
        return this.LJ;
    }

    public final int LJJIJIL() {
        return this.LLJJJJ;
    }

    public final C0TO9 LJJIJL() {
        return this.LJJJJZI;
    }

    public final String LJJIJLIJ() {
        return this.LJJJJI;
    }

    public final C708660RkD LJJIL() {
        return this.LLIZLLLIL;
    }

    public final String LJJIZ() {
        return this.LJLJJLL;
    }

    public final String LJJJ() {
        return this.LLD;
    }

    public final boolean LJJJI() {
        return this.LJI;
    }

    public final String LJJJIL() {
        return this.LLLLIIIILLL;
    }

    public final String LJJJJ() {
        return this.LLLL;
    }

    public final String LJJJJI() {
        return this.LLLLII;
    }

    public final String LJJJJIZL() {
        return this.LLJJL;
    }

    public final EditPageSlideEffectMobModel LJJJJJ() {
        return this.LLLLIILLL;
    }

    public final ArrayList<Effect> LJJJJJL() {
        return this.LJLL;
    }

    public final boolean LJJJJL() {
        return this.LLILIL;
    }

    public final String LJJJJLI() {
        return this.LLJL;
    }

    public final List<User> LJJJJLL() {
        return this.LL;
    }

    public final ExtractFramesModel LJJJJZ() {
        return this.LJIL;
    }

    public final String LJJJJZI() {
        return this.LJJJJ;
    }

    public final String LJJJLIIL() {
        return this.LJJ;
    }

    public final float LJJJLL() {
        return this.LJJLJ;
    }

    public final String LJJJLZIJ() {
        return this.LJJJLL;
    }

    public final String LJJJZ() {
        return this.LJJIJL;
    }

    public final int LJJL() {
        return this.LIZIZ;
    }

    public final boolean LJJLI() {
        return this.LLLII;
    }

    public final boolean LJJLIIIIJ() {
        return this.LLLLL;
    }

    public final String LJJLIIIJ() {
        return this.LLILL;
    }

    public final String LJJLIIIJILLIZJL() {
        return this.LLILLIZIL;
    }

    public final int LJJLIIIJJI() {
        return this.LJIIIIZZ;
    }

    public final String LJJLIIIJJIZ() {
        return this.LJIJJ;
    }

    public final GrootModelResultStruct<GrootDetailInfoStruct> LJJLIIIJL() {
        return this.LJJLIIIIJ;
    }

    public final List<String> LJJLIIIJLJLI() {
        return this.LLIILII;
    }

    public final String LJJLIIIJLLLLLLLZ() {
        return this.LLLI;
    }

    public final ImageAlbumData LJJLIIJ() {
        return this.LLJJLIIIJLLLLLLLZ;
    }

    public final String LJJLIL() {
        return this.LLLILZJ;
    }

    public final ArrayList<ImportVideoInfo> LJJLJ() {
        return this.LJJL;
    }

    public final String LJJLJLI() {
        return this.LLLLIILL;
    }

    public final InfoStickerModel LJJLL() {
        return this.LJJIII;
    }

    public final KtvRecordParam LJJZ() {
        return this.LLLIILIL;
    }

    public final String LJJZZI() {
        return this.LLJLLIL;
    }

    public final String LJJZZIII() {
        return this.LLJLL;
    }

    public final LivePublishModel LJL() {
        return this.LJLJL;
    }

    public final String LJLI() {
        return this.LJIILIIL;
    }

    public final List<String> LJLIIIL() {
        return this.LLIIL;
    }

    public final List<String> LJLIIL() {
        return this.LLII;
    }

    public final String LJLIL() {
        return this.LJIIJ;
    }

    public final MicroAppModel LJLILLLLZI() {
        return this.LJJIIZ;
    }

    public final MultiEditVideoStatusRecordData LJLJI() {
        return this.LJJZZIII;
    }

    public final MultiSegmentPropExtra LJLJJI() {
        return this.LLLFF;
    }

    public final String LJLJJL() {
        return this.LLIZ;
    }

    public final String LJLJJLL() {
        return this.LJIIL;
    }

    public final boolean LJLJL() {
        return this.LLILII;
    }

    public final List<AVMusic> LJLJLJ() {
        return this.LLLIL;
    }

    public final MvCreateVideoData LJLJLLL() {
        return this.LJJIL;
    }

    public final String LJLL() {
        return this.LLFZ;
    }

    public final String LJLLI() {
        return this.LLLILZ;
    }

    public final String LJLLILLLL() {
        return this.LLLLLILLIL;
    }

    public final OldCanvasVideoData LJLLJ() {
        return this.LLJJJJJIL;
    }

    public final String LJLLL() {
        return this.LLIIIL;
    }

    public final int LJLLLL() {
        return this.LLJZ;
    }

    public final String LJLLLLLL() {
        return this.LLJLLL;
    }

    public final String LJLZ() {
        return this.LLJLIL;
    }

    public final String LJZ() {
        return this.LLJLILLLLZIIL;
    }

    public final int LJZI() {
        return this.LJJLIL;
    }

    public final String LJZL() {
        return this.LLLFFI;
    }

    public final String LL() {
        return this.LJJLJLI;
    }

    public final String LLD() {
        return this.LJIILL;
    }

    public final String LLF() {
        return this.LJIJJLI;
    }

    public final C0SKL LLFF() {
        return this.LJJLIIIJJIZ;
    }

    public final EditPreviewInfo LLFFF() {
        return this.LJJLIIIJLJLI;
    }

    public final List<EditVideoSegment> LLFII() {
        return this.LJJLIIIJLLLLLLLZ;
    }

    public final PublishExternalModel LLFZ() {
        return this.LLILZIL;
    }

    public final int LLI() {
        return this.LLJI;
    }

    public final QuestionInfoModel LLIFFJFJJ() {
        return this.LJLILLLLZI;
    }

    public final ReactionParams LLII() {
        return this.LJIIIZ;
    }

    public final String LLIIII() {
        return this.LLLIZZ;
    }

    public final int LLIIIILZ() {
        return this.LJII;
    }

    public final RedPacketInfo LLIIIJ() {
        return this.LLJ;
    }

    public final int LLIIIL() {
        return this.LLLJ;
    }

    public final String LLIIIZ() {
        return this.LJIILLIIL;
    }

    public final Effect LLIIJI() {
        return this.LJLLI;
    }

    public final String LLIIJLIL() {
        return this.LJJI;
    }

    public final String LLIIL() {
        return this.LJJIFFI;
    }

    public final String LLIILII() {
        return this.LLI;
    }

    public final int LLIILZL() {
        return this.LIZ;
    }

    public final String LLIIZ() {
        return this.LIZLLL;
    }

    public final SlideGenericTemplateModel LLIL() {
        return this.LLLLILI;
    }

    public final SlideImageTemplateModel LLILII() {
        return this.LLLLIL;
    }

    public final boolean LLILIL() {
        return this.LLJJJ;
    }

    public final int LLILL() {
        return this.LLJJIJIL;
    }

    public final String LLILLIZIL() {
        return this.LJIILJJIL;
    }

    public final Integer LLILLJJLI() {
        return this.LLIIJLIL;
    }

    public final String LLILLL() {
        return this.LLLIIL;
    }

    public final StaticImageVideoContext LLILZ() {
        return this.LLIIIJ;
    }

    public final ImportAICutData LLILZIL() {
        return this.LJLI;
    }

    public final int LLILZLL() {
        return this.LJLJJL;
    }

    public final StickerChallenge LLIZ() {
        return this.LJJLI;
    }

    public final StickerInfo LLIZLLLIL() {
        return this.LJLIIL;
    }

    public final boolean LLJ() {
        return this.LJJZZI;
    }

    public final HashMap<String, String> LLJI() {
        return this.LLJJ;
    }

    public final String LLJIJIL() {
        return this.LLJJI;
    }

    public final ArrayList<MediaModel> LLJILJIL() {
        return this.LLJILLL;
    }

    public final String LLJILJILJ() {
        return this.LLJJIII;
    }

    public final ArrayList<SVMediaItem> LLJILLL() {
        return this.LLJJIJI;
    }

    public final String LLJJ() {
        return this.LLJJIJIIJIL;
    }

    public final String LLJJI() {
        return this.LJIJI;
    }

    public final List<String> LLJJIII() {
        return this.LJJIJ;
    }

    public final Integer LLJJIJI() {
        return this.LJJJLIIL;
    }

    public final TuningData LLJJIJIIJIL() {
        return this.LLLILZLLLI;
    }

    public final String LLJJIJIL() {
        return this.LJIJ;
    }

    public final UnModifyPublishParams LLJJJ() {
        return this.LLIIIZ;
    }

    public final String LLJJJIL() {
        return this.LJJLIIIJJI;
    }

    public final AVUploadSaveModel LLJJJJ() {
        return this.LJJII;
    }

    public final boolean LLJJJJJIL() {
        return this.LJJZ;
    }

    public final boolean LLJJJJLIIL() {
        return this.LJJIJIIJI;
    }

    public final int LLJJL() {
        return this.LJJJJLL;
    }

    public final int LLJJLIIIJLLLLLLLZ() {
        return this.LJJJJLI;
    }

    public final int LLJL() {
        return this.LJJLIIJ;
    }

    public final String LLJLIL() {
        return this.LJJJJIZL;
    }

    public final VideoImageMixFastImportData LLJLILLLLZIIL() {
        return this.LJJIZ;
    }

    public final int LLJLL() {
        return this.LJJJJJL;
    }

    public final Map<String, Object> LLJLLIL() {
        return this.LJJLIIIJ;
    }

    public final List<DraftVideoSegment> LLJLLL() {
        return this.LJJLIIIJL;
    }

    public final int LLJZ() {
        return this.LJJIIZI;
    }

    public final AppletXiguaPublishSaveInfo LLJZIJLIL() {
        return this.LLLIIII;
    }

    public final boolean LLL() {
        return this.LLIILZL;
    }

    public final String LLLF() {
        return this.LLILLJJLI;
    }

    public final boolean LLLFF() {
        return this.LLLJIL;
    }

    public final boolean LLLFFI() {
        return this.LLLJL;
    }

    public final boolean LLLFZ() {
        return this.LJJJI;
    }

    public final boolean LLLI() {
        return this.LJJJIL;
    }

    public final boolean LLLII() {
        return this.LLFFF;
    }

    public final boolean LLLIIII() {
        return this.LJLLLL;
    }

    public final boolean LLLIIIIL() {
        return this.LJFF;
    }

    public final boolean LLLIIIL() {
        return this.LJIIJJI;
    }

    public final boolean LLLIIL() {
        return this.LJLLLLLL;
    }

    public final boolean LLLIILIL() {
        return this.LJLLJ;
    }

    public final boolean LLLIL() {
        return this.LLIIIILZ;
    }

    public final boolean LLLILZ() {
        return this.LLIIII;
    }

    public final boolean LLLILZJ() {
        return this.LLILZLL;
    }

    public final String LLLILZLLLI() {
        return this.LJLZ;
    }

    public final boolean LLLIZZ() {
        return this.LJJLIIIJILLIZJL;
    }

    public final boolean LLLJ() {
        return this.LJLLL;
    }

    public final int LLLJIL() {
        return this.LLFII;
    }

    public C750150TNy(int i, int i2, String str, String str2, int i3, boolean z, boolean z2, int i4, int i5, ReactionParams reactionParams, String str3, boolean z3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, ExtractFramesModel extractFramesModel, String str14, String str15, String str16, AVUploadSaveModel aVUploadSaveModel, InfoStickerModel infoStickerModel, boolean z4, int i6, MicroAppModel microAppModel, int i7, List<String> list, boolean z5, int i8, SocialModel socialModel, String str17, DefaultSelectStickerPoi defaultSelectStickerPoi, MvCreateVideoData mvCreateVideoData, VideoImageMixFastImportData videoImageMixFastImportData, AVUploadMiscInfoStruct aVUploadMiscInfoStruct, boolean z6, boolean z7, String str18, String str19, String str20, C757530Tgq c757530Tgq, int i9, int i10, int i11, int i12, int i13, C0TO9 c0to9, Integer num, String str21, String str22, int i14, ArrayList<ImportVideoInfo> arrayList, StickerChallenge stickerChallenge, GrootModelResultStruct<GrootDetailInfoStruct> grootModelResultStruct, Map<String, ? extends Object> map, boolean z8, String str23, C0SKL c0skl, List<DraftVideoSegment> list2, EditPreviewInfo editPreviewInfo, List<EditVideoSegment> list3, int i15, int i16, float f, String pic2VideoSource, int i17, boolean z9, boolean z10, MultiEditVideoStatusRecordData multiEditVideoStatusRecordData, boolean z11, ImportAICutData importAICutData, String str24, StickerInfo stickerInfo, CommentVideoModel commentVideoModel, QuestionInfoModel questionInfoModel, ArrayList<BeautyMetadata> arrayList2, boolean z12, int i18, String str25, LivePublishModel livePublishModel, boolean z13, String str26, ArrayList<Effect> arrayList3, Effect effect, ArrayList<String> arrayList4, boolean z14, boolean z15, boolean z16, boolean z17, String str27, CutSameEditData cutSameEditData, CoverPublishModel coverPublishModel, boolean z18, List<? extends User> list4, String str28, String str29, int i19, boolean z19, int i20, String str30, String str31, int i21, List<String> list5, boolean z20, boolean z21, StaticImageVideoContext staticImageVideoContext, String str32, UnModifyPublishParams unModifyPublishParams, int i22, Integer num2, List<String> list6, List<String> list7, boolean z22, int i23, AspectRatioData aspectRatioData, boolean z23, boolean z24, String str33, String str34, String str35, int i24, int i25, PublishExternalModel publishExternalModel, boolean z25, String str36, C708660RkD duetExtraInfo, RedPacketInfo redPacketInfo, int i26, long j, float f2, C782302uo c782302uo, ArrayList<MediaModel> arrayList5, HashMap<String, String> map2, String str37, String str38, ArrayList<SVMediaItem> arrayList6, String str39, int i27, boolean z26, ArrayList<Integer> arrayList7, int i28, OldCanvasVideoData oldCanvasVideoData, CanvasVideoData canvasVideoData, String str40, ImageAlbumData imageAlbumData, String str41, String str42, String str43, String str44, String str45, String str46, int i29, String str47, String str48, String str49, MultiSegmentPropExtra multiSegmentPropExtra, String str50, String str51, String str52, boolean z27, AppletXiguaPublishSaveInfo appletXiguaPublishSaveInfo, String str53, String str54, String str55, KtvRecordParam ktvRecordParam, List<? extends AVMusic> list8, String str56, String str57, TuningData tuningData, String str58, int i30, boolean z28, boolean z29, String str59, String str60, String str61, String str62, String str63, EditPageSlideEffectMobModel editPageSlideEffectMobModel, SlideImageTemplateModel slideImageTemplateModel, SlideGenericTemplateModel slideGenericTemplateModel, BeautifySegmentInfo beautifySegmentInfo, EditBeautifySegmentInfo editBeautifySegmentInfo, boolean z30, ArrayList<AIEffectCaptionModel> arrayList8, String str64) {
        Intrinsics.checkNotNullParameter(pic2VideoSource, "pic2VideoSource");
        Intrinsics.checkNotNullParameter(duetExtraInfo, "duetExtraInfo");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = i3;
        this.LJFF = z;
        this.LJI = z2;
        this.LJII = i4;
        this.LJIIIIZZ = i5;
        this.LJIIIZ = reactionParams;
        this.LJIIJ = str3;
        this.LJIIJJI = z3;
        this.LJIIL = str4;
        this.LJIILIIL = str5;
        this.LJIILJJIL = str6;
        this.LJIILL = str7;
        this.LJIILLIIL = str8;
        this.LJIIZILJ = str9;
        this.LJIJ = str10;
        this.LJIJI = str11;
        this.LJIJJ = str12;
        this.LJIJJLI = str13;
        this.LJIL = extractFramesModel;
        this.LJJ = str14;
        this.LJJI = str15;
        this.LJJIFFI = str16;
        this.LJJII = aVUploadSaveModel;
        this.LJJIII = infoStickerModel;
        this.LJJIIJ = z4;
        this.LJJIIJZLJL = i6;
        this.LJJIIZ = microAppModel;
        this.LJJIIZI = i7;
        this.LJJIJ = list;
        this.LJJIJIIJI = z5;
        this.LJJIJIIJIL = i8;
        this.LJJIJIL = socialModel;
        this.LJJIJL = str17;
        this.LJJIJLIJ = defaultSelectStickerPoi;
        this.LJJIL = mvCreateVideoData;
        this.LJJIZ = videoImageMixFastImportData;
        this.LJJJ = aVUploadMiscInfoStruct;
        this.LJJJI = z6;
        this.LJJJIL = z7;
        this.LJJJJ = str18;
        this.LJJJJI = str19;
        this.LJJJJIZL = str20;
        this.LJJJJJ = c757530Tgq;
        this.LJJJJJL = i9;
        this.LJJJJL = i10;
        this.LJJJJLI = i11;
        this.LJJJJLL = i12;
        this.LJJJJZ = i13;
        this.LJJJJZI = c0to9;
        this.LJJJLIIL = num;
        this.LJJJLL = str21;
        this.LJJJLZIJ = str22;
        this.LJJJZ = i14;
        this.LJJL = arrayList;
        this.LJJLI = stickerChallenge;
        this.LJJLIIIIJ = grootModelResultStruct;
        this.LJJLIIIJ = map;
        this.LJJLIIIJILLIZJL = z8;
        this.LJJLIIIJJI = str23;
        this.LJJLIIIJJIZ = c0skl;
        this.LJJLIIIJL = list2;
        this.LJJLIIIJLJLI = editPreviewInfo;
        this.LJJLIIIJLLLLLLLZ = list3;
        this.LJJLIIJ = i15;
        this.LJJLIL = i16;
        this.LJJLJ = f;
        this.LJJLJLI = pic2VideoSource;
        this.LJJLL = i17;
        this.LJJZ = z9;
        this.LJJZZI = z10;
        this.LJJZZIII = multiEditVideoStatusRecordData;
        this.LJL = z11;
        this.LJLI = importAICutData;
        this.LJLIIIL = str24;
        this.LJLIIL = stickerInfo;
        this.LJLIL = commentVideoModel;
        this.LJLILLLLZI = questionInfoModel;
        this.LJLJI = arrayList2;
        this.LJLJJI = z12;
        this.LJLJJL = i18;
        this.LJLJJLL = str25;
        this.LJLJL = livePublishModel;
        this.LJLJLJ = z13;
        this.LJLJLLL = str26;
        this.LJLL = arrayList3;
        this.LJLLI = effect;
        this.LJLLILLLL = arrayList4;
        this.LJLLJ = z14;
        this.LJLLL = z15;
        this.LJLLLL = z16;
        this.LJLLLLLL = z17;
        this.LJLZ = str27;
        this.LJZ = cutSameEditData;
        this.LJZI = coverPublishModel;
        this.LJZL = z18;
        this.LL = list4;
        this.LLD = str28;
        this.LLF = str29;
        this.LLFF = i19;
        this.LLFFF = z19;
        this.LLFII = i20;
        this.LLFZ = str30;
        this.LLI = str31;
        this.LLIFFJFJJ = i21;
        this.LLII = list5;
        this.LLIIII = z20;
        this.LLIIIILZ = z21;
        this.LLIIIJ = staticImageVideoContext;
        this.LLIIIL = str32;
        this.LLIIIZ = unModifyPublishParams;
        this.LLIIJI = i22;
        this.LLIIJLIL = num2;
        this.LLIIL = list6;
        this.LLIILII = list7;
        this.LLIILZL = z22;
        this.LLIIZ = i23;
        this.LLIL = aspectRatioData;
        this.LLILII = z23;
        this.LLILIL = z24;
        this.LLILL = str33;
        this.LLILLIZIL = str34;
        this.LLILLJJLI = str35;
        this.LLILLL = i24;
        this.LLILZ = i25;
        this.LLILZIL = publishExternalModel;
        this.LLILZLL = z25;
        this.LLIZ = str36;
        this.LLIZLLLIL = duetExtraInfo;
        this.LLJ = redPacketInfo;
        this.LLJI = i26;
        this.LLJIJIL = j;
        this.LLJILJIL = f2;
        this.LLJILJILJ = c782302uo;
        this.LLJILLL = arrayList5;
        this.LLJJ = map2;
        this.LLJJI = str37;
        this.LLJJIII = str38;
        this.LLJJIJI = arrayList6;
        this.LLJJIJIIJIL = str39;
        this.LLJJIJIL = i27;
        this.LLJJJ = z26;
        this.LLJJJIL = arrayList7;
        this.LLJJJJ = i28;
        this.LLJJJJJIL = oldCanvasVideoData;
        this.LLJJJJLIIL = canvasVideoData;
        this.LLJJL = str40;
        this.LLJJLIIIJLLLLLLLZ = imageAlbumData;
        this.LLJL = str41;
        this.LLJLIL = str42;
        this.LLJLILLLLZIIL = str43;
        this.LLJLL = str44;
        this.LLJLLIL = str45;
        this.LLJLLL = str46;
        this.LLJZ = i29;
        this.LLJZIJLIL = str47;
        this.LLL = str48;
        this.LLLF = str49;
        this.LLLFF = multiSegmentPropExtra;
        this.LLLFFI = str50;
        this.LLLFZ = str51;
        this.LLLI = str52;
        this.LLLII = z27;
        this.LLLIIII = appletXiguaPublishSaveInfo;
        this.LLLIIIIL = str53;
        this.LLLIIIL = str54;
        this.LLLIIL = str55;
        this.LLLIILIL = ktvRecordParam;
        this.LLLIL = list8;
        this.LLLILZ = str56;
        this.LLLILZJ = str57;
        this.LLLILZLLLI = tuningData;
        this.LLLIZZ = str58;
        this.LLLJ = i30;
        this.LLLJIL = z28;
        this.LLLJL = z29;
        this.LLLL = str59;
        this.LLLLII = str60;
        this.LLLLIIIILLL = str61;
        this.LLLLIIL = str62;
        this.LLLLIILL = str63;
        this.LLLLIILLL = editPageSlideEffectMobModel;
        this.LLLLIL = slideImageTemplateModel;
        this.LLLLILI = slideGenericTemplateModel;
        this.LLLLJ = beautifySegmentInfo;
        this.LLLLJI = editBeautifySegmentInfo;
        this.LLLLL = z30;
        this.LLLLLIL = arrayList8;
        this.LLLLLILLIL = str64;
    }

    public C750150TNy() {
        this(0, 3, UUID.randomUUID().toString(), "", 0, false, false, 0, 0, null, null, false, "original", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, 0, null, 0, null, false, 0, null, null, null, null, null, null, false, false, "720*1280", null, null, null, 0, 0, 0, 0, 0, null, 0, null, null, -1, null, null, null, null, false, null, null, null, null, null, 0, 0, -1.0f, "", 0, false, true, null, false, null, null, null, null, null, null, true, 0, null, null, false, null, null, null, null, false, false, false, false, null, null, null, false, null, null, null, 0, false, -1, null, null, -1, null, false, false, null, null, null, 0, 0, null, null, false, 0, null, false, false, null, null, null, 0, 0, null, false, null, new C708660RkD("", "", 0, 0, "", 0, ""), null, 0, 0L, -1.0f, null, null, null, null, null, null, null, -1, false, null, -1, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, DraftSaveFrom.UNKNOWN.getUniqueCode(), false, false, null, null, null, null, null, null, null, null, null, null, false, null, null);
    }

    public final void LLLJL(ArrayList<AIEffectCaptionModel> arrayList) {
        this.LLLLLIL = arrayList;
    }

    public final void LLLL(BeautifySegmentInfo beautifySegmentInfo) {
        this.LLLLJ = beautifySegmentInfo;
    }

    public final void LLLLII(CanvasVideoData canvasVideoData) {
        this.LLJJJJLIIL = canvasVideoData;
    }

    public final void LLLLIIIILLL(CommentVideoModel commentVideoModel) {
        this.LJLIL = commentVideoModel;
    }

    public final void LLLLIIL(String str) {
        this.LIZJ = str;
    }

    public final void LLLLIILL(int i) {
        this.LJ = i;
    }

    public final void LLLLIILLL(C0TO9 c0to9) {
        this.LJJJJZI = c0to9;
    }

    public final void LLLLIL(String str) {
        this.LJJJJI = str;
    }

    public final void LLLLILI(String str) {
        this.LLLLIIIILLL = str;
    }

    public final void LLLLJ(String str) {
        this.LLLL = str;
    }

    public final void LLLLJI(boolean z) {
        this.LLLJIL = z;
    }

    public final void LLLLL(boolean z) {
        this.LLLJL = z;
    }

    public final void LLLLLIL(String str) {
        this.LLLLII = str;
    }

    public final void LLLLLILLIL(EditPageSlideEffectMobModel editPageSlideEffectMobModel) {
        this.LLLLIILLL = editPageSlideEffectMobModel;
    }

    public final void LLLLLJIL(ArrayList<Effect> arrayList) {
        this.LJLL = arrayList;
    }

    public final void LLLLLJLJLL(ExtractFramesModel extractFramesModel) {
        this.LJIL = extractFramesModel;
    }

    public final void LLLLLL(float f) {
        this.LJJLJ = f;
    }

    public final void LLLLLLIL(String str) {
        this.LJJJLL = str;
    }

    public final void LLLLLLL(boolean z) {
        this.LLLII = z;
    }

    public final void LLLLLLLLL(boolean z) {
        this.LLLLL = z;
    }

    public final void LLLLLLLLLL(GrootModelResultStruct<GrootDetailInfoStruct> grootModelResultStruct) {
        this.LJJLIIIIJ = grootModelResultStruct;
    }

    public final void LLLLLLLZIL(String str) {
        this.LLLILZJ = str;
    }

    public final void LLLLLLZ(ArrayList<ImportVideoInfo> arrayList) {
        this.LJJL = arrayList;
    }

    public final void LLLLLLZZ(String str) {
        this.LLLLIILL = str;
    }

    public final void LLLLLZ(InfoStickerModel infoStickerModel) {
        this.LJJIII = infoStickerModel;
    }

    public final void LLLLLZIL(KtvRecordParam ktvRecordParam) {
        this.LLLIILIL = ktvRecordParam;
    }

    public final void LLLLLZL(String str) {
        this.LJIILIIL = str;
    }

    public final void LLLLZ(MultiEditVideoStatusRecordData multiEditVideoStatusRecordData) {
        this.LJJZZIII = multiEditVideoStatusRecordData;
    }

    public final void LLLLZI(List<? extends AVMusic> list) {
        this.LLLIL = list;
    }

    public final void LLLLZIL(String str) {
        this.LLLILZ = str;
    }

    public final void LLLLZLL(String str) {
        this.LLLLLILLIL = str;
    }

    public final void LLLLZLLLI(EditPreviewInfo editPreviewInfo) {
        this.LJJLIIIJLJLI = editPreviewInfo;
    }

    public final void LLLZ(List<EditVideoSegment> list) {
        this.LJJLIIIJLLLLLLLZ = list;
    }

    public final void LLLZI(int i) {
        this.LLJI = i;
    }

    public final void LLLZIIL(QuestionInfoModel questionInfoModel) {
        this.LJLILLLLZI = questionInfoModel;
    }

    public final void LLLZIL(String str) {
        this.LLLIZZ = str;
    }

    public final void LLLZL(RedPacketInfo redPacketInfo) {
        this.LLJ = redPacketInfo;
    }

    public final void LLLZLL(int i) {
        this.LLLJ = i;
    }

    public final void LLLZLZ(Effect effect) {
        this.LJLLI = effect;
    }

    public final void LLLZZ(String str) {
        this.LJJI = str;
    }

    public final void LLLZZIL(int i) {
        this.LIZ = i;
    }

    public final void LLZ(SlideGenericTemplateModel slideGenericTemplateModel) {
        this.LLLLILI = slideGenericTemplateModel;
    }

    public final void LLZIL(SlideImageTemplateModel slideImageTemplateModel) {
        this.LLLLIL = slideImageTemplateModel;
    }

    public final void LLZILL(Integer num) {
        this.LJJJLIIL = num;
    }

    public final void LLZL(TuningData tuningData) {
        this.LLLILZLLLI = tuningData;
    }

    public final void LLZLL(int i) {
        this.LJJJJLL = i;
    }

    public final void LLZLLIL(int i) {
        this.LJJJJLI = i;
    }

    public final void LLZLLLL(AppletXiguaPublishSaveInfo appletXiguaPublishSaveInfo) {
        this.LLLIIII = appletXiguaPublishSaveInfo;
    }
}
