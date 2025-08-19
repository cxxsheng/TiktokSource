package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.images.ImageStickerItemModel;
import com.ss.android.ugc.aweme.imgtemplate.ExtraData;
import com.ss.android.ugc.aweme.imgtemplate.ImageTemplateParams;
import com.ss.android.ugc.aweme.imgtemplate.ImageTemplateScene;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.model.ImageTemplateModel;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S51, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S51 {
    public static boolean LIZ;

    public static ImageTemplateParams LIZ(VideoPublishEditModel mModel) {
        List<ImageEditBean> imageAlbumItems;
        Intrinsics.checkNotNullParameter(mModel, "mModel");
        if (mModel.isInCoverEditPage()) {
            if (mModel.isInCoverEditPage() && C676680QZj.LIZ() && mModel.getImageAlbumData() != null && (imageAlbumItems = mModel.getImageAlbumData().getImageAlbumItems()) != null && !imageAlbumItems.isEmpty()) {
                String editPath = mModel.getImageAlbumData().getImageAlbumItems().get(0).getEditPath();
                if (editPath == null) {
                    editPath = "";
                }
                ExtraData extraData = new ExtraData(mModel.getEditReportModel().getShootWay(), mModel.getEditContextModel().getCreationId(), mModel.getEditReportModel().getContentSource(), Integer.valueOf(MobUtilsKt.LJJJJLL(mModel)), VideoPublishEditModelExtKt.LJIL(mModel), "cover_editor_page");
                ImageTemplateModel imageTemplateInfo = mModel.getImageAlbumData().getImageAlbumItems().get(0).getImageTemplateInfo();
                if (imageTemplateInfo != null) {
                    String originImagePath = imageTemplateInfo.getOriginImagePath();
                    if (originImagePath != null) {
                        editPath = originImagePath;
                    }
                    return new ImageTemplateParams(editPath, imageTemplateInfo.getTemplateId(), imageTemplateInfo.getMediaId(), imageTemplateInfo.getPrevEditDataPath(), C2268221DjV.LIZ().LJJIJL().LIZIZ(mModel.getEditContextModel().getCreationId(), DraftResourceType.IMAGE_TEMPLATE), extraData, ImageTemplateScene.COVER, false, mModel.getImageAlbumData().getImageAlbumItems().get(0));
                }
                return new ImageTemplateParams(editPath, C2268221DjV.LIZ().LJJIJL().LIZIZ(mModel.getEditContextModel().getCreationId(), DraftResourceType.IMAGE_TEMPLATE), extraData, ImageTemplateScene.COVER, false, mModel.getImageAlbumData().getImageAlbumItems().get(0));
            }
            return null;
        }
        CanvasVideoData canvasVideoData = mModel.canvasVideoData;
        if (canvasVideoData != null) {
            String strFirstPath = canvasVideoData.firstPath();
            String uniqueImageTemplateId = canvasVideoData.getUniqueImageTemplateId();
            ExtraData extraData2 = new ExtraData(mModel.getEditReportModel().getShootWay(), mModel.getEditContextModel().getCreationId(), mModel.getEditReportModel().getContentSource(), Integer.valueOf(MobUtilsKt.LJJJJLL(mModel)), VideoPublishEditModelExtKt.LJIL(mModel), "video_edit_page");
            ImageTemplateModel imageTemplateModel = mModel.getImageTemplateModel();
            if (imageTemplateModel != null && TextUtils.equals(uniqueImageTemplateId, imageTemplateModel.getUniqueId())) {
                String originImagePath2 = imageTemplateModel.getOriginImagePath();
                if (originImagePath2 != null) {
                    strFirstPath = originImagePath2;
                }
                return new ImageTemplateParams(strFirstPath, imageTemplateModel.getTemplateId(), imageTemplateModel.getMediaId(), imageTemplateModel.getPrevEditDataPath(), C428380GkD.LIZ, extraData2, ImageTemplateScene.IMAGE, true, null);
            }
            return new ImageTemplateParams(strFirstPath, C428380GkD.LIZ, extraData2, ImageTemplateScene.IMAGE, true, null);
        }
        return null;
    }

    public static boolean LIZJ(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return TextUtils.isEmpty(str2);
        }
        if (TextUtils.isEmpty(str2)) {
            return TextUtils.isEmpty(str);
        }
        return TextUtils.equals(str, str2);
    }

    public static boolean LIZIZ(ImageEditBean imageEditBean, ImageEditBean imageEditBean2) {
        String templateId;
        String templateId2;
        String prevEditDataPath;
        if (imageEditBean != null && imageEditBean2 != null) {
            if (!LIZJ(imageEditBean.getEditPath(), imageEditBean2.getEditPath()) || !LIZJ(imageEditBean.getFilterInfo().getFilterId(), imageEditBean2.getFilterInfo().getFilterId()) || !Float.valueOf(imageEditBean.getFilterInfo().getFilterIntensityRatio()).equals(Float.valueOf(imageEditBean2.getFilterInfo().getFilterIntensityRatio())) || imageEditBean.getHdrInfo().getEnableHDRNet() != imageEditBean2.getHdrInfo().getEnableHDRNet()) {
                return true;
            }
            ArrayList<ImageStickerItemModel> stickers = imageEditBean.getStickerInfo().getStickers();
            ArrayList<ImageStickerItemModel> stickers2 = imageEditBean2.getStickerInfo().getStickers();
            if (stickers.size() == stickers2.size()) {
                if (stickers2.size() > 0) {
                    int size = stickers2.size();
                    for (int i = 0; i < size; i++) {
                        if (Intrinsics.areEqual(stickers2.get(i).getStickerId(), stickers.get(i).getStickerId())) {
                        }
                    }
                }
                if (imageEditBean.getImageTemplateInfo() == null) {
                    if (imageEditBean2.getImageTemplateInfo() != null) {
                        return true;
                    }
                } else if (imageEditBean2.getImageTemplateInfo() == null) {
                    if (imageEditBean.getImageTemplateInfo() != null) {
                        return true;
                    }
                } else {
                    ImageTemplateModel imageTemplateInfo = imageEditBean.getImageTemplateInfo();
                    String prevEditDataPath2 = null;
                    if (imageTemplateInfo != null) {
                        templateId = imageTemplateInfo.getTemplateId();
                    } else {
                        templateId = null;
                    }
                    ImageTemplateModel imageTemplateInfo2 = imageEditBean2.getImageTemplateInfo();
                    if (imageTemplateInfo2 != null) {
                        templateId2 = imageTemplateInfo2.getTemplateId();
                    } else {
                        templateId2 = null;
                    }
                    if (LIZJ(templateId, templateId2)) {
                        ImageTemplateModel imageTemplateInfo3 = imageEditBean.getImageTemplateInfo();
                        if (imageTemplateInfo3 != null) {
                            prevEditDataPath = imageTemplateInfo3.getPrevEditDataPath();
                        } else {
                            prevEditDataPath = null;
                        }
                        ImageTemplateModel imageTemplateInfo4 = imageEditBean2.getImageTemplateInfo();
                        if (imageTemplateInfo4 != null) {
                            prevEditDataPath2 = imageTemplateInfo4.getPrevEditDataPath();
                        }
                        if (!LIZJ(prevEditDataPath, prevEditDataPath2)) {
                            return true;
                        }
                    }
                    return true;
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static dmt.av.video.VEPreviewParams LIZLLL(com.bytedance.objectcontainer.ObjectContainer r8, com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r9) {
        /*
            java.lang.String r0 = "mModel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "diContainer"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            int r3 = X.C0RYX.LIZ()
            r7 = 0
            r2 = 1
            r1 = 30
            if (r3 <= 0) goto L74
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel r0 = r9.getEditContextModel()
            int r0 = r0.getOriginal()
            if (r0 == r2) goto L74
            int r0 = r9.videoFps(r7)
            if (r0 > r3) goto L2e
            int r0 = r9.videoFps(r7)
            if (r0 <= r1) goto L74
            int r3 = r9.videoFps(r7)
        L2e:
            dmt.av.video.VEPreviewParams r6 = com.ss.android.ugc.aweme.shortvideo.edit.model.EditPageModelExtension.LJIIIZ(r9, r2, r3)
            long r3 = com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoRootScene.u
            r6.mEditorHandler = r3
            java.lang.String[] r8 = new java.lang.String[r7]
            r6.mVideoPaths = r8
            r0 = -1
            com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoRootScene.u = r0
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            r5 = 0
            if (r0 <= 0) goto La4
            com.ss.android.vesdk.VEEditorModel r0 = r6.mEditorModel
            if (r0 == 0) goto La4
            com.ss.android.vesdk.VETimelineParams r5 = new com.ss.android.vesdk.VETimelineParams
            r5.<init>(r8)
            int[] r0 = r6.mVTrimIn
            r5.vTrimIn = r0
            int[] r0 = r6.mVTrimOut
            r5.vTrimOut = r0
            float[] r8 = r6.mSpeedArray
            if (r8 == 0) goto L7d
            int r0 = r8.length
            if (r0 == 0) goto L7d
            java.util.ArrayList r4 = new java.util.ArrayList
            int r0 = r8.length
            r4.<init>(r0)
            int r3 = r8.length
            r2 = 0
        L65:
            if (r2 >= r3) goto L77
            r0 = r8[r2]
            double r0 = (double) r0
            java.lang.Double r0 = java.lang.Double.valueOf(r0)
            r4.add(r0)
            int r2 = r2 + 1
            goto L65
        L74:
            r3 = 30
            goto L2e
        L77:
            double[] r0 = kotlin.collections.CollectionsKt.toDoubleArray(r4)
            r5.speed = r0
        L7d:
            int[] r4 = r6.mRotateArray
            if (r4 == 0) goto La4
            int r0 = r4.length
            if (r0 == 0) goto La4
            java.util.ArrayList r3 = new java.util.ArrayList
            int r0 = r4.length
            r3.<init>(r0)
            int r2 = r4.length
            r1 = 0
        L8c:
            if (r1 >= r2) goto L9a
            r0 = r4[r1]
            com.ss.android.vesdk.ROTATE_DEGREE r0 = X.C1ANI.LIZJ(r0)
            r3.add(r0)
            int r1 = r1 + 1
            goto L8c
        L9a:
            com.ss.android.vesdk.ROTATE_DEGREE[] r0 = new com.ss.android.vesdk.ROTATE_DEGREE[r7]
            java.lang.Object[] r0 = r3.toArray(r0)
            com.ss.android.vesdk.ROTATE_DEGREE[] r0 = (com.ss.android.vesdk.ROTATE_DEGREE[]) r0
            r5.rotate = r0
        La4:
            r6.mTimelineParams = r5
            com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.AudioEffectParam r0 = r9.veAudioEffectParam
            if (r0 == 0) goto Lac
            r6.mVeAudioEffectParam = r0
        Lac:
            X.0S1W r3 = new X.0S1W
            java.lang.String r0 = X.C1390140mAb.LIZ
            boolean r2 = X.C0SD0.LIZJ()
            int r1 = X.C0SD0.LIZIZ()
            java.lang.String r0 = X.C0SD0.LIZ()
            r3.<init>(r2, r1, r0)
            r6.setAutoEnhanceParams(r3)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0S51.LIZLLL(com.bytedance.objectcontainer.ObjectContainer, com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel):dmt.av.video.VEPreviewParams");
    }
}
