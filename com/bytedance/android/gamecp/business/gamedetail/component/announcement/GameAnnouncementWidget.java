package com.bytedance.android.gamecp.business.gamedetail.component.announcement;

import X.C826900WPd;
import X.C968430bCQ;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes35.dex */
public final class GameAnnouncementWidget extends BaseGameDetailWidget<C968430bCQ> {
    public final boolean n;
    public TextView o;

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        if (this.n) {
            return R.layout.__res_0x7f0d13c4;
        }
        return R.layout.__res_0x7f0d13c3;
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    public final void onMount() {
        super.onMount();
        this.o = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._1on_res_0x7f0ab410);
        if (!this.n) {
            this.contentView.setBackgroundColor(C826900WPd.LIZJ(R.color.__res_0x7f060ce5));
        }
    }

    public GameAnnouncementWidget(boolean z) {
        super(null, null, null, 6);
        this.n = z;
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, X.InterfaceC19672311rC
    /* renamed from: Jh, reason: merged with bridge method [inline-methods] */
    public final void J4(C968430bCQ props) {
        Intrinsics.checkNotNullParameter(props, "props");
        super.J4(props);
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.announcement.GameAnnouncementWidget$onUpdate$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C968430bCQ) obj).LIZIZ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS904S0100000_20(this, 12));
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget
    public final void Ih(boolean z, DetailPageViewItemProps data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }
}
