package X;

import com.bytedance.android.xr.fusion.IXrPreviewUIEventCallback;
import com.bytedance.android.xr.fusion.view.ModelUpdateReason;
import com.bytedance.android.xr.fusion.view.XrFusionTexturePresenter$removeMemberTask$1;
import com.bytedance.android.xr.xrsdk_api.model.CallerState;
import com.bytedance.android.xr.xrsdk_api.model.CameraState;
import com.bytedance.android.xr.xrsdk_api.model.RecordState;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0xNy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1821270xNy {
    void LIZ(long j, CameraState cameraState);

    void LIZIZ(Integer num, C1821510xOM c1821510xOM, Function0<Unit> function0);

    void LIZJ(int i, long j);

    void LIZLLL(long j, XrFusionTexturePresenter$removeMemberTask$1 xrFusionTexturePresenter$removeMemberTask$1);

    void LJ(long j, CallerState callerState, C1828450xZY c1828450xZY, ModelUpdateReason modelUpdateReason, Function0<Unit> function0);

    void LJFF(List<C1821510xOM> list);

    void LJI(long j, RecordState recordState);

    void LJIIIIZZ(C1811190x7i c1811190x7i);

    void LJIIIZ(IXrPreviewUIEventCallback iXrPreviewUIEventCallback);

    void onAttach();

    void onDetach();
}
