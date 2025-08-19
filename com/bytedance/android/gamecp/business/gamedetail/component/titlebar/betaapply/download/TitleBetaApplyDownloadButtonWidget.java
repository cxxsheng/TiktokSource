package com.bytedance.android.gamecp.business.gamedetail.component.titlebar.betaapply.download;

import X.C19619511ig;
import X.C19634211l3;
import X.C19639411lt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget;
import com.bytedance.android.gamecp.business.gamedetail.view.GameDetailCommonButton;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes35.dex */
public final class TitleBetaApplyDownloadButtonWidget extends BaseGameDetailWidget<C19639411lt> {
    public final boolean n;
    public final boolean o;
    public GameDetailCommonButton p;
    public String q;
    public boolean r;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d13f3;
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    public final void onMount() {
        super.onMount();
        GameDetailCommonButton gameDetailCommonButton = (GameDetailCommonButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.ce7);
        this.p = gameDetailCommonButton;
        if (this.o && gameDetailCommonButton != null) {
            gameDetailCommonButton.E1();
        }
    }

    public final Map<String, Object> Jh() {
        return MapsKt__MapsKt.mapOf(TuplesKt.to("test_id", this.q), TuplesKt.to("is_fullscreen", ((C19619511ig) useConstant(C19634211l3.LIZIZ)).LJJ));
    }

    public final Map<String, Object> Kh() {
        return MapsKt__MapsKt.mapOf(TuplesKt.to("test_id", this.q), TuplesKt.to("is_fullscreen", ((C19619511ig) useConstant(C19634211l3.LIZIZ)).LJJ));
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, X.InterfaceC19672311rC
    /* renamed from: Lh, reason: merged with bridge method [inline-methods] */
    public final void J4(C19639411lt props) {
        Intrinsics.checkNotNullParameter(props, "props");
        super.J4(props);
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.titlebar.betaapply.download.TitleBetaApplyDownloadButtonWidget$onUpdate$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C19639411lt) obj).LIZIZ);
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS512S0200000_39(this, props, 94));
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget
    public final void Ih(boolean z, DetailPageViewItemProps data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public TitleBetaApplyDownloadButtonWidget(boolean z, boolean z2) {
        super(null, null, null, 4);
        this.n = z;
        this.o = z2;
        this.q = "";
    }
}
