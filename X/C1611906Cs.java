package X;

import com.bytedance.android.live.core.tetris.layer.core.descriptor.ContainerType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptorList;
import com.bytedance.android.livesdk.castscreen.api.CastScreenDependence;
import com.bytedance.android.livesdk.widgetdescriptor.DescriptorList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.06Cs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1611906Cs implements InterfaceC1617706Ey, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1617706Ey
    public final ContainerType LJIJI() {
        return C1612306Cw.LJIILJJIL;
    }

    @Override // X.InterfaceC1617706Ey
    public final C1612106Cu LIZ() {
        return new C1612106Cu();
    }

    @Override // X.InterfaceC1617706Ey
    public final C06C8 LIZIZ() {
        return new C06C8();
    }

    @Override // X.InterfaceC1617706Ey
    public final C15958066n LJIIIZ() {
        return new C15958066n();
    }

    @Override // X.InterfaceC1617706Ey
    public final C06BN LJIIJ() {
        return new C06BN();
    }

    @Override // X.InterfaceC1617706Ey
    public final C1614506Ds LJIILIIL() {
        return new C1614506Ds();
    }

    @Override // X.InterfaceC1617706Ey
    public final C06CF LJIILJJIL() {
        return new C06CF();
    }

    @Override // X.InterfaceC1617706Ey
    public final C06BK LJIILL() {
        return new C06BK();
    }

    @Override // X.InterfaceC1617706Ey
    public final LayerDescriptorList LIZLLL() {
        return new DescriptorList().LJIIIIZZ();
    }

    @Override // X.InterfaceC1617706Ey
    public final LayerDescriptorList LJFF() {
        return new CastScreenDependence().LIZJ();
    }

    @Override // X.InterfaceC1617706Ey
    public final LayerDescriptorList LJII() {
        return new DescriptorList().LJI();
    }

    @Override // X.InterfaceC1617706Ey
    public final LayerDescriptorList LJIIIIZZ() {
        return new DescriptorList().LIZ();
    }

    @Override // X.InterfaceC1617706Ey
    public final LayerDescriptorList LJIIJJI() {
        return new DescriptorList().LJ();
    }

    @Override // X.InterfaceC1617706Ey
    public final LayerDescriptorList LJIILLIIL() {
        return new DescriptorList().LJII();
    }

    @Override // X.InterfaceC1617706Ey
    public final LayerDescriptorList LJIIZILJ() {
        return new DescriptorList().LIZLLL();
    }

    @Override // X.InterfaceC1617706Ey
    public final LayerDescriptorList LJIJ() {
        return new DescriptorList().LJFF();
    }

    @Override // X.InterfaceC1617706Ey
    public final List<ElementType> LIZJ() {
        Map<String, ContainerType> map = C1612306Cw.LIZ;
        ContainerType containerType = C1612306Cw.LJIILL;
        return CollectionsKt__CollectionsKt.mutableListOf(C1612306Cw.LIZJ, C1612306Cw.LJ, C1612306Cw.LIZLLL, containerType, C1612306Cw.LJII, C1612306Cw.LJIIIIZZ, C1612306Cw.LJIIIZ, containerType, C1612306Cw.LJI);
    }
}
