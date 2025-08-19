package X;

import X.C19656911oi;
import Y.ASListenerS27S0100000_39;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.business.gamedetail.page.BaseGameDetailTabWidget;
import com.bytedance.android.gamecp.business.gamedetail.view.NestedChildRecyclerView;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.track.TrackRegisterStrategy;
import com.bytedance.ies.sve_core.PureWidget;
import com.ss.android.ugc.aweme.R;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* renamed from: X.11oj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19657011oj extends BaseGameDetailTabWidget<C19656911oi> {
    public final C19626811jr i;
    public final Function1<String, PureWidget<DetailPageViewItemProps>> j;
    public final Function1<PureWidget<C19656911oi>, Unit> k;
    public final List<C19658811p1> l;

    /* renamed from: m, reason: collision with root package name */
    public PureWidget<DetailPageViewItemProps> f3988m;
    public long n;
    public String o;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d13ec;
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.page.BaseGameDetailTabWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorPagerItemWidget, com.bytedance.ies.viewpager.PagerItemWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.gamecp.business.gamedetail.page.BaseGameDetailTabWidget
    public final String xh() {
        String str;
        C19656911oi c19656911oi = (C19656911oi) props();
        if (c19656911oi == null || (str = c19656911oi.LIZ) == null) {
            return "tab_game_detail";
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.gamecp.business.gamedetail.page.BaseGameDetailTabWidget
    public final String zh() {
        String str;
        C19656911oi c19656911oi = (C19656911oi) props();
        if (c19656911oi == null || (str = c19656911oi.LIZIZ) == null) {
            return "详情";
        }
        return str;
    }

    @Override // X.InterfaceC19657211ol
    public final NestedChildRecyclerView Zb() {
        LifecycleOwner lifecycleOwner = this.f3988m;
        if (lifecycleOwner instanceof InterfaceC19657211ol) {
            Intrinsics.checkNotNull(lifecycleOwner, "null cannot be cast to non-null type com.bytedance.android.gamecp.business.gamedetail.view.INestedChildRecyclerViewProvider");
            return ((InterfaceC19657211ol) lifecycleOwner).Zb();
        }
        return null;
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.page.BaseGameDetailTabWidget, com.bytedance.ies.sve_core.PureWidget
    public final void onMount() {
        super.onMount();
        Function1<PureWidget<C19656911oi>, Unit> function1 = this.k;
        if (function1 != null) {
            function1.invoke(this);
        }
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        View contentView = this.contentView;
        Intrinsics.checkNotNullExpressionValue(contentView, "contentView");
        GamecpTracker.LJIIZILJ(contentView, "tab_game_detail", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("tab_name", zh())), new TrackRegisterStrategy() { // from class: X.11ok
            @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
            public final int getAutoReportStrategy() {
                return 3;
            }

            @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
            public final Map<String, Object> getDurationTempExtraAttrs() {
                C19657011oj c19657011oj = this.LIZ;
                c19657011oj.Dh(c19657011oj.o);
                return super.getDurationTempExtraAttrs();
            }
        }, false, 48);
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.page.BaseGameDetailTabWidget, com.bytedance.ies.viewpager.PagerItemWidget
    public final void uh() {
        List<C19658811p1> list = this.l;
        if (list != null && !list.isEmpty()) {
            if (this.o.length() == 0) {
                this.o = this.l.get(0).LIZIZ;
            }
            this.n = System.currentTimeMillis();
        }
    }

    @Override // com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorPagerItemWidget, X.InterfaceC19672311rC
    public final void J4(InterfaceC673990QPa props) {
        Intrinsics.checkNotNullParameter(props, "props");
        super.J4(props);
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.page.detail.GameDetailTabWidgetV4$onUpdate$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19656911oi) obj).LIZLLL;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 272));
    }

    public final void Ch(DetailPageViewItemProps detailPageViewItemProps) {
        if (!this.isDestroyed) {
            if (this.f3988m == null) {
                this.f3988m = this.j.invoke(detailPageViewItemProps.getId());
                PureWidget<DetailPageViewItemProps> pureWidget = this.f3988m;
                if (pureWidget != null) {
                    Integer numValueOf = Integer.valueOf(R.id.rz6);
                    View view = this.contentView;
                    Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
                    pureWidget.load(this, numValueOf, (ViewGroup) view);
                }
                PureWidget<DetailPageViewItemProps> pureWidget2 = this.f3988m;
                if (pureWidget2 != null) {
                    pureWidget2.bindState(new C19674411rX<>("game_intro_expand"), new C1758980vlV(false));
                }
                NestedChildRecyclerView nestedChildRecyclerViewZb = Zb();
                if (nestedChildRecyclerViewZb != null) {
                    nestedChildRecyclerViewZb.addOnScrollListener(new ASListenerS27S0100000_39(this, 5));
                }
            }
            PureWidget<DetailPageViewItemProps> pureWidget3 = this.f3988m;
            if (pureWidget3 != null) {
                pureWidget3.update(detailPageViewItemProps);
            }
        }
    }

    public final void Dh(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str2 = String.format("%.3f", Arrays.copyOf(new Object[]{Float.valueOf((jCurrentTimeMillis - this.n) / 1000.0f)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        View view = this.contentView;
        if (view != null) {
            GamecpTracker gamecpTracker = GamecpTracker.LIZ;
            GamecpTracker.LJJIIJ(view, "promote_tab_duration", MapsKt__MapsKt.mapOf(TuplesKt.to("duration", str2), TuplesKt.to("tab_name", this.o)));
        }
        this.n = jCurrentTimeMillis;
        this.o = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19657011oj(C19626811jr c19626811jr, Function1 factory, Function1 function1, List list) {
        super(null);
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.i = c19626811jr;
        this.j = factory;
        this.k = function1;
        this.l = list;
        this.o = "";
    }
}
