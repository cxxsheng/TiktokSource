package X;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoImageMixFastImportData;
import com.ss.android.ugc.aweme.staticimage.StaticImageVideoContext;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TOX, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TOX {
    public static final String LIZ(AwemeDraft awemeDraft) {
        StaticImageVideoContext staticImageVideoContextLLFF;
        String imagePath;
        Intrinsics.checkNotNullParameter(awemeDraft, "<this>");
        String strLLIILII = awemeDraft.LLIILII();
        if (strLLIILII != null && strLLIILII.length() != 0 && new File(awemeDraft.LLIILII()).exists()) {
            imagePath = awemeDraft.LLIILII();
        } else {
            if (awemeDraft.LLJJJ()) {
                MvCreateVideoData mvCreateVideoDataLJLI = awemeDraft.LJLI();
                if (mvCreateVideoDataLJLI != null) {
                    imagePath = mvCreateVideoDataLJLI.videoCoverImgPath;
                }
            } else if (awemeDraft.LLJJIJIIJIL()) {
                imagePath = awemeDraft.LJJLJ();
            } else if (awemeDraft.LLJILJIL() && awemeDraft.LLJJIJI()) {
                VideoImageMixFastImportData videoImageMixFastImportDataLLIILZL = awemeDraft.LLIILZL();
                if (videoImageMixFastImportDataLLIILZL != null) {
                    imagePath = videoImageMixFastImportDataLLIILZL.getCoverPath();
                }
            } else if (awemeDraft.LLJJL() && (staticImageVideoContextLLFF = awemeDraft.LLFF()) != null) {
                imagePath = staticImageVideoContextLLFF.getImagePath();
            }
            return "";
        }
        if (imagePath == null) {
            return "";
        }
        return imagePath;
    }
}
