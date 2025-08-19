package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.ugc.aha.util.Json;
import com.google.gson.JsonObject;

@ABKey("permission_keeper_location")
/* renamed from: X.0Vxy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C819110Vxy {
    public static final JsonObject LIZ;

    static {
        Json.INSTANCE.fromJson("{\n      \"enable\": true,\n      \"scene_enable\": false,\n      \"fuse_unauthorized_access\": false,\n      \"new_permission_hint_enable\": false,\n      \"always_show_permission_hint\": true,\n      \"need_request_permission_after_page_setting\": false,\n      \"hints\": {\n        \"android.permission.WRITE_EXTERNAL_STORAGE\": \"用于在添加、制作、上传、发布、分享、下载、搜索、识别图片和视频等场景中读取和写入相册和文件内容\",\n        \"android.permission.READ_EXTERNAL_STORAGE\": \"用于在添加、制作、上传、发布、分享、下载、搜索、识别图片和视频等场景中读取和写入相册和文件内容\",\n        \"android.permission.READ_MEDIA_AUDIO\": \"用于在添加、制作、上传、发布、分享等场景中读取音频内容\",\n        \"android.permission.READ_MEDIA_IMAGES\": \"用于在添加、制作、上传、发布、分享、搜索、识别图片等场景中读取相册或视频内容\",\n        \"android.permission.READ_MEDIA_VIDEO\": \"用于在添加、制作、上传、发布、分享、搜索、识别图片等场景中读取相册或视频内容\",\n        \"android.permission.CAMERA\": \"用于拍照、录制视频、视频通话、直播、扫一扫及实名认证中的校验等场景\",\n        \"android.permission.RECORD_AUDIO\": \"用于拍摄、直播、视频或语音通话、语音输入等录音或通讯场景\",\n        \"android.permission.READ_PHONE_STATE\": \"用于识别设备，进行信息推送和安全保障等功能。\",\n        \"android.permission.ACCESS_MEDIA_LOCATION\": \"用于作品发布页面的地理位置锚点推荐及往日回忆等功能。\",\n        \"android.permission.ACCESS_FINE_LOCATION\": \"用于向你推荐附近你可能感兴趣的相关信息，包括但不限于内容、服务或用户等，以提升浏览体验，或帮助你在发布的信息或互动中展示位置，不授权该权限不影响app正常使用。\",\n        \"android.permission.ACCESS_COARSE_LOCATION\": \"用于向你推荐附近你可能感兴趣的相关信息，包括但不限于内容、服务或用户等，以提升浏览体验，或帮助你在发布的信息或互动中展示位置，不授权该权限不影响app正常使用。\"\n      },\n      \"scenes\": [\n      ],\n      \"skip_setting_permission_pages\": [\n      ]\n    }", JsonObject.class);
        LIZ = (JsonObject) ABManager.getInstance().getValueSafely(true, "permission_keeper_location", 31744, JsonObject.class, null);
    }
}
