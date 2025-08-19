package X;

import android.view.View;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.morepanel.business.element.SingleLineScrollElement;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.morepanel.core.element.ElementType;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Eu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1872107Eu implements InterfaceC1872607Ez {
    public static final Pair<ElementType, InterfaceC1872607Ez> LIZ = TuplesKt.to(ElementType.Extend, new C1872107Eu());

    @Override // X.InterfaceC1872607Ez
    public final C07DV<? extends InterfaceC1867507Da<Object>> LIZ(C1871807Er params) {
        Intrinsics.checkNotNullParameter(params, "params");
        final InterfaceC1822806yF interfaceC1822806yF = params.LIZIZ;
        return new SingleLineScrollElement(interfaceC1822806yF) { // from class: X.07DP
            public final ElementType LJFF;

            @Override // X.InterfaceC1868607Dl
            public final ElementType LJ() {
                return this.LJFF;
            }

            @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.morepanel.business.element.SingleLineScrollElement, X.C07DV
            public final /* bridge */ /* synthetic */ void LIZJ(InterfaceC1867507Da interfaceC1867507Da) {
                LJIIIZ((C1867907De) interfaceC1867507Da);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(interfaceC1822806yF);
                Intrinsics.checkNotNullParameter(interfaceC1822806yF, "session");
                this.LJFF = ElementType.Extend;
            }

            @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.morepanel.business.element.SingleLineScrollElement
            public final void LJIIIZ(C1867907De model) {
                boolean zIsAnchor;
                Intrinsics.checkNotNullParameter(model, "model");
                super.LJIIIZ(model);
                if (model.LIZJ >= 2) {
                    DataCenter dataCenter = this.LIZJ.getDataCenter();
                    boolean zIsPortrait = true;
                    if (dataCenter != null) {
                        zIsAnchor = DataCenterExtensionsKt.isAnchor(dataCenter, false);
                    } else {
                        zIsAnchor = false;
                    }
                    DataCenter dataCenter2 = this.LIZJ.getDataCenter();
                    if (dataCenter2 != null) {
                        zIsPortrait = DataCenterExtensionsKt.isPortrait(dataCenter2, true);
                    }
                    if (C04TP.LIZ(zIsAnchor, zIsPortrait)) {
                        View view = this.LIZ;
                        if (view != null) {
                            LayoutParamExtensionsKt.LJIILJJIL(UtilityKotlinExtentionsKt.LJIIJ(16), view);
                            return;
                        }
                        return;
                    }
                }
                View view2 = this.LIZ;
                if (view2 == null) {
                    return;
                }
                LayoutParamExtensionsKt.LJIILJJIL(UtilityKotlinExtentionsKt.LJIIJ(12), view2);
            }
        };
    }
}
