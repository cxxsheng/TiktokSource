package com.bytedance.android.gamecp.business.gamedetail.component.layoutcomponent.collist;

import X.C19626811jr;
import X.C19638211lh;
import X.C19656111oa;
import X.C19656211ob;
import X.C19658711p0;
import X.InterfaceC19657211ol;
import Y.ASListenerS27S0100000_39;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget;
import com.bytedance.android.gamecp.business.gamedetail.view.NestedChildRecyclerView;
import com.bytedance.ies.sve_list.RecyclerViewItemWidget;
import com.bytedance.ies.sve_list.SVEAdapter;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes35.dex */
public final class ColListWidget extends BaseGameDetailWidget<C19656111oa> implements InterfaceC19657211ol {
    public final C19656211ob n;
    public final Function2<Integer, SVEAdapter<DetailPageViewItemProps, ?>, RecyclerViewItemWidget<? extends DetailPageViewItemProps>> o;
    public final boolean p;
    public View q;
    public View r;
    public C19658711p0<DetailPageViewItemProps> s;

    /* renamed from: t, reason: collision with root package name */
    public Integer f5439t;
    public final Function0<Integer> u;
    public boolean v;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d1435;
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC19657211ol
    public final NestedChildRecyclerView Zb() {
        C19658711p0<DetailPageViewItemProps> c19658711p0 = this.s;
        if (c19658711p0 != null) {
            return c19658711p0.uh();
        }
        return null;
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    public final void onMount() {
        super.onMount();
        C19658711p0<DetailPageViewItemProps> c19658711p0 = new C19658711p0<>(this.o, new ALambdaS923S0100000_39(this, 142));
        Integer numValueOf = Integer.valueOf(R.id.d44);
        ViewGroup containerView = this.containerView;
        Intrinsics.checkNotNullExpressionValue(containerView, "containerView");
        c19658711p0.load(this, numValueOf, containerView);
        this.s = c19658711p0;
        this.q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.d44);
        this.r = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.d45);
        NestedChildRecyclerView nestedChildRecyclerViewZb = Zb();
        if (nestedChildRecyclerViewZb != null) {
            nestedChildRecyclerViewZb.addOnScrollListener(new ASListenerS27S0100000_39(this, 2));
        }
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, X.InterfaceC19672311rC
    /* renamed from: Jh, reason: merged with bridge method [inline-methods] */
    public final void J4(C19656111oa props) {
        Intrinsics.checkNotNullParameter(props, "props");
        super.J4(props);
        this.f5439t = props.LIZLLL;
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.layoutcomponent.collist.ColListWidget$onUpdate$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19656111oa) obj).LJFF;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 143));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.layoutcomponent.collist.ColListWidget$onUpdate$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19656111oa) obj).LJ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 144));
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget
    public final void Ih(boolean z, DetailPageViewItemProps data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ColListWidget(C19656211ob c19656211ob, C19626811jr c19626811jr, Function2 factory, Function1 function1) {
        boolean zAreEqual;
        C19638211lh c19638211lhLIZJ;
        super(null, function1, null, 4);
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.n = c19656211ob;
        this.o = factory;
        if (c19626811jr != null && (c19638211lhLIZJ = c19626811jr.LIZJ()) != null) {
            zAreEqual = Intrinsics.areEqual(c19638211lhLIZJ.LJI(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        this.p = zAreEqual;
        this.f5439t = 0;
        this.u = new ALambdaS870S0100000_39(this, 99);
        this.v = true;
    }
}
