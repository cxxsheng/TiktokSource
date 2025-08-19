package X;

import android.graphics.Bitmap;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tgs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C757550Tgs {
    public static final C757550Tgs LIZ = new C757550Tgs();
    public static Bitmap LIZIZ;

    public static void LIZ() {
        Bitmap bitmap = LIZIZ;
        if (bitmap != null) {
            bitmap.recycle();
        }
        LIZIZ = null;
    }

    public static Bitmap LIZIZ(String str) {
        Bitmap bitmap = LIZIZ;
        if (bitmap != null) {
            Intrinsics.checkNotNull(bitmap);
            if (!bitmap.isRecycled()) {
                return LIZIZ;
            }
        }
        if (str != null && str.length() != 0) {
            return C421910GZm.LIZ(400, new File(str));
        }
        return null;
    }

    public static Bitmap LIZJ(VideoPublishEditModel model) {
        boolean z;
        String strFirstPath;
        Intrinsics.checkNotNullParameter(model, "model");
        if (!VideoPublishEditModelExt.LJIL(model)) {
            return null;
        }
        Bitmap bitmap = LIZIZ;
        if (bitmap != null) {
            Intrinsics.checkNotNull(bitmap);
            if (!bitmap.isRecycled()) {
                return LIZIZ;
            }
        }
        String previewPath = model.getSlideImageTemplateModel().getPreviewPath();
        if (previewPath != null && previewPath.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            Bitmap bitmapLIZ = C421910GZm.LIZ(400, new File(previewPath));
            LIZIZ = bitmapLIZ;
            return bitmapLIZ;
        }
        CanvasVideoData canvasVideoData = model.canvasVideoData;
        if (canvasVideoData == null || (strFirstPath = canvasVideoData.firstPath()) == null || strFirstPath.length() == 0) {
            return null;
        }
        Bitmap bitmapLIZ2 = C421910GZm.LIZ(400, new File(strFirstPath));
        LIZIZ = bitmapLIZ2;
        return bitmapLIZ2;
    }
}
