package X;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.morepanel.core.element.ElementType;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Ey, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1872507Ey implements InterfaceC1872607Ez {
    public static final C1872507Ey LIZ;
    public static final Pair<ElementType, InterfaceC1872607Ez> LIZIZ;

    static {
        C1872507Ey c1872507Ey = new C1872507Ey();
        LIZ = c1872507Ey;
        LIZIZ = TuplesKt.to(ElementType.Unknown, c1872507Ey);
    }

    @Override // X.InterfaceC1872607Ez
    public final C07DV<? extends InterfaceC1867507Da<Object>> LIZ(C1871807Er params) {
        Intrinsics.checkNotNullParameter(params, "params");
        final InterfaceC1822806yF interfaceC1822806yF = params.LIZIZ;
        return new C07DV<C1868307Di>(interfaceC1822806yF) { // from class: X.07Db
            public final ElementType LIZ;

            @Override // X.C07DV
            public final View LIZIZ(ViewGroup parent) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                return null;
            }

            @Override // X.C07DV
            public final void LJFF() {
            }

            @Override // X.C07DV
            public final View LJJLIIIJLLLLLLLZ() {
                return null;
            }

            @Override // X.InterfaceC1868607Dl
            public final void onRecycle() {
            }

            @Override // X.C07DV
            public final void release() {
            }

            @Override // X.InterfaceC1868607Dl
            public final ElementType LJ() {
                return this.LIZ;
            }

            @Override // X.C07DV
            public final void LIZJ(InterfaceC1867507Da model) {
                Intrinsics.checkNotNullParameter(model, "model");
            }

            {
                Intrinsics.checkNotNullParameter(interfaceC1822806yF, "session");
                this.LIZ = ElementType.Unknown;
            }
        };
    }
}
