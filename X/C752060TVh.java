package X;

import O.O;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.editSticker.model.CoverPublishModel;
import com.ss.android.ugc.aweme.shortvideo.UploadImageConfig;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.bduploader.BDImageInfo;
import com.ss.bduploader.BDImageUploader;
import com.ss.ugc.aweme.creative.CoverClipParams;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TVh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C752060TVh extends AbstractC753880Tax {
    @Override // X.AbstractC753880Tax
    public final String LIZLLL() {
        return "InfiniCoverOriginUploadTask";
    }

    @Override // X.AbstractC753880Tax
    public final void LJIIIIZZ(BDImageUploader uploader, UploadImageConfig imageConfig) {
        Intrinsics.checkNotNullParameter(uploader, "uploader");
        Intrinsics.checkNotNullParameter(imageConfig, "imageConfig");
    }

    @Override // X.AbstractC753880Tax
    public final void LJI(C0R93 nodeCallback, BDImageInfo info) {
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        Intrinsics.checkNotNullParameter(info, "info");
        String mImageTosKey = info.mImageTosKey;
        Intrinsics.checkNotNullExpressionValue(mImageTosKey, "mImageTosKey");
        nodeCallback.LIZIZ(new C0TGY(mImageTosKey), false);
    }

    @Override // X.AbstractC753880Tax
    public final String LJ(CoverPublishModel coverPublishModel, CreationData creationData) {
        String previewCoverOriginPath;
        float f;
        Intrinsics.checkNotNullParameter(coverPublishModel, "coverPublishModel");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CoverClipParams coverClipParams = creationData.getNleCoverEditDraftModel().getCoverClipParams();
        if (coverClipParams == null || (previewCoverOriginPath = coverClipParams.getPreviewCoverOriginPath()) == null) {
            previewCoverOriginPath = "";
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(previewCoverOriginPath, options);
        int i = options.outWidth;
        int i2 = options.outHeight;
        int iMax = Math.max(i, i2);
        if (iMax > 1024) {
            f = 1024 / iMax;
        } else {
            f = 1.0f;
        }
        options.inJustDecodeBounds = false;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(previewCoverOriginPath, options), (int) (i * f), (int) (i2 * f), true);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(...)");
        File file = new File(previewCoverOriginPath);
        String nameWithoutExtension = FilesKt__UtilsKt.getNameWithoutExtension(file);
        String extension = FilesKt__UtilsKt.getExtension(file);
        new StringBuilder();
        String path = new File(file.getParent(), O.C(nameWithoutExtension, "_compressed.", extension)).getPath();
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(path));
            Throwable th = null;
            try {
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                CloseableKt.closeFinally(fileOutputStream, null);
            } finally {
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wa.inf.tas.com.inf45", "gcom3impat", "java/io/IOException", ProfileManager.VERSION);
        }
        if (path != null) {
            return path;
        }
        return previewCoverOriginPath;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0087  */
    @Override // X.AbstractC753880Tax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJFF(com.ss.android.ugc.aweme.editSticker.model.CoverPublishModel r10, com.ss.android.ugc.aweme.shortvideo.infini.CreationData r11) {
        /*
            r9 = this;
            java.lang.String r0 = "coverPublishModel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "creationData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            com.ss.ugc.aweme.creative.NleCoverEditDraftModel r0 = r11.getNleCoverEditDraftModel()
            com.ss.ugc.aweme.creative.CoverClipParams r0 = r0.getCoverClipParams()
            r8 = 0
            if (r0 == 0) goto L19
            java.lang.String r8 = r0.getPreviewCoverOriginPath()
        L19:
            com.ss.ugc.aweme.creative.NleCoverEditDraftModel r0 = r11.getNleCoverEditDraftModel()
            com.ss.ugc.aweme.creative.CoverClipParams r0 = r0.getCoverClipParams()
            r3 = 0
            if (r0 == 0) goto L89
            boolean r7 = r0.getPreviewCoverFromAlbum()
        L28:
            com.ss.ugc.aweme.creative.NleCoverEditDraftModel r0 = r11.getNleCoverEditDraftModel()
            com.ss.ugc.aweme.creative.CoverClipParams r0 = r0.getCoverClipParams()
            if (r0 == 0) goto L87
            java.util.List r6 = r0.getPreviewClipRect()
            if (r6 == 0) goto L87
            java.lang.Object r0 = r6.get(r3)
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            int r5 = (int) r0
            r4 = 1
            if (r6 == 0) goto L83
            java.lang.Object r0 = r6.get(r4)
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            int r2 = (int) r0
            r0 = 2
            java.lang.Object r0 = r6.get(r0)
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            int r1 = (int) r0
            r0 = 3
            java.lang.Object r0 = r6.get(r0)
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            int r0 = (int) r0
        L69:
            if (r5 != 0) goto L71
            if (r2 != 0) goto L71
            if (r1 != r4) goto L71
            if (r0 == r4) goto L87
        L71:
            r0 = 1
        L72:
            if (r7 == 0) goto L81
            if (r0 == 0) goto L81
            r1 = 1
        L77:
            boolean r0 = com.ss.android.ugc.tools.utils.FileUtils.LIZJ(r8)
            if (r0 == 0) goto L80
            if (r1 == 0) goto L80
            r3 = 1
        L80:
            return r3
        L81:
            r1 = 0
            goto L77
        L83:
            r2 = 0
            r1 = 1
            r0 = 1
            goto L69
        L87:
            r0 = 0
            goto L72
        L89:
            r7 = 0
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C752060TVh.LJFF(com.ss.android.ugc.aweme.editSticker.model.CoverPublishModel, com.ss.android.ugc.aweme.shortvideo.infini.CreationData):boolean");
    }
}
