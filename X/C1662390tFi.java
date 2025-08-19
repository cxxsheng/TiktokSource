package X;

import com.bytedance.android.horizon.adapter.HorizonPagerAdapter;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import com.bytedance.android.horizon.player.MediaErrorException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tFi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1662390tFi implements InterfaceC1660910tDK {
    public final HorizonPagerAdapter.Holder LIZ;
    public final InterfaceC1660920tDL LIZIZ;
    public final InterfaceC1660870tDG LIZJ;

    @Override // X.InterfaceC1662410tFk
    public final void LIZLLL(HorizonStruct horizonStruct) {
        this.LIZIZ.LIZLLL(new C1662550tFy(this.LIZ.f, horizonStruct));
    }

    @Override // X.InterfaceC1662410tFk
    public final void LJII(HorizonStruct horizonStruct) {
        this.LIZIZ.LJII(new C1662550tFy(this.LIZ.f, horizonStruct));
    }

    @Override // X.InterfaceC1662410tFk
    public final void onComplete(HorizonStruct horizonStruct) {
        this.LIZIZ.onComplete(new C1662550tFy(this.LIZ.f, horizonStruct));
    }

    @Override // X.InterfaceC1662410tFk
    public final void LIZ(HorizonStruct horizonStruct, C1660930tDM result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.LIZIZ.LIZ(new C1662550tFy(this.LIZ.f, horizonStruct), result);
    }

    @Override // X.InterfaceC1662410tFk
    public final void LIZIZ(HorizonStruct horizonStruct, C1660930tDM result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.LIZIZ.LIZIZ(new C1662550tFy(this.LIZ.f, horizonStruct), result);
    }

    @Override // X.InterfaceC1662410tFk
    public final void LIZJ(HorizonStruct horizonStruct, C1660930tDM result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.LIZIZ.LIZJ(new C1662550tFy(this.LIZ.f, horizonStruct), result);
    }

    @Override // X.InterfaceC1662410tFk
    public final void LJ(HorizonStruct horizonStruct, C1660930tDM result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.LIZIZ.LJ(new C1662550tFy(this.LIZ.f, horizonStruct), result);
    }

    @Override // X.InterfaceC1662410tFk
    public final void LJFF(HorizonStruct horizonStruct, boolean z) {
        this.LIZIZ.LJFF(new C1662550tFy(this.LIZ.f, horizonStruct), z);
    }

    @Override // X.InterfaceC1662410tFk
    public final void LJI(Object obj, MediaErrorException mediaErrorException) {
        this.LIZIZ.LJI(new C1662550tFy(this.LIZ.f, (HorizonStruct) obj), mediaErrorException);
    }

    @Override // X.InterfaceC1662410tFk
    public final void LJIIIZ(float f, Object obj) {
        this.LIZIZ.LJIIIZ(f, new C1662550tFy(this.LIZ.f, (HorizonStruct) obj));
    }

    public C1662390tFi(HorizonPagerAdapter.Holder holder, InterfaceC1660920tDL listener, InterfaceC1660870tDG player) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(player, "player");
        this.LIZ = holder;
        this.LIZIZ = listener;
        this.LIZJ = player;
    }

    @Override // X.InterfaceC1662410tFk
    public final void LJIIIIZZ(long j, long j2, Object obj) {
        this.LIZIZ.LJIIIIZZ(j, j2, new C1662550tFy(this.LIZ.f, (HorizonStruct) obj));
    }
}
