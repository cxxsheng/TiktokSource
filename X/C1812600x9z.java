package X;

import com.bytedance.android.xr.group.room.UpdateAction;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdk_api.model.BizInfo;
import com.bytedance.android.xr.xrsdk_api.model.CameraState;
import com.bytedance.android.xr.xrsdk_api.model.RecordState;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0x9z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1812600x9z implements InterfaceC1816770xGi {
    @Override // X.InterfaceC1816770xGi
    public final void LJI(boolean z) {
    }

    @Override // X.InterfaceC1816770xGi
    public final void LJIIIZ(BizInfo bizInfo) {
    }

    @Override // X.InterfaceC1816770xGi
    public final void LIZJ(String str, long j, CameraState status) {
        Intrinsics.checkNotNullParameter(status, "status");
    }

    @Override // X.InterfaceC1816770xGi
    public final void LIZLLL(String str, long j, RecordState status) {
        Intrinsics.checkNotNullParameter(status, "status");
    }

    @Override // X.InterfaceC1816770xGi
    public final void LJII(long j, String str, boolean z) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onParticipantMicStateChanged, callId = ");
        sb.append(str);
        sb.append(", uid = ");
        sb.append(j);
        sb.append(", isMicOff = ");
        sb.append(z);
        sb.append(", role = ");
        throw null;
    }

    @Override // X.InterfaceC1816770xGi
    public final void LJIILJJIL(String str, UpdateAction updateAction, long j, int i, Integer num) {
        Intrinsics.checkNotNullParameter(updateAction, "updateAction");
    }
}
