package X;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.morepanel.business.element.SingleLineScrollElement;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.morepanel.core.element.ElementType;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Es, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1871907Es implements InterfaceC1872607Ez {
    public static final Pair<ElementType, InterfaceC1872607Ez> LIZ = TuplesKt.to(ElementType.Basic, new C1871907Es());

    @Override // X.InterfaceC1872607Ez
    public final C07DV<? extends InterfaceC1867507Da<Object>> LIZ(C1871807Er params) {
        Intrinsics.checkNotNullParameter(params, "params");
        final InterfaceC1822806yF interfaceC1822806yF = params.LIZIZ;
        return new SingleLineScrollElement(interfaceC1822806yF) { // from class: X.07DQ
            public final ElementType LJFF;
            public final int LJI;
            public final int LJII;

            @Override // X.InterfaceC1868607Dl
            public final ElementType LJ() {
                return this.LJFF;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(interfaceC1822806yF);
                Intrinsics.checkNotNullParameter(interfaceC1822806yF, "session");
                this.LJFF = ElementType.Basic;
                this.LJI = UtilityKotlinExtentionsKt.LJIIJ(40);
                this.LJII = UtilityKotlinExtentionsKt.LJIIJ(16);
            }

            @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.morepanel.business.element.SingleLineScrollElement, com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.morepanel.business.element.BaseElement
            public final void LJIIIIZZ(View elementView) {
                ViewGroup.MarginLayoutParams marginLayoutParams;
                Intrinsics.checkNotNullParameter(elementView, "elementView");
                super.LJIIIIZZ(elementView);
                View view = this.LIZ;
                ViewGroup.LayoutParams layoutParams = null;
                if (view != null) {
                    layoutParams = view.getLayoutParams();
                }
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    int i = marginLayoutParams.bottomMargin;
                    int i2 = this.LJI;
                    if (i != i2) {
                        marginLayoutParams.bottomMargin = i2;
                    }
                    int i3 = marginLayoutParams.topMargin;
                    int i4 = this.LJII;
                    if (i3 != i4) {
                        marginLayoutParams.topMargin = i4;
                    }
                }
            }
        };
    }
}
