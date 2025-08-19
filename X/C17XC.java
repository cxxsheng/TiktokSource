package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.anya.BaseMVIComposableView;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.profit.fansclub.widget.entrance.data.EntranceDataSource;
import com.bytedance.android.live.profit.fansclub.widget.entrance.mviview.DoubleEntranceMVIView;
import com.bytedance.android.live.profit.fansclub.widget.entrance.mviview.FollowMVIView;
import com.bytedance.android.live.profit.fansclub.widget.entrance.mviview.SingleEntranceMVIView;
import com.bytedance.android.live.profit.fansclub.widget.entrance.mviview.TipMVIView;
import com.ss.android.ugc.aweme.R;
import java.util.Collection;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17XC, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17XC extends BaseMVIComposableView<C17ZI, AbstractC21084817Wh> {
    public final Context LJIIJ;
    public final ViewGroup LJIIJJI;
    public final boolean LJIIL;
    public final boolean LJIILIIL;
    public final View LJIILJJIL;
    public final ViewGroup LJIILL;
    public final ViewGroup LJIILLIIL;
    public final ViewGroup LJIIZILJ;
    public final ViewGroup LJIJ;

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJIIIIZZ() {
        EntranceDataSource entranceDataSourceLIZ = C21068617Qb.LIZ();
        if (entranceDataSourceLIZ != null) {
            entranceDataSourceLIZ.g = false;
        }
    }

    @Override // com.bytedance.android.anya.BaseMVIComposableView
    public final Collection<InterfaceC21107417c5<C17ZI, ?, ?>> LJIILL() {
        if (!this.LJIILIIL) {
            UtilityKotlinExtentionsKt.LJIJI(this.LJIILLIIL);
            UtilityKotlinExtentionsKt.LJIJI(this.LJIIZILJ);
            return CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC21106817bz[]{new FollowMVIView(this.LJIIJ, this.LJIILL, this.LJIIL), new TipMVIView(this.LJIIJ, this.LJIJ)});
        }
        UtilityKotlinExtentionsKt.LJIL(this.LJIILLIIL);
        UtilityKotlinExtentionsKt.LJIL(this.LJIIZILJ);
        return CollectionsKt__CollectionsKt.listOf(new FollowMVIView(this.LJIIJ, this.LJIILL, this.LJIIL), new SingleEntranceMVIView(this.LJIIJ, this.LJIILLIIL, this.LJIIL), new DoubleEntranceMVIView(this.LJIIJ, this.LJIIZILJ), new TipMVIView(this.LJIIJ, this.LJIJ));
    }

    public C17XC(Context context, ViewGroup containerView, boolean z, boolean z2) throws Throwable {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        this.LJIIJ = context;
        this.LJIIJJI = containerView;
        this.LJIIL = z;
        this.LJIILIIL = z2;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (z) {
            i = R.layout.__res_0x7f0d41cd;
        } else {
            i = R.layout.__res_0x7f0d41cb;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, i, containerView, true);
        this.LJIILJJIL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.jcj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJIILL = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ye3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJIILLIIL = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.gbz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LJIIZILJ = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0kz_res_0x7f0aad1f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.LJIJ = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
    }
}
