package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.morepanel.business.element.BaseElement;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.morepanel.core.element.ElementType;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Et, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1872007Et implements InterfaceC1872607Ez {
    public static final Pair<ElementType, InterfaceC1872607Ez> LIZ = TuplesKt.to(ElementType.BottomSpace, new C1872007Et());

    @Override // X.InterfaceC1872607Ez
    public final C07DV<? extends InterfaceC1867507Da<Object>> LIZ(C1871807Er params) {
        Intrinsics.checkNotNullParameter(params, "params");
        final InterfaceC1822806yF interfaceC1822806yF = params.LIZIZ;
        return new BaseElement<C1868007Df>(interfaceC1822806yF) { // from class: X.06yE
            public final ElementType LIZJ;

            @Override // X.C07DV
            public final void LJFF() {
            }

            @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.morepanel.business.element.BaseElement
            public final Integer LJII() {
                return null;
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

            @Override // X.C07DV
            public final void LIZJ(InterfaceC1867507Da model) {
                Intrinsics.checkNotNullParameter(model, "model");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(interfaceC1822806yF);
                Intrinsics.checkNotNullParameter(interfaceC1822806yF, "session");
                this.LIZJ = ElementType.BottomSpace;
            }

            @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.morepanel.business.element.BaseElement
            public final View LJI(ViewGroup parent) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                View view = new View(parent.getContext());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(-1, UtilityKotlinExtentionsKt.LJIIJ(40)));
                return view;
            }
        };
    }
}
