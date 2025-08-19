package com.bytedance.android.gamecp.business.monitor.widget;

import X.C19663711po;
import X.C19670611qv;
import X.C19670711qw;
import X.InterfaceC19669111qg;
import X.InterfaceC673990QPa;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.viewpager.PagerItemWidget;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public abstract class BaseMonitorPagerItemWidget<P extends InterfaceC673990QPa> extends PagerItemWidget<P> implements InterfaceC19669111qg {
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 137));

    @Override // com.bytedance.ies.viewpager.PagerItemWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC19666511qG
    public final C19670711qw ng() {
        return wh().b;
    }

    private final C19670611qv wh() {
        return (C19670611qv) this.c.getValue();
    }

    @Override // com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        wh().LIZJ(new ALambdaS870S0100000_39(this, 136));
    }

    @Override // com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        Object objCreateFailure;
        try {
            super.onDestroy();
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.mon.w.BaseMonitorPagerItemWidget", "odes", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C19663711po.LIZ(getClass().getSimpleName(), "onDestroy", thM1869exceptionOrNullimpl.getMessage());
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void setWidgetCallback(Widget.WidgetCallback widgetCallback) {
        wh().LIZ(true);
        super.setWidgetCallback(widgetCallback);
    }

    public void J4(P props) {
        Intrinsics.checkNotNullParameter(props, "props");
        wh().LIZLLL(props);
        wh().LIZIZ(true);
    }

    @Override // com.bytedance.ies.sve_core.PureWidget
    public void afterUpdate(P props) {
        Intrinsics.checkNotNullParameter(props, "props");
        super.afterUpdate(props);
        wh().LIZIZ(false);
    }

    @Override // com.bytedance.ies.sve_core.PureWidget, X.InterfaceC19672311rC
    public final void bf(P props) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(props, "props");
        try {
            super.bf(props);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.mon.w.BaseMonitorPagerItemWidget", "willUpdate", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C19663711po.LIZ(getClass().getSimpleName(), "willUpdate", thM1869exceptionOrNullimpl.getMessage());
        }
    }
}
