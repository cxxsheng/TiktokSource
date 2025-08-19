package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.ROTATE_DEGREE;
import com.ss.android.vesdk.VERecordData;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RyJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C717400RyJ {
    public static final InfoStickerModel LIZ;

    static {
        InfoStickerModel infoStickerModel = new InfoStickerModel();
        infoStickerModel.stickers = new ArrayList();
        LIZ = infoStickerModel;
    }

    public static final C706740Rh7 LIZIZ(VERecordData vERecordData) {
        int size;
        List<VERecordData.VERecordSegmentData> segmentData;
        int i;
        int i2;
        List<VERecordData.VERecordSegmentData> segmentData2;
        if (vERecordData != null && (segmentData2 = vERecordData.getSegmentData()) != null) {
            size = segmentData2.size();
        } else {
            size = 0;
        }
        String[] strArr = new String[size];
        for (int i3 = 0; i3 < size; i3++) {
            strArr[i3] = "";
        }
        String[] strArr2 = new String[size];
        for (int i4 = 0; i4 < size; i4++) {
            strArr2[i4] = "";
        }
        float[] fArr = new float[size];
        int[] iArr = new int[size];
        int[] iArr2 = new int[size];
        int[] iArr3 = new int[size];
        if (vERecordData != null && (segmentData = vERecordData.getSegmentData()) != null) {
            int i5 = 0;
            for (Object obj : segmentData) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                VERecordData.VERecordSegmentData vERecordSegmentData = (VERecordData.VERecordSegmentData) obj;
                String mVideo = vERecordSegmentData.mVideo;
                Intrinsics.checkNotNullExpressionValue(mVideo, "mVideo");
                strArr[i5] = mVideo;
                String str = vERecordSegmentData.mAudio;
                if (str == null) {
                    str = "";
                }
                strArr2[i5] = str;
                fArr[i5] = vERecordSegmentData.mSpeed;
                ROTATE_DEGREE rotate_degree = vERecordSegmentData.mRotate;
                if (rotate_degree != null && (i2 = C717290Ry8.LIZ[rotate_degree.ordinal()]) != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            if (i2 == 4) {
                                i = 270;
                            } else {
                                throw new NoWhenBranchMatchedException();
                            }
                        } else {
                            i = 180;
                        }
                    } else {
                        i = 90;
                    }
                } else {
                    i = 0;
                }
                iArr[i5] = i;
                iArr2[i5] = (int) vERecordSegmentData.getCutTrimIn();
                iArr3[i5] = (int) vERecordSegmentData.getCutTrimOut();
                i5 = i6;
            }
        }
        C706740Rh7 c706740Rh7 = new C706740Rh7(strArr, strArr2, fArr, iArr, iArr2, iArr3);
        c706740Rh7.n = vERecordData;
        return c706740Rh7;
    }

    public static final String LIZ(String str, String str2, boolean z) {
        long length;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("record path:");
        sb.append(str);
        sb.append(", draft path:");
        sb.append(str2);
        CrashlyticsWrapper.log(4, "VERecordDataExt", StringBuilderCache.release(sb));
        if (!FileUtils.LIZJ(str2)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("draft video path:");
            sb2.append(str2);
            CrashlyticsWrapper.log(6, "VERecordDataExt", StringBuilderCache.release(sb2));
            return str;
        }
        if (z) {
            return str2;
        }
        long length2 = 0;
        if (str2 != null) {
            length = new File(str2).length();
        } else {
            length = 0;
        }
        if (str != null) {
            length2 = new File(str).length();
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("record length:");
        sb3.append(length2);
        sb3.append(", draft length");
        sb3.append(length);
        CrashlyticsWrapper.log(4, "VERecordDataExt", StringBuilderCache.release(sb3));
        if (length2 < length) {
            return str2;
        }
        return str;
    }
}
