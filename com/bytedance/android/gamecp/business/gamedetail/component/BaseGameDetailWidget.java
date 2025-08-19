package com.bytedance.android.gamecp.business.gamedetail.component;

import X.C0QSS;
import X.C19601211fj;
import X.C19657511oo;
import X.C19658011ot;
import X.C19674411rX;
import X.C823010WAe;
import X.InterfaceC19618411iV;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.business.gamedetail.base.track.ViewExposureHelper;
import com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget;
import com.bytedance.android.gamecp.common.whiteboxtest.GamecpWhiteBoxTester;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sve_list.SVEAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS976S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes35.dex */
public abstract class BaseGameDetailWidget<T extends DetailPageViewItemProps> extends BaseMonitorRecyclerItemWidget<T> {
    public final /* synthetic */ ViewExposureHelper<T> j;
    public final String k;
    public Function1<? super BaseGameDetailWidget<T>, Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public View f5399m;

    public BaseGameDetailWidget() {
        this(null, null, null, 7);
    }

    public abstract void Ih(boolean z, T t2);

    @Override // com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.sve_list.RecyclerViewItemWidget
    public boolean xh() {
        return true;
    }

    @Override // com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    public void onUnMount() {
        super.onUnMount();
        ViewExposureHelper<T> viewExposureHelper = this.j;
        viewExposureHelper.LIZ();
        viewExposureHelper.c = null;
        viewExposureHelper.d = null;
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public View getLayoutView() {
        if (this.f5399m == null) {
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            this.f5399m = C823010WAe.LIZ(context, getLayoutId());
        }
        return this.f5399m;
    }

    public final List<C19658011ot> Fh() {
        List<C19658011ot> list;
        try {
            C19657511oo c19657511oo = (C19657511oo) ((InterfaceC19618411iV) useState(new C19674411rX<>("nav_tab_info_list"), null).getFirst()).LIZIZ();
            if (c19657511oo == null || (list = c19657511oo.LIZ) == null) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            return list;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.com3.bas164", "gnav4tabi", "java/lang/Exception", ProfileManager.VERSION);
            return CollectionsKt__CollectionsKt.emptyList();
        }
    }

    @Override // com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    public void onMount() {
        super.onMount();
        Function1<? super BaseGameDetailWidget<T>, Unit> function1 = this.l;
        if (function1 != null) {
            function1.invoke(this);
        }
        sendIntent(new C0QSS(Reflection.getOrCreateKotlinClass(getClass()).getSimpleName(), 1));
        View contentView = this.contentView;
        Intrinsics.checkNotNullExpressionValue(contentView, "contentView");
        this.j.LIZJ(contentView, new ALambdaS976S0100000_39(this, 4));
        Lazy<GamecpWhiteBoxTester> lazy = GamecpWhiteBoxTester.LIZIZ;
        C19601211fj.LIZ().getClass();
    }

    public final void Eh(Function1 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.l = block;
    }

    @Override // com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, X.InterfaceC19672311rC
    /* renamed from: Hh */
    public void J4(T props) {
        Intrinsics.checkNotNullParameter(props, "props");
        super.J4(props);
        this.j.b = props;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BaseGameDetailWidget(SVEAdapter sVEAdapter, Function1 function1, String str, int i) {
        sVEAdapter = (i & 1) != 0 ? null : sVEAdapter;
        function1 = (i & 2) != 0 ? null : function1;
        str = (i & 4) != 0 ? null : str;
        super(sVEAdapter, function1);
        this.j = new ViewExposureHelper<>();
        this.k = str;
    }
}
