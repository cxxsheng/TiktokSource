package X;

import com.ss.android.ugc.aweme.services.publish.PublishOutput;
import com.ss.android.ugc.aweme.shortvideo.AVUploadMiscInfoStruct;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TES, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TES {
    public static final PublishOutput LIZ(VideoPublishEditModel videoPublishEditModel) {
        String str;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        String creationId = videoPublishEditModel.getEditContextModel().getCreationId();
        String contactVideoPathAsKey = videoPublishEditModel.getContactVideoPathAsKey();
        String str2 = videoPublishEditModel.musicId;
        boolean zIsCommerceMusic = videoPublishEditModel.getEditMusicModel().isCommerceMusic();
        boolean zIsOriginalSound = videoPublishEditModel.getEditMusicModel().isOriginalSound();
        String stickers = videoPublishEditModel.getStickers();
        AVUploadMiscInfoStruct aVUploadMiscInfoStruct = videoPublishEditModel.uploadMiscInfoStruct;
        if (aVUploadMiscInfoStruct != null) {
            str = aVUploadMiscInfoStruct.mvThemeId;
        } else {
            str = null;
        }
        return new PublishOutput(creationId, contactVideoPathAsKey, str2, zIsCommerceMusic, zIsOriginalSound, stickers, str, videoPublishEditModel.poiIdsFromZipUri, videoPublishEditModel.savedLocation, videoPublishEditModel.getMicroAppId());
    }
}
