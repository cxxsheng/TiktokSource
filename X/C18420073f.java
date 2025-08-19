package X;

import android.os.Bundle;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomController;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.073f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18420073f implements InterfaceC18422073h, C07VH {
    public final InterfaceC18422073h a;

    @Override // X.InterfaceC18422073h
    public final Bundle LIZ(Bundle bundle) {
        return this.a.LIZ(bundle);
    }

    @Override // X.InterfaceC18422073h
    public final ILiveRoomController LIZIZ(int i, long j) {
        return this.a.LIZIZ(i, j);
    }

    @Override // X.InterfaceC18422073h
    public final void LIZJ() {
        this.a.LIZJ();
    }

    @Override // X.InterfaceC18422073h
    public final boolean LIZLLL(Bundle bundle, DataCenter dataCenter) {
        return this.a.LIZLLL(bundle, dataCenter);
    }

    @Override // X.InterfaceC18422073h
    public final void LJFF(String str) {
        this.a.LJFF(str);
    }

    @Override // X.InterfaceC18422073h
    public final IRoom LJII() {
        return this.a.LJII();
    }

    @Override // X.InterfaceC18422073h
    public final boolean isMicRoom(IRoom room) {
        Intrinsics.checkNotNullParameter(room, "room");
        return this.a.isMicRoom(room);
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public C18420073f(InterfaceC18422073h replayRoomService) {
        Intrinsics.checkNotNullParameter(replayRoomService, "replayRoomService");
        this.a = replayRoomService;
    }
}
