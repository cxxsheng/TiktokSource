package X;

import android.os.Message;
import com.bytedance.android.live.broadcast.minigame.MiniGameStartLiveViewModel;
import com.bytedance.android.livesdkapi.depend.model.live.Room;

/* renamed from: X.0neU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1447110neU extends AbstractC1446310ndC {
    public MiniGameStartLiveViewModel LIZ;
    public Message LIZIZ;

    @Override // X.InterfaceC1446410ndM
    public final void LIZIZ(C1446400ndL c1446400ndL) {
        Message value;
        Object obj;
        Object obj2;
        InterfaceC1162204Zt<Message> interfaceC1162204ZtCl1;
        Object obj3;
        InterfaceC1162204Zt<Message> interfaceC1162204ZtCl12;
        MiniGameStartLiveViewModel miniGameStartLiveViewModel;
        InterfaceC1162304Zu room;
        InterfaceC1162204Zt<Message> interfaceC1162204ZtCl13;
        InterfaceC1162204Zt<Message> interfaceC1162204ZtCl14;
        MiniGameStartLiveViewModel miniGameStartLiveViewModel2 = this.LIZ;
        Object obj4 = null;
        if (miniGameStartLiveViewModel2 != null && (interfaceC1162204ZtCl14 = miniGameStartLiveViewModel2.cl1()) != null) {
            value = interfaceC1162204ZtCl14.getValue();
        } else {
            value = null;
        }
        this.LIZIZ = value;
        if (value != null) {
            obj = value.obj;
        } else {
            obj = null;
        }
        if (obj instanceof Exception) {
            MiniGameStartLiveViewModel miniGameStartLiveViewModel3 = this.LIZ;
            if (miniGameStartLiveViewModel3 != null && (interfaceC1162204ZtCl13 = miniGameStartLiveViewModel3.cl1()) != null) {
                C1447160neZ c1447160neZ = MiniGameStartLiveViewModel.u;
                Message message = this.LIZIZ;
                if (message != null) {
                    obj4 = message.obj;
                }
                c1447160neZ.getClass();
                interfaceC1162204ZtCl13.setValue(C1447160neZ.LIZ(10, obj4));
                return;
            }
            return;
        }
        if (value != null) {
            obj2 = value.obj;
        } else {
            obj2 = null;
        }
        if (obj2 instanceof Room) {
            if (value != null) {
                obj3 = value.obj;
            } else {
                obj3 = null;
            }
            if ((obj3 instanceof Room) && obj3 != null && (miniGameStartLiveViewModel = this.LIZ) != null && (room = miniGameStartLiveViewModel.getRoom()) != null) {
                room.setValue(obj3);
            }
            MiniGameStartLiveViewModel miniGameStartLiveViewModel4 = this.LIZ;
            if (miniGameStartLiveViewModel4 != null && (interfaceC1162204ZtCl12 = miniGameStartLiveViewModel4.cl1()) != null) {
                C1447160neZ c1447160neZ2 = MiniGameStartLiveViewModel.u;
                Message message2 = this.LIZIZ;
                if (message2 != null) {
                    obj4 = message2.obj;
                }
                c1447160neZ2.getClass();
                interfaceC1162204ZtCl12.setValue(C1447160neZ.LIZ(10, obj4));
                return;
            }
            return;
        }
        MiniGameStartLiveViewModel miniGameStartLiveViewModel5 = this.LIZ;
        if (miniGameStartLiveViewModel5 != null && (interfaceC1162204ZtCl1 = miniGameStartLiveViewModel5.cl1()) != null) {
            MiniGameStartLiveViewModel.u.getClass();
            interfaceC1162204ZtCl1.setValue(C1447160neZ.LIZ(10, null));
        }
    }
}
