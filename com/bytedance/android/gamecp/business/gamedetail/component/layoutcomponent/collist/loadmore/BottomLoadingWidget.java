package com.bytedance.android.gamecp.business.gamedetail.component.layoutcomponent.collist.loadmore;

import X.C19636411lP;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget;
import com.bytedance.android.gamecp.business.view.GamePromoteBottomLoadingView;
import com.bytedance.ies.sve_list.RecyclerViewItemWidget;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes35.dex */
public final class BottomLoadingWidget extends BaseGameDetailWidget<C19636411lP> {
    public GamePromoteBottomLoadingView n;
    public final Lazy o;
    public final Function0<Unit> p;

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    public final void onMount() {
        super.onMount();
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return super.getLayoutId();
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sdk.widgets.Widget
    public final View getLayoutView() {
        return (View) this.o.getValue();
    }

    public final void Jh() {
        if (this.n == null) {
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            GamePromoteBottomLoadingView gamePromoteBottomLoadingView = new GamePromoteBottomLoadingView(context, null, 6);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(gamePromoteBottomLoadingView, new ViewGroup.LayoutParams(-1, -1));
            this.n = gamePromoteBottomLoadingView;
            ViewGroup viewGroup = (ViewGroup) this.o.getValue();
            if (viewGroup != null) {
                viewGroup.addView(this.n);
            }
            GamePromoteBottomLoadingView gamePromoteBottomLoadingView2 = this.n;
            if (gamePromoteBottomLoadingView2 != null) {
                gamePromoteBottomLoadingView2.setOnRetryClickListener(this.p);
            }
        }
    }

    public BottomLoadingWidget(Function1<? super RecyclerViewItemWidget<C19636411lP>, ? extends Object> function1) {
        super(null, function1, null, 4);
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 10));
        this.p = new ALambdaS870S0100000_39(this, 101);
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, X.InterfaceC19672311rC
    /* renamed from: Kh, reason: merged with bridge method [inline-methods] */
    public final void J4(C19636411lP props) {
        Intrinsics.checkNotNullParameter(props, "props");
        super.J4(props);
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.layoutcomponent.collist.loadmore.BottomLoadingWidget$onUpdate$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19636411lP) obj).LIZ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS904S0100000_20(this, 18));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.layoutcomponent.collist.loadmore.BottomLoadingWidget$onUpdate$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19636411lP) obj).LIZIZ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS904S0100000_20(this, 19));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.layoutcomponent.collist.loadmore.BottomLoadingWidget$onUpdate$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19636411lP) obj).LIZJ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS512S0200000_39(props, this, 61));
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget
    public final void Ih(boolean z, DetailPageViewItemProps data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }
}
