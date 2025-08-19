package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.port.in.common.VqScoreFrom;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.videoquality.watch.VideoQualityMaterialType;
import com.ss.android.vesdk.VEUtils;
import com.ss.ugc.aweme.creative.SourceStageImportSceneParams;
import com.ss.ugc.aweme.creative.VideoQualityParams;
import java.com.ss.android.ugc.aweme.mediachoose.helper.LivePhotoExportModel;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tbm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C754390Tbm {
    public static final void LIZ(VideoQualityParams videoQualityParams, List<MyMediaModel> mediaModels, List<PackComposer> packs) {
        boolean z;
        MediaModel imageModel;
        MediaModel videoModel;
        VideoQualityMaterialType videoQualityMaterialType;
        boolean z2;
        Integer numValueOf;
        Integer numValueOf2;
        VideoQualityMaterialType videoQualityMaterialType2;
        String label;
        Integer numValueOf3;
        Integer numValueOf4;
        Intrinsics.checkNotNullParameter(videoQualityParams, "videoQualityParams");
        Intrinsics.checkNotNullParameter(mediaModels, "mediaModels");
        Intrinsics.checkNotNullParameter(packs, "packs");
        C756600TfL.LIZLLL("reChoose watchSourceImportList");
        List<SourceStageImportSceneParams> originalImportParamsList = videoQualityParams.getOriginalImportParamsList();
        originalImportParamsList.clear();
        Iterator<T> it = mediaModels.iterator();
        while (true) {
            int i = -1;
            z = false;
            if (!it.hasNext()) {
                break;
            }
            MyMediaModel myMediaModel = (MyMediaModel) it.next();
            SourceStageImportSceneParams sourceStageImportSceneParams = new SourceStageImportSceneParams(false, null, null, null, null, null, null, null, null, null, null, null, null, null);
            sourceStageImportSceneParams.setMaterialId(myMediaModel.getFileLocalUriPath());
            if (myMediaModel.isLivePhotoType()) {
                label = VideoQualityMaterialType.LIVEPHOTO.getLabel();
            } else {
                if (myMediaModel.getType() == 1) {
                    videoQualityMaterialType2 = VideoQualityMaterialType.IMAGE;
                } else {
                    videoQualityMaterialType2 = VideoQualityMaterialType.VIDEO;
                }
                label = videoQualityMaterialType2.getLabel();
            }
            sourceStageImportSceneParams.setMaterialType(label);
            if (!myMediaModel.isLivePhotoType() && (!myMediaModel.j || myMediaModel.getType() == 1)) {
                z = true;
            }
            sourceStageImportSceneParams.setRuntimeIsFastImport(z);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(myMediaModel.getWidth());
            sb.append('*');
            sb.append(myMediaModel.getHeight());
            sourceStageImportSceneParams.setFileSourceResolution(StringBuilderCache.release(sb));
            if (myMediaModel.getType() != 1) {
                VEUtils.VEVideoFileInfo vEVideoFileInfo = myMediaModel.i;
                if (vEVideoFileInfo != null) {
                    i = vEVideoFileInfo.bitrate;
                    numValueOf3 = Integer.valueOf(i);
                } else {
                    numValueOf3 = null;
                }
            } else {
                numValueOf3 = Integer.valueOf(i);
            }
            sourceStageImportSceneParams.setFileSourceBitrate(String.valueOf(numValueOf3));
            VEUtils.VEVideoFileInfo vEVideoFileInfo2 = myMediaModel.i;
            if (vEVideoFileInfo2 != null) {
                numValueOf4 = Integer.valueOf(vEVideoFileInfo2.fps);
            } else {
                numValueOf4 = null;
            }
            sourceStageImportSceneParams.setFileSourceFps(String.valueOf(numValueOf4));
            sourceStageImportSceneParams.setFileSourceFileSize(Long.valueOf(myMediaModel.getFileSize() / 1024));
            originalImportParamsList.add(sourceStageImportSceneParams);
        }
        List<SourceStageImportSceneParams> sourceImportParamsList = videoQualityParams.getSourceImportParamsList();
        sourceImportParamsList.clear();
        for (MyMediaModel myMediaModel2 : mediaModels) {
            if (myMediaModel2.isLivePhotoType()) {
                LivePhotoExportModel livePhotoExportModel = myMediaModel2.x;
                if (livePhotoExportModel != null && (videoModel = livePhotoExportModel.getVideoModel()) != null) {
                    z = z;
                    SourceStageImportSceneParams sourceStageImportSceneParams2 = new SourceStageImportSceneParams(z, null, null, null, null, null, null, null, null, null, null, null, null, null);
                    sourceStageImportSceneParams2.setMaterialId(myMediaModel2.getFileLocalUriPath());
                    sourceStageImportSceneParams2.setMaterialType(VideoQualityMaterialType.LIVEPHOTO_VIDEO.getLabel());
                    sourceStageImportSceneParams2.setRuntimeIsFastImport(z);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(videoModel.getWidth());
                    sb2.append('*');
                    sb2.append(videoModel.getHeight());
                    sourceStageImportSceneParams2.setFileSourceResolution(StringBuilderCache.release(sb2));
                    sourceStageImportSceneParams2.setFileSourceBitrate(String.valueOf(videoModel.getBitrate()));
                    sourceStageImportSceneParams2.setFileSourceFps(String.valueOf(videoModel.getFps()));
                    sourceStageImportSceneParams2.setFileSourceFileSize(Long.valueOf(videoModel.getFileSize() / 1024));
                    String fileLocalUriPath = videoModel.getFileLocalUriPath();
                    if (fileLocalUriPath == null) {
                        fileLocalUriPath = sourceStageImportSceneParams2.getMaterialId();
                    }
                    sourceStageImportSceneParams2.setMaterialPathEdited(fileLocalUriPath);
                    sourceImportParamsList.add(sourceStageImportSceneParams2);
                }
                LivePhotoExportModel livePhotoExportModel2 = myMediaModel2.x;
                if (livePhotoExportModel2 != null && (imageModel = livePhotoExportModel2.getImageModel()) != null) {
                    z = z;
                    SourceStageImportSceneParams sourceStageImportSceneParams3 = new SourceStageImportSceneParams(z, null, null, null, null, null, null, null, null, null, null, null, null, null);
                    sourceStageImportSceneParams3.setMaterialId(myMediaModel2.getFileLocalUriPath());
                    sourceStageImportSceneParams3.setMaterialType(VideoQualityMaterialType.LIVEPHOTO_IMAGE.getLabel());
                    sourceStageImportSceneParams3.setRuntimeIsFastImport(z);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(imageModel.getWidth());
                    sb3.append('*');
                    sb3.append(imageModel.getHeight());
                    sourceStageImportSceneParams3.setFileSourceResolution(StringBuilderCache.release(sb3));
                    sourceStageImportSceneParams3.setFileSourceFileSize(Long.valueOf(imageModel.getFileSize() / 1024));
                    String fileLocalUriPath2 = imageModel.getFileLocalUriPath();
                    if (fileLocalUriPath2 == null) {
                        fileLocalUriPath2 = sourceStageImportSceneParams3.getMaterialId();
                    }
                    sourceStageImportSceneParams3.setMaterialPathEdited(fileLocalUriPath2);
                    String materialPathEdited = sourceStageImportSceneParams3.getMaterialPathEdited();
                    if (materialPathEdited != null) {
                        C2268221DjV.LIZ().LJLIIL().LIZJ(materialPathEdited, VqScoreFrom.ALBUM_RECHOSEN);
                    }
                    sourceImportParamsList.add(sourceStageImportSceneParams3);
                }
            } else {
                z = z;
                SourceStageImportSceneParams sourceStageImportSceneParams4 = new SourceStageImportSceneParams(z, null, null, null, null, null, null, null, null, null, null, null, null, null);
                sourceStageImportSceneParams4.setMaterialId(myMediaModel2.getFileLocalUriPath());
                if (myMediaModel2.getType() == 1) {
                    videoQualityMaterialType = VideoQualityMaterialType.IMAGE;
                } else {
                    videoQualityMaterialType = VideoQualityMaterialType.VIDEO;
                }
                sourceStageImportSceneParams4.setMaterialType(videoQualityMaterialType.getLabel());
                if (myMediaModel2.j && myMediaModel2.getType() != 1) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                sourceStageImportSceneParams4.setRuntimeIsFastImport(z2);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(myMediaModel2.getWidth());
                sb4.append('*');
                sb4.append(myMediaModel2.getHeight());
                sourceStageImportSceneParams4.setFileSourceResolution(StringBuilderCache.release(sb4));
                if (myMediaModel2.getType() == 1) {
                    numValueOf = -1;
                } else {
                    VEUtils.VEVideoFileInfo vEVideoFileInfo3 = myMediaModel2.i;
                    if (vEVideoFileInfo3 != null) {
                        numValueOf = Integer.valueOf(vEVideoFileInfo3.bitrate);
                    } else {
                        numValueOf = null;
                    }
                }
                sourceStageImportSceneParams4.setFileSourceBitrate(String.valueOf(numValueOf));
                VEUtils.VEVideoFileInfo vEVideoFileInfo4 = myMediaModel2.i;
                if (vEVideoFileInfo4 != null) {
                    numValueOf2 = Integer.valueOf(vEVideoFileInfo4.fps);
                } else {
                    numValueOf2 = null;
                }
                sourceStageImportSceneParams4.setFileSourceFps(String.valueOf(numValueOf2));
                sourceStageImportSceneParams4.setFileSourceFileSize(Long.valueOf(myMediaModel2.getFileSize() / 1024));
                sourceStageImportSceneParams4.setMaterialPathEdited(myMediaModel2.h);
                if (myMediaModel2.getType() == 1) {
                    C2268221DjV.LIZ().LJLIIL().LIZJ(myMediaModel2.h, VqScoreFrom.ALBUM_RECHOSEN);
                }
                sourceImportParamsList.add(sourceStageImportSceneParams4);
            }
        }
    }
}
