package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Frc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2324211Frc extends AbstractC2294651El2<C2325071Ft0, C2324201Frb> {
    public final ShoppingGuideViewModel LIZ;

    @Override // X.AbstractC2294651El2
    public final boolean LIZIZ(int i) {
        return i == 105;
    }

    public C2324211Frc(ShoppingGuideViewModel shoppingGuideViewModel) {
        this.LIZ = shoppingGuideViewModel;
    }

    @Override // X.AbstractC2294651El2
    public final int LIZ(InterfaceC1101290eei data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return 105;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.1Frb] */
    @Override // X.AbstractC2294651El2
    public final C2324201Frb LIZJ(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        final View view = new View(parent.getContext());
        return new AbstractC2324261Frh<C2325071Ft0>(this, view) { // from class: X.1Frb
            @Override // X.AbstractC2324271Fri, X.AbstractC2294591Ekw, X.InterfaceC2294611Eky
            public final int LJIIL() {
                return 0;
            }

            @Override // X.AbstractC2324271Fri, X.AbstractC2294591Ekw, X.InterfaceC2294611Eky
            public final int LJJZ() {
                return 0;
            }

            @Override // X.AbstractC2324271Fri
            public final View i2() {
                return null;
            }

            @Override // X.AbstractC2324261Frh, X.AbstractC2324271Fri, X.AbstractC2294591Ekw
            public final void onBind(Object data) {
                Intrinsics.checkNotNullParameter(data, "data");
                super.onBind(data);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.itemView, new ViewGroup.LayoutParams(-1, 0));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(view, this.LIZ);
                Intrinsics.checkNotNullParameter(view, "itemView");
            }
        };
    }
}
