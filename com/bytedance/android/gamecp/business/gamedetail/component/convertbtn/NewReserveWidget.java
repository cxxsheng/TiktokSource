package com.bytedance.android.gamecp.business.gamedetail.component.convertbtn;

import X.C0QPV;
import X.C1758950vlS;
import X.C19625711jg;
import X.C19629711kK;
import X.C19647311nA;
import X.C19647911nG;
import X.InterfaceC19618411iV;
import X.InterfaceC19626311jm;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.gamedetail.IUniversalBtnConfig;
import com.bytedance.android.gamecp.base.gamedetail.NewReverseConfig;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget;
import com.bytedance.android.gamecp.business.gamedetail.view.ReserveButton2;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes35.dex */
public final class NewReserveWidget extends BaseGameDetailWidget<C19647311nA> {
    public ReserveButton2 n;
    public View o;
    public boolean p;
    public Disposable q;
    public boolean r;
    public IUniversalBtnConfig s;

    /* renamed from: t, reason: collision with root package name */
    public IUniversalBtnConfig f5428t;
    public IUniversalBtnConfig u;
    public IUniversalBtnConfig v;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d1398;
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    public final void onMount() {
        super.onMount();
        this.n = (ReserveButton2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.clt);
        this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.root_view);
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    public final void onUnMount() {
        Disposable disposable;
        super.onUnMount();
        Disposable disposable2 = this.q;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.q) != null) {
            disposable.dispose();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewReserveWidget(C19629711kK itemLayoutStyle) {
        super(null, null, null, 6);
        Intrinsics.checkNotNullParameter(itemLayoutStyle, "itemLayoutStyle");
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, X.InterfaceC19672311rC
    /* renamed from: Kh, reason: merged with bridge method [inline-methods] */
    public final void J4(C19647311nA props) {
        Intrinsics.checkNotNullParameter(props, "props");
        super.J4(props);
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.NewReserveWidget$onUpdate$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C19647311nA) obj).LIZIZ);
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS512S0200000_39(this, props, 33));
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget
    public final void Ih(boolean z, DetailPageViewItemProps detailPageViewItemProps) {
        C19647311nA data = (C19647311nA) detailPageViewItemProps;
        Intrinsics.checkNotNullParameter(data, "data");
        if (z && Intrinsics.areEqual("reserve", data.LJIIIZ) && !this.r) {
            GameCPLogger.LIZ("NewReserveWidget", "auto reserve");
            k4(new C0QPV(!data.LIZIZ, 0));
            this.r = true;
        }
    }

    public final boolean Jh(ReserveButton2 reserveButton2, boolean z) {
        C1758950vlS c1758950vlS;
        C19647911nG c19647911nG;
        IUniversalBtnConfig config = reserveButton2.getConfig();
        if (!(config instanceof NewReverseConfig)) {
            config = null;
        }
        if (config == null) {
            return false;
        }
        NewReverseConfig newReverseConfig = (NewReverseConfig) config;
        if (z) {
            Pair<InterfaceC19618411iV<S>, Function1<InterfaceC19626311jm, Unit>> pairUseState = useState(C19625711jg.LIZ(), null);
            InterfaceC19618411iV interfaceC19618411iV = (InterfaceC19618411iV) pairUseState.getFirst();
            pairUseState.getSecond();
            C19647911nG c19647911nG2 = (C19647911nG) interfaceC19618411iV.LIZIZ();
            if (c19647911nG2 != null && (c1758950vlS = c19647911nG2.LIZ) != null && c1758950vlS.LIZ && (c19647911nG = (C19647911nG) interfaceC19618411iV.LIZIZ()) != null && c19647911nG.LIZJ) {
                return false;
            }
        }
        if (newReverseConfig.getState() != NewReverseConfig.State.RESERVE) {
            return false;
        }
        return true;
    }
}
