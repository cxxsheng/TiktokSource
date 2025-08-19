package X;

import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.statemachine.RoomState;
import com.bytedance.android.xr.xrsdk_api.model.VoipStatus;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xCo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1814350xCo implements InterfaceC1813980xCD {
    public final List<Integer> a;

    @Override // X.InterfaceC1813980xCD
    public final void LJ(RoomState fromState, RoomState toState, Object obj) {
        Intrinsics.checkNotNullParameter(fromState, "fromState");
        Intrinsics.checkNotNullParameter(toState, "toState");
    }

    public C1814350xCo(C1816690xGa keepAliveService) {
        Intrinsics.checkNotNullParameter(keepAliveService, "keepAliveService");
        this.a = new ArrayList();
    }

    @Override // X.InterfaceC1813980xCD
    public final void LJFF(XrRoomInfo roomInfo, RoomState fromState, RoomState toState, Object obj) {
        int value;
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        Intrinsics.checkNotNullParameter(fromState, "fromState");
        Intrinsics.checkNotNullParameter(toState, "toState");
        switch (C1814340xCn.LIZ[toState.ordinal()]) {
            case 1:
                value = VoipStatus.RINGING.getValue();
                break;
            case 2:
                value = VoipStatus.CALLING.getValue();
                break;
            case 3:
                value = VoipStatus.ACCEPTED.getValue();
                break;
            case 4:
                value = VoipStatus.ONTHECALL.getValue();
                break;
            case 5:
                value = VoipStatus.TERMINATED.getValue();
                break;
            case 6:
                value = VoipStatus.OCCUPIED.getValue();
                break;
            case 7:
                value = VoipStatus.CANCELLED.getValue();
                break;
            case 8:
                value = VoipStatus.REFUSED.getValue();
                break;
            case 9:
                value = VoipStatus.UNAVAILABLE.getValue();
                break;
            case 10:
                value = VoipStatus.TERMINATED.getValue();
                break;
            default:
                return;
        }
        if (value <= 0) {
            return;
        }
        ((ArrayList) this.a).add(Integer.valueOf(value));
    }
}
