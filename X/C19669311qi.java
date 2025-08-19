package X;

import X.C19669211qh;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.business.dynamiccommon.widget.PageLoadingWidgetV2;
import com.bytedance.android.gamecp.business.gamedetail.view.NestedParentRecyclerView;
import com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorWidget;
import com.bytedance.ies.sve_core.PureWidget;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* renamed from: X.11qi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19669311qi extends BaseMonitorWidget<C19669211qh> implements InterfaceC19669411qj {
    public final C19664911q0 d;
    public PageLoadingWidgetV2 e;
    public View f;
    public PureWidget<DetailPageViewItemProps> g;
    public View h;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d1440;
    }

    @Override // com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        sendIntent(C19620211in.LIZ);
    }

    @Override // com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        sendIntent(C19620311io.LIZ);
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        super.onPause();
        sendIntent(C19620411ip.LIZ);
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        sendIntent(C19620511iq.LIZ);
    }

    @Override // X.InterfaceC19669411qj
    public final NestedParentRecyclerView H1() {
        LifecycleOwner lifecycleOwner = this.g;
        if (lifecycleOwner instanceof InterfaceC19669411qj) {
            Intrinsics.checkNotNull(lifecycleOwner, "null cannot be cast to non-null type com.bytedance.android.gamecp.business.gamedetail.view.INestedParentRecyclerViewProvider");
            return ((InterfaceC19669411qj) lifecycleOwner).H1();
        }
        return null;
    }

    @Override // com.bytedance.ies.sve_core.PureWidget
    public final void onMount() {
        C19665211q3 c19665211q3;
        super.onMount();
        this.e = new PageLoadingWidgetV2();
        PageLoadingWidgetV2 pageLoadingWidgetV2 = this.e;
        if (pageLoadingWidgetV2 != null) {
            pageLoadingWidgetV2.load(this, R.id.izt);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.izt);
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C19664911q0 c19664911q0 = this.d;
        if (c19664911q0 != null && (c19665211q3 = c19664911q0.LIZLLL) != null && !c19665211q3.LJ && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(0, c19664911q0.LIZLLL.LIZLLL, 0, 0);
        }
    }

    public C19669311qi(C19664911q0 c19664911q0) {
        this.d = c19664911q0;
    }

    @Override // com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorWidget, X.InterfaceC19672311rC
    public final void J4(InterfaceC673990QPa props) {
        Intrinsics.checkNotNullParameter(props, "props");
        super.J4(props);
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.page.root.AudienceGameDetailRootWidget$onUpdate$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19669211qh) obj).LIZ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 273));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.page.root.AudienceGameDetailRootWidget$onUpdate$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19669211qh) obj).LIZIZ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 274));
    }

    public final void wh(PureWidget<DetailPageViewItemProps> widget) {
        Class<?> cls;
        Intrinsics.checkNotNullParameter(widget, "widget");
        PureWidget<DetailPageViewItemProps> pureWidget = this.g;
        if (pureWidget != null) {
            cls = pureWidget.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(cls, widget.getClass())) {
            PureWidget<DetailPageViewItemProps> pureWidget2 = this.g;
            if (pureWidget2 != null) {
                pureWidget2.unLoad();
            }
            this.g = widget;
            PureWidget<DetailPageViewItemProps> pureWidget3 = this.g;
            if (pureWidget3 != null) {
                pureWidget3.load(this, R.id.izs);
            }
        }
    }
}
