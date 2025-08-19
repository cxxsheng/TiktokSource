package X;

import android.content.Context;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15b4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20591515b4 extends AbstractC20591115b0<C20591615b5, RecyclerView.ViewHolder> {
    public final LifecycleOwner c;
    public final C350590Di2 d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        return i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.15b6] */
    public C20591515b4(LifecycleOwner lifecycleOwner, C350590Di2 viewModel) {
        super(new DiffUtil.ItemCallback<C20591615b5>() { // from class: X.15b6
            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areContentsTheSame(C20591615b5 p0, C20591615b5 p1) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                Intrinsics.checkNotNullParameter(p1, "p1");
                return Intrinsics.areEqual(p0, p1);
            }

            @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
            public final boolean areItemsTheSame(C20591615b5 p0, C20591615b5 p1) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                Intrinsics.checkNotNullParameter(p1, "p1");
                return Intrinsics.areEqual(p0, p1);
            }
        });
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.c = lifecycleOwner;
        this.d = viewModel;
        setHasStableIds(true);
    }

    @Override // X.AbstractC20591115b0
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder holder, int i) {
        C20591215b1 c20591215b1;
        C20591615b5 item;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if ((holder instanceof C20591215b1) && (c20591215b1 = (C20591215b1) holder) != null && (item = getItem(i)) != null) {
            C20591315b2 c20591315b2 = c20591215b1.a;
            c20591315b2.getClass();
            if (i == 0) {
                ViewCompat.setBackground(c20591315b2.LIZ.getStateView(), DrawableDslKt.shapeDrawable(new ALambdaS926S0100000_42(c20591315b2, 16)));
                TextView stateView = c20591315b2.LIZ.getStateView();
                Context context = c20591315b2.LIZ.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                stateView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(PluginResourcesKt.pluginResources(context), R.color.__res_0x7f06087b));
            } else {
                ViewCompat.setBackground(c20591315b2.LIZ.getStateView(), DrawableDslKt.shapeDrawable(new ALambdaS926S0100000_42(c20591315b2, 15)));
                TextView stateView2 = c20591315b2.LIZ.getStateView();
                Context context2 = c20591315b2.LIZ.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                stateView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(PluginResourcesKt.pluginResources(context2), R.color.__res_0x7f061a50));
            }
            ECFrescoHelper.bindImage(c20591315b2.LIZ.getAvatarView(), item.LIZIZ);
            c20591315b2.LIZ.getUserNameView().setText(item.LIZ);
            c20591315b2.LIZ.getTimeView().setText(item.LIZLLL);
            c20591315b2.LIZ.getPriceView().updatePrice(new ALambdaS926S0100000_42(item, 17));
            c20591315b2.LIZ.getStateView().setText(item.LJ);
        }
    }
}
