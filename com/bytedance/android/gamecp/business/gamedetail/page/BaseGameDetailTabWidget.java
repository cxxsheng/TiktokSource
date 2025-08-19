package com.bytedance.android.gamecp.business.gamedetail.page;

import X.C0WPS;
import X.C1300004w7;
import X.C19661211pP;
import X.C826900WPd;
import X.InterfaceC19657211ol;
import X.InterfaceC673990QPa;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorPagerItemWidget;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.track.TrackRegisterStrategy;
import com.bytedance.android.gamecp.common.ui.DouyinLoadingLayout;
import com.bytedance.android.gamecp.common.ui.LoadingStatusView;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.host_api.GameCpTargetUtils;
import com.bytedance.ies.sve_core.PureWidget;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.camera.sdk.BuildConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes35.dex */
public abstract class BaseGameDetailTabWidget<P extends InterfaceC673990QPa> extends BaseMonitorPagerItemWidget<P> implements InterfaceC19657211ol {
    public final Function1<PureWidget<P>, Unit> d;
    public LoadingStatusView e;
    public final Lazy f;
    public final Lazy g;
    public boolean h;

    @Override // com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorPagerItemWidget, com.bytedance.ies.viewpager.PagerItemWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.viewpager.PagerItemWidget
    public void uh() {
    }

    @Override // com.bytedance.ies.sve_core.PureWidget
    public final void unLoad() {
    }

    public abstract String xh();

    public abstract String zh();

    public BaseGameDetailTabWidget() {
        this(null);
    }

    @Override // com.bytedance.ies.sve_core.PureWidget
    public void onMount() {
        super.onMount();
        Function1<PureWidget<P>, Unit> function1 = this.d;
        if (function1 != null) {
            function1.invoke(this);
        }
    }

    public final void Ah() {
        if (this.e == null) {
            LoadingStatusView loadingStatusView = new LoadingStatusView(this.context, null);
            this.e = loadingStatusView;
            this.containerView.addView(loadingStatusView, new ViewGroup.LayoutParams(-1, -1));
            if (GameCpTargetUtils.isSaaS()) {
                LoadingStatusView loadingStatusView2 = this.e;
                if (loadingStatusView2 != null) {
                    C19661211pP c19661211pPLIZ = C19661211pP.LIZ(this.context);
                    c19661211pPLIZ.LIZIZ(this.context.getResources().getDimensionPixelSize(R.dimen.__res_0x7f0705fc));
                    loadingStatusView2.setBuilder(c19661211pPLIZ);
                    return;
                }
                return;
            }
            LoadingStatusView loadingStatusView3 = this.e;
            if (loadingStatusView3 == null) {
                return;
            }
            C19661211pP c19661211pPLIZ2 = C19661211pP.LIZ(this.context);
            c19661211pPLIZ2.LIZLLL = (View) this.g.getValue();
            c19661211pPLIZ2.LIZJ = (View) this.f.getValue();
            c19661211pPLIZ2.LIZIZ = new DouyinLoadingLayout(this.context);
            loadingStatusView3.setBuilder(c19661211pPLIZ2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BaseGameDetailTabWidget(Function1<? super PureWidget<P>, Unit> function1) {
        this.d = function1;
        C0WPS.LIZ();
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39((BaseGameDetailTabWidget) this, BuildConfig.VERSION_CODE));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39((BaseGameDetailTabWidget) this, 122));
    }

    @Override // com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorPagerItemWidget, com.bytedance.ies.sve_core.PureWidget
    public final void afterUpdate(P props) {
        Intrinsics.checkNotNullParameter(props, "props");
        super.afterUpdate(props);
        if (!this.h) {
            GamecpTracker gamecpTracker = GamecpTracker.LIZ;
            View contentView = this.contentView;
            Intrinsics.checkNotNullExpressionValue(contentView, "contentView");
            GamecpTracker.LJIIZILJ(contentView, xh(), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("tab_name", zh())), new TrackRegisterStrategy() { // from class: X.11p4
                @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                public final int getAutoReportStrategy() {
                    return 3;
                }

                @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                public final float getViewAppearRectLimit() {
                    return 0.2f;
                }
            }, false, 48);
            this.h = true;
        }
    }

    public static void Bh(BaseGameDetailTabWidget baseGameDetailTabWidget, Integer num, int i) {
        C1300004w7 c1300004w7;
        String str = null;
        if ((i & 1) != 0) {
            str = "";
        }
        if ((i & 2) != 0) {
            num = Integer.valueOf(C826900WPd.LIZJ(R.color.__res_0x7f060cd9));
        }
        baseGameDetailTabWidget.Ah();
        if (str != null && (!StringsKt__StringsKt.isBlank(str)) && (c1300004w7 = (C1300004w7) baseGameDetailTabWidget.g.getValue()) != null) {
            c1300004w7.setMsgText(str);
        }
        if (num != null) {
            int iIntValue = num.intValue();
            C1300004w7 c1300004w72 = (C1300004w7) baseGameDetailTabWidget.g.getValue();
            if (c1300004w72 != null) {
                c1300004w72.setMsgTextColor(iIntValue);
            }
        }
        LoadingStatusView loadingStatusView = baseGameDetailTabWidget.e;
        if (loadingStatusView != null) {
            loadingStatusView.LIZ();
        }
        LoadingStatusView loadingStatusView2 = baseGameDetailTabWidget.e;
        if (loadingStatusView2 != null) {
            UtilityKotlinExtentionsKt.LJIIJ(loadingStatusView2);
        }
        LoadingStatusView loadingStatusView3 = baseGameDetailTabWidget.e;
        if (loadingStatusView3 != null) {
            loadingStatusView3.LIZJ();
        }
    }
}
