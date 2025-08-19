package X;

import com.bytedance.android.xr.group.room.UpdateAction;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.statemachine.RoomState;
import com.bytedance.android.xr.xrsdk_api.model.BizInfo;
import com.bytedance.android.xr.xrsdk_api.model.CameraState;
import com.bytedance.android.xr.xrsdk_api.model.RecordState;
import com.ss.bytertc.engine.handler.IRTCEngineEventHandler;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xA4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1812650xA4 extends IRTCEngineEventHandler implements InterfaceC1813980xCD, InterfaceC1816770xGi, InterfaceC1823580xRh {
    @Override // X.InterfaceC1813980xCD
    public final void LJ(RoomState fromState, RoomState toState, Object obj) {
        Intrinsics.checkNotNullParameter(fromState, "fromState");
        Intrinsics.checkNotNullParameter(toState, "toState");
    }

    @Override // X.InterfaceC1816770xGi
    public final void LJI(boolean z) {
    }

    @Override // X.InterfaceC1816770xGi
    public void LJII(long j, String str, boolean z) {
    }

    @Override // X.InterfaceC1816770xGi
    public final void LJIIIZ(BizInfo bizInfo) {
    }

    @Override // X.InterfaceC1823580xRh
    @Deprecated(message = "这一套还不成熟，不保证业务逻辑的正确性，慎用！")
    public final void LJIIIIZZ(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
    }

    @Override // X.InterfaceC1816770xGi
    public void LIZJ(String str, long j, CameraState status) {
        Intrinsics.checkNotNullParameter(status, "status");
    }

    @Override // X.InterfaceC1816770xGi
    public final void LIZLLL(String str, long j, RecordState status) {
        Intrinsics.checkNotNullParameter(status, "status");
    }

    @Override // X.InterfaceC1813980xCD
    public void LJFF(XrRoomInfo xrRoomInfo, RoomState roomState, RoomState roomState2, Object obj) {
        C1442905e4.LIZ(xrRoomInfo, roomState, roomState2);
    }

    @Override // X.InterfaceC1823580xRh
    public void LJIIZILJ(int i, Boolean bool, String source, boolean z) {
        Intrinsics.checkNotNullParameter(source, "source");
    }

    @Override // X.InterfaceC1823580xRh
    public void LJIL(int i, Boolean bool, String source, boolean z) {
        Intrinsics.checkNotNullParameter(source, "source");
    }

    @Override // X.InterfaceC1816770xGi
    public final void LJIILJJIL(String str, UpdateAction updateAction, long j, int i, Integer num) {
        Intrinsics.checkNotNullParameter(updateAction, "updateAction");
    }
}
