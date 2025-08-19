package X;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.music.model.ShootPlaylistAnchorConfig;
import com.ss.android.ugc.aweme.shortvideo.PublishNoLandingStack;
import com.ss.android.ugc.aweme.shortvideo.edit.EditFrameStageModel;
import com.ss.android.ugc.aweme.shortvideo.edit.MemoriesMobModel;
import com.ss.android.ugc.aweme.shortvideo.edit.ShootStageModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.prop.RecordFrameStageModel;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.commerce.NearbyModel;
import com.ss.ugc.aweme.creative.FlashMobExtraData;
import com.ss.ugc.aweme.creative.SearchParams;
import com.ss.ugc.aweme.poi.POIModel;
import com.ss.ugc.aweme.social.SocialData;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RaZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C702680RaZ {
    public static final CommerceModel LIZLLL(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        return (CommerceModel) intent.getSerializableExtra("EXTRA_PUBLISH_COMMERCE_MODEL");
    }

    public static final NearbyModel LJFF(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        return (NearbyModel) intent.getParcelableExtra("EXTRA_PUBLISH_NEARBY_MODEL");
    }

    public static final POIModel LJI(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        return (POIModel) intent.getParcelableExtra("poi_struct_in_tools_line");
    }

    public static final EditReportModel LJ(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        EditReportModel editReportModel = (EditReportModel) intent.getSerializableExtra("EXTRA_EDIT_REPORT_MODEL");
        if (editReportModel == null) {
            return new EditReportModel();
        }
        return editReportModel;
    }

    public static final EditReportModel LIZIZ(Intent intent) {
        EditReportModel editReportModel;
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (intent.getSerializableExtra("EXTRA_EDIT_REPORT_MODEL") != null) {
            Serializable serializableExtra = intent.getSerializableExtra("EXTRA_EDIT_REPORT_MODEL");
            Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel");
            editReportModel = (EditReportModel) serializableExtra;
        } else {
            editReportModel = new EditReportModel();
        }
        LIZ(intent, editReportModel);
        return editReportModel;
    }

    public static final EditReportModel LIZJ(Bundle bundle) {
        EditReportModel editReportModel;
        PublishNoLandingStack publishNoLandingStack;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (bundle.getSerializable("EXTRA_EDIT_REPORT_MODEL") != null) {
            Serializable serializable = bundle.getSerializable("EXTRA_EDIT_REPORT_MODEL");
            Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel");
            editReportModel = (EditReportModel) serializable;
        } else {
            editReportModel = new EditReportModel();
        }
        if (bundle.getInt("draft_id") != 0) {
            editReportModel.setDraftId(bundle.getInt("draft_id", 0));
        }
        if (!TextUtils.isEmpty(bundle.getString("shoot_way"))) {
            editReportModel.setShootWay(bundle.getString("shoot_way"));
        }
        String str = "";
        if (!TextUtils.isEmpty(bundle.getString("enter_method"))) {
            String string = bundle.getString("enter_method");
            if (string == null) {
                string = "";
            }
            editReportModel.setEnterMethod(string);
        }
        if (!TextUtils.isEmpty(bundle.getString("enter_from"))) {
            String string2 = bundle.getString("enter_from");
            if (string2 == null) {
                string2 = "";
            }
            editReportModel.setEnterFrom(string2);
        }
        if (!TextUtils.isEmpty(bundle.getString("shoot_enter_from"))) {
            editReportModel.setShootEnterFrom(bundle.getString("shoot_enter_from"));
        }
        if (!TextUtils.isEmpty(bundle.getString("shoot_enter_method"))) {
            editReportModel.setShootEnterMethod(bundle.getString("shoot_enter_method"));
        }
        if (!TextUtils.isEmpty(bundle.getString("new_selected_method"))) {
            editReportModel.setSelectedMethod(bundle.getString("new_selected_method"));
        }
        if (!TextUtils.isEmpty(bundle.getString("content_type"))) {
            editReportModel.setContentType(bundle.getString("content_type"));
        }
        if (!TextUtils.isEmpty(bundle.getString("content_source"))) {
            editReportModel.setContentSource(bundle.getString("content_source"));
        }
        if (!TextUtils.isEmpty(bundle.getString("enter_method_album"))) {
            String string3 = bundle.getString("enter_method_album");
            if (string3 != null) {
                str = string3;
            }
            editReportModel.setEnterMethodAlbum(str);
        }
        if (!TextUtils.isEmpty(bundle.getString("original_from_music_id"))) {
            editReportModel.setOriginalFromMusicId(bundle.getString("original_from_music_id"));
        }
        if (!TextUtils.isEmpty(bundle.getString("original_from_mv_id"))) {
            editReportModel.setOriginalFromMvId(bundle.getString("original_from_mv_id"));
        }
        if (bundle.containsKey("non_commerce_anchor")) {
            editReportModel.setNonCommerceAnchor((Anchor) bundle.getParcelable("non_commerce_anchor"));
        }
        if (bundle.containsKey("extra_effect_sub_title_name")) {
            editReportModel.setEffectSubTabName(bundle.getString("extra_effect_sub_title_name"));
        }
        if (bundle.containsKey("extra_publish_no_landing")) {
            editReportModel.setPublishNoLanding(bundle.getBoolean("extra_publish_no_landing", false));
            if (editReportModel.getPublishNoLanding()) {
                if (bundle.containsKey("extra_publish_no_landing_stack")) {
                    Serializable serializable2 = bundle.getSerializable("extra_publish_no_landing_stack");
                    if (serializable2 instanceof PublishNoLandingStack) {
                        publishNoLandingStack = (PublishNoLandingStack) serializable2;
                    } else {
                        publishNoLandingStack = null;
                    }
                    editReportModel.setPublishNoLandingStack(publishNoLandingStack);
                }
                if (editReportModel.getPublishNoLandingStack() == null) {
                    editReportModel.setPublishNoLandingStack(PublishNoLandingStack.Companion.getPublishNoLandingStack(bundle.getString("extra_publish_no_landing_schema")));
                }
            }
        }
        if (bundle.containsKey("extra_shoot_playlist_anchor")) {
            editReportModel.setShootPlaylistAnchorConfig((ShootPlaylistAnchorConfig) bundle.getParcelable("extra_shoot_playlist_anchor"));
        }
        return editReportModel;
    }

    public static final void LJII(Intent intent, CommerceModel commerceModel) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (commerceModel != null) {
            intent.putExtra("EXTRA_PUBLISH_COMMERCE_MODEL", (Serializable) commerceModel);
        }
    }

    public static final void LJIIIIZZ(Intent intent, EditReportModel editReportModel) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (editReportModel != null) {
            intent.putExtra("EXTRA_EDIT_REPORT_MODEL", editReportModel);
        }
    }

    public static final void LJIIIZ(Intent intent, NearbyModel nearbyModel) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (nearbyModel != null) {
            intent.putExtra("EXTRA_PUBLISH_NEARBY_MODEL", (Parcelable) nearbyModel);
        }
    }

    public static final void LJIIJ(Intent intent, SocialData socialData) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (socialData != null) {
            intent.putExtra("extra_social_data", (Parcelable) socialData);
        }
    }

    public static final void LIZ(Intent intent, EditReportModel reportModel) {
        SearchParams searchParams;
        FlashMobExtraData flashMobExtraData;
        InteractStickerStruct interactStickerStruct;
        ShootStageModel shootStageModel;
        String str;
        PublishNoLandingStack publishNoLandingStack;
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(reportModel, "reportModel");
        if (intent.hasExtra("draft_id")) {
            reportModel.setDraftId(intent.getIntExtra("draft_id", 0));
        }
        if (intent.hasExtra("shoot_way") && !TextUtils.isEmpty(intent.getStringExtra("shoot_way"))) {
            reportModel.setShootWay(intent.getStringExtra("shoot_way"));
        }
        String str2 = "";
        if (intent.hasExtra("entrance") && !TextUtils.isEmpty(intent.getStringExtra("entrance"))) {
            String stringExtra = intent.getStringExtra("entrance");
            if (stringExtra == null) {
                stringExtra = "";
            }
            reportModel.setShootEntrance(stringExtra);
        }
        if (intent.hasExtra("enter_method") && !TextUtils.isEmpty(intent.getStringExtra("enter_method"))) {
            String stringExtra2 = intent.getStringExtra("enter_method");
            if (stringExtra2 == null) {
                stringExtra2 = "";
            }
            reportModel.setEnterMethod(stringExtra2);
        }
        if (intent.hasExtra("enter_from") && !TextUtils.isEmpty(intent.getStringExtra("enter_from"))) {
            String stringExtra3 = intent.getStringExtra("enter_from");
            if (stringExtra3 == null) {
                stringExtra3 = "";
            }
            reportModel.setEnterFrom(stringExtra3);
        }
        if (intent.hasExtra("shoot_enter_from")) {
            reportModel.setShootEnterFrom(intent.getStringExtra("shoot_enter_from"));
        }
        if (intent.hasExtra("shoot_enter_method")) {
            reportModel.setShootEnterMethod(intent.getStringExtra("shoot_enter_method"));
        }
        if (intent.hasExtra("new_selected_method")) {
            reportModel.setSelectedMethod(intent.getStringExtra("new_selected_method"));
        }
        if (intent.hasExtra("content_type") && !TextUtils.isEmpty(intent.getStringExtra("content_type"))) {
            reportModel.setContentType(intent.getStringExtra("content_type"));
        }
        if (intent.hasExtra("content_source") && !TextUtils.isEmpty(intent.getStringExtra("content_source"))) {
            reportModel.setContentSource(intent.getStringExtra("content_source"));
        }
        if (intent.hasExtra("enter_method_album") && !TextUtils.isEmpty(intent.getStringExtra("enter_method_album"))) {
            String stringExtra4 = intent.getStringExtra("enter_method_album");
            if (stringExtra4 == null) {
                stringExtra4 = "";
            }
            reportModel.setEnterMethodAlbum(stringExtra4);
        }
        if (intent.hasExtra("original_from_music_id")) {
            reportModel.setOriginalFromMusicId(intent.getStringExtra("original_from_music_id"));
        }
        if (intent.hasExtra("original_from_mv_id")) {
            reportModel.setOriginalFromMvId(intent.getStringExtra("original_from_mv_id"));
        }
        if (intent.hasExtra("ecom_share_track_params")) {
            reportModel.setEcParams(intent.getStringExtra("ecom_share_track_params"));
        }
        if (intent.hasExtra("music_publish_from")) {
            String stringExtra5 = intent.getStringExtra("music_publish_from");
            if (stringExtra5 != null) {
                str2 = stringExtra5;
            }
            reportModel.setMusicPublishFrom(str2);
        }
        String contentType = reportModel.getContentType();
        if (contentType == null || contentType.length() == 0) {
            reportModel.setContentType(UGCMonitor.TYPE_VIDEO);
        }
        String contentSource = reportModel.getContentSource();
        if (contentSource == null || contentSource.length() == 0) {
            reportModel.setContentSource("shoot");
        }
        InteractStickerStruct interactStickerStruct2 = null;
        if (intent.hasExtra("extra_publish_no_landing")) {
            reportModel.setPublishNoLanding(intent.getBooleanExtra("extra_publish_no_landing", false));
            if (reportModel.getPublishNoLanding()) {
                if (intent.hasExtra("extra_publish_no_landing_stack")) {
                    Serializable serializableExtra = intent.getSerializableExtra("extra_publish_no_landing_stack");
                    if (serializableExtra instanceof PublishNoLandingStack) {
                        publishNoLandingStack = (PublishNoLandingStack) serializableExtra;
                    } else {
                        publishNoLandingStack = null;
                    }
                    reportModel.setPublishNoLandingStack(publishNoLandingStack);
                }
                if (reportModel.getPublishNoLandingStack() == null) {
                    reportModel.setPublishNoLandingStack(PublishNoLandingStack.Companion.getPublishNoLandingStack(intent.getStringExtra("extra_publish_no_landing_schema")));
                }
            }
        }
        if (intent.hasExtra("non_commerce_anchor")) {
            reportModel.setNonCommerceAnchor((Anchor) intent.getParcelableExtra("non_commerce_anchor"));
        }
        if (intent.hasExtra("extra_effect_sub_title_name")) {
            reportModel.setEffectSubTabName(intent.getStringExtra("extra_effect_sub_title_name"));
        }
        if (intent.hasExtra("activity_extra_json")) {
            reportModel.setActivityExtraJson(intent.getStringExtra("activity_extra_json"));
        } else {
            String activityExtraJson = reportModel.getActivityExtraJson();
            if (activityExtraJson != null && activityExtraJson.length() != 0) {
                intent.putExtra("activity_extra_json", reportModel.getActivityExtraJson());
            }
        }
        if (intent.hasExtra("activity_mob_json")) {
            reportModel.setActivityMobJson(intent.getStringExtra("activity_mob_json"));
        }
        if (intent.hasExtra("activity_feed_json")) {
            reportModel.setActivityFeedJson(intent.getStringExtra("activity_feed_json"));
        }
        if (intent.hasExtra("react_id")) {
            reportModel.setReactId(intent.getStringExtra("react_id"));
        }
        if (intent.hasExtra("memories_mob_model")) {
            reportModel.setMemoriesMobModel((MemoriesMobModel) intent.getParcelableExtra("memories_mob_model"));
            MemoriesMobModel memoriesMobModel = reportModel.getMemoriesMobModel();
            if (memoriesMobModel != null) {
                str = (String) ((HashMap) C0T5P.LIZ(memoriesMobModel)).get("today_in_past");
            } else {
                str = null;
            }
            reportModel.setTodayInPast(str);
        }
        if (intent.hasExtra("search_params")) {
            try {
                searchParams = (SearchParams) GsonUtil.fromJson(intent.getStringExtra("search_params"), SearchParams.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.thi14", "fil1edrmod", "java/lang/Exception", ProfileManager.VERSION);
                searchParams = null;
            }
            reportModel.setSearchParams(searchParams);
        }
        if (intent.hasExtra("shoot_enter_from")) {
            reportModel.setShootEnterFrom(intent.getStringExtra("shoot_enter_from"));
        }
        if (intent.hasExtra("extra_start_record_time")) {
            RecordFrameStageModel recordFrameStageModel = new RecordFrameStageModel();
            recordFrameStageModel.setRecordStartTime(intent.getLongExtra("extra_start_record_time", -1L), intent.getLongExtra("extra_record_start_activity_time", -1L));
            reportModel.setRecordFrameStageModel(recordFrameStageModel);
        }
        if (intent.hasExtra("extra_start_enter_edit_page")) {
            EditFrameStageModel editFrameStageModel = new EditFrameStageModel();
            editFrameStageModel.setEditStartTime(intent.getLongExtra("extra_start_enter_edit_page", -1L), intent.getLongExtra("extra_edit_start_activity_time", -1L));
            reportModel.setEditFrameStageModel(editFrameStageModel);
        }
        if (intent.hasExtra("extra_shoot_playlist_anchor")) {
            reportModel.setShootPlaylistAnchorConfig((ShootPlaylistAnchorConfig) intent.getParcelableExtra("extra_shoot_playlist_anchor"));
        }
        if (intent.hasExtra("extra_shoot_stage_model")) {
            Serializable serializableExtra2 = intent.getSerializableExtra("extra_shoot_stage_model");
            if (serializableExtra2 instanceof ShootStageModel) {
                shootStageModel = (ShootStageModel) serializableExtra2;
            } else {
                shootStageModel = null;
            }
            reportModel.setShootStageModel(shootStageModel);
        }
        if (intent.hasExtra("image_comment_id")) {
            reportModel.setImageCommentId(intent.getStringExtra("image_comment_id"));
        }
        if (intent.hasExtra("comment_item_id")) {
            reportModel.setCommentItemId(intent.getStringExtra("comment_item_id"));
        }
        if (intent.hasExtra("comment_item_user_id")) {
            reportModel.setCommentItemUserId(intent.getStringExtra("comment_item_user_id"));
        }
        if (intent.hasExtra("image_comment_version")) {
            reportModel.setImageCommentVersion(intent.getStringExtra("image_comment_version"));
        }
        if (intent.hasExtra("comment_type")) {
            reportModel.setCommentType(intent.getStringExtra("comment_type"));
        }
        if (intent.hasExtra("comment_highlight_text")) {
            reportModel.setCommentHighlightText(intent.getStringExtra("comment_highlight_text"));
        }
        if (intent.hasExtra("extra_force_aweme_type")) {
            reportModel.setForceAwemeType(Integer.valueOf(intent.getIntExtra("extra_force_aweme_type", 0)));
        }
        if (intent.hasExtra("flash_mob_model")) {
            Serializable serializableExtra3 = intent.getSerializableExtra("flash_mob_model");
            if (serializableExtra3 instanceof InteractStickerStruct) {
                interactStickerStruct = (InteractStickerStruct) serializableExtra3;
            } else {
                interactStickerStruct = null;
            }
            reportModel.setFlashMobStruct(interactStickerStruct);
        }
        if (intent.hasExtra("flash_mob_extra_data")) {
            Serializable serializableExtra4 = intent.getSerializableExtra("flash_mob_extra_data");
            if (serializableExtra4 instanceof FlashMobExtraData) {
                flashMobExtraData = (FlashMobExtraData) serializableExtra4;
            } else {
                flashMobExtraData = null;
            }
            reportModel.setFlashMobExtraData(flashMobExtraData);
        }
        if (intent.hasExtra("material_source")) {
            reportModel.setMaterialSource(String.valueOf(intent.getStringExtra("material_source")));
        }
        if (intent.hasExtra("hashtag_model")) {
            Serializable serializableExtra5 = intent.getSerializableExtra("hashtag_model");
            if (serializableExtra5 instanceof InteractStickerStruct) {
                interactStickerStruct2 = (InteractStickerStruct) serializableExtra5;
            }
            reportModel.setHashtagStruct(interactStickerStruct2);
        }
        String stringExtra6 = intent.getStringExtra("material_info");
        if (stringExtra6 != null) {
            reportModel.setMaterialInfo(stringExtra6);
        }
        String stringExtra7 = intent.getStringExtra("follow_item_id");
        if (stringExtra7 != null) {
            reportModel.setFollowItemId(stringExtra7);
        }
    }
}
