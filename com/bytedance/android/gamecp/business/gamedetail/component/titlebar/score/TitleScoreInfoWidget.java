package com.bytedance.android.gamecp.business.gamedetail.component.titlebar.score;

import X.C19626811jr;
import X.C19638211lh;
import X.C968460bCT;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget;
import com.bytedance.android.gamecp.business.gamedetail.view.TitleScoreView;
import com.bytedance.ies.sve_list.RecyclerViewItemWidget;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes35.dex */
public final class TitleScoreInfoWidget extends BaseGameDetailWidget<C968460bCT> {
    public final C19626811jr n;
    public final boolean o;
    public TitleScoreView p;

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        C19638211lh c19638211lhLIZJ;
        if (this.o) {
            C19626811jr c19626811jr = this.n;
            if (c19626811jr != null && (c19638211lhLIZJ = c19626811jr.LIZJ()) != null && c19638211lhLIZJ.LJIIIIZZ()) {
                return R.layout.__res_0x7f0d13f8;
            }
            return R.layout.__res_0x7f0d13f9;
        }
        return R.layout.__res_0x7f0d13f8;
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    public final void onMount() {
        TitleScoreView titleScoreView;
        super.onMount();
        View view = this.contentView;
        if (view != null) {
            titleScoreView = (TitleScoreView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ds__res_0x7f0a1cd9);
        } else {
            titleScoreView = null;
        }
        this.p = titleScoreView;
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, X.InterfaceC19672311rC
    /* renamed from: Jh, reason: merged with bridge method [inline-methods] */
    public final void J4(C968460bCT props) {
        Intrinsics.checkNotNullParameter(props, "props");
        super.J4(props);
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.titlebar.score.TitleScoreInfoWidget$onUpdate$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C968460bCT) obj).LIZIZ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 257));
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget
    public final void Ih(boolean z, DetailPageViewItemProps data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public TitleScoreInfoWidget(C19626811jr c19626811jr, boolean z, Function1<? super RecyclerViewItemWidget<C968460bCT>, ? extends Object> function1) {
        super(null, function1, null, 4);
        this.n = c19626811jr;
        this.o = z;
    }
}
