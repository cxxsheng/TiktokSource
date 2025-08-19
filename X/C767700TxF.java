package X;

import com.bytedance.creationkit.jni.NPTransformInfo;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipCropDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTransformDecoration;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TxF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C767700TxF {
    public static final NPTransformInfo LIZ(ClipTransformDecoration transformInfo, ClipCropDecoration cropInfo) {
        double dFloatValue;
        double dFloatValue2;
        double dFloatValue3;
        double dFloatValue4;
        double dFloatValue5;
        double dFloatValue6;
        Intrinsics.checkNotNullParameter(transformInfo, "transformInfo");
        Intrinsics.checkNotNullParameter(cropInfo, "cropInfo");
        NPTransformInfo nPTransformInfo = new NPTransformInfo();
        nPTransformInfo.setPosition_x(transformInfo.getTransX());
        nPTransformInfo.setPosition_y(transformInfo.getTransY());
        nPTransformInfo.setRotation(-transformInfo.getRotation());
        nPTransformInfo.setScale_x(transformInfo.getScale());
        nPTransformInfo.setScale_y(transformInfo.getScale());
        Pair<Float, Float> leftBottomPoint = cropInfo.getLeftBottomPoint();
        double dFloatValue7 = 0.0d;
        if (leftBottomPoint != null) {
            dFloatValue = leftBottomPoint.getFirst().floatValue();
        } else {
            dFloatValue = 0.0d;
        }
        nPTransformInfo.setBottom_left_x(dFloatValue);
        Pair<Float, Float> leftBottomPoint2 = cropInfo.getLeftBottomPoint();
        double dFloatValue8 = 1.0d;
        if (leftBottomPoint2 != null) {
            dFloatValue2 = leftBottomPoint2.getSecond().floatValue();
        } else {
            dFloatValue2 = 1.0d;
        }
        nPTransformInfo.setBottom_left_y(dFloatValue2);
        Pair<Float, Float> rightBottomPoint = cropInfo.getRightBottomPoint();
        if (rightBottomPoint != null) {
            dFloatValue3 = rightBottomPoint.getFirst().floatValue();
        } else {
            dFloatValue3 = 1.0d;
        }
        nPTransformInfo.setBottom_right_x(dFloatValue3);
        Pair<Float, Float> rightBottomPoint2 = cropInfo.getRightBottomPoint();
        if (rightBottomPoint2 != null) {
            dFloatValue4 = rightBottomPoint2.getSecond().floatValue();
        } else {
            dFloatValue4 = 1.0d;
        }
        nPTransformInfo.setBottom_right_y(dFloatValue4);
        Pair<Float, Float> leftTopPoint = cropInfo.getLeftTopPoint();
        if (leftTopPoint != null) {
            dFloatValue5 = leftTopPoint.getFirst().floatValue();
        } else {
            dFloatValue5 = 0.0d;
        }
        nPTransformInfo.setTop_left_x(dFloatValue5);
        Pair<Float, Float> leftTopPoint2 = cropInfo.getLeftTopPoint();
        if (leftTopPoint2 != null) {
            dFloatValue6 = leftTopPoint2.getSecond().floatValue();
        } else {
            dFloatValue6 = 0.0d;
        }
        nPTransformInfo.setTop_left_y(dFloatValue6);
        Pair<Float, Float> rightTopPoint = cropInfo.getRightTopPoint();
        if (rightTopPoint != null) {
            dFloatValue8 = rightTopPoint.getFirst().floatValue();
        }
        nPTransformInfo.setTop_right_x(dFloatValue8);
        Pair<Float, Float> rightTopPoint2 = cropInfo.getRightTopPoint();
        if (rightTopPoint2 != null) {
            dFloatValue7 = rightTopPoint2.getSecond().floatValue();
        }
        nPTransformInfo.setTop_right_y(dFloatValue7);
        return nPTransformInfo;
    }
}
