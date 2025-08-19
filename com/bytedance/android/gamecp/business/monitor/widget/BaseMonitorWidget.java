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
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public abstract class BaseMonitorWidget<P extends InterfaceC673990QPa> extends PureWidget<P> implements InterfaceC19669111qg {
    public final Lazy c;

    @Override // com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC19666511qG
    public final C19670711qw ng() {
        return vh().b;
    }

    @Override // com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onCreate() {
        vh().LIZJ(new ALambdaS870S0100000_39(this, 142));
    }

    public final C19670611qv vh() {
        return (C19670611qv) this.c.getValue();
    }

    public BaseMonitorWidget() {
        super(null);
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 143));
    }

    @Override // com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onDestroy() {
        Object objCreateFailure;
        try {
            super.onDestroy();
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.mon.w.BaseMonitorWidget", "odes", "java/lang/Throwable", ProfileManager.VERSION);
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
        vh().LIZ(true);
        super.setWidgetCallback(widgetCallback);
    }

    public void J4(P props) {
        Intrinsics.checkNotNullParameter(props, "props");
        vh().LIZLLL(props);
        vh().LIZIZ(true);
    }

    @Override // com.bytedance.ies.sve_core.PureWidget
    public final void afterUpdate(P props) {
        Intrinsics.checkNotNullParameter(props, "props");
        super.afterUpdate(props);
        vh().LIZIZ(false);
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
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.mon.w.BaseMonitorWidget", "willUpdate", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C19663711po.LIZ(getClass().getSimpleName(), "willUpdate", thM1869exceptionOrNullimpl.getMessage());
        }
    }
}
