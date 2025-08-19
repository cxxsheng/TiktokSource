package X;

import android.content.Intent;
import android.os.Parcelable;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasExtra;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.services.social.ISocialVideoEditGenerator;
import com.ss.android.ugc.aweme.services.social.IVideoEditMusicGenerator;
import com.ss.android.ugc.aweme.services.social.SocialVideoType;
import com.ss.android.ugc.aweme.services.social.StoryPublishInfo;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.CameraComponentModel;
import com.ss.android.ugc.aweme.shortvideo.PublishExternalModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoCutInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoFileInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import com.ss.ugc.aweme.social.SocialData;
import com.ss.ugc.aweme.social.UnModifyPublishParams;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0LL5, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LL5 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LJ(Intent intent, List list) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        InfoStickerModel infoStickerModel = new InfoStickerModel(C2268221DjV.LIZ().LJJIJL().LIZIZ(C702560RaN.LIZIZ(intent).getCreationId(), null));
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                infoStickerModel.addSticker((StickerItemModel) it.next());
            }
        }
        intent.putExtra("infosticker_model", (Parcelable) infoStickerModel);
    }

    public static Intent LIZJ(Intent intent, Music music) {
        Workspace workspace;
        Intrinsics.checkNotNullParameter(intent, "<this>");
        if (music != null && (workspace = (Workspace) intent.getParcelableExtra("workspace")) != null && !TextUtils.isEmpty(music.getPath()) && new File(music.getPath()).exists()) {
            workspace.xm(music.getPath());
            MusicModel musicModelConvertToMusicModel = music.convertToMusicModel();
            musicModelConvertToMusicModel.setLocalPath(music.getPath());
            ArrayList arrayListLIZIZ = C1DWP.LIZIZ(CollectionsKt__CollectionsJVMKt.listOf(musicModelConvertToMusicModel));
            if (!C676810QZw.LIZ(arrayListLIZIZ)) {
                C701690RXo.LJ().LJI((AVMusic) arrayListLIZIZ.get(0), false);
            }
        }
        return intent;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0165 A[PHI: r12
      0x0165: PHI (r12v1 int) = (r12v0 int), (r12v4 int) binds: [B:63:0x0161, B:42:0x00c5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(android.content.Intent r22, com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData r23, kotlin.Pair r24) {
        /*
            Method dump skipped, instructions count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0LL5.LIZIZ(android.content.Intent, com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData, kotlin.Pair):void");
    }

    public static Intent LIZLLL(Intent intent, Music music, StoryPublishInfo publishInfo, ISocialVideoEditGenerator generator) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Intrinsics.checkNotNullParameter(publishInfo, "publishInfo");
        Intrinsics.checkNotNullParameter(generator, "generator");
        if (music == null) {
            return intent;
        }
        SocialData socialData = new SocialData(null, null, 0, null, null, null, null, null);
        if ((TextUtils.isEmpty(music.getPath()) || !new File(music.getPath()).exists()) && IVideoEditMusicGenerator.Companion.isDeliveredMusic(music)) {
            socialData.setDeliveredMusicId(music.getMid());
        }
        socialData.setExtraSocialExpressType(generator.getVideoType().getSocialExpressType());
        socialData.setGroupType(publishInfo.getGroupType());
        intent.putExtra("extra_social_data", (Parcelable) socialData);
        return intent;
    }

    public static Intent LJFF(String creationId, ISocialVideoEditGenerator generator, String originAvatarUri, String str) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(generator, "generator");
        Intrinsics.checkNotNullParameter(originAvatarUri, "originAvatarUri");
        Intent intent = new Intent();
        ShortVideoContext shortVideoContext = new ShortVideoContext(new CameraComponentModel());
        intent.putExtra("extra_start_enter_edit_page", System.currentTimeMillis());
        Workspace workspace = shortVideoContext.b.j;
        if (workspace == null) {
            intent.putExtra("workspace", C1FEZ.LIZ());
        } else {
            intent.putExtra("workspace", workspace);
        }
        intent.putExtra("is_own_video", generator.getVideoType().isOwnVideo());
        intent.putExtra("extra_request_code", 12346);
        EditReportModel editReportModel = new EditReportModel();
        editReportModel.setContentSource("upload");
        editReportModel.setContentType(generator.getVideoType().getContentType());
        editReportModel.setShootWay(generator.getVideoType().getShootWay());
        editReportModel.setEnterFrom(generator.getVideoType().getEnterfrom());
        editReportModel.setCreativeRecommendmobModel(C2318591FiY.LIZIZ());
        EditContextModel editContextModel = new EditContextModel();
        editContextModel.setCreationId(creationId);
        editContextModel.setOrigin(0);
        C702560RaN.LJIL(intent, editContextModel);
        C702680RaZ.LJIIIIZZ(intent, editReportModel);
        shortVideoContext.LJJJJZI(creationId);
        if (!TextUtils.isEmpty(str)) {
            PublishExternalModel publishExternalModel = shortVideoContext.j5;
            if (publishExternalModel == null) {
                shortVideoContext.j5 = new PublishExternalModel(null, null, null, null, null, null, null, 0, null, null, false, null, null, null, 0, 0, null, null, null, false, false, str);
            } else {
                publishExternalModel.setNoticeId(str);
            }
        }
        PublishExternalModel publishExternalModel2 = shortVideoContext.j5;
        if (publishExternalModel2 != null) {
            intent.putExtra("EXTRA_PUBLISH_EXTERNAL_MODEL", (Parcelable) publishExternalModel2);
        }
        C702680RaZ.LJIIIZ(intent, shortVideoContext.k5);
        intent.putExtra("edit_page_button_style", 1);
        intent.putExtra("extra_origin_avatar_uri", originAvatarUri);
        SocialVideoType videoType = generator.getVideoType();
        if (videoType.getRelatedReviewContents() != null) {
            JSONArray jSONArray = new JSONArray();
            UnModifyPublishParams unModifyPublishParams = new UnModifyPublishParams(null, null, null, null);
            Map<Integer, C0LL6> relatedReviewContents = videoType.getRelatedReviewContents();
            Intrinsics.checkNotNull(relatedReviewContents);
            Iterator<T> it = relatedReviewContents.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                int iIntValue = ((Number) entry.getKey()).intValue();
                if (iIntValue != 2) {
                    if (iIntValue != 5) {
                        if (iIntValue == 6) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("biz", ((Number) entry.getKey()).intValue());
                            jSONObject.put(MiPushMessage.KEY_CONTENT, ((C0LL6) entry.getValue()).LJ);
                            jSONArray.put(jSONObject);
                        }
                    } else {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("biz", ((Number) entry.getKey()).intValue());
                        jSONObject2.put(MiPushMessage.KEY_CONTENT, ((C0LL6) entry.getValue()).LIZ);
                        jSONArray.put(jSONObject2);
                    }
                } else {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("biz", ((Number) entry.getKey()).intValue());
                    jSONObject3.put(MiPushMessage.KEY_CONTENT, ((C0LL6) entry.getValue()).LIZIZ);
                    jSONArray.put(jSONObject3);
                }
            }
            unModifyPublishParams.setRelatedReviewContent(jSONArray.toString());
            intent.putExtra("unmodifiable_publish_params", (Parcelable) unModifyPublishParams);
        }
        intent.putExtra("extra_category_da", videoType.getCategoryDA());
        String shootEnterFrom = videoType.getShootEnterFrom();
        if (shootEnterFrom != null && shootEnterFrom.length() != 0) {
            intent.putExtra("shoot_enter_from", shootEnterFrom);
        }
        intent.putExtra("extra_social_express_type", videoType.getSocialExpressType());
        return intent;
    }

    public static void LIZ(Intent intent, CanvasExtra canvasExtra, EditVideoSegment editVideoSegment, String videoPath, VideoFileInfo videoFileInfo) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(canvasExtra, "canvasExtra");
        Intrinsics.checkNotNullParameter(editVideoSegment, "editVideoSegment");
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(videoFileInfo, "videoFileInfo");
        if (canvasExtra.getSupportMaxCutTimeMs() > 0 && editVideoSegment.getVideoFileInfo().getDuration() > canvasExtra.getSupportMaxCutTimeMs()) {
            editVideoSegment.setVideoCutInfo(new VideoCutInfo(0L, canvasExtra.getSupportMaxCutTimeMs(), 1.0f, 0));
            canvasExtra.setShowCanvasCutTimePrompt(true);
        }
        MultiEditVideoStatusRecordData multiEditVideoStatusRecordData = new MultiEditVideoStatusRecordData();
        multiEditVideoStatusRecordData.version = 1;
        MultiEditVideoRecordData multiEditVideoRecordDataLIZIZ = C0S71.LIZIZ(CollectionsKt__CollectionsKt.mutableListOf(editVideoSegment));
        if (multiEditVideoRecordDataLIZIZ != null) {
            multiEditVideoRecordDataLIZIZ.isSingleVideo = true;
            multiEditVideoRecordDataLIZIZ.notSwapAudioAndVideoSpeed = true;
            multiEditVideoStatusRecordData.curMultiEditVideoRecordData = multiEditVideoRecordDataLIZIZ;
            multiEditVideoStatusRecordData.originMultiEditRecordData = multiEditVideoRecordDataLIZIZ.cloneData();
            multiEditVideoStatusRecordData.originalSegments = new ArrayList<>(1);
            multiEditVideoStatusRecordData.originalSegments.add(new TimeSpeedModelExtension());
            intent.putExtra("extra_multi_edit_video_data", (Parcelable) multiEditVideoStatusRecordData);
        }
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        arrayList.add(new VideoSegment(videoPath, videoFileInfo.getWidth(), videoFileInfo.getHeight(), (int) videoFileInfo.getDuration()));
        intent.putParcelableArrayListExtra("extra_video_segment", arrayList);
        intent.putExtra("fromCut", true);
    }
}
