package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackSyntheticData;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TMG, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TMG {
    public static final /* synthetic */ int LIZ = 0;

    public static C0TMH LIZIZ(InfiniPackData packData) {
        Intrinsics.checkNotNullParameter(packData, "packData");
        Pair pair = TuplesKt.to(Integer.valueOf(((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) packData.getOriginDataList())).getRotatedWidth()), Integer.valueOf(((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) packData.getOriginDataList())).getRotatedHeight()));
        if (packData.getSyntheticData().is4To3Mode()) {
            int iIntValue = ((Number) pair.getFirst()).intValue();
            int iIntValue2 = ((Number) pair.getSecond()).intValue();
            float f = iIntValue;
            if (f / iIntValue2 < 0.75f) {
                iIntValue2 = (int) (f / 0.75f);
            }
            return new C0TMH(TuplesKt.to(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2)), pair);
        }
        return null;
    }

    public static C0TMH LIZ(Pair sourceSize, InfiniPackSyntheticData syntheticData, Pair upSamplingSize, Pair downSamplingSize) {
        boolean z;
        String str;
        int[] iArr;
        Pair pair;
        Pair pair2;
        Intrinsics.checkNotNullParameter(sourceSize, "sourceSize");
        Intrinsics.checkNotNullParameter(syntheticData, "syntheticData");
        Intrinsics.checkNotNullParameter(upSamplingSize, "upSamplingSize");
        Intrinsics.checkNotNullParameter(downSamplingSize, "downSamplingSize");
        Pair pair3 = TuplesKt.to(sourceSize.getFirst(), sourceSize.getSecond());
        int iIntValue = ((Number) pair3.getFirst()).intValue();
        int iIntValue2 = ((Number) pair3.getSecond()).intValue();
        ToolsLogBusiness.InfiniWYSWYG infiniWYSWYG = ToolsLogBusiness.InfiniWYSWYG.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("calculateOutputSize: exportSizeType: ");
        sb.append(syntheticData.getExportSizeType());
        sb.append(" source (");
        sb.append(iIntValue);
        sb.append(", ");
        sb.append(iIntValue2);
        sb.append("), upSample ");
        sb.append(upSamplingSize);
        sb.append(" , downSample ");
        sb.append(downSamplingSize);
        C1G59.LJIILIIL(infiniWYSWYG, StringBuilderCache.release(sb));
        boolean z2 = false;
        if (syntheticData.getExportSizeType() != 1 && syntheticData.getExportSizeType() != 3 && !syntheticData.getUseCanvasSize()) {
            iArr = new int[]{iIntValue, iIntValue2};
        } else {
            int previewDrawHeight = (int) (syntheticData.getPreviewDrawHeight() * (iIntValue / new int[]{syntheticData.getPreviewDrawWidth(), syntheticData.getPreviewDrawHeight()}[0]));
            if (Math.abs(previewDrawHeight - iIntValue2) <= 8 && previewDrawHeight >= 8 && iIntValue2 >= 8) {
                z = true;
                previewDrawHeight = iIntValue2;
            } else {
                z = false;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("calculateOutputSize: canvas(");
            sb2.append(syntheticData.getCanvasWidthOnSurface());
            sb2.append(", ");
            sb2.append(syntheticData.getCanvasHeightOnSurface());
            sb2.append("), original(");
            sb2.append(syntheticData.getOriginalWidthOnSurface());
            sb2.append(", ");
            sb2.append(syntheticData.getOriginalHeightOnSurface());
            sb2.append("), calculated(");
            sb2.append(iIntValue);
            sb2.append(", ");
            sb2.append(previewDrawHeight);
            sb2.append('[');
            if (z) {
                str = "fixed";
            } else {
                str = "no_fix";
            }
            sb2.append(str);
            sb2.append("]),  exportType ");
            sb2.append(syntheticData.getExportSizeType());
            C1G59.LJIILIIL(infiniWYSWYG, StringBuilderCache.release(sb2));
            iArr = new int[]{iIntValue, previewDrawHeight};
        }
        int i = iArr[0];
        int i2 = iArr[1];
        if (i > i2) {
            z2 = true;
        }
        int iMax = Math.max(i, i2);
        int iMin = Math.min(i, i2);
        float f = iMax / iMin;
        int iMax2 = Math.max(((Number) downSamplingSize.getFirst()).intValue(), ((Number) downSamplingSize.getSecond()).intValue());
        int iMin2 = Math.min(((Number) downSamplingSize.getFirst()).intValue(), ((Number) downSamplingSize.getSecond()).intValue());
        if (iMin2 == 1080) {
            iMin2 = 1100;
        }
        int iMax3 = Math.max(((Number) upSamplingSize.getFirst()).intValue(), ((Number) upSamplingSize.getSecond()).intValue());
        int iMin3 = Math.min(((Number) upSamplingSize.getFirst()).intValue(), ((Number) upSamplingSize.getSecond()).intValue());
        if (iMax <= iMax2 && iMin <= iMin2) {
            if (iMin < iMin3) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("calculateOutputSize: upsampling source(");
                sb3.append(iMax);
                sb3.append(", ");
                sb3.append(iMin);
                sb3.append(") to min(");
                sb3.append(iMax3);
                sb3.append(", ");
                sb3.append(iMin3);
                sb3.append("), isLandScape ");
                sb3.append(z2);
                C1G59.LJIILIIL(infiniWYSWYG, StringBuilderCache.release(sb3));
                if (f < 1.0f) {
                    pair = TuplesKt.to(Integer.valueOf((int) (iMin3 / f)), Integer.valueOf(iMin3));
                } else {
                    pair = TuplesKt.to(Integer.valueOf((int) (iMin3 * f)), Integer.valueOf(iMin3));
                }
            } else {
                pair = TuplesKt.to(Integer.valueOf(iMax), Integer.valueOf(iMin));
            }
        } else {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("calculateOutputSize: downsampling source(");
            sb4.append(iMax);
            sb4.append(", ");
            sb4.append(iMin);
            sb4.append(") to max(");
            sb4.append(iMax2);
            sb4.append(", ");
            sb4.append(iMin2);
            sb4.append("), isLandScape ");
            sb4.append(z2);
            C1G59.LJIILIIL(infiniWYSWYG, StringBuilderCache.release(sb4));
            if (iMax * iMin2 >= iMin * iMax2) {
                pair = TuplesKt.to(Integer.valueOf(iMax2), Integer.valueOf((int) (iMax2 / f)));
            } else {
                pair = TuplesKt.to(Integer.valueOf((int) (iMin2 * f)), Integer.valueOf(iMin2));
            }
        }
        int iIntValue3 = ((Number) pair.getFirst()).intValue();
        int iIntValue4 = ((Number) pair.getSecond()).intValue();
        if (z2) {
            pair2 = TuplesKt.to(Integer.valueOf(iIntValue3), Integer.valueOf(iIntValue4));
        } else {
            pair2 = TuplesKt.to(Integer.valueOf(iIntValue4), Integer.valueOf(iIntValue3));
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("calculateOutputSize: result ");
        sb5.append(pair2);
        C1G59.LJIILIIL(infiniWYSWYG, StringBuilderCache.release(sb5));
        if ((Math.abs(((Number) pair2.getFirst()).intValue() - i) <= 8 || Math.abs(((Number) pair2.getSecond()).intValue() - i2) <= 8) && Math.abs((((Number) pair2.getFirst()).floatValue() / ((Number) pair2.getSecond()).intValue()) - (i / i2)) < 0.001f) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("calculateOutputSize: result Fixed ");
            sb6.append(i);
            sb6.append(',');
            sb6.append(i2);
            C1G59.LJIILIIL(infiniWYSWYG, StringBuilderCache.release(sb6));
            return new C0TMH(TuplesKt.to(Integer.valueOf(i), Integer.valueOf(i2)), TuplesKt.to(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2)), TuplesKt.to(Integer.valueOf(i), Integer.valueOf(i2)), upSamplingSize, downSamplingSize);
        }
        return new C0TMH(pair2, TuplesKt.to(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2)), TuplesKt.to(Integer.valueOf(i), Integer.valueOf(i2)), upSamplingSize, downSamplingSize);
    }
}
