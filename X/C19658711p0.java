package X;

import X.InterfaceC19673111rK;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.gamedetail.view.NestedChildRecyclerView;
import com.bytedance.ies.sve_list.RecyclerViewItemWidget;
import com.bytedance.ies.sve_list.SVEAdapter;
import com.bytedance.ies.sve_list.SimpleRecyclerList;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11p0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19658711p0<Item extends InterfaceC19673111rK> extends SimpleRecyclerList<Item, NestedChildRecyclerView> {
    public View i;

    @Override // com.bytedance.ies.sve_list.RecyclerList, com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d13dd;
    }

    @Override // com.bytedance.ies.sve_list.SimpleRecyclerList, com.bytedance.ies.sve_list.RecyclerList, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final View getLayoutView() {
        if (this.i == null) {
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            this.i = C823010WAe.LIZ(context, R.layout.__res_0x7f0d13dd);
        }
        return this.i;
    }

    @Override // com.bytedance.ies.sve_list.RecyclerList
    /* renamed from: wh, reason: merged with bridge method [inline-methods] */
    public final NestedChildRecyclerView uh() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.zlg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return (NestedChildRecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19658711p0(Function2<? super Integer, ? super SVEAdapter<Item, NestedChildRecyclerView>, ? extends RecyclerViewItemWidget<? extends Item>> block, Function1<? super NestedChildRecyclerView, Unit> function1) {
        super(block, function1);
        Intrinsics.checkNotNullParameter(block, "block");
    }
}
