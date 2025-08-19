package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectionListView;
import com.bytedance.creativex.mediaimport.view.internal.viewholder.SelectionListViewHolder;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FUz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public class C2311981FUz extends BaseMaterialSelectionListView<InterfaceC568000M9j> {
    @Override // com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectionListView
    public SelectionListViewHolder LJIJ(ViewGroup parent, int i, Function3 contentClickListener, Function3 cancelClickListener) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(contentClickListener, "contentClickListener");
        Intrinsics.checkNotNullParameter(cancelClickListener, "cancelClickListener");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3765, parent, false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.fva);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        return new SelectionListViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, contentClickListener, cancelClickListener);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2311981FUz(Context context, LifecycleOwner lifecycle, InterfaceC568420MAz<InterfaceC568000M9j> interfaceC568420MAz, ViewGroup viewGroup, boolean z, Function1<? super C1FV0, Unit> function1) {
        super(context, lifecycle, interfaceC568420MAz, viewGroup, z, function1);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
    }
}
