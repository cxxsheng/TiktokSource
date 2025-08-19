package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.images.ImageAlbumData;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.FlashMobFeedExperiment;
import com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoCutInfo;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStructExtKt;
import com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.ss.ugc.aweme.PitayaRedPacketStruct;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TMk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C749750TMk {
    public static final String LJFF() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C2317371Fga.LIZ).getAbsolutePath());
        sb.append(File.separator);
        sb.append("edit_aweme");
        String strRelease = StringBuilderCache.release(sb);
        if (!new File(strRelease).exists()) {
            new File(strRelease).mkdirs();
        }
        return strRelease;
    }

    public static final UrlModel LIZIZ(Video video) {
        String str = null;
        if (video == null) {
            return null;
        }
        UrlModel optimizedCover = video.getOptimizedCover();
        if (optimizedCover != null && !CollectionUtils.isEmpty(optimizedCover.getUrlList())) {
            List<String> urlList = optimizedCover.getUrlList();
            if (urlList != null) {
                str = urlList.get(0);
            }
            Intrinsics.checkNotNull(str, "null cannot be cast to non-null type kotlin.CharSequence");
            if (!TextUtils.isEmpty(str)) {
                return video.getOptimizedCover();
            }
        }
        return video.getCover();
    }

    public static final String LIZJ(Aweme aweme) {
        InteractStickerStruct flashMobSticker;
        FlashMobInfoStruct flashMobInfoStruct;
        PitayaRedPacketStruct pitayaRedPacketStruct;
        String str;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (!FlashMobFeedExperiment.enable() || (flashMobSticker = InteractStickerStructExtKt.getFlashMobSticker(aweme)) == null || (flashMobInfoStruct = flashMobSticker.flashMobInfo) == null || (pitayaRedPacketStruct = flashMobInfoStruct.pitayaRedPacketInfo) == null || (str = pitayaRedPacketStruct.id) == null || str.length() == 0 || pitayaRedPacketStruct == null || Integer.valueOf(pitayaRedPacketStruct.status) == null || pitayaRedPacketStruct == null) {
            return null;
        }
        return pitayaRedPacketStruct.id;
    }

    public static final Integer LIZLLL(Aweme aweme) {
        InteractStickerStruct flashMobSticker;
        FlashMobInfoStruct flashMobInfoStruct;
        PitayaRedPacketStruct pitayaRedPacketStruct;
        String str;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (!FlashMobFeedExperiment.enable() || (flashMobSticker = InteractStickerStructExtKt.getFlashMobSticker(aweme)) == null || (flashMobInfoStruct = flashMobSticker.flashMobInfo) == null || (pitayaRedPacketStruct = flashMobInfoStruct.pitayaRedPacketInfo) == null || (str = pitayaRedPacketStruct.id) == null || str.length() == 0 || pitayaRedPacketStruct == null || Integer.valueOf(pitayaRedPacketStruct.status) == null || pitayaRedPacketStruct == null) {
            return null;
        }
        return Integer.valueOf(pitayaRedPacketStruct.status);
    }

    public static final String LIZ(List<? extends User> list) {
        if (list == null || list.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            sb.append(((User) obj).getSecUid());
            if (i != list.size() - 1) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            i = i2;
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final boolean LJI(VideoPublishEditModel videoPublishEditModel) {
        List<EditVideoSegment> videoList;
        EditVideoSegment editVideoSegment;
        List<ImageEditBean> imageAlbumItems;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if (videoPublishEditModel.isImageEditMode()) {
            ImageAlbumData imageAlbumData = videoPublishEditModel.getImageAlbumData();
            if (imageAlbumData == null || (imageAlbumItems = imageAlbumData.getImageAlbumItems()) == null || !(!imageAlbumItems.isEmpty())) {
                return false;
            }
            return true;
        }
        EditPreviewInfo previewInfo = videoPublishEditModel.getPreviewInfo();
        if (previewInfo == null || (videoList = previewInfo.getVideoList()) == null || (editVideoSegment = (EditVideoSegment) CollectionsKt___CollectionsKt.firstOrNull((List) videoList)) == null || editVideoSegment.getVideoPath().length() <= 0 || videoPublishEditModel.getTranscodingModel().getOutputWidth() <= 0 || videoPublishEditModel.getTranscodingModel().getOutputHeight() <= 0) {
            return false;
        }
        return true;
    }

    public static final void LJ(VideoPublishEditModel videoPublishEditModel, String videoPath) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        MediaModel mediaModel = new MediaModel(0L);
        C2268221DjV.LIZ().LJJJJLL().initVESDK();
        videoPublishEditModel.setNewVersion(3);
        mediaModel.setFileLocalUriPath(videoPath);
        C757410Tge c757410TgeLJIILJJIL = FileMetaInfoQueryManager.LJIILJJIL(14, videoPath, true);
        int i = c757410TgeLJIILJJIL.LJI;
        if (i >= 0) {
            mediaModel.setDuration(i);
            mediaModel.setWidth(c757410TgeLJIILJJIL.LJ);
            mediaModel.setHeight(c757410TgeLJIILJJIL.LJFF);
            mediaModel.setLatitude(c757410TgeLJIILJJIL.LIZLLL);
            mediaModel.setLongitude(c757410TgeLJIILJJIL.LIZJ);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new VideoSegment(mediaModel));
        Workspace mWorkspace = C1FEZ.LIZ();
        videoPublishEditModel.mWorkspace = mWorkspace;
        Intrinsics.checkNotNullExpressionValue(mWorkspace, "mWorkspace");
        videoPublishEditModel.setPreviewInfo(C0SB9.LIZ(true, mWorkspace, arrayList, new long[]{-1, -1}));
        videoPublishEditModel.getTranscodingModel().setOutputHeight(videoPublishEditModel.getPreviewInfo().getVideoList().get(0).getVideoFileInfo().getHeight());
        videoPublishEditModel.getTranscodingModel().setOutputWidth(videoPublishEditModel.getPreviewInfo().getVideoList().get(0).getVideoFileInfo().getWidth());
        videoPublishEditModel.mVideoCanvasHeight = videoPublishEditModel.getTranscodingModel().getOutputHeight();
        videoPublishEditModel.mVideoCanvasWidth = videoPublishEditModel.getTranscodingModel().getOutputWidth();
        if (videoPublishEditModel.getPreviewInfo().getVideoList().get(0).getVideoCutInfo() != null) {
            VideoCutInfo videoCutInfo = videoPublishEditModel.getPreviewInfo().getVideoList().get(0).getVideoCutInfo();
            Intrinsics.checkNotNull(videoCutInfo);
            long end = videoCutInfo.getEnd();
            VideoCutInfo videoCutInfo2 = videoPublishEditModel.getPreviewInfo().getVideoList().get(0).getVideoCutInfo();
            Intrinsics.checkNotNull(videoCutInfo2);
            float start = end - videoCutInfo2.getStart();
            VideoCutInfo videoCutInfo3 = videoPublishEditModel.getPreviewInfo().getVideoList().get(0).getVideoCutInfo();
            Intrinsics.checkNotNull(videoCutInfo3);
            videoPublishEditModel.setVideoLength((int) (start / videoCutInfo3.getSpeed()));
        }
        videoPublishEditModel.getPreviewInfo().setPreviewVideoLength((int) mediaModel.getDuration());
        videoPublishEditModel.getEditImportModel().setVideoCount(1);
    }
}
