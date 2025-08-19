package X;

import android.os.Bundle;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraMobParams;
import com.ss.android.ugc.aweme.album.AlbumItemIconMode;
import com.ss.android.ugc.aweme.album.AlbumOriginModeChoice;
import com.ss.android.ugc.aweme.album.AlbumSmartVideoBanCondition;
import com.ss.android.ugc.aweme.album.AlbumTimeConstraint;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.album.settings.AlbumSupportLivePhoto;
import com.ss.android.ugc.aweme.music.model.ShootPlaylistAnchorConfig;
import com.ss.android.ugc.aweme.setting.AlbumImageRatio;
import com.ss.android.ugc.aweme.setting.services.SettingServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoConfig;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationModel;
import com.ss.android.ugc.aweme.shortvideo.model.AlbumRecommendModel;
import com.ss.android.ugc.aweme.shortvideo.model.AlbumSearchTagModel;
import com.ss.android.ugc.aweme.shortvideo.model.NoteAlbumModel;
import com.ss.android.ugc.aweme.sticker.EffectSdkExtra;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.creative.RecordInspireModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0QPs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C674170QPs {
    public static final AvAlbumModel LIZ(Bundle bundle, AvAlbumModel avAlbumModel) {
        String string;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        AlbumTimeConstraint albumTimeConstraint;
        boolean z8;
        String str;
        EditReportModel editReportModel;
        EditReportModel editReportModel2;
        EditReportModel editReportModel3;
        EditReportModel editReportModel4;
        InteractStickerStruct interactStickerStructLJIIIZ;
        FlashMobInfoStruct flashMobInfoStruct;
        EditReportModel editReportModel5;
        EditReportModel editReportModel6;
        EditReportModel editReportModel7;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        int i = bundle.getInt("key_choose_scene", -1);
        if (avAlbumModel == null) {
            avAlbumModel = new AvAlbumModel(i);
        }
        ShortVideoContext shortVideoContext = (ShortVideoContext) bundle.getParcelable("key_short_video_context");
        avAlbumModel.b = shortVideoContext;
        if (shortVideoContext == null || (string = shortVideoContext.F) == null) {
            string = bundle.getString("creation_id");
        }
        avAlbumModel.i = string;
        String string2 = bundle.getString("shoot_way");
        if (string2 == null) {
            ShortVideoContext shortVideoContext2 = avAlbumModel.b;
            if (shortVideoContext2 != null && (editReportModel7 = shortVideoContext2.getEditReportModel()) != null) {
                string2 = editReportModel7.getShootWay();
            } else {
                string2 = null;
            }
        }
        avAlbumModel.c = string2;
        String string3 = bundle.getString("enter_from");
        if (string3 == null) {
            ShortVideoContext shortVideoContext3 = avAlbumModel.b;
            if (shortVideoContext3 != null && (editReportModel6 = shortVideoContext3.getEditReportModel()) != null) {
                string3 = editReportModel6.getEnterFrom();
            } else {
                string3 = null;
            }
        }
        avAlbumModel.d = string3;
        String string4 = bundle.getString("entrance");
        if (string4 == null) {
            string4 = "sticker_panel_hot";
        }
        avAlbumModel.e = string4;
        String string5 = bundle.getString("from_group_id");
        if (string5 == null) {
            string5 = "";
        }
        avAlbumModel.f = string5;
        String string6 = bundle.getString("enter_method_album");
        if (string6 == null) {
            ShortVideoContext shortVideoContext4 = avAlbumModel.b;
            if (shortVideoContext4 != null && (editReportModel5 = shortVideoContext4.getEditReportModel()) != null) {
                string6 = editReportModel5.getEnterMethodAlbum();
            } else {
                string6 = null;
            }
        }
        avAlbumModel.j = string6;
        avAlbumModel.g = bundle.getString("content_source");
        avAlbumModel.k = bundle.getBoolean("is_sync_page");
        avAlbumModel.l = bundle.getBoolean("is_draft");
        avAlbumModel.h = bundle.getString("content_type");
        int i2 = bundle.getInt("key_support_flag", -1);
        avAlbumModel.q = i2;
        if ((i2 & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        avAlbumModel.s = z;
        if ((i2 & 4) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        avAlbumModel.f8570t = z2;
        if ((i2 & 8) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        avAlbumModel.u = z3;
        if ((i2 & 2) != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        avAlbumModel.v = z4;
        if ((i2 & 16) != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        avAlbumModel.w = z5;
        if (z4 && z3) {
            z6 = true;
        } else {
            z6 = false;
        }
        avAlbumModel.r = z6;
        avAlbumModel.A4 = bundle.getString("key_no_media_hint_text");
        avAlbumModel.B4 = bundle.getBoolean("key_enable_choose_tab", avAlbumModel.B4);
        if (!Intrinsics.areEqual(avAlbumModel.c, "album_upload") && !bundle.getBoolean("key_av_album_default_single", false)) {
            z7 = false;
        } else {
            z7 = true;
        }
        avAlbumModel.V1 = z7;
        avAlbumModel.Z = bundle.getFloat("key_av_album_image_ratio", AlbumImageRatio.INSTANCE.getRatioValue());
        avAlbumModel.H0 = bundle.getString("key_av_album_image_ratio_toast");
        bundle.getString("shoot_previous_page");
        avAlbumModel.K4 = bundle.getString("extra_plus_icon_type");
        avAlbumModel.L4 = bundle.getString("quick_flash_sticker_id");
        avAlbumModel.M4 = bundle.getString("quick_flash_text_info");
        avAlbumModel.N4 = bundle.getInt("flash_style_type", 0);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("image_pipeline_scene");
        if (parcelableArrayList != null) {
            ((ArrayList) avAlbumModel.f8569m).addAll(parcelableArrayList);
        }
        ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("video_pipeline_scene");
        if (parcelableArrayList2 != null) {
            ((ArrayList) avAlbumModel.n).addAll(parcelableArrayList2);
        }
        if (!avAlbumModel.v && !avAlbumModel.u) {
            avAlbumModel.L = 1;
            avAlbumModel.M = 1;
            avAlbumModel.Q = 1;
        } else {
            avAlbumModel.L = bundle.getInt("key_media_select_min_count", 0);
            avAlbumModel.M = bundle.getInt("key_media_select_max_count", 35);
            if (!bundle.getBoolean("key_ignore_max_count_limit_for_photo", false)) {
                avAlbumModel.Q = bundle.getInt("key_media_select_max_count", 100);
            }
            if (bundle.containsKey("key_media_img_select_max_count")) {
                avAlbumModel.f8566O = bundle.getInt("key_media_img_select_max_count", 100);
            }
            if (bundle.containsKey("key_media_img_select_min_count")) {
                avAlbumModel.N = bundle.getInt("key_media_img_select_min_count", 100);
            }
            if (bundle.containsKey("key_media_img_next_step_min_count")) {
                avAlbumModel.N = RangesKt___RangesKt.coerceAtLeast(bundle.getInt("key_media_img_next_step_min_count", 100), avAlbumModel.N);
            }
            if (bundle.containsKey("key_media_video_select_max_count")) {
                avAlbumModel.W = bundle.getInt("key_media_video_select_max_count", 100);
            }
            if (bundle.containsKey("key_media_video_select_min_count")) {
                avAlbumModel.V = bundle.getInt("key_media_video_select_min_count", 100);
            }
        }
        avAlbumModel.R = bundle.getString("key_media_select_max_toast");
        avAlbumModel.S = bundle.getInt("key_media_select_max_toast_gravity", 17);
        avAlbumModel.T = bundle.getDouble("key_media_select_max_toast_offset_x", 0.0d);
        avAlbumModel.U = bundle.getDouble("key_media_select_max_toast_offset_y", 0.0d);
        boolean z9 = bundle.getBoolean("key_photo_select_show_gif", false);
        avAlbumModel.f8567X = z9;
        if (z9) {
            avAlbumModel.f8568Y = bundle.getInt("key_max_gif_size", 3) * 1048576;
        }
        avAlbumModel.P0 = bundle.getInt("upload_photo_min_height", 0);
        avAlbumModel.L0 = bundle.getInt("upload_photo_min_width", 0);
        avAlbumModel.V0 = bundle.getString("key_mv_src_limited_toast");
        avAlbumModel.p1 = bundle.getString("key_mv_hint_text");
        avAlbumModel.y4 = bundle.getString("key_aigc_legal_hint_content");
        avAlbumModel.u1 = bundle.getFloat("key_mv_hint_text_size_sp", -1.0f);
        avAlbumModel.v2 = bundle.getBoolean("key_selected_media_path_order");
        avAlbumModel.v1 = bundle.getInt("key_album_origin_mode_choice", AlbumOriginModeChoice.CHOICE_DEFAULT.getValue());
        avAlbumModel.H1 = (EffectSdkExtra) bundle.getParcelable("key_effect_sdk_extra");
        avAlbumModel.L1 = bundle.getString("key_mv_algorithm_hint", "");
        avAlbumModel.P1 = bundle.getBoolean("key_disable_image_size_check", false);
        avAlbumModel.T1 = bundle.getString("key_bach_script_detect_json");
        avAlbumModel.p2 = bundle.getStringArrayList("key_selected_media_path");
        avAlbumModel.u2 = bundle.getParcelableArrayList("key_selected_media_model");
        avAlbumModel.x2 = bundle.getBoolean("key_is_selected_really");
        avAlbumModel.g2 = bundle.getInt("key_album_icon_mode", AlbumItemIconMode.MODE_ICON_NUMBER.getValue());
        String string7 = bundle.getString("key_init_tab_name");
        if (string7 == null) {
            string7 = "";
        }
        avAlbumModel.b2 = string7;
        String str2 = ShortVideoConfig.LJJIIZI;
        avAlbumModel.x1 = bundle.getLong("Key_min_duration", 0L);
        avAlbumModel.y1 = bundle.getLong("Key_max_duration", 3600000L);
        avAlbumModel.C1 = bundle.getLong("Key_slot_duration", -1L);
        avAlbumModel.C2 = bundle.getBoolean("enable_bottom_docker", true);
        if (bundle.containsKey("enable_album_bottom_docker")) {
            avAlbumModel.G2 = Boolean.valueOf(bundle.getBoolean("enable_album_bottom_docker", true));
        }
        if (bundle.containsKey("enable_preview_bottom_docker")) {
            avAlbumModel.H2 = Boolean.valueOf(bundle.getBoolean("enable_preview_bottom_docker", true));
        }
        avAlbumModel.P3 = bundle.getString("key_extra_string_info", "");
        avAlbumModel.P2 = bundle.getBoolean("enable_bottom_docker", false);
        avAlbumModel.y2 = bundle.getString("key_item_tag_content");
        avAlbumModel.w4 = bundle.getString("key_item_top_title_content");
        avAlbumModel.x4 = bundle.getString("key_item_top_sub_title_content");
        Serializable serializable = bundle.getSerializable("key_filter_by_time");
        if (serializable instanceof AlbumTimeConstraint) {
            albumTimeConstraint = (AlbumTimeConstraint) serializable;
        } else {
            albumTimeConstraint = null;
        }
        avAlbumModel.z4 = albumTimeConstraint;
        avAlbumModel.z = bundle.getString("Key_mv_id");
        avAlbumModel.A = bundle.getString("Key_mv_loki_id");
        avAlbumModel.I = bundle.getString("image_template_id");
        avAlbumModel.B = bundle.getInt("key_template_source", 0);
        String string8 = bundle.getString("key_template_name", "");
        Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
        avAlbumModel.C = string8;
        String string9 = bundle.getString("group_id", "");
        Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
        avAlbumModel.F = string9;
        String string10 = bundle.getString("author_id", "");
        Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
        avAlbumModel.G = string10;
        int i3 = bundle.getInt("columns_count", 0);
        List<String> list = C0QNH.LIZ;
        String str3 = avAlbumModel.c;
        ShortVideoContext shortVideoContext5 = avAlbumModel.b;
        if (i3 == 0) {
            if ((C0QNH.LIZIZ(i) && ArraysKt___ArraysKt.contains(C0QNH.LIZJ, str3)) || i == 16 || (shortVideoContext5 != null && (((interactStickerStructLJIIIZ = shortVideoContext5.LJIIIZ()) != null && (flashMobInfoStruct = interactStickerStructLJIIIZ.flashMobInfo) != null && flashMobInfoStruct.isJoinMode) || shortVideoContext5.u != null))) {
                i3 = 3;
            } else {
                i3 = 4;
            }
        }
        if (i == 2 || i == 5 || i == 1) {
            i3 = 3;
        }
        avAlbumModel.V2 = i3;
        if (ABManager.getInstance().getBooleanValue(true, "album_scroller_indicator_enable", 31744, false)) {
            z8 = true;
        } else {
            z8 = false;
        }
        avAlbumModel.T2 = z8;
        avAlbumModel.b1 = bundle.getLong("key_album_max_image_file_size", -1L);
        avAlbumModel.g1 = bundle.getString("key_album_max_image_file_size_toast");
        avAlbumModel.o3 = bundle.getFloat("key_preview_max_scale_value", -1.0f);
        avAlbumModel.C3 = bundle.getFloat("key_preview_min_scale_value", -1.0f);
        avAlbumModel.G3 = bundle.getFloat("key_preview_double_click_scale_value", -1.0f);
        avAlbumModel.H3 = bundle.getString("challenge_id");
        avAlbumModel.H = bundle.getBoolean("key_is_switch_cutsame", false);
        avAlbumModel.D = bundle.getInt("mv_type", 0);
        String string11 = bundle.getString("ai_upload_entrance", "general_mode");
        Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
        avAlbumModel.E = string11;
        AlbumSmartVideoBanCondition albumSmartVideoBanConditionLIZ = C673880QOp.LIZ(bundle.getString("key_ban_album_smart_video_condition"));
        Intrinsics.checkNotNullParameter(albumSmartVideoBanConditionLIZ, "<set-?>");
        avAlbumModel.V3 = albumSmartVideoBanConditionLIZ;
        avAlbumModel.b4 = bundle.getString("material_source");
        String string12 = bundle.getString("entrance_name", "");
        Intrinsics.checkNotNullExpressionValue(string12, "getString(...)");
        avAlbumModel.k4 = string12;
        avAlbumModel.C4 = bundle.getString("interest_method", "");
        avAlbumModel.D4 = bundle.getString("enter_way", "");
        avAlbumModel.E4 = bundle.getString("category_name", "");
        ShortVideoContext shortVideoContext6 = avAlbumModel.b;
        if (shortVideoContext6 != null) {
            str = shortVideoContext6.e6;
        } else {
            str = null;
        }
        avAlbumModel.l4 = str;
        String string13 = bundle.getString("mv_source", "");
        Intrinsics.checkNotNullExpressionValue(string13, "getString(...)");
        avAlbumModel.m4 = string13;
        avAlbumModel.n4 = bundle.getInt("mv_location", 0);
        String string14 = bundle.getString("mv_tab", "");
        Intrinsics.checkNotNullExpressionValue(string14, "getString(...)");
        avAlbumModel.o4 = string14;
        String string15 = bundle.getString("sync_type", "");
        Intrinsics.checkNotNullExpressionValue(string15, "getString(...)");
        avAlbumModel.p4 = string15;
        avAlbumModel.q4 = bundle.getLong("sync_duration", 0L);
        avAlbumModel.r4 = bundle.getInt("sync_material_cnt", 0);
        String string16 = bundle.getString("mv_request_id", "");
        Intrinsics.checkNotNullExpressionValue(string16, "getString(...)");
        avAlbumModel.s4 = string16;
        avAlbumModel.f8565J = bundle.getString("poi_id");
        avAlbumModel.K = bundle.getString("poi_backend_type");
        String string17 = bundle.getString("photo_source", "upload_entrance");
        Intrinsics.checkNotNullExpressionValue(string17, "getString(...)");
        avAlbumModel.o = string17;
        String string18 = bundle.getString("upload_method", "album");
        Intrinsics.checkNotNullExpressionValue(string18, "getString(...)");
        avAlbumModel.p = string18;
        ShortVideoContext shortVideoContext7 = avAlbumModel.b;
        if (shortVideoContext7 != null && (editReportModel4 = shortVideoContext7.getEditReportModel()) != null) {
            editReportModel4.setPhotoSource(avAlbumModel.o);
        }
        ShortVideoContext shortVideoContext8 = avAlbumModel.b;
        if (shortVideoContext8 != null && (editReportModel3 = shortVideoContext8.getEditReportModel()) != null) {
            editReportModel3.setUploadMethod(avAlbumModel.p);
        }
        Anchor nonCommerceAnchor = (Anchor) bundle.getParcelable("non_commerce_anchor");
        if (nonCommerceAnchor == null) {
            ShortVideoContext shortVideoContext9 = avAlbumModel.b;
            if (shortVideoContext9 != null && (editReportModel2 = shortVideoContext9.getEditReportModel()) != null) {
                nonCommerceAnchor = editReportModel2.getNonCommerceAnchor();
            } else {
                nonCommerceAnchor = null;
            }
        }
        avAlbumModel.t4 = nonCommerceAnchor;
        avAlbumModel.u4 = bundle.getString("shoot_enter_mv_detail_method");
        avAlbumModel.F4 = bundle.getBoolean("key_choose_cover_distinguish_direction", false);
        avAlbumModel.G4 = bundle.getInt("key_choose_cover_landscape_min_w", 800);
        avAlbumModel.H4 = bundle.getInt("key_choose_cover_landscape_min_h", 448);
        avAlbumModel.I4 = bundle.getInt("key_choose_cover_portrait_min_w", 640);
        avAlbumModel.J4 = bundle.getInt("key_choose_cover_portrait_min_h", 854);
        ShootPlaylistAnchorConfig shootPlaylistAnchorConfig = (ShootPlaylistAnchorConfig) bundle.getParcelable("extra_shoot_playlist_anchor");
        if (shootPlaylistAnchorConfig == null) {
            ShortVideoContext shortVideoContext10 = avAlbumModel.b;
            if (shortVideoContext10 != null && (editReportModel = shortVideoContext10.getEditReportModel()) != null) {
                shootPlaylistAnchorConfig = editReportModel.getShootPlaylistAnchorConfig();
            } else {
                shootPlaylistAnchorConfig = null;
            }
        }
        avAlbumModel.O4 = shootPlaylistAnchorConfig;
        avAlbumModel.Q4 = bundle.getBoolean("key_enable_single_state_click_to_preview");
        avAlbumModel.R4 = (AICreationModel) bundle.getParcelable("extra_ai_creation_model");
        avAlbumModel.W4 = (NoteAlbumModel) bundle.getParcelable("extra_note_album_model");
        avAlbumModel.S4 = bundle.getString("aigc_type", null);
        avAlbumModel.T4 = bundle.getString("prop_id", null);
        avAlbumModel.U4 = bundle.getString("agic_prop_from", null);
        avAlbumModel.X4 = (RecordInspireModel) bundle.getParcelable("extra_record_inspire_model");
        avAlbumModel.V4 = (AICreationLoraMobParams) bundle.getParcelable("ai_creation_lora_mob_params");
        if (bundle.containsKey("key_album_support_live_photo")) {
            avAlbumModel.x = bundle.getBoolean("key_album_support_live_photo");
        } else if (C0QQO.LIZIZ(i)) {
            avAlbumModel.x = AlbumSupportLivePhoto.LIZ();
        }
        if (bundle.containsKey("key_album_add_live_photo_tab")) {
            avAlbumModel.y = bundle.getBoolean("key_album_add_live_photo_tab");
        } else if (C0QQO.LIZIZ(i)) {
            avAlbumModel.y = AlbumSupportLivePhoto.LIZ();
        }
        if (bundle.containsKey("pass_through_mob_params")) {
            avAlbumModel.e5 = bundle.getString("pass_through_mob_params");
        }
        AlbumRecommendModel albumRecommendModel = (AlbumRecommendModel) bundle.getParcelable("key_album_recommend_model");
        avAlbumModel.f5 = albumRecommendModel;
        if (avAlbumModel.S4 != null && albumRecommendModel == null && C422050Ga0.LIZ() && C422040GZz.LIZ() && SettingServiceImpl.LIZ().getAlbumScanPermissionEnable()) {
            avAlbumModel.f5 = new AlbumRecommendModel("人像", null, "人像", 3);
        }
        avAlbumModel.g5 = (AlbumSearchTagModel) bundle.getParcelable("key_album_search_tag_model");
        avAlbumModel.h5 = Boolean.valueOf(bundle.getBoolean("key_show_album_search_bar", true));
        avAlbumModel.k5 = bundle.getInt("next_button_background", -1);
        avAlbumModel.i5 = bundle.getString("key_adv_effect_str");
        avAlbumModel.j5 = bundle.getInt("key_album_top_collapsing_bar_type", -1);
        avAlbumModel.l5 = bundle.getString("key_inspire_category_id");
        return avAlbumModel;
    }
}
