package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media.ImageUploadFailType;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.bduploader.BDImageXInfo;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KlK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C530990KlK {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(int i, String failMsg, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(failMsg, "failMsg");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderNewBuilder.appendParam("success", str);
        eventMapBuilderNewBuilder.appendParam(BgAudioManagerClient.API_CALLBACK_EXCEPTION, failMsg);
        eventMapBuilderNewBuilder.appendParam("preheat_num", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ec_comment_image_upload_preheat_result", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media.ECCommentUploadMobUtil", "com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media.ECCommentUploadMobUtil", "mobImageUploadPreheatResult", "(ZLjava/lang/String;I)V", "0");
    }

    @JvmStatic
    public static final void LIZ(List<String> list, Object obj, ImageUploadFailType failType) {
        Intrinsics.checkNotNullParameter(failType, "failType");
        String string = "";
        if (obj instanceof Exception) {
            if (obj instanceof ApiServerException) {
                StringBuilder sb = new StringBuilder("response: ");
                ApiServerException apiServerException = (ApiServerException) obj;
                sb.append(apiServerException.getResponse());
                sb.append(", errorMsg: ");
                sb.append(apiServerException.getErrorMsg());
                sb.append(", errorCode: ");
                sb.append(apiServerException.getErrorCode());
                sb.append(", url: ");
                sb.append(apiServerException.getUrl());
                sb.append(", prompt: ");
                sb.append(apiServerException.getPrompt());
                string = sb.toString();
            } else {
                String message = ((Throwable) obj).getMessage();
                if (message != null) {
                    string = message;
                }
            }
        } else if (obj instanceof BDImageXInfo) {
            StringBuilder sb2 = new StringBuilder("mErrorCode: ");
            BDImageXInfo bDImageXInfo = (BDImageXInfo) obj;
            sb2.append(bDImageXInfo.mErrorCode);
            sb2.append(", mErrorMsg: ");
            sb2.append(bDImageXInfo.mErrorMsg);
            string = sb2.toString();
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("image_paths", list);
        eventMapBuilderNewBuilder.appendParam(BgAudioManagerClient.API_CALLBACK_EXCEPTION, string);
        eventMapBuilderNewBuilder.appendParam("fail_type", failType.getType());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("write_comment_image_upload_fail_event", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media.ECCommentUploadMobUtil", "com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media.ECCommentUploadMobUtil", "mobImageUploadFail", "(Ljava/util/List;Ljava/lang/Object;Lcom/ss/android/ugc/aweme/commerce/sdk/hostimpl/media/ImageUploadFailType;)V", ProfileManager.VERSION);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0096  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZLLL(java.util.List<java.lang.String> r7, java.lang.String r8, com.ss.bduploader.BDVideoInfo r9, java.lang.Exception r10, com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media.VideoUploadFailType r11) {
        /*
            java.lang.String r0 = "uploaderParams"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "failType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r5 = "write_comment_video_upload_fail_event"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r0 = "video_paths"
            r2.appendParam(r0, r7)
            java.lang.String r0 = "uploader_params"
            r2.appendParam(r0, r8)
            java.lang.String r3 = ""
            if (r9 == 0) goto L96
            java.lang.StringBuilder r4 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[mVideoId: "
            r4.append(r0)
            java.lang.String r0 = r9.mVideoId
            r4.append(r0)
            java.lang.String r0 = ", mCoverUri: "
            r4.append(r0)
            java.lang.String r0 = r9.mCoverUri
            r4.append(r0)
            java.lang.String r0 = "], mTosKey: "
            r4.append(r0)
            java.lang.String r0 = r9.mTosKey
            r4.append(r0)
            java.lang.String r0 = ", mLog: "
            r4.append(r0)
            org.json.JSONObject r0 = r9.mLog
            r4.append(r0)
            java.lang.String r0 = ", mProgress: "
            r4.append(r0)
            long r0 = r9.mProgress
            r4.append(r0)
            java.lang.String r0 = ", mErrorCode: "
            r4.append(r0)
            long r0 = r9.mErrorCode
            r4.append(r0)
            java.lang.String r0 = "], mErrorMsg: "
            r4.append(r0)
            java.lang.String r0 = r9.mErrorMsg
            r4.append(r0)
            java.lang.String r0 = ", mVideoMediaInfo: "
            r4.append(r0)
            java.lang.String r0 = r9.mVideoMediaInfo
            r4.append(r0)
            java.lang.String r0 = ", mEncryptionMeta: "
            r4.append(r0)
            java.lang.String r0 = r9.mEncryptionMeta
            r4.append(r0)
            java.lang.String r0 = ",mCallbackArgs: "
            r4.append(r0)
            java.lang.String r0 = r9.mCallbackArgs
            r4.append(r0)
            java.lang.String r0 = ", mFileIndex: "
            r4.append(r0)
            long r0 = r9.mFileIndex
            r4.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r4)
            if (r1 != 0) goto L97
        L96:
            r1 = r3
        L97:
            java.lang.String r0 = "result_info"
            r2.appendParam(r0, r1)
            if (r10 == 0) goto La5
            java.lang.String r0 = r10.getMessage()
            if (r0 == 0) goto La5
            r3 = r0
        La5:
            java.lang.String r0 = "exception"
            r2.appendParam(r0, r3)
            java.lang.String r1 = "fail_type"
            java.lang.String r0 = r11.getType()
            r2.appendParam(r1, r0)
            java.util.Map r6 = r2.builder()
            java.lang.String r7 = "com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media.ECCommentUploadMobUtil"
            java.lang.String r8 = "com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media.ECCommentUploadMobUtil"
            java.lang.String r9 = "mobVideoUploadFail"
            java.lang.String r10 = "(Ljava/util/List;Ljava/lang/String;Lcom/ss/bduploader/BDVideoInfo;Ljava/lang/Exception;Lcom/ss/android/ugc/aweme/commerce/sdk/hostimpl/media/VideoUploadFailType;)V"
            java.lang.String r11 = "1"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r5, r6, r7, r8, r9, r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C530990KlK.LIZLLL(java.util.List, java.lang.String, com.ss.bduploader.BDVideoInfo, java.lang.Exception, com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media.VideoUploadFailType):void");
    }

    @JvmStatic
    public static final void LIZJ(boolean z, String str, int i, boolean z2, int i2, long j, String bizScene, C530930KlE c530930KlE) {
        String str2;
        long j2;
        int i3;
        String str3;
        long j3;
        Intrinsics.checkNotNullParameter(bizScene, "bizScene");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String str4 = ProfileManager.VERSION;
        if (!z) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        eventMapBuilderNewBuilder.appendParam("success", str2);
        eventMapBuilderNewBuilder.appendParam("format", str);
        long j4 = -1;
        if (c530930KlE != null) {
            j2 = c530930KlE.LIZJ;
        } else {
            j2 = -1;
        }
        eventMapBuilderNewBuilder.appendParam("file_size", j2);
        if (c530930KlE != null) {
            j4 = c530930KlE.LIZLLL;
        }
        eventMapBuilderNewBuilder.appendParam("raw_file_size", j4);
        eventMapBuilderNewBuilder.appendParam("picture_num", i);
        if (!z2) {
            str4 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("use_preheat", str4);
        eventMapBuilderNewBuilder.appendParam("preheat_num", i2);
        eventMapBuilderNewBuilder.appendParam("duration", j);
        int i4 = 1;
        if (c530930KlE != null && c530930KlE.LJ) {
            i3 = 1;
        } else {
            i3 = 0;
        }
        eventMapBuilderNewBuilder.appendParam("need_compress", i3);
        if (c530930KlE == null || !c530930KlE.LJI) {
            i4 = 0;
        }
        eventMapBuilderNewBuilder.appendParam("compress_success", i4);
        if (c530930KlE == null || (str3 = c530930KlE.LJFF) == null) {
            str3 = "";
        }
        eventMapBuilderNewBuilder.appendParam("compress_fail_msg", str3);
        if (c530930KlE != null) {
            j3 = c530930KlE.LJII;
        } else {
            j3 = 0;
        }
        eventMapBuilderNewBuilder.appendParam("compress_duration", j3);
        eventMapBuilderNewBuilder.appendParam("biz_scene", bizScene);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ec_comment_image_upload_result", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media.ECCommentUploadMobUtil", "com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media.ECCommentUploadMobUtil", "mobImageUploadResult", "(ZLjava/lang/String;IZIJLjava/lang/String;Lcom/ss/android/ugc/aweme/commerce/sdk/hostimpl/media/CopyImageInfo;)V", ProfileManager.VERSION);
    }
}
