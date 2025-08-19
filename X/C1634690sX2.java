package X;

import android.content.Context;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.revenue.room.RevRoomContextImpl;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sX2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1634690sX2 implements InterfaceC1487320ohL, C07VH {
    public final InterfaceC1634720sX5 a;
    public final RevRoomContextImpl b;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1487320ohL
    public final C17G4 getRoomContext() {
        return this.b;
    }

    @Override // X.InterfaceC1487320ohL
    public final Context getContext() {
        return this.a.getContext();
    }

    @Override // X.InterfaceC1487320ohL
    public final DataCenter getDataCenter() {
        DataCenter dataCenter = (DataCenter) this.a.LIZJ().LIZJ(C1936007bP.LIZLLL);
        if (dataCenter == null) {
            return new DataCenter();
        }
        return dataCenter;
    }

    public C1634690sX2(InterfaceC1634720sX5 instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        this.a = instance;
        Object objLIZJ = instance.LIZJ().LIZJ(C1936007bP.LIZ);
        Intrinsics.checkNotNull(objLIZJ);
        this.b = new RevRoomContextImpl((RoomContext) objLIZJ);
    }
}
