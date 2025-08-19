package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.anya.BaseMVIComposableView;
import com.bytedance.android.live.profit.fansclub.widget.entrance.data.EntranceDataSource;
import com.bytedance.android.live.profit.fansclub.widget.entrance.mviview.DoubleEntranceMVIView;
import com.bytedance.android.live.profit.fansclub.widget.entrance.mviview.FollowMVIView;
import com.bytedance.android.live.profit.fansclub.widget.entrance.mviview.SingleEntranceMVIView;
import com.ss.android.ugc.aweme.R;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17XB, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17XB extends BaseMVIComposableView<C17ZI, AbstractC21084817Wh> {
    public final Context LJIIJ;
    public final ViewGroup LJIIJJI;
    public final View LJIIL;
    public final ViewGroup LJIILIIL;
    public final ViewGroup LJIILJJIL;
    public final ViewGroup LJIILL;
    public final Collection<InterfaceC21107417c5<C17ZI, ?, ?>> LJIILLIIL;

    @Override // com.bytedance.android.anya.BaseMVIComposableView
    public final Collection<InterfaceC21107417c5<C17ZI, ?, ?>> LJIILL() {
        return this.LJIILLIIL;
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJIIIIZZ() {
        EntranceDataSource entranceDataSourceLIZ = C21068617Qb.LIZ();
        if (entranceDataSourceLIZ != null) {
            entranceDataSourceLIZ.g = false;
        }
    }

    public C17XB(Context context, ViewGroup containerView, View view, ViewGroup viewGroup, ViewGroup viewGroup2, ViewGroup viewGroup3) {
        List listEmptyList;
        ViewGroup viewGroup4;
        ViewGroup viewGroup5;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        this.LJIIJ = context;
        this.LJIIJJI = containerView;
        this.LJIIL = view;
        this.LJIILIIL = viewGroup;
        this.LJIILJJIL = viewGroup2;
        this.LJIILL = viewGroup3;
        if (view == null) {
            this.LJIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d41cb, containerView, true);
        }
        if (viewGroup == null) {
            View view2 = this.LJIIL;
            if (view2 != null) {
                viewGroup5 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.jcj);
            } else {
                viewGroup5 = null;
            }
            this.LJIILIIL = viewGroup5;
        }
        if (viewGroup2 == null) {
            View view3 = this.LJIIL;
            if (view3 != null) {
                viewGroup4 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.ye3);
            } else {
                viewGroup4 = null;
            }
            this.LJIILJJIL = viewGroup4;
        }
        if (viewGroup3 == null) {
            View view4 = this.LJIIL;
            this.LJIILL = view4 != null ? (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.gbz) : null;
        }
        ViewGroup viewGroup6 = this.LJIILIIL;
        if (viewGroup6 != null && this.LJIILJJIL != null && this.LJIILL != null) {
            Intrinsics.checkNotNull(viewGroup6);
            ViewGroup viewGroup7 = this.LJIILJJIL;
            Intrinsics.checkNotNull(viewGroup7);
            ViewGroup viewGroup8 = this.LJIILL;
            Intrinsics.checkNotNull(viewGroup8);
            listEmptyList = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC21107417c5[]{new FollowMVIView(context, viewGroup6, false), new SingleEntranceMVIView(context, viewGroup7, false), new DoubleEntranceMVIView(context, viewGroup8)});
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        this.LJIILLIIL = listEmptyList;
    }
}
