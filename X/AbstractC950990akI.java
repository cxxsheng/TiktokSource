package X;

import android.view.View;
import com.bytedance.android.ecom.arch.slice.render.elements.ISlcViewManager;
import com.bytedance.android.ecom.arch.slice.render.elements.flexbox.SlcFlexElementViewManager;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0akI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public abstract class AbstractC950990akI<T extends View> implements InterfaceC1896740zLh<T> {
    @Override // X.InterfaceC1896740zLh
    public final int getType() {
        return 2;
    }

    @Override // X.InterfaceC1896740zLh
    public final <D> void LIZ(AbstractC951020akL<D, T> viewDelegate, Map<String, ? extends Object> props) {
        C06MV c06mv;
        Intrinsics.checkNotNullParameter(viewDelegate, "viewDelegate");
        Intrinsics.checkNotNullParameter(props, "props");
        String strLJIJI = C0DZ4.LJIJI(props, "container_type", null);
        String strLJIJI2 = C0DZ4.LJIJI(props, "container_name", null);
        String strLJIJI3 = C0DZ4.LJIJI(props, "component_name", null);
        String strLJIJI4 = C0DZ4.LJIJI(props, "component_params", null);
        C1631906Kk c1631906Kk = new C1631906Kk();
        c1631906Kk.LIZ = strLJIJI;
        c1631906Kk.LIZIZ = strLJIJI2;
        c1631906Kk.LIZJ = strLJIJI3;
        c1631906Kk.LIZLLL = strLJIJI4;
        V v = viewDelegate.LIZIZ;
        if ((v instanceof C06MV) && (c06mv = (C06MV) v) != null) {
            c06mv.setContainerData(c1631906Kk);
        }
    }

    @Override // X.InterfaceC1896740zLh
    public final void LIZIZ(SlcFlexElementViewManager viewManger, ISlcViewManager childViewManager, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(viewManger, "viewManger");
        Intrinsics.checkNotNullParameter(childViewManager, "childViewManager");
    }
}
