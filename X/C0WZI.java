package X;

import com.bytedance.bpea.cert.token.TokenCert;
import java.util.HashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0WZI, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WZI {
    public static final HashMap<Integer, String> LIZ = MapsKt__MapsKt.hashMapOf(TuplesKt.to(1, "bpea-permission_tools_enter_record_page"), TuplesKt.to(2, "bpea-permission_tools_album_page"), TuplesKt.to(3, "bpea-permission_tools_external_service"), TuplesKt.to(4, "bpea-permission_tools_ecommerce_im"), TuplesKt.to(5, "bpea-permission_tools_ecommerce_ar"), TuplesKt.to(6, "bpea-permission_tools_ecommerce"), TuplesKt.to(7, "bpea-permission_tools_xmoji_face"), TuplesKt.to(8, "bpea-permission_tools_super_entrance"), TuplesKt.to(9, "bpea-permission_tools_save_media"), TuplesKt.to(10, "bpea-permission_tools_dynamic_record"), TuplesKt.to(11, "bpea-permission_tools_cutsame_template"), TuplesKt.to(12, "bpea-permission_tools_xigua_publish"), TuplesKt.to(13, "bpea-permission_tools_im_story"), TuplesKt.to(18, "bpea-permission_tools_draft"), TuplesKt.to(19, "bpea-permission_tools_cloud_album"), TuplesKt.to(22, "bpea-permission_tools_qr_save"), TuplesKt.to(24, "bpea-permission_tools_social_story"), TuplesKt.to(25, "bpea-permission_tools_schema"), TuplesKt.to(23, "bpea-permission_tools_upload_media_sticker"), TuplesKt.to(30, "bpea-permission_tools_mode_switch"), TuplesKt.to(33, "bpea-permission_tools_ktv_record"), TuplesKt.to(34, "bpea-permission_tools_poi_comment_record"), TuplesKt.to(38, "bpea-permission_tools_share_memory"), TuplesKt.to(39, "bpea-permission_tools_enter_scan"), TuplesKt.to(36, "bpea-familiar_moment_camera_permission"), TuplesKt.to(40, "bpea-familiar_moment_save_storage_permission"), TuplesKt.to(45, "bpea-permission_tools_record_advanced_setting"), TuplesKt.to(51, "bpea-familiar_read_storage_permission"), TuplesKt.to(53, "bpea-permission_tools_moment_camera_storage"), TuplesKt.to(54, "bpea-permission_tools_moment_camera_settings_write_storage"), TuplesKt.to(56, "bpea-permission_tools_music_panel_audio_check"), TuplesKt.to(57, "bpea-permission_tools_text_reading_voice_clone"));

    public static TokenCert LIZ(String str) {
        if (str != null) {
            return TokenCert.Companion.with(str);
        }
        return null;
    }
}
