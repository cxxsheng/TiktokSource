package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.PublicScreenConfig$ViewBinderType;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rKM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1588390rKM implements InterfaceC1588820rL3<C1587080rIF, C1588400rKN> {
    public static final C1588390rKM LIZ = new C1588390rKM();
    public static final PublicScreenConfig$ViewBinderType LIZIZ = PublicScreenConfig$ViewBinderType.HOVER_AREA;

    @Override // X.InterfaceC1588820rL3
    public final PublicScreenConfig$ViewBinderType LIZJ() {
        return LIZIZ;
    }

    @Override // X.InterfaceC1588820rL3
    public final AbstractC1589150rLa LIZ(LayoutInflater layoutInflater, ViewGroup parent, InterfaceC1385405Np interfaceC1385405Np) throws Throwable {
        InterfaceC1588880rL9 interfaceC1588880rL9LLJI;
        InterfaceC1585630rFu value;
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i = C1588400rKN.e;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d3ebf, parent, false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ViewGroup.LayoutParams(-1, -2));
        InterfaceC1702406ep<InterfaceC1585630rFu> interfaceC1702406epLIZ = C1578100r3l.LIZ(null);
        if (interfaceC1702406epLIZ != null && (value = interfaceC1702406epLIZ.getValue()) != null) {
            interfaceC1588880rL9LLJI = value.LLJI();
        } else {
            interfaceC1588880rL9LLJI = null;
        }
        int iLIZ = C1588470rKU.LIZ(false, null, interfaceC1588880rL9LLJI);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        C1588470rKU.LJFF(iLIZ, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1588400rKN(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // X.InterfaceC1588820rL3
    public final void LIZLLL(AbstractC1589150rLa abstractC1589150rLa, AbstractC1588420rKP abstractC1588420rKP, int i, C1588990rLK c1588990rLK) {
        C1588870rL8.LIZ(this, abstractC1589150rLa, abstractC1588420rKP, i, c1588990rLK);
    }

    @Override // X.InterfaceC1588820rL3
    public final void LIZIZ(AbstractC1589150rLa abstractC1589150rLa, AbstractC1588420rKP abstractC1588420rKP, int i, C1588990rLK c1588990rLK) {
        C1588400rKN viewHolder = (C1588400rKN) abstractC1589150rLa;
        C1587080rIF item = (C1587080rIF) abstractC1588420rKP;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(item, "item");
        viewHolder.getClass();
        C1589570rMG.LIZ("HoverMessageViewHolder bind");
        int i2 = C1588400rKN.e;
        View itemView = viewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        C1588570rKe.LIZ(itemView, viewHolder.b, viewHolder.c, viewHolder.d, item);
    }
}
