package X;

import android.content.Intent;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.model.MediaChooseResult;
import com.ss.android.ugc.aweme.im.camera.ImEditOutData;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.media.mango.EffectListStore;
import com.ss.android.ugc.aweme.im.sdk.chat.media.mango.EffectPanelData;
import com.ss.android.ugc.aweme.im.sdk.chat.media.photo.LivePhotoParam;
import com.ss.android.ugc.aweme.im.sdk.chat.media.video.VideoParam;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.MsgRefInfoWrapper;
import com.ss.android.ugc.aweme.im.sdk.media.choose.model.ImConversationParam;
import com.ss.android.ugc.aweme.im.service.experiment.ImTakeSameStyleAddBtnSetting;
import com.ss.android.ugc.aweme.im.service.model.ChangeMediaParam;
import com.ss.android.ugc.aweme.im.service.model.ImageUploadLogParams;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.im.service.model.PhotoParam;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0vF6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1738890vF6 {
    public static final C1738890vF6 LIZ = new C1738890vF6();

    public static String LIZ(String str) {
        if (str == null) {
            return null;
        }
        if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) Constants.ACCEPT_TIME_SEPARATOR_SP, false, 2, (Object) null)) {
            return str;
        }
        return (String) StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null).get(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00a6  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.ss.android.ugc.aweme.im.service.model.ChangeMediaParam LIZIZ(com.ss.android.ugc.aweme.im.camera.ImEditOutData r22) {
        /*
            Method dump skipped, instructions count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1738890vF6.LIZIZ(com.ss.android.ugc.aweme.im.camera.ImEditOutData):com.ss.android.ugc.aweme.im.service.model.ChangeMediaParam");
    }

    @JvmStatic
    public static final ChangeMediaParam LIZJ(Intent intent) {
        if (intent != null) {
            ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("im_edit_texts");
            int intExtra = intent.getIntExtra("im_is_from_gallery", 0);
            int intExtra2 = intent.getIntExtra("im_height", 0);
            int intExtra3 = intent.getIntExtra("im_width", 0);
            String stringExtra = intent.getStringExtra("im_local_path");
            String stringExtra2 = intent.getStringExtra("im_type");
            boolean booleanExtra = intent.getBooleanExtra("im_is_only_see_one", false);
            boolean booleanExtra2 = intent.getBooleanExtra("im_exchange", false);
            String stringExtra3 = intent.getStringExtra("extra_sticker_id");
            String stringExtra4 = intent.getStringExtra("shoot_way");
            String stringExtra5 = intent.getStringExtra("content_source");
            String stringExtra6 = intent.getStringExtra("extra_effect_ugc_id");
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            platformAbility.getCamera().LJI();
            String stringExtra7 = intent.getStringExtra("is_social_camera");
            String stringExtra8 = intent.getStringExtra("content_type");
            boolean booleanExtra3 = intent.getBooleanExtra("is_aigc_to_im_share", false);
            LIZ.getClass();
            String strLIZ = LIZ(stringExtra3);
            if (TextUtils.equals(stringExtra2, "im_photo")) {
                PhotoParam photoParam = new PhotoParam();
                photoParam.setFromGallery(intExtra);
                photoParam.setCheckTexts(stringArrayListExtra);
                photoParam.setPath(stringExtra);
                photoParam.setHeight(intExtra2);
                photoParam.setWidth(intExtra3);
                photoParam.setOnceView(booleanExtra);
                photoParam.isAigc = booleanExtra3;
                if (!booleanExtra && ImTakeSameStyleAddBtnSetting.LIZ()) {
                    photoParam.setStickerId(strLIZ);
                    photoParam.setEffectUGCId(stringExtra6);
                }
                photoParam.setShootWay(stringExtra4);
                photoParam.setContentSource(stringExtra5);
                photoParam.isChangeView = booleanExtra2;
                photoParam.setSocialCamera(stringExtra7);
                photoParam.setContentType(stringExtra8);
                return photoParam;
            }
            if (TextUtils.equals(stringExtra2, "im_video")) {
                String stringExtra9 = intent.getStringExtra("im_src_frame_path");
                String stringExtra10 = intent.getStringExtra("im_video_cover");
                String stringExtra11 = intent.getStringExtra("im_src_video_md5");
                long longExtra = intent.getLongExtra(platformAbility.getAvTools().LJJIZ(), 0L);
                boolean booleanExtra4 = intent.getBooleanExtra("im_live_photo_open", false);
                VideoParam videoParam = new VideoParam();
                videoParam.setThumbnailPath(stringExtra10);
                videoParam.setFromGallery(intExtra);
                videoParam.setSrcVideoMD5(stringExtra11);
                videoParam.setCheckTexts(stringArrayListExtra);
                videoParam.setAigc(booleanExtra3);
                videoParam.setCheckPic(stringExtra9);
                videoParam.setVideoPath(stringExtra);
                videoParam.setHeight(intExtra2);
                videoParam.setWidth(intExtra3);
                videoParam.setDuration(longExtra);
                videoParam.setOnceView(booleanExtra);
                videoParam.setShootWay(stringExtra4);
                videoParam.setContentSource(stringExtra5);
                if (!booleanExtra && ImTakeSameStyleAddBtnSetting.LIZ()) {
                    videoParam.setStickerId(strLIZ);
                    videoParam.setEffectUGCId(stringExtra6);
                }
                videoParam.isChangeView = booleanExtra2;
                videoParam.setSocialCamera(stringExtra7);
                videoParam.setContentType(stringExtra8);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("livephoto/share, isLivePhoto = ");
                sb.append(booleanExtra4);
                sb.append(", mediaPath=");
                sb.append(stringExtra);
                IMLog.i(StringBuilderCache.release(sb));
                if (booleanExtra4) {
                    LivePhotoParam livePhotoParam = new LivePhotoParam();
                    String stringExtra12 = intent.getStringExtra("extra_im_live_photo_image_path");
                    int intExtra4 = intent.getIntExtra("extra_im_live_photo_image_width", 0);
                    int intExtra5 = intent.getIntExtra("extra_im_live_photo_image_height", 0);
                    livePhotoParam.setPath(stringExtra12);
                    livePhotoParam.setWidth(intExtra4);
                    livePhotoParam.setHeight(intExtra5);
                    livePhotoParam.setVideoParam(videoParam);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("livePhoto/share, get Param width = ");
                    sb2.append(livePhotoParam.getWidth());
                    sb2.append(", height = ");
                    sb2.append(livePhotoParam.getHeight());
                    sb2.append(", video width = ");
                    sb2.append(videoParam.getWidth());
                    sb2.append(", height = ");
                    sb2.append(videoParam.getHeight());
                    sb2.append(" path = ");
                    sb2.append(livePhotoParam.getPath());
                    sb2.append(", videoPath = ");
                    sb2.append(videoParam.getVideoPath());
                    sb2.append('}');
                    IMLog.i(StringBuilderCache.release(sb2));
                    return livePhotoParam;
                }
                return videoParam;
            }
            return null;
        }
        return null;
    }

    public static void LJI(MediaChooseResult mediaChooseResult, FragmentActivity activity, String enterMethod, String uploadMethod) {
        ImConversationParam imConversationParam;
        String conversationId;
        Map mutableMap;
        String str;
        ImageUploadLogParams imageUploadLogParams;
        String str2;
        String str3;
        String aiExt;
        Object obj;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(uploadMethod, "uploadMethod");
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        IMLog2.LJIIJ(iMModuleTag, "sendMediaFromAlbum start", null);
        if (mediaChooseResult != null && (imConversationParam = mediaChooseResult.getImConversationParam()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendMediaFromAlbum isDirectSendWhenChoose ");
            sb.append(imConversationParam.isDirectSendWhenChoose());
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(imConversationParam.getConversationId());
            sb2.append("_choose");
            C1744080vNT.LJIIIZ(mediaChooseResult, StringBuilderCache.release(sb2), LinkScene.UPLOAD);
            Iterator<MediaModel> it = mediaChooseResult.getSelectedList().iterator();
            while (it.hasNext()) {
                C1744080vNT.LJI(mediaChooseResult, it.next(), LinkScene.UPLOAD);
            }
            ImConversationParam imConversationParam2 = mediaChooseResult.getImConversationParam();
            if (imConversationParam2 == null || (conversationId = imConversationParam2.getConversationId()) == null) {
                conversationId = "";
            }
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
            if (conversationLJII != null) {
                HashMap map = new HashMap();
                map.put("content_source", "upload");
                C1738890vF6 c1738890vF6 = LIZ;
                Map<String, String> logExtras = imConversationParam.getLogExtras();
                c1738890vF6.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (logExtras != null) {
                    mutableMap = MapsKt__MapsKt.toMutableMap(logExtras);
                } else {
                    mutableMap = null;
                }
                String[] strArr = {"is_message_unread", "unread_message_cnt", "enter_chat_time"};
                int i = 0;
                do {
                    String str4 = strArr[i];
                    if (!linkedHashMap.containsKey(str4) && mutableMap != null && (obj = mutableMap.get(str4)) != null) {
                        linkedHashMap.put(str4, obj);
                    }
                    i++;
                } while (i < 3);
                linkedHashMap.put("content_source", "upload");
                if (imConversationParam.isConsultChat()) {
                    str = null;
                    str2 = uploadMethod;
                    str3 = enterMethod;
                    imageUploadLogParams = new ImageUploadLogParams(str2, str3, imConversationParam.getEnterMethodForMob(), null, map, linkedHashMap);
                } else {
                    str = null;
                    str2 = uploadMethod;
                    str3 = enterMethod;
                    imageUploadLogParams = new ImageUploadLogParams(str2, str3, null, null, map, linkedHashMap);
                }
                if (mediaChooseResult.isExchangeImage()) {
                    String str5 = C1745440vPf.LIZ;
                    C1745440vPf.LIZIZ(conversationId, mediaChooseResult.getSelectedList(), new ImageUploadLogParams(str2, str3, str, CommonExtKt.LJII(null, conversationLJII.isGroupChat()), map, linkedHashMap), conversationLJII.isGroupChat(), Long.valueOf(mediaChooseResult.getSendClickTime()));
                } else {
                    HashMap map2 = new HashMap();
                    ImConversationParam imConversationParam3 = mediaChooseResult.getImConversationParam();
                    if (imConversationParam3 != null && (aiExt = imConversationParam3.getAiExt()) != null) {
                        map2.put("base_content_aiext", aiExt);
                    }
                    LJII(conversationId, mediaChooseResult, imageUploadLogParams, imConversationParam.getReferenceInfo(), map2);
                }
                C0M7I.LJI(activity, mediaChooseResult.getSelectedList());
            }
        }
    }

    @JvmStatic
    public static final void LJII(String str, MediaChooseResult chooseResult, ImageUploadLogParams imageUploadLogParams, MsgRefInfoWrapper msgRefInfoWrapper, Map<String, String> map) {
        int i;
        Intrinsics.checkNotNullParameter(chooseResult, "chooseResult");
        C525180Kbx.LIZIZ(str, chooseResult.getSelectedList(), chooseResult.getSendRaw(), imageUploadLogParams, chooseResult.isOnceView(), msgRefInfoWrapper, Long.valueOf(chooseResult.getSendClickTime()), null, map, 128);
        C1738890vF6 c1738890vF6 = LIZ;
        ArrayList<MediaModel> selectedList = chooseResult.getSelectedList();
        c1738890vF6.getClass();
        JSONObject jSONObject = new JSONObject();
        int i2 = 0;
        if (selectedList != null) {
            Iterator<MediaModel> it = selectedList.iterator();
            i = 0;
            while (it.hasNext()) {
                if (it.next().isVideo()) {
                    i++;
                } else {
                    i2++;
                }
            }
        } else {
            i = 0;
        }
        jSONObject.put("image_cnt", i2);
        jSONObject.put("video_cnt", i);
        C1866710yZG.LJI("im_media_select_cnt", jSONObject);
    }

    @JvmStatic
    public static final void LIZLLL(String conversationId, Intent intent, String str, String enterMethod, MsgRefInfoWrapper msgRefInfoWrapper, Map<String, String> map, Map<String, String> map2) {
        String stringExtra;
        String stringExtra2;
        boolean booleanExtra;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        String stringExtra3 = null;
        if (intent != null) {
            stringExtra = intent.getStringExtra(PlatformAbility.LIZIZ.getAvTools().LJJIIZI());
            stringExtra2 = intent.getStringExtra("im_entrance");
            stringExtra3 = intent.getStringExtra(PlatformAbility.LIZIZ.getAvTools().LJJJJ());
        } else {
            stringExtra = null;
            stringExtra2 = null;
        }
        if (intent != null) {
            booleanExtra = intent.getBooleanExtra("im_exchange", false);
            intent.getBooleanExtra("im_exchange_force_support_video", false);
        } else {
            booleanExtra = false;
        }
        ChangeMediaParam changeMediaParamLIZJ = LIZJ(intent);
        if (intent != null) {
            C1744080vNT.LJI(intent, changeMediaParamLIZJ, LinkScene.UPLOAD);
        }
        LIZ.getClass();
        LJFF(stringExtra2, stringExtra3, stringExtra, enterMethod, map, map2, str, changeMediaParamLIZJ, booleanExtra, conversationId, msgRefInfoWrapper, null, null);
    }

    @JvmStatic
    public static final void LJ(ImEditOutData imEditOutData, String conversationId, String str, String str2, MsgRefInfoWrapper msgRefInfoWrapper, Map<String, String> map, Map<String, String> map2, Map<String, String> map3) {
        String enterMethod = str2;
        String enterFrom = str;
        Intrinsics.checkNotNullParameter(imEditOutData, "imEditOutData");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mango/share, sendEncryptMediaMessageForInfini conversationId = ");
        sb.append(conversationId);
        IMLog.i(StringBuilderCache.release(sb));
        String shootWay = imEditOutData.getShootWay();
        String imEntrance = imEditOutData.getImEntrance();
        String contentSource = imEditOutData.getContentSource();
        boolean zIsExchange = imEditOutData.isExchange();
        imEditOutData.getImExChangeSupportVideo();
        Serializable creationData = imEditOutData.getCreationData();
        MutableLiveData<EffectPanelData> mutableLiveData = EffectListStore.LIZ;
        if (EffectListStore.LIZIZ(imEditOutData.getStickerId())) {
            String str3 = "";
            if (map2 != null) {
                String enterMethod2 = imEditOutData.getEnterMethod();
                if (enterMethod2 == null) {
                    enterMethod2 = "";
                }
                map2.put("enter_method", enterMethod2);
            }
            if (map2 != null) {
                map2.put("chat_game_type", "new_year_call");
                map2.put("params_for_activity", "2025mango");
            }
            if (map != null) {
                map.put("chat_game_type", "new_year_call");
                String enterMethod3 = imEditOutData.getEnterMethod();
                if (enterMethod3 != null) {
                    str3 = enterMethod3;
                }
                map.put("enter_method", str3);
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(conversationId);
        sb2.append("_camera");
        C1744080vNT.LJIIIZ(imEditOutData, StringBuilderCache.release(sb2), LinkScene.UPLOAD);
        ChangeMediaParam changeMediaParamLIZIZ = LIZIZ(imEditOutData);
        C1744080vNT.LJI(imEditOutData, changeMediaParamLIZIZ, LinkScene.UPLOAD);
        C1738890vF6 c1738890vF6 = LIZ;
        String enterMethod4 = imEditOutData.getEnterMethod();
        if (enterMethod4 != null && enterMethod4.length() != 0) {
            enterMethod = imEditOutData.getEnterMethod();
            Intrinsics.checkNotNull(enterMethod);
        }
        String enterFrom2 = imEditOutData.getEnterFrom();
        if (enterFrom2 != null && enterFrom2.length() != 0) {
            enterFrom = imEditOutData.getEnterFrom();
            Intrinsics.checkNotNull(enterFrom);
        }
        c1738890vF6.getClass();
        LJFF(imEntrance, contentSource, shootWay, enterMethod, map, map2, enterFrom, changeMediaParamLIZIZ, zIsExchange, conversationId, msgRefInfoWrapper, creationData, map3);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0014  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x023f  */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r19v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v1, types: [X.0uUU] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.String, java.util.Map] */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.String, java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, java.util.Map r19, java.util.Map r20, java.lang.String r21, com.ss.android.ugc.aweme.im.service.model.ChangeMediaParam r22, boolean r23, final java.lang.String r24, final com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.MsgRefInfoWrapper r25, java.io.Serializable r26, final java.util.Map r27) {
        /*
            Method dump skipped, instructions count: 644
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1738890vF6.LJFF(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.Map, java.util.Map, java.lang.String, com.ss.android.ugc.aweme.im.service.model.ChangeMediaParam, boolean, java.lang.String, com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.MsgRefInfoWrapper, java.io.Serializable, java.util.Map):void");
    }
}
