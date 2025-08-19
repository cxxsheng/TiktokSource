package X;

import android.graphics.Bitmap;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.frame_extract.model.MediaExtractResult;
import com.ss.android.ugc.aweme.frame_extract.model.MediaInfo;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.property.UploadExtractFrameNewRatioConfig;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.xray.frame.cache.FrameCacheManager;
import com.ss.android.vesdk.VEUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.UUID;
import kotlin.Result;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0jgY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1294630jgY {
    public final MediaInfo LIZ;
    public final boolean LIZIZ;

    public final Object LIZ(ContinuationImpl continuationImpl) throws IOException {
        int iLIZJ;
        boolean z;
        String strLIZJ;
        int iConvertRGBAToIMG;
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuationImpl));
        String rgbaFile = this.LIZ.getPath();
        boolean z2 = false;
        if (StringsKt__StringsJVMKt.endsWith$default(rgbaFile, "rgba", false, 2, null)) {
            if (!this.LIZIZ) {
                File file = FrameCacheManager.LIZ;
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                Intrinsics.checkNotNullParameter(rgbaFile, "rgbaFile");
                try {
                    C1294610jgW c1294610jgWLJ = FrameCacheManager.LIZ().LJ(string);
                    c1294610jgWLJ.LIZ().write(0);
                    if (c1294610jgWLJ.LIZIZ) {
                        c1294610jgWLJ.LIZJ.LIZIZ(c1294610jgWLJ, false);
                        c1294610jgWLJ.LIZJ.LJIILLIIL(c1294610jgWLJ.LIZ.LIZ);
                    } else {
                        c1294610jgWLJ.LIZJ.LIZIZ(c1294610jgWLJ, true);
                    }
                    C1294590jgU c1294590jgULIZ = FrameCacheManager.LIZ();
                    synchronized (c1294590jgULIZ) {
                        c1294590jgULIZ.LIZ();
                        c1294590jgULIZ.LJIJ();
                        c1294590jgULIZ.h.flush();
                    }
                    strLIZJ = FrameCacheManager.LIZ().LJFF(string);
                    ToolsLogBusiness.FeatureAnalysis featureAnalysis = ToolsLogBusiness.FeatureAnalysis.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("storeRgbaFile 抽帧File Path: ");
                    sb.append(strLIZJ);
                    sb.append(" 文件是否存在： ");
                    sb.append(new File(strLIZJ).exists());
                    ToolsLogUtil.i(featureAnalysis, StringBuilderCache.release(sb));
                    iConvertRGBAToIMG = VEUtils.ConvertRGBAToIMG(rgbaFile, strLIZJ, VEUtils.Resolution.RES_720P, VEUtils.ImgType.Img_jpeg);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("storeRgbaFile ConvertRGBAToIMG: ");
                    sb2.append(iConvertRGBAToIMG);
                    sb2.append(' ');
                    ToolsLogUtil.i(featureAnalysis, StringBuilderCache.release(sb2));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xra.fra2.ca.fra11", "sto1rgfi", "java/lang/Exception", ProfileManager.VERSION);
                    ToolsLogBusiness.FeatureAnalysis featureAnalysis2 = ToolsLogBusiness.FeatureAnalysis.INSTANCE;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("storeRgbaFile failed msg: ");
                    sb3.append(e.getMessage());
                    sb3.append(" stack: ");
                    sb3.append(Log.getStackTraceString(e));
                    ToolsLogUtil.e(featureAnalysis2, StringBuilderCache.release(sb3));
                }
                if (iConvertRGBAToIMG != 0) {
                    strLIZJ = null;
                }
                ToolsLogBusiness.FeatureAnalysis featureAnalysis3 = ToolsLogBusiness.FeatureAnalysis.INSTANCE;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("ImageFrameExtractTask storeRgbaFile result: ");
                sb4.append(strLIZJ);
                ToolsLogUtil.i(featureAnalysis3, StringBuilderCache.release(sb4));
            } else {
                File file2 = FrameCacheManager.LIZ;
                String string2 = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                Intrinsics.checkNotNullParameter(rgbaFile, "rgbaFile");
                try {
                    strLIZJ = C1898770zOy.LJIIJ(C1FNK.LJFF.LIZ).getAbsolutePath() + File.separator + string2 + ".jpg";
                    FileOutputStream fileOutputStreamLJFF = C1898770zOy.LJFF(strLIZJ);
                    fileOutputStreamLJFF.write(0);
                    fileOutputStreamLJFF.close();
                    int iConvertRGBAToIMG2 = VEUtils.ConvertRGBAToIMG(rgbaFile, strLIZJ, VEUtils.Resolution.RES_720P, VEUtils.ImgType.Img_jpeg);
                    ToolsLogUtil.i(ToolsLogBusiness.FeatureAnalysis.INSTANCE, "storeRgbaFile ConvertRGBAToIMG: " + iConvertRGBAToIMG2 + ' ');
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.xra.fra2.ca.fra11", "storeRgbaDirect", "java/lang/Exception", ProfileManager.VERSION);
                    ToolsLogUtil.e(ToolsLogBusiness.FeatureAnalysis.INSTANCE, "storeRgbaDirect failed msg: " + e2.getMessage() + " stack: " + Log.getStackTraceString(e2));
                }
                ToolsLogBusiness.FeatureAnalysis featureAnalysis32 = ToolsLogBusiness.FeatureAnalysis.INSTANCE;
                StringBuilder sb42 = StringBuilderCache.get();
                sb42.append("ImageFrameExtractTask storeRgbaFile result: ");
                sb42.append(strLIZJ);
                ToolsLogUtil.i(featureAnalysis32, StringBuilderCache.release(sb42));
            }
        } else {
            if (this.LIZ.getExtractConfig().getCustomExtractStrategy()) {
                iLIZJ = this.LIZ.getExtractConfig().getTargetSize();
            } else if (C1294640jgZ.LIZ()) {
                iLIZJ = UploadExtractFrameNewRatioConfig.LIZ().LIZJ();
            } else {
                iLIZJ = 432;
            }
            if (this.LIZ.getExtractConfig().getSizeMode() != 0 && !C1294640jgZ.LIZ()) {
                z = false;
            } else {
                z = true;
            }
            Bitmap bitmapLJFF = C1880080yup.LJFF(iLIZJ, rgbaFile, z);
            if (bitmapLJFF != null) {
                if (!this.LIZIZ) {
                    File file3 = FrameCacheManager.LIZ;
                    String string3 = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                    strLIZJ = FrameCacheManager.LIZIZ(bitmapLJFF, string3);
                } else {
                    File file4 = FrameCacheManager.LIZ;
                    String string4 = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
                    strLIZJ = FrameCacheManager.LIZJ(bitmapLJFF, string4);
                }
            } else {
                strLIZJ = null;
            }
            ToolsLogBusiness.FeatureAnalysis featureAnalysis4 = ToolsLogBusiness.FeatureAnalysis.INSTANCE;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("ImageFrameExtractTask storeBitmap result: ");
            sb5.append(strLIZJ);
            sb5.append(" bitmapIsNull: ");
            if (bitmapLJFF == null) {
                z2 = true;
            }
            sb5.append(z2);
            ToolsLogUtil.i(featureAnalysis4, StringBuilderCache.release(sb5));
        }
        if (strLIZJ != null) {
            MediaExtractResult mediaExtractResult = new MediaExtractResult(new ArrayList(), new ArrayList(), null);
            mediaExtractResult.getMedias().add(this.LIZ);
            mediaExtractResult.getExtractImages().add(strLIZJ);
            Result.m1866constructorimpl(mediaExtractResult);
            safeContinuation.resumeWith(mediaExtractResult);
        } else {
            Result.m1866constructorimpl(null);
            safeContinuation.resumeWith(null);
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuationImpl);
        }
        return orThrow;
    }

    public C1294630jgY(MediaInfo mediaInfo, boolean z) {
        Intrinsics.checkNotNullParameter(mediaInfo, "mediaInfo");
        this.LIZ = mediaInfo;
        this.LIZIZ = z;
    }
}
