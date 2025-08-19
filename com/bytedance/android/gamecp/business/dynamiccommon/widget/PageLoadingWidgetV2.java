package com.bytedance.android.gamecp.business.dynamiccommon.widget;

import X.AbstractC19672511rE;
import X.C19663111pi;
import X.C2191408bV;
import X.InterfaceC673990QPa;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.gamecp.base.network.NetWorkStatusCode;
import com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorWidget;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes35.dex */
public final class PageLoadingWidgetV2 extends BaseMonitorWidget<C19663111pi> {
    public View e;
    public C2191408bV f;
    public View g;
    public TextView h;
    public View i;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 66));
    public int j = NetWorkStatusCode.SUCCESS.getValue();
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 65));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(52));

    @Override // com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final View getLayoutView() {
        return (View) this.d.getValue();
    }

    @Override // com.bytedance.ies.sve_core.PureWidget
    public final void onMount() {
        super.onMount();
        sendIntent(new AbstractC19672511rE() { // from class: X.11rF
        });
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final boolean isMergeMode() {
        if (this.containerView != null && this.d.getValue() != null) {
            return Intrinsics.areEqual(this.d.getValue().getClass(), this.containerView.getClass());
        }
        return false;
    }

    @Override // com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorWidget, X.InterfaceC19672311rC
    public final void J4(InterfaceC673990QPa props) {
        Intrinsics.checkNotNullParameter(props, "props");
        super.J4(props);
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.dynamiccommon.widget.PageLoadingWidgetV2$onUpdate$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C19663111pi) obj).LIZ);
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 47));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.dynamiccommon.widget.PageLoadingWidgetV2$onUpdate$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C19663111pi) obj).LIZIZ);
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 48));
    }
}
