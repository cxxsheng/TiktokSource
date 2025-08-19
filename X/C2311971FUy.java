package X;

import Y.AObjectS166S0100000_29;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.creativex.mediaimport.view.internal.MaterialSelectedState;
import com.bytedance.creativex.mediaimport.view.internal.viewholder.SelectionListViewHolder;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS410S0000000_50;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FUy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2311971FUy extends C2311981FUz {
    public final C1FU9<InterfaceC568000M9j> LJIJ;

    @Override // com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectionListView, com.bytedance.creativex.mediaimport.view.internal.base.BaseMediaCoreListView
    public final void LJII() {
        super.LJII();
        LifecycleOwner lifecycleOwner = this.LIZIZ;
        C1FU9<InterfaceC568000M9j> c1fu9 = this.LJIJ;
        if (c1fu9 != null) {
            c1fu9.ub().observe(lifecycleOwner, new AObjectS166S0100000_29(this, 23));
        }
    }

    @Override // com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectionListView
    public final void LJIJJ(boolean z) {
        LJIJJLI(!z);
    }

    public final void LJIJJLI(boolean z) {
        C0U20.LIZIZ(LJ(), z);
    }

    @Override // com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectionListView, com.bytedance.creativex.mediaimport.view.internal.base.BaseMediaCoreListView
    public final View LJIIJ(ViewGroup viewGroup) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZ), R.layout.__res_0x7f0d3761, viewGroup, true);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectionListView
    public final MaterialSelectedState LJIJI(InterfaceC568000M9j data) {
        MaterialSelectedState materialSelectedStateVb;
        Intrinsics.checkNotNullParameter(data, "data");
        C1FU9<InterfaceC568000M9j> c1fu9 = this.LJIJ;
        if (c1fu9 == null || (materialSelectedStateVb = c1fu9.vb(data)) == null) {
            return MaterialSelectedState.NON_SELECTED;
        }
        return materialSelectedStateVb;
    }

    @Override // X.C2311981FUz, com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectionListView
    public final SelectionListViewHolder LJIJ(ViewGroup parent, int i, Function3 contentClickListener, Function3 cancelClickListener) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(contentClickListener, "contentClickListener");
        Intrinsics.checkNotNullParameter(cancelClickListener, "cancelClickListener");
        SelectionListViewHolder selectionListViewHolderLJIJ = super.LJIJ(parent, i, contentClickListener, cancelClickListener);
        C1FV7 c1fv7 = (C1FV7) selectionListViewHolderLJIJ.c.getValue();
        if (c1fv7 != null) {
            c1fv7.LIZJ(AFLambdaS410S0000000_50.get$arr$(31));
            View itemView = selectionListViewHolderLJIJ.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            c1fv7.LIZIZ(new C1FVA(itemView, new ALambdaS918S0100000_34(selectionListViewHolderLJIJ, 7)));
        }
        return selectionListViewHolderLJIJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2311971FUy(Context context, LifecycleOwner lifecycle, InterfaceC568420MAz interfaceC568420MAz, C1FU9 c1fu9, ViewGroup viewGroup, Function1 function1) {
        super(context, lifecycle, interfaceC568420MAz, viewGroup, false, function1);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.LJIJ = c1fu9;
    }
}
