package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoImageMixFastImportData;
import com.ss.android.ugc.aweme.shortvideo.edit.model.PhotoSegment;
import com.ss.android.ugc.aweme.staticimage.StaticImageVideoContext;
import com.ss.ugc.aweme.creative.ImportModel;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.creative.TranscodingModel;
import com.ss.ugc.aweme.creative.VideoModel;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0TO4, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TO4 {
    public static void LIZ(ImportModel importModel, AwemeDraft draft, PublishModel publishModel, VideoModel videoModel) {
        boolean zIsFastImportVideo;
        int coverTsp;
        int i;
        TranscodingModel transcoding;
        Integer numValueOf;
        int iIntValue;
        TranscodingModel transcoding2;
        Integer numValueOf2;
        int iIntValue2;
        String imagePath;
        String imagePath2;
        StaticImageVideoContext staticImageVideoContext;
        String imagePath3;
        Intrinsics.checkNotNullParameter(draft, "draft");
        if (importModel != null) {
            String uploadImagePath = importModel.getUploadImagePath();
            boolean zIsFastImportVideo2 = false;
            if (uploadImagePath != null && uploadImagePath.length() != 0) {
                String strLIZIZ = C755520Tdb.LIZIZ(draft);
                String uploadImagePath2 = importModel.getUploadImagePath();
                Intrinsics.checkNotNull(uploadImagePath2);
                importModel.setUploadImagePath(C0TXE.LIZJ(strLIZIZ, uploadImagePath2));
            }
            StaticImageVideoContext staticImageVideoContext2 = importModel.getStaticImageVideoContext();
            String coverImagePath = null;
            if (staticImageVideoContext2 != null && (imagePath = staticImageVideoContext2.getImagePath()) != null && imagePath.length() != 0) {
                StaticImageVideoContext staticImageVideoContext3 = importModel.getStaticImageVideoContext();
                if (staticImageVideoContext3 != null) {
                    imagePath2 = staticImageVideoContext3.getImagePath();
                } else {
                    imagePath2 = null;
                }
                Intrinsics.checkNotNull(imagePath2);
                if (StringsKt__StringsJVMKt.startsWith$default(imagePath2, "./", false, 2, null) && (staticImageVideoContext = importModel.getStaticImageVideoContext()) != null) {
                    String strLIZIZ2 = C755520Tdb.LIZIZ(draft);
                    StaticImageVideoContext staticImageVideoContext4 = importModel.getStaticImageVideoContext();
                    if (staticImageVideoContext4 != null) {
                        imagePath3 = staticImageVideoContext4.getImagePath();
                    } else {
                        imagePath3 = null;
                    }
                    Intrinsics.checkNotNull(imagePath3);
                    staticImageVideoContext.setImagePath(C0TXE.LIZJ(strLIZIZ2, imagePath3));
                }
            }
            if (draft.LJJIJIL() == 21) {
                StaticImageVideoContext staticImageVideoContext5 = importModel.getStaticImageVideoContext();
                if (staticImageVideoContext5 == null) {
                    String uploadImagePath3 = importModel.getUploadImagePath();
                    Intrinsics.checkNotNull(uploadImagePath3);
                    staticImageVideoContext5 = new StaticImageVideoContext(uploadImagePath3, true, 10000, false, false, OpenOptimizeTakePhotoMaxW.OPTION_W, 1080, null);
                }
                importModel.setStaticImageVideoContext(staticImageVideoContext5);
                if (draft.LLFF() != null) {
                    VideoModel video = draft.LJJIJ().getVideo();
                    if (video != null) {
                        video.setVideoLength(draft.LLFF().getDuration());
                    }
                    TranscodingModel transcoding3 = draft.LJJIJ().getTranscoding();
                    if ((transcoding3 != null && transcoding3.getOutputWidth() == 0) || (transcoding = draft.LJJIJ().getTranscoding()) == null || Integer.valueOf(transcoding.getOutputWidth()) == null) {
                        iIntValue = OpenOptimizeTakePhotoMaxW.OPTION_W;
                    } else {
                        TranscodingModel transcoding4 = draft.LJJIJ().getTranscoding();
                        if (transcoding4 != null) {
                            numValueOf = Integer.valueOf(transcoding4.getOutputWidth());
                        } else {
                            numValueOf = null;
                        }
                        Intrinsics.checkNotNull(numValueOf);
                        iIntValue = numValueOf.intValue();
                    }
                    TranscodingModel transcoding5 = draft.LJJIJ().getTranscoding();
                    if ((transcoding5 != null && transcoding5.getOutputHeight() == 0) || (transcoding2 = draft.LJJIJ().getTranscoding()) == null || Integer.valueOf(transcoding2.getOutputHeight()) == null) {
                        iIntValue2 = OpenOptimizeTakePhotoMaxH.OPTION_H;
                    } else {
                        TranscodingModel transcoding6 = draft.LJJIJ().getTranscoding();
                        if (transcoding6 != null) {
                            numValueOf2 = Integer.valueOf(transcoding6.getOutputHeight());
                        } else {
                            numValueOf2 = null;
                        }
                        Intrinsics.checkNotNull(numValueOf2);
                        iIntValue2 = numValueOf2.intValue();
                    }
                    String strLIZ = C766030TuY.LIZ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strLIZ);
                    sb.append(File.separator);
                    sb.append(C542850LAq.LJII(".mp4"));
                    draft.LLLLLLLLL(new C727930SaC(draft.LLFF().getDuration()).LIZ(new PhotoSegment(StringBuilderCache.release(sb), iIntValue, iIntValue2)));
                }
            }
            if (importModel.getFrom() == -1) {
                if (draft.LJLJJL() == 0 && draft.LJJIJIL() != 21 && draft.LJJIJIL() != 1027 && draft.LJJIJIL() != 17 && draft.LJJIJIL() != 10 && draft.LJJIJIL() != 1025 && draft.LJIJJ() == null) {
                    i = 0;
                } else {
                    i = 3;
                }
                importModel.setFrom(i);
            }
            VideoImageMixFastImportData videoImageMixFastImportData = importModel.getVideoImageMixFastImportData();
            if (videoImageMixFastImportData == null) {
                if (publishModel != null) {
                    coverImagePath = publishModel.getCoverImagePath();
                    coverTsp = (int) publishModel.getCoverTsp();
                } else {
                    coverTsp = 0;
                }
                videoImageMixFastImportData = new VideoImageMixFastImportData(coverImagePath, coverTsp);
            }
            importModel.setVideoImageMixFastImportData(videoImageMixFastImportData);
            importModel.setStickPointMode(false);
            importModel.setMusicSyncMode(importModel.isMusicClipMode());
            if (videoModel != null) {
                zIsFastImportVideo = videoModel.isFastImportVideo();
            } else {
                zIsFastImportVideo = false;
            }
            importModel.setFastImport(zIsFastImportVideo);
            if (videoModel != null) {
                zIsFastImportVideo2 = videoModel.isFastImportVideo();
            }
            importModel.setFastImportForLog(zIsFastImportVideo2);
        }
    }
}
