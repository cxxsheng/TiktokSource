package X;

import com.ss.android.ugc.aweme.familiar.canvas.CanvasFilterParam;
import com.ss.android.vesdk.filterparam.VEAudioVolumeFilterParam;
import com.ss.android.vesdk.filterparam.VEBaseFilterParam;
import com.ss.android.vesdk.filterparam.VEVideoCropFilterParam;
import com.ss.android.vesdk.filterparam.VEVideoTransformFilterParam;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tpl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C763060Tpl {
    public static final List<VEBaseFilterParam> LIZ(CanvasFilterParam canvasFilterParam) {
        Intrinsics.checkNotNullParameter(canvasFilterParam, "<this>");
        ArrayList arrayList = new ArrayList();
        VEVideoTransformFilterParam vEVideoTransformFilterParam = new VEVideoTransformFilterParam();
        vEVideoTransformFilterParam.scaleFactor = canvasFilterParam.getScaleFactor();
        vEVideoTransformFilterParam.transX = canvasFilterParam.getTransX();
        vEVideoTransformFilterParam.transY = canvasFilterParam.getTransY();
        vEVideoTransformFilterParam.degree = canvasFilterParam.getDegree();
        vEVideoTransformFilterParam.borderColor = canvasFilterParam.getBorderColor();
        if (canvasFilterParam.getBorderWidthPx() != -2) {
            vEVideoTransformFilterParam.borderWidth = canvasFilterParam.getBorderWidthPx();
        }
        vEVideoTransformFilterParam.transformType = canvasFilterParam.getTransformType();
        vEVideoTransformFilterParam.animStartTime = canvasFilterParam.getAnimStartTime();
        vEVideoTransformFilterParam.animEndTime = canvasFilterParam.getAnimEndTime();
        vEVideoTransformFilterParam.animPath = canvasFilterParam.getAnimPath();
        vEVideoTransformFilterParam.animJsonParam = canvasFilterParam.getAnimJsonParam();
        arrayList.add(vEVideoTransformFilterParam);
        if (canvasFilterParam.getLeftTopPoint().getFirst().floatValue() != -2.0f && canvasFilterParam.getLeftTopPoint().getSecond().floatValue() != -2.0f && canvasFilterParam.getRightBottomPoint().getFirst().floatValue() != -2.0f && canvasFilterParam.getRightBottomPoint().getSecond().floatValue() != -2.0f) {
            VEVideoCropFilterParam vEVideoCropFilterParam = new VEVideoCropFilterParam();
            vEVideoCropFilterParam.cropNodesCoord = new float[]{canvasFilterParam.getLeftTopPoint().getFirst().floatValue(), canvasFilterParam.getLeftTopPoint().getSecond().floatValue(), canvasFilterParam.getRightBottomPoint().getFirst().floatValue(), canvasFilterParam.getLeftTopPoint().getSecond().floatValue(), canvasFilterParam.getLeftTopPoint().getFirst().floatValue(), canvasFilterParam.getRightBottomPoint().getSecond().floatValue(), canvasFilterParam.getRightBottomPoint().getFirst().floatValue(), canvasFilterParam.getRightBottomPoint().getSecond().floatValue()};
            arrayList.add(vEVideoCropFilterParam);
        }
        if (canvasFilterParam.getVolume() != -2.0f) {
            VEAudioVolumeFilterParam vEAudioVolumeFilterParam = new VEAudioVolumeFilterParam();
            vEAudioVolumeFilterParam.volume = canvasFilterParam.getVolume();
            arrayList.add(vEAudioVolumeFilterParam);
        }
        return arrayList;
    }
}
