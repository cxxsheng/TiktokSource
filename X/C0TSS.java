package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.videoquality.meta.VideoQualityCodecParam;
import com.ss.android.ugc.aweme.videoquality.meta.VideoQualityCompileParam;
import com.ss.android.ugc.aweme.videoquality.model.CompileConfigResolution;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0TSS, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TSS {
    public static final /* synthetic */ int LIZ = 0;

    public static int[] LIZ(VideoPublishEditModel model) {
        int i;
        String resolution;
        Intrinsics.checkNotNullParameter(model, "model");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[VideoOutputSizeUtils:getABTestOutputSize] DynamicCompileParam model.publishModel.isEditPageSaveLocal: ");
        sb.append(model.getPublishModel().isEditPageSaveLocal());
        C756600TfL.LIZLLL(StringBuilderCache.release(sb));
        VideoQualityCompileParam videoQualityCompileParamLIZ = C756620TfN.LIZ();
        if (videoQualityCompileParamLIZ != null) {
            VideoQualityCodecParam codec_param = videoQualityCompileParamLIZ.getCodec_param();
            if (codec_param != null) {
                resolution = codec_param.getResolution();
            } else {
                resolution = null;
            }
            if (!model.getPublishModel().isEditPageSaveLocal() && StringUtilsKt.isNonNullOrEmpty(resolution)) {
                return C704590Rde.LJIIL(resolution);
            }
        }
        int iLIZ = C3163014k.LIZ();
        int iLIZ2 = C705060ReP.LIZ();
        boolean zLIZLLL = C0TA7.LIZLLL(model);
        if (zLIZLLL && iLIZ2 >= 0) {
            i = iLIZ2;
        } else {
            i = iLIZ;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[VideoOutputSizeUtils:getABTestOutputSize] targetIndex: ");
        sb2.append(i);
        sb2.append(", normalIndex: ");
        sb2.append(iLIZ);
        sb2.append(", hqIndex: ");
        sb2.append(iLIZ2);
        sb2.append(", isHQEnabled: ");
        sb2.append(zLIZLLL);
        C756600TfL.LIZLLL(StringBuilderCache.release(sb2));
        return C704590Rde.LJ(i);
    }

    public static CompileConfigResolution LIZIZ(int i, int i2, int i3, int i4) {
        boolean z;
        int i5;
        if (i > i2) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[VideoOutputSizeUtils:getCompareSize] isLandscape: ");
        sb.append(z);
        sb.append(", sourceWidth: ");
        sb.append(i);
        sb.append(", sourceHeight: ");
        sb.append(i2);
        sb.append(", abTestOutputWidth: ");
        sb.append(i3);
        sb.append(", abTestOutputWidth: ");
        sb.append(i4);
        C756600TfL.LIZLLL(StringBuilderCache.release(sb));
        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(i, i2);
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(i, i2);
        float f = iCoerceAtLeast / iCoerceAtMost;
        int iCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast(i3, i4);
        int iCoerceAtMost2 = RangesKt___RangesKt.coerceAtMost(i3, i4);
        if (iCoerceAtMost2 == 1080) {
            i5 = 1100;
        } else {
            i5 = iCoerceAtMost2;
        }
        if (iCoerceAtLeast > iCoerceAtLeast2 || iCoerceAtMost > i5) {
            if (iCoerceAtLeast * iCoerceAtMost2 >= iCoerceAtMost * iCoerceAtLeast2) {
                iCoerceAtMost = (int) (iCoerceAtLeast2 / f);
                iCoerceAtLeast = iCoerceAtLeast2;
            } else {
                iCoerceAtLeast = (int) (iCoerceAtMost2 * f);
                iCoerceAtMost = iCoerceAtMost2;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[VideoOutputSizeUtils:getCompareSize] maxSourceValue: ");
        sb2.append(iCoerceAtLeast);
        sb2.append(", minSourceValue: ");
        sb2.append(iCoerceAtMost);
        C756600TfL.LIZLLL(StringBuilderCache.release(sb2));
        if (z) {
            return new CompileConfigResolution(iCoerceAtLeast, iCoerceAtMost);
        }
        return new CompileConfigResolution(iCoerceAtMost, iCoerceAtLeast);
    }
}
