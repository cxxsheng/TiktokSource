package com.bytedance.android.gamecp.business.gamedetail.component.titlebar.betaapply.signup;

import X.C19619511ig;
import X.C19634211l3;
import X.C19639311ls;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget;
import com.bytedance.android.gamecp.business.gamedetail.view.GameDetailCommonButton;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class TitleBetaApplySignupButtonWidget extends BaseGameDetailWidget<C19639311ls> {
    public final boolean n;
    public final boolean o;
    public GameDetailCommonButton p;
    public boolean q;
    public String r;
    public boolean s;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d13f4;
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final Map<String, Object> Kh() {
        return MapsKt__MapsKt.mapOf(TuplesKt.to("status", "gray"), TuplesKt.to("test_id", this.r), TuplesKt.to("is_fullscreen", ((C19619511ig) useConstant(C19634211l3.LIZIZ)).LJJ), TuplesKt.to("button_type", "top_right"));
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    public final void onMount() {
        super.onMount();
        GameDetailCommonButton gameDetailCommonButton = (GameDetailCommonButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.ce8);
        this.p = gameDetailCommonButton;
        if (this.o && gameDetailCommonButton != null) {
            gameDetailCommonButton.E1();
        }
        GameDetailCommonButton gameDetailCommonButton2 = this.p;
        if (gameDetailCommonButton2 != null) {
            gameDetailCommonButton2.setStrokeWidth(1.25f);
        }
    }

    public final Map<String, Object> Jh() {
        String str;
        C19619511ig c19619511ig = (C19619511ig) useConstant(C19634211l3.LIZIZ);
        Pair[] pairArr = new Pair[4];
        if (this.q) {
            str = "signed_up";
        } else {
            str = "sign_up";
        }
        pairArr[0] = TuplesKt.to("status", str);
        pairArr[1] = TuplesKt.to("test_id", this.r);
        pairArr[2] = TuplesKt.to("is_fullscreen", c19619511ig.LJJ);
        pairArr[3] = TuplesKt.to("button_type", "top_right");
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, X.InterfaceC19672311rC
    /* renamed from: Lh, reason: merged with bridge method [inline-methods] */
    public final void J4(C19639311ls props) {
        Intrinsics.checkNotNullParameter(props, "props");
        super.J4(props);
        k2(props, TitleBetaApplySignupButtonWidget$onUpdate$1.INSTANCE, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS512S0200000_39(this, props, 95));
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget
    public final void Ih(boolean z, DetailPageViewItemProps data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public TitleBetaApplySignupButtonWidget(boolean z, boolean z2) {
        super(null, null, null, 4);
        this.n = z;
        this.o = z2;
        this.r = "";
    }
}
