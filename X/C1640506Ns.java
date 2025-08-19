package X;

import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Ns, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1640506Ns extends C1627510sLS implements C07OB {
    public final RoomContext b;

    @Override // X.C07OB
    public final InterfaceC1162204Zt<? extends Boolean> LJI() {
        return this.b.LJI();
    }

    @Override // X.C07OB
    public final InterfaceC1702406ep<IMessageManager> LJIIL() {
        return this.b.LJIIL();
    }

    @Override // X.C07OB
    public final InterfaceC1162204Zt<? extends Boolean> LJJJJZI() {
        return this.b.LJJJJZI();
    }

    @Override // X.C07OB
    public final InterfaceC1162204Zt<Long> getCameraId() {
        return this.b.getCameraId();
    }

    @Override // X.C07OB
    public final InterfaceC1162204Zt<Integer> getCleanMode() {
        return this.b.getCleanMode();
    }

    @Override // X.C07OB
    public final void stop() {
        this.b.onCleared();
    }

    @Override // X.C07OB
    public final boolean x0() {
        return this.b.x0();
    }

    @Override // X.C07OB
    public final C17NH getLiveMode() {
        return this.b.Yl1().getValue();
    }

    @Override // X.C07OB
    public final InterfaceC1162204Zt<Boolean> AE0() {
        RoomContext roomContext = this.b;
        return (InterfaceC1162204Zt) roomContext.Q9.LIZ(roomContext, RoomContext.S9[64]);
    }

    @Override // X.C07OB
    public final InterfaceC1162204Zt<Boolean> Dm0() {
        RoomContext roomContext = this.b;
        return (InterfaceC1162204Zt) roomContext.m5.LIZ(roomContext, MiddlewareRoomContext.z8[133]);
    }

    public C1640506Ns(RoomContext roomContext) {
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        this.b = roomContext;
    }
}
