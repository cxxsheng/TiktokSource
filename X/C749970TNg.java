package X;

import com.ss.ugc.aweme.creative.ImportModel;
import com.ss.ugc.aweme.creative.VideoModel;

/* renamed from: X.0TNg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C749970TNg {
    public static VideoModel LIZ(VideoModel videoModel, ImportModel importModel) {
        boolean zIsFastImport;
        if (videoModel != null) {
            if (importModel != null) {
                zIsFastImport = importModel.isFastImport();
            } else {
                zIsFastImport = false;
            }
            videoModel.setFastImportVideo(zIsFastImport);
            return videoModel;
        }
        return null;
    }
}
