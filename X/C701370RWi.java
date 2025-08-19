package X;

import android.content.Intent;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.model.RecordScene;
import com.ss.android.ugc.aweme.sticker.model.BackgroundVideo;
import com.ss.android.ugc.aweme.sticker.model.FaceStickerBean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RWi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C701370RWi {
    public static void LIZIZ(ShortVideoContext shortVideoContext, boolean z) {
        EditReportModel editReportModel;
        String str;
        if (shortVideoContext != null && (editReportModel = shortVideoContext.getEditReportModel()) != null) {
            if (z) {
                str = "shoot";
            } else {
                str = "upload";
            }
            editReportModel.setContentSource(str);
            if (shortVideoContext.LJIIJJI().isOpen()) {
                editReportModel.setContentType("live_photo");
            } else {
                editReportModel.setContentType("slideshow");
            }
        }
    }

    public static void LIZ(ShortVideoContext shortVideoContext, Intent intent, boolean z, FaceStickerBean faceStickerBean) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (z) {
            shortVideoContext.getClass();
            String extra = null;
            intent.putExtra("recommend_sticker_according_to_music_id", (String) null);
            int iLJ = shortVideoContext.G;
            if (iLJ == 0) {
                iLJ = RecordScene.LJI(shortVideoContext.LIZLLL());
            }
            if (iLJ == 0) {
                if (faceStickerBean != null) {
                    extra = faceStickerBean.getExtra();
                }
                iLJ = C699860RQn.LJ(0, extra, "edit_page_button_style");
            }
            intent.putExtra("edit_page_button_style", iLJ);
            if (!C676810QZw.LIZ(shortVideoContext.x4)) {
                intent.putStringArrayListExtra("extra_ar_text", shortVideoContext.x4);
            }
            if (!C676810QZw.LIZ(shortVideoContext.C4)) {
                Intrinsics.checkNotNull(intent.putStringArrayListExtra("extra_sticker_text", shortVideoContext.C4));
            }
            BackgroundVideo backgroundVideo = shortVideoContext.b.u;
            if (backgroundVideo != null) {
                Intrinsics.checkNotNull(backgroundVideo, "null cannot be cast to non-null type android.os.Parcelable");
                intent.putExtra("extra_background_video", (Parcelable) backgroundVideo);
            }
        } else {
            C702560RaN.LJJIIZ(intent, shortVideoContext.LJJIFFI());
            String str = shortVideoContext.B6;
            if (str != null && str.length() != 0) {
                intent.putExtra("image_template_id", shortVideoContext.B6);
            }
        }
        C701330RWe.LJJJJZ(intent, shortVideoContext);
    }
}
