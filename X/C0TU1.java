package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.model.ExtractFramesModel;
import com.ss.android.ugc.aweme.shortvideo.model.FrameItem;
import com.ss.android.ugc.aweme.sticker.model.BackgroundVideo;
import com.ss.android.ugc.aweme.tools.extract.ExtractFrameConfig;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0TU1, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TU1 {
    public final BackgroundVideo LIZ;
    public final C705370Reu LIZIZ;
    public final ExtractFramesModel LIZJ;

    public final void LIZ(Boolean bool, Function2<? super Integer, ? super String, Unit> reportExtractorData) {
        File[] fileArrListFiles;
        Intrinsics.checkNotNullParameter(reportExtractorData, "reportExtractorData");
        boolean zLJIJ = FileAdapterUtils.LJIJ(this.LIZ.getVideoPath(), false);
        int i = !zLJIJ ? 1 : 0;
        String strRelease = this.LIZIZ.LIZIZ;
        Intrinsics.checkNotNull(strRelease);
        String separator = File.separator;
        Intrinsics.checkNotNullExpressionValue(separator, "separator");
        if (!StringsKt__StringsJVMKt.endsWith$default(strRelease, separator, false, 2, null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease);
            sb.append(separator);
            strRelease = StringBuilderCache.release(sb);
        }
        String videoPath = this.LIZ.getVideoPath();
        int iLJ = C751570TTk.LJ((int) this.LIZ.getMaxDuration());
        int[] iArr = new int[iLJ];
        for (int i2 = 0; i2 < iLJ; i2++) {
            iArr[i2] = ExtractFrameConfig.LIZIZ * i2;
        }
        C0GHI c0ghi = C0GHI.LIZIZ;
        String string = Arrays.toString(iArr);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C1G59.LJII(c0ghi, "VideoFetchFrameHelper.getCoverPosition", string);
        int i3 = ExtractFrameConfig.LIZ[0];
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(0);
        sb2.append("extract_frame");
        int iSaveVideoFrames = VEUtils.saveVideoFrames(videoPath, iArr, i3, -1, false, strRelease, StringBuilderCache.release(sb2), 1);
        if (iSaveVideoFrames != 0) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("UploadVideoExtractor-");
            sb3.append("error_code:");
            sb3.append(iSaveVideoFrames);
            sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb3.append("path:");
            sb3.append(this.LIZ.getVideoPath());
            sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb3.append("file_exist:");
            sb3.append(FileUtils.LIZJ(this.LIZ.getVideoPath()));
            sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb3.append("video_cnt:");
            sb3.append(i);
            sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb3.append("pic_cnt:");
            sb3.append(zLJIJ ? 1 : 0);
            String strRelease2 = StringBuilderCache.release(sb3);
            Intrinsics.checkNotNullExpressionValue(strRelease2, "toString(...)");
            C1G59.LIZLLL(C1339120kqJ.LIZIZ, "saveVideoFrames", strRelease2);
            reportExtractorData.invoke(Integer.valueOf(iSaveVideoFrames), strRelease2);
        } else {
            reportExtractorData.invoke(Integer.valueOf(iSaveVideoFrames), "");
        }
        if (Intrinsics.areEqual(bool, Boolean.TRUE) && (fileArrListFiles = new File(strRelease).listFiles()) != null && fileArrListFiles.length != 0) {
            Iterator it = ArrayIteratorKt.iterator(fileArrListFiles);
            while (it.hasNext()) {
                File file = (File) it.next();
                ExtractFramesModel extractFramesModel = this.LIZJ;
                String absolutePath = file.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                extractFramesModel.addFrameAtLastSegment(new FrameItem(absolutePath, 1, -1, false, null, null));
            }
        }
    }

    public C0TU1(BackgroundVideo backgroundVideo, C705370Reu photoPathGenerator, ExtractFramesModel extractFramesModel) {
        Intrinsics.checkNotNullParameter(backgroundVideo, "backgroundVideo");
        Intrinsics.checkNotNullParameter(photoPathGenerator, "photoPathGenerator");
        Intrinsics.checkNotNullParameter(extractFramesModel, "extractFramesModel");
        this.LIZ = backgroundVideo;
        this.LIZIZ = photoPathGenerator;
        this.LIZJ = extractFramesModel;
    }
}
