package com.bytedance.android.gamecp.business.monitor.widget;

import X.C19663711po;
import X.C19670611qv;
import X.C19670711qw;
import X.InterfaceC19669111qg;
import X.InterfaceC19673111rK;
import X.InterfaceC673990QPa;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sve_list.RecyclerViewItemWidget;
import com.bytedance.ies.sve_list.SVEAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes35.dex */
public abstract class BaseMonitorRecyclerItemWidget<P extends InterfaceC19673111rK> extends RecyclerViewItemWidget<P> implements InterfaceC19669111qg {
    public final Lazy i;

    @Override // com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC19666511qG
    public final C19670711qw ng() {
        return Bh().b;
    }

    private final C19670611qv Bh() {
        return (C19670611qv) this.i.getValue();
    }

    @Override // com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        Bh().LIZJ(new ALambdaS870S0100000_39(this, 138));
    }

    @Override // com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        Object objCreateFailure;
        try {
            super.onDestroy();
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.mon.w.BaseMonitorRecyclerItemWidget", "odes", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C19663711po.LIZ(getClass().getSimpleName(), "onDestroy", thM1869exceptionOrNullimpl.getMessage());
        }
    }

    @Override // com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    public final /* bridge */ /* synthetic */ void afterUpdate(InterfaceC673990QPa interfaceC673990QPa) {
        afterUpdate((InterfaceC19673111rK) interfaceC673990QPa);
    }

    @Override // com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget, X.InterfaceC19672311rC
    public final /* bridge */ /* synthetic */ void bf(InterfaceC673990QPa interfaceC673990QPa) {
        bf((InterfaceC19673111rK) interfaceC673990QPa);
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void setWidgetCallback(Widget.WidgetCallback widgetCallback) {
        Bh().LIZ(true);
        super.setWidgetCallback(widgetCallback);
    }

    @Override // X.InterfaceC19672311rC
    /* renamed from: Ch, reason: merged with bridge method [inline-methods] */
    public void J4(P props) {
        Intrinsics.checkNotNullParameter(props, "props");
        Bh().LIZLLL(props);
        Bh().LIZIZ(true);
    }

    @Override // com.bytedance.ies.sve_list.RecyclerViewItemWidget
    /* renamed from: wh */
    public final void afterUpdate(P props) {
        Intrinsics.checkNotNullParameter(props, "props");
        super.afterUpdate(props);
        Bh().LIZIZ(false);
    }

    @Override // com.bytedance.ies.sve_list.RecyclerViewItemWidget
    /* renamed from: zh */
    public final void bf(P props) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(props, "props");
        try {
            super.bf(props);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.mon.w.BaseMonitorRecyclerItemWidget", "willUpdate", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C19663711po.LIZ(getClass().getSimpleName(), "willUpdate", thM1869exceptionOrNullimpl.getMessage());
        }
    }

    public BaseMonitorRecyclerItemWidget(SVEAdapter<? super P, ?> sVEAdapter, Function1<? super RecyclerViewItemWidget<P>, ? extends Object> function1) {
        super(sVEAdapter, function1);
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 139));
    }

    public static void Dh(BaseMonitorRecyclerItemWidget baseMonitorRecyclerItemWidget, Object obj, PropertyReference1Impl getField, Function1 onDiff) {
        AFLambdaS453S0000000_39 equal = AFLambdaS453S0000000_39.get$arr$(39);
        baseMonitorRecyclerItemWidget.getClass();
        Intrinsics.checkNotNullParameter(getField, "getField");
        Intrinsics.checkNotNullParameter(equal, "equal");
        Intrinsics.checkNotNullParameter(onDiff, "onDiff");
        Object objInvoke = getField.invoke(obj);
        Object objProps = baseMonitorRecyclerItemWidget.props();
        Object objInvoke2 = null;
        if (objProps != null) {
            objInvoke2 = getField.invoke(objProps);
        }
        if (!((Boolean) equal.invoke(objInvoke2, objInvoke)).booleanValue()) {
            onDiff.invoke(objInvoke);
        }
    }
}
