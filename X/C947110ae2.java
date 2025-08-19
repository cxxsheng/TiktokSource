package X;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ae2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C947110ae2 implements InterfaceC947210aeC {
    public InterfaceC947170ae8 LIZ;
    public InterfaceC947400aeV LIZIZ;
    public InterfaceC947230aeE LIZJ;
    public InterfaceC947220aeD LIZLLL;
    public InterfaceC947330aeO LJ;

    @Override // X.InterfaceC947210aeC
    public final InterfaceC947170ae8 getAppInfo() {
        return this.LIZ;
    }

    @Override // X.InterfaceC947210aeC
    public final InterfaceC947400aeV getDeviceInfo() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC947210aeC
    public final InterfaceC947230aeE getPageSource() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC947210aeC
    public final InterfaceC947220aeD getRoomInfo() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC947210aeC
    public final InterfaceC947330aeO getUserInfo() {
        return this.LJ;
    }

    public C947110ae2(Room room, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(room, "room");
        this.LIZ = new C925500a5B();
        this.LIZIZ = new C947120ae3();
        this.LIZJ = new C278650ApI(room);
        this.LIZLLL = new C947130ae4(room, dataCenter);
        this.LJ = new C929940aCL();
    }
}
