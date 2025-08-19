package X;

import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.infini.utils.RatioUtils;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipCropDecoration;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0TmX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C761060TmX extends LogicComponent<InterfaceC723870SKw> implements InterfaceC723870SKw, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] c;
    public final ObjectContainer a;
    public final C680150QfK b;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "InfiniScaleToFitStrategyComponent";
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C761060TmX.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C761060TmX.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        c = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public C761060TmX(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.b = C680170QfM.LIZ(diContainer, CreationData.class);
    }

    @Override // X.InterfaceC723870SKw
    public final void OW0(InterfaceC741680SwN pack, String clipId, InfiniClipOriginalData clipOriginalData) {
        float fFloatValue;
        float fFloatValue2;
        float fFloatValue3;
        float f;
        float fFloatValue4;
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(clipId, "clipId");
        Intrinsics.checkNotNullParameter(clipOriginalData, "clipOriginalData");
        InterfaceC732090Sgu interfaceC732090SguLJJLIIJ = pack.getEditor().LJIIJ().LJJLIIJ(clipId);
        if (interfaceC732090SguLJJLIIJ == null) {
            return;
        }
        ClipCropDecoration clipCropDecorationLJJJ = interfaceC732090SguLJJLIIJ.LJJJ();
        float fFloatValue5 = 0.0f;
        if (interfaceC732090SguLJJLIIJ.LJIL().getRotation() == 0.0f) {
            Pair<Float, Float> leftTopPoint = clipCropDecorationLJJJ.getLeftTopPoint();
            if (leftTopPoint != null) {
                fFloatValue = leftTopPoint.getFirst().floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            Pair<Float, Float> leftTopPoint2 = clipCropDecorationLJJJ.getLeftTopPoint();
            if (leftTopPoint2 != null) {
                fFloatValue5 = leftTopPoint2.getSecond().floatValue();
            }
            Pair<Float, Float> rightBottomPoint = clipCropDecorationLJJJ.getRightBottomPoint();
            if (rightBottomPoint != null) {
                fFloatValue2 = rightBottomPoint.getFirst().floatValue();
            } else {
                fFloatValue2 = 1.0f;
            }
            Pair<Float, Float> rightBottomPoint2 = clipCropDecorationLJJJ.getRightBottomPoint();
            if (rightBottomPoint2 != null) {
                fFloatValue3 = rightBottomPoint2.getSecond().floatValue();
            } else {
                fFloatValue3 = 1.0f;
            }
            float rotatedWidth = (fFloatValue2 - fFloatValue) * clipOriginalData.getRotatedWidth();
            float rotatedHeight = (fFloatValue3 - fFloatValue5) * clipOriginalData.getRotatedHeight();
            Pair pairLIZIZ = C2276561Dwx.LIZIZ((CreationData) this.b.getValue(this, c[1]));
            RatioUtils ratioUtils = RatioUtils.INSTANCE;
            float f2 = rotatedWidth / rotatedHeight;
            boolean zIs9to16 = ratioUtils.is9to16(f2);
            float canvasHeightOnSurface = pack.getEditor().LJIIJ().LJJIII().getPreviewInfo().getCanvasHeightOnSurface() * 1.0f;
            float canvasWidthOnSurface = pack.getEditor().LJIIJ().LJJIII().getPreviewInfo().getCanvasWidthOnSurface() * 1.0f;
            if (f2 > canvasWidthOnSurface / canvasHeightOnSurface) {
                f = canvasWidthOnSurface / rotatedWidth;
            } else {
                f = canvasHeightOnSurface / rotatedHeight;
            }
            C769070TzS c769070TzS = C769070TzS.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("crop: veScale[");
            sb.append(f);
            sb.append(']');
            ToolsLogUtil.i(c769070TzS, StringBuilderCache.release(sb));
            float functionRotation = (interfaceC732090SguLJJLIIJ.LJIL().getFunctionRotation() + 360.0f) % 360.0f;
            if (functionRotation == 270.0f || functionRotation == 90.0f) {
                zIs9to16 = ratioUtils.is9to16(rotatedHeight / rotatedWidth);
                rotatedWidth = rotatedHeight;
                rotatedHeight = rotatedWidth;
            }
            if (zIs9to16) {
                fFloatValue4 = (((Number) pairLIZIZ.getSecond()).floatValue() * 1.0f) / rotatedHeight;
            } else {
                fFloatValue4 = (((Number) pairLIZIZ.getFirst()).floatValue() * 1.0f) / rotatedWidth;
            }
            float f3 = fFloatValue4 / f;
            ToolsLogUtil.i(c769070TzS, "crop re-scale called: cropResourceWidth[" + rotatedWidth + "], cropResourceHeight[" + rotatedHeight + "], surfaceSize[" + ((Number) pairLIZIZ.getFirst()).intValue() + ", " + ((Number) pairLIZIZ.getSecond()).intValue() + "], is9to16[" + zIs9to16 + "], newScale[" + f3 + ']');
            interfaceC732090SguLJJLIIJ.LIZ(f3, f3);
        }
    }
}
