package X;

import android.view.View;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.morepanel.business.element.BaseElement;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.morepanel.core.element.ElementType;
import com.ss.android.ugc.aweme.R;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Ew, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1872307Ew implements InterfaceC1872607Ez {
    public static final Pair<ElementType, InterfaceC1872607Ez> LIZ = TuplesKt.to(ElementType.SimpleDivider, new C1872307Ew());

    @Override // X.InterfaceC1872607Ez
    public final C07DV<? extends InterfaceC1867507Da<Object>> LIZ(C1871807Er params) {
        Intrinsics.checkNotNullParameter(params, "params");
        final InterfaceC1822806yF interfaceC1822806yF = params.LIZIZ;
        return new BaseElement<C1868107Dg>(interfaceC1822806yF) { // from class: X.07DS
            public final ElementType LIZJ;

            @Override // X.C07DV
            public final void LJFF() {
            }

            @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.morepanel.business.element.BaseElement
            public final void LJIIIIZZ(View elementView) {
                Intrinsics.checkNotNullParameter(elementView, "elementView");
            }

            @Override // X.InterfaceC1868607Dl
            public final void onRecycle() {
            }

            @Override // X.C07DV
            public final void release() {
            }

            @Override // X.InterfaceC1868607Dl
            public final ElementType LJ() {
                return this.LIZJ;
            }

            @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.morepanel.business.element.BaseElement
            public final Integer LJII() {
                return Integer.valueOf(R.layout.__res_0x7f0d42a3);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(interfaceC1822806yF);
                Intrinsics.checkNotNullParameter(interfaceC1822806yF, "session");
                this.LIZJ = ElementType.SimpleDivider;
            }

            @Override // X.C07DV
            public final void LIZJ(InterfaceC1867507Da model) {
                int i;
                Intrinsics.checkNotNullParameter(model, "model");
                if (C18561078q.LIZIZ()) {
                    i = 336992291;
                } else {
                    i = 352321535;
                }
                View view = this.LIZ;
                if (view != null) {
                    view.setBackgroundColor(i);
                }
            }
        };
    }
}
