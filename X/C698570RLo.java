package X;

import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.RectF;
import com.ss.android.ttve.model.VEFrame;
import com.ss.android.ugc.aweme.shortvideo.scan.result.CommonScanItem;
import com.ss.android.ugc.aweme.shortvideo.scan.result.QRCodeAutoZoomItem;
import com.ss.android.ugc.aweme.shortvideo.scan.result.QRCodeItem;
import com.ss.android.ugc.aweme.shortvideo.scan.result.ScanResult;
import com.ss.android.vesdk.VERectF;
import com.ss.android.vesdk.algorithm.VEBachQRCodeResult;
import com.ss.android.vesdk.algorithm.VEScanResult;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0RLo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C698570RLo {
    public static final ScanResult LIZ(VEScanResult vEScanResult, boolean z, C0RN9 scanConfig, C0RLX c0rlx, C0QX1 c0qx1, Integer num) {
        Intrinsics.checkNotNullParameter(vEScanResult, "<this>");
        Intrinsics.checkNotNullParameter(scanConfig, "scanConfig");
        if (vEScanResult instanceof C698600RLr) {
            C698600RLr result = (C698600RLr) vEScanResult;
            Intrinsics.checkNotNullParameter(result, "result");
            if (result.LIZ != 0.0f || result.getRetCode() == -107) {
                scanConfig.LIZIZ();
            }
        } else if (vEScanResult instanceof VEBachQRCodeResult) {
            VEBachQRCodeResult result2 = (VEBachQRCodeResult) vEScanResult;
            Intrinsics.checkNotNullParameter(result2, "result");
            String result3 = result2.getResult();
            if (result3 != null && !StringsKt__StringsKt.isBlank(result3) && result2.getCodeType() != 0) {
                QRCodeItem qRCodeItem = new QRCodeItem(C500380Jd3.LIZ(), result2.getCodeType(), result2.getResult());
                float[][] location = result2.getLocation();
                if (location != null) {
                    float[] fArr = location[0];
                    float[] fArr2 = location[1];
                    float[] fArr3 = location[2];
                    float[] fArr4 = location[3];
                    qRCodeItem.setCoordinates(CollectionsKt__CollectionsKt.listOf((Object[]) new PointF[]{new PointF(fArr[0], fArr[1]), new PointF(fArr2[0], fArr2[1]), new PointF(fArr3[0], fArr3[1]), new PointF(fArr4[0], fArr4[1])}));
                    float[] fArr5 = location[0];
                    PointF pointF = new PointF(fArr5[0], fArr5[1]);
                    float[] fArr6 = location[1];
                    PointF pointF2 = new PointF(fArr6[0], fArr6[1]);
                    float[] fArr7 = location[2];
                    PointF pointF3 = new PointF(fArr7[0], fArr7[1]);
                    float[] fArr8 = location[3];
                    PointF pointF4 = new PointF(fArr8[0], fArr8[1]);
                    float f = 4;
                    qRCodeItem.setCenterLocationPercent(new Pair<>(Float.valueOf((((pointF.x + pointF2.x) + pointF3.x) + pointF4.x) / f), Float.valueOf((((pointF.y + pointF2.y) + pointF3.y) + pointF4.y) / f)));
                }
                if (num != null && num.intValue() == 0) {
                    Bitmap currentFrame = result2.getCurrentFrame();
                    if (currentFrame != null) {
                        qRCodeItem.setCurrentPreViewFrame(currentFrame);
                    }
                    qRCodeItem.setVeInfoForCamera(new C675900QWj(result2.getAlgorithmInitCostTime(), result2.getAvgTimeForQRCodeMs(), result2.getAvgTimeForNonQRCodeMs(), result2.getCameraProcessFPS(), result2.getTotalSendFrameCostTime()));
                    qRCodeItem.setVeInfoForPicture(new C675910QWk(result2.getBeforeAlgorithmDuring(), result2.getAlgorithmDuring(), result2.getAfterAlgorithmDuring()));
                }
                return qRCodeItem;
            }
            String result4 = result2.getResult();
            if ((result4 == null || StringsKt__StringsKt.isBlank(result4)) && result2.getZoomRefactor() > 1.0f) {
                return new QRCodeAutoZoomItem(C500380Jd3.LIZ(), result2.getZoomRefactor());
            }
        } else if (vEScanResult instanceof C698610RLs) {
            if (z) {
                if (c0rlx != null) {
                    C698610RLs result5 = (C698610RLs) vEScanResult;
                    Intrinsics.checkNotNullParameter(result5, "result");
                    VERectF vERectF = result5.LJI;
                    if (vERectF != null && vERectF.fWidth > 0.0f && vERectF.fHeight > 0.0f) {
                        VEFrame vEFrame = result5.LJIIIIZZ;
                        if (vEFrame != null && vEFrame.getWidth() > 0 && result5.LJIIIIZZ.getHeight() > 0) {
                            int i = result5.LIZ;
                            VEFrame vEFrame2 = result5.LJIIIIZZ;
                            Intrinsics.checkNotNullExpressionValue(vEFrame2, "getSrcImage(...)");
                            c0rlx.LJIILIIL(vEFrame2, i);
                        }
                        CommonScanItem commonScanItemLJI = c0rlx.LJI(result5.LIZ);
                        if (commonScanItemLJI != null) {
                            commonScanItemLJI.dump(result5);
                            String str = result5.LJ;
                            if (str != null && str.length() != 0 && !c0rlx.LIZJ(result5.LIZ)) {
                                c0rlx.LJIIIIZZ(result5.LIZ, System.currentTimeMillis());
                                if (c0qx1 != null) {
                                    String str2 = result5.LIZIZ;
                                    Intrinsics.checkNotNullExpressionValue(str2, "getFirstLevelLabel(...)");
                                    String str3 = result5.LJ;
                                    Intrinsics.checkNotNullExpressionValue(str3, "getLabel(...)");
                                    c0qx1.LIZ(c0rlx.LJIILLIIL(result5.LIZ), str2, str3);
                                }
                            }
                            return commonScanItemLJI;
                        }
                        String strLIZ = C500380Jd3.LIZ();
                        int i2 = result5.LIZ;
                        VERectF vERectF2 = result5.LJI;
                        float f2 = vERectF2.fX;
                        float f3 = 1;
                        float f4 = vERectF2.fY;
                        CommonScanItem commonScanItem = new CommonScanItem(strLIZ, i2, new RectF(f2, f3 - (vERectF2.fHeight + f4), vERectF2.fWidth + f2, f3 - f4), result5.LJII, result5.LJFF, result5.LJ, result5.LIZIZ, result5.LIZJ, result5.LIZLLL);
                        c0rlx.LJIIL(result5.LIZ, commonScanItem);
                        return commonScanItem;
                    }
                }
            } else {
                C698610RLs result6 = (C698610RLs) vEScanResult;
                Intrinsics.checkNotNullParameter(result6, "result");
                VERectF vERectF3 = result6.LJI;
                if (vERectF3 != null && vERectF3.fWidth > 0.0f && vERectF3.fHeight > 0.0f) {
                    String strLIZ2 = C500380Jd3.LIZ();
                    int i3 = result6.LIZ;
                    VERectF vERectF4 = result6.LJI;
                    float f5 = vERectF4.fX;
                    float f6 = vERectF4.fY;
                    return new CommonScanItem(strLIZ2, i3, new RectF(f5, f6, vERectF4.fWidth + f5, vERectF4.fHeight + f6), result6.LJII, result6.LJFF, result6.LJ, result6.LIZIZ, result6.LIZJ, result6.LIZLLL);
                }
            }
        }
        return null;
    }
}
