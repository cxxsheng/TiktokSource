package X;

import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S5w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C719970S5w {
    public static final boolean LIZ(VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        AVMusic aVMusic = C701690RXo.LJ().LIZ;
        if (videoPublishEditModel.isMvThemeVideoType() && !videoPublishEditModel.getEditContextModel().isPhotoMvMode()) {
            return true;
        }
        if ((!videoPublishEditModel.fromDraft() && videoPublishEditModel.enableMusicSyncMode()) || (videoPublishEditModel.fromDraft() && videoPublishEditModel.musicSyncMode())) {
            return true;
        }
        if (videoPublishEditModel.getEditContextModel().getRecordMode() == 1 && !videoPublishEditModel.fromDraft()) {
            return false;
        }
        if (videoPublishEditModel.isImageEditMode() && aVMusic != null && aVMusic.musicType == MusicModel.MusicType.LOCAL.ordinal()) {
            return false;
        }
        if ((!VideoPublishEditModelExtKt.LIZLLL(videoPublishEditModel) || !videoPublishEditModel.getEditMusicModel().isLazyGetStreamMusicUrl()) && aVMusic != null) {
            return true;
        }
        return false;
    }
}
