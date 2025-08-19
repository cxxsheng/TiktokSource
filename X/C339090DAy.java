package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.feed.widget.FlowTinyProductView;
import com.bytedance.android.shopping.product.flow.view.bottom.ProductFlowCardBuyButton;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0DAy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C339090DAy extends AbstractC339060DAv<C0DE8> implements C0D91 {
    @Override // X.AbstractC339060DAv, com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.jedi.ext.adapter.JediViewHolder, com.bytedance.jedi.ext.adapter.multitype.MultiTypeViewHolder
    public final void attachToWindow() {
        super.attachToWindow();
        C339100DAz.LIZIZ(this.itemView.getContext(), i2(), (C0DE8) getItem());
    }

    @Override // com.bytedance.jedi.ext.adapter.JediViewHolder
    public final void onDestroy() {
        FlowTinyProductView flowTinyProductView;
        Disposable disposable;
        super.onDestroy();
        View view = this.itemView;
        if ((view instanceof FlowTinyProductView) && (flowTinyProductView = (FlowTinyProductView) view) != null && (disposable = flowTinyProductView.c.c) != null) {
            disposable.dispose();
        }
    }

    @Override // X.AbstractC339060DAv
    public final void h2(View view) throws JSONException {
        Intrinsics.checkNotNullParameter(view, "view");
        j2((C0DE8) getItem());
    }

    @Override // X.AbstractC339060DAv
    public final void k2(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        C339100DAz.LIZ(this.itemView.getContext(), this.c);
    }

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final void onBind(Object obj) {
        FlowTinyProductView flowTinyProductView;
        ProductFlowCardBuyButton buyButton;
        FlowTinyProductView flowTinyProductView2;
        final C0DE8 item = (C0DE8) obj;
        Intrinsics.checkNotNullParameter(item, "item");
        this.c = item;
        item.LJIL = getAdapterPosition() - 1;
        View view = this.itemView;
        if ((view instanceof FlowTinyProductView) && (flowTinyProductView2 = (FlowTinyProductView) view) != null) {
            flowTinyProductView2.LIZIZ(item);
        }
        View view2 = this.itemView;
        if ((view2 instanceof FlowTinyProductView) && (flowTinyProductView = (FlowTinyProductView) view2) != null && (buyButton = flowTinyProductView.getBuyButton()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(buyButton, new AbstractViewOnClickListenerC324150CgU() { // from class: X.0DB7
                @Override // X.AbstractViewOnClickListenerC324150CgU
                public final void LIZ(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    this.g.e.invoke(item, Integer.valueOf(r0.getAdapterPosition() - 1), v);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(null, "bind_product_flow_card", 1);
                }
            });
        }
        View view3 = this.itemView;
        if ((view3 instanceof FlowTinyProductView) && view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new AbstractViewOnClickListenerC324150CgU() { // from class: X.0DB9
                {
                    super(null, "bind_product_flow_card", 1);
                }

                @Override // X.AbstractViewOnClickListenerC324150CgU
                public final void LIZ(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    this.g.f.invoke(Integer.valueOf(r0.getAdapterPosition() - 1), v);
                }
            });
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C339090DAy(ViewGroup viewGroup, Fragment fragment) {
        FlowTinyProductView flowTinyProductView;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        super(new FlowTinyProductView(context, null, 6), fragment);
        View view = this.itemView;
        if ((view instanceof FlowTinyProductView) && (flowTinyProductView = (FlowTinyProductView) view) != null) {
            flowTinyProductView.setStyle(3);
        }
        C0D26 c0d26 = C291270BNa.g;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        c0d26.getClass();
        C0D26.LIZIZ(itemView, true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.b, new RecyclerView.LayoutParams(-1, -2));
    }
}
