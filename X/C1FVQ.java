package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.creativex.mediaimport.repository.api.BuiltInMaterialType;
import com.bytedance.creativex.mediaimport.view.internal.base.BaseMediaSelectListView;
import com.bytedance.creativex.mediaimport.view.internal.viewholder.MediaSelectViewHolder;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FVQ, reason: invalid class name */
/* loaded from: classes47.dex */
public class C1FVQ extends BaseMediaSelectListView<InterfaceC568000M9j> {
    @Override // com.bytedance.creativex.mediaimport.view.internal.base.BaseMediaSelectListView
    public MediaSelectViewHolder LJIJI(ViewGroup parent, int i, Function3 contentClickListener, Function3 selectorClickListener) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(contentClickListener, "contentClickListener");
        Intrinsics.checkNotNullParameter(selectorClickListener, "selectorClickListener");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d375b, parent, false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.i0m);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        return new MediaSelectViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, contentClickListener, selectorClickListener, this.LJIILJJIL.LJJIJL);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1FVQ(Context context, LifecycleOwner lifecycle, BuiltInMaterialType categoryType, InterfaceC568420MAz interfaceC568420MAz, InterfaceC567960M9f interfaceC567960M9f, InterfaceC568440MBb interfaceC568440MBb, ViewGroup viewGroup, boolean z, Function1 function1) {
        super(context, lifecycle, categoryType, interfaceC568420MAz, interfaceC567960M9f, interfaceC568440MBb, viewGroup, z, function1);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(categoryType, "categoryType");
    }
}
