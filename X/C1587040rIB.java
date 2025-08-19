package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.PSTextMessageViewHolder;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.PublicScreenConfig$ViewBinderType;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rIB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1587040rIB implements InterfaceC1588820rL3<AbstractC1586930rI0, PSTextMessageViewHolder> {
    public static final C1587040rIB LIZ = new C1587040rIB();
    public static final PublicScreenConfig$ViewBinderType LIZIZ = PublicScreenConfig$ViewBinderType.EMOJI_COMMON_TEXT;
    public static C1588990rLK LIZJ;

    @Override // X.InterfaceC1588820rL3
    public final PublicScreenConfig$ViewBinderType LIZJ() {
        return LIZIZ;
    }

    @Override // X.InterfaceC1588820rL3
    public final AbstractC1589150rLa LIZ(LayoutInflater layoutInflater, ViewGroup parent, InterfaceC1385405Np interfaceC1385405Np) throws Throwable {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d3d19, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams() == null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new RecyclerView.LayoutParams(-1, -2));
        }
        return new PSTextMessageViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, interfaceC1385405Np);
    }

    @Override // X.InterfaceC1588820rL3
    public final void LIZLLL(AbstractC1589150rLa abstractC1589150rLa, AbstractC1588420rKP abstractC1588420rKP, int i, C1588990rLK c1588990rLK) {
        C1588870rL8.LIZ(this, abstractC1589150rLa, abstractC1588420rKP, i, c1588990rLK);
    }

    @Override // X.InterfaceC1588820rL3
    public final void LIZIZ(AbstractC1589150rLa abstractC1589150rLa, AbstractC1588420rKP abstractC1588420rKP, int i, C1588990rLK c1588990rLK) {
        C1588990rLK c1588990rLK2;
        PSTextMessageViewHolder viewHolder = (PSTextMessageViewHolder) abstractC1589150rLa;
        AbstractC1586930rI0 item = (AbstractC1586930rI0) abstractC1588420rKP;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(item, "item");
        if (c1588990rLK != null && ((c1588990rLK2 = LIZJ) == null || c1588990rLK2.LIZ != c1588990rLK.LIZ || c1588990rLK2.LIZIZ != c1588990rLK.LIZIZ || !Intrinsics.areEqual(c1588990rLK2.LIZJ, c1588990rLK.LIZJ) || c1588990rLK2.LIZLLL != c1588990rLK.LIZLLL || c1588990rLK2.LJ != c1588990rLK.LJ || c1588990rLK2.LJI != c1588990rLK.LJI || c1588990rLK2.LJII != c1588990rLK.LJII || c1588990rLK2.LJIIIIZZ != c1588990rLK.LJIIIIZZ)) {
            LIZJ = new C1588990rLK(c1588990rLK.LIZ, c1588990rLK.LIZIZ, c1588990rLK.LIZJ, c1588990rLK.LIZLLL, c1588990rLK.LJ, C1621630sBy.LIZJ(3.0f), c1588990rLK.LJI, c1588990rLK.LJII, c1588990rLK.LJIIIIZZ);
        }
        viewHolder.i2(item, LIZJ);
    }
}
