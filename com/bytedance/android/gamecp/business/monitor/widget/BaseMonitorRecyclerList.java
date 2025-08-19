package com.bytedance.android.gamecp.business.monitor.widget;

import X.C19659011p3;
import X.C19663711po;
import X.C19670611qv;
import X.C19670711qw;
import X.InterfaceC19669111qg;
import X.InterfaceC19673111rK;
import X.InterfaceC673990QPa;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sve_list.RecyclerList;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public abstract class BaseMonitorRecyclerList<Props extends C19659011p3<Item>, Item extends InterfaceC19673111rK, RV extends RecyclerView> extends RecyclerList<Props, Item, RV> implements InterfaceC19669111qg {
    public final Lazy g;

    @Override // com.bytedance.ies.sve_list.RecyclerList, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC19666511qG
    public final C19670711qw ng() {
        return xh().b;
    }

    private final C19670611qv xh() {
        return (C19670611qv) this.g.getValue();
    }

    @Override // com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        xh().LIZJ(new ALambdaS870S0100000_39(this, 140));
    }

    @Override // com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        Object objCreateFailure;
        try {
            super.onDestroy();
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.mon.w.BaseMonitorRecyclerList", "odes", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C19663711po.LIZ(getClass().getSimpleName(), "onDestroy", thM1869exceptionOrNullimpl.getMessage());
        }
    }

    @Override // com.bytedance.ies.sve_list.RecyclerList, X.InterfaceC19672311rC
    public /* bridge */ /* synthetic */ void J4(InterfaceC673990QPa interfaceC673990QPa) {
        J4((C19659011p3) interfaceC673990QPa);
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void setWidgetCallback(Widget.WidgetCallback widgetCallback) {
        xh().LIZ(true);
        super.setWidgetCallback(widgetCallback);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseMonitorRecyclerList(Function2 block) {
        super(block, null);
        Intrinsics.checkNotNullParameter(block, "block");
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 141));
    }

    @Override // com.bytedance.ies.sve_core.PureWidget
    public final void afterUpdate(InterfaceC673990QPa props) {
        Intrinsics.checkNotNullParameter(props, "props");
        super.afterUpdate(props);
        xh().LIZIZ(false);
    }

    @Override // com.bytedance.ies.sve_list.RecyclerList
    /* renamed from: vh */
    public void J4(Props props) {
        Intrinsics.checkNotNullParameter(props, "props");
        xh().LIZLLL(props);
        xh().LIZIZ(true);
        super.J4(props);
    }

    @Override // com.bytedance.ies.sve_core.PureWidget, X.InterfaceC19672311rC
    public final void bf(InterfaceC673990QPa props) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(props, "props");
        try {
            super.bf(props);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.mon.w.BaseMonitorRecyclerList", "willUpdate", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C19663711po.LIZ(getClass().getSimpleName(), "willUpdate", thM1869exceptionOrNullimpl.getMessage());
        }
    }
}
