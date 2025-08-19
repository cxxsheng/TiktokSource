package com.bytedance.android.gamecp.business.gamedetail.component.fansgroup;

import X.C19691811uL;
import X.C2199608cp;
import X.C826900WPd;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.business.gamedetail.base.model.GroupJoinStatus;
import com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.track.TrackRegisterStrategy;
import com.bytedance.android.gamecp.common.ui.HSImageView;
import com.bytedance.ies.sve_list.RecyclerViewItemWidget;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes35.dex */
public final class AudiencePlayGroupWidget extends BaseGameDetailWidget<C19691811uL> {
    public Button n;
    public TextView o;
    public TextView p;
    public TextView q;
    public HSImageView r;
    public boolean s;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d1361;
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    public final void onMount() {
        super.onMount();
        this.n = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.be9);
        this.o = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._2dm_res_0x7f0ab89b);
        this.p = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._2de_res_0x7f0ab893);
        this.q = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._2dp_res_0x7f0ab89e);
        this.r = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.j_e_res_0x7f0a45d7);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._2i1_res_0x7f0ab975);
        Intrinsics.checkNotNull(textView);
        C2199608cp.LIZ(600, textView);
    }

    public AudiencePlayGroupWidget(Function1<? super RecyclerViewItemWidget<C19691811uL>, ? extends Object> function1) {
        super(null, function1, null, 4);
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, X.InterfaceC19672311rC
    /* renamed from: Jh, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final void J4(C19691811uL props) {
        String strLJIIJ;
        Intrinsics.checkNotNullParameter(props, "props");
        super.J4(props);
        Object obj = props.LJ;
        if (!this.s) {
            GamecpTracker gamecpTracker = GamecpTracker.LIZ;
            View contentView = this.contentView;
            Intrinsics.checkNotNullExpressionValue(contentView, "contentView");
            if (obj == null) {
                obj = "";
            }
            GamecpTracker.LJIIZILJ(contentView, "groupchat_area", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("group_ucnt", obj.toString())), new TrackRegisterStrategy() { // from class: X.11uQ
                @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                public final int getAutoReportStrategy() {
                    return 3;
                }
            }, false, 48);
            Button button = this.n;
            if (button != null) {
                GamecpTracker.LJIIZILJ(button, "groupchat_join", MapsKt__MapsKt.emptyMap(), new TrackRegisterStrategy() { // from class: X.11uN
                    @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                    public final int getAutoReportStrategy() {
                        return 7;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                    public final Map<String, String> getClickTempExtraAttrs() {
                        GroupJoinStatus groupJoinStatus;
                        C19691811uL c19691811uL = (C19691811uL) this.LIZ.props();
                        if (c19691811uL == null || (groupJoinStatus = c19691811uL.LJII) == null) {
                            groupJoinStatus = GroupJoinStatus.JOIN_NOW;
                        }
                        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("status", String.valueOf(groupJoinStatus.getStatus())));
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                    public final Map<String, String> getShowExtraAttrs() {
                        GroupJoinStatus groupJoinStatus;
                        C19691811uL c19691811uL = (C19691811uL) this.LIZ.props();
                        if (c19691811uL == null || (groupJoinStatus = c19691811uL.LJII) == null) {
                            groupJoinStatus = GroupJoinStatus.JOIN_NOW;
                        }
                        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("status", String.valueOf(groupJoinStatus.getStatus())));
                    }
                }, false, 48);
            }
            this.s = true;
        }
        TextView textView = this.o;
        if (textView != null) {
            textView.setText(props.LIZJ);
        }
        TextView textView2 = this.q;
        if (textView2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('(');
            sb.append(props.LJ);
            sb.append(')');
            textView2.setText(StringBuilderCache.release(sb));
        }
        TextView textView3 = this.p;
        if (textView3 != null) {
            String str = props.LJFF;
            if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                strLJIIJ = props.LJFF;
            } else {
                strLJIIJ = C826900WPd.LJIIJ(R.string.__res_0x7f119875);
            }
            textView3.setText(strLJIIJ);
        }
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.fansgroup.AudiencePlayGroupWidget$onUpdate$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj2) {
                return ((C19691811uL) obj2).LJII;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS512S0200000_39(this, props, 54));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.fansgroup.AudiencePlayGroupWidget$onUpdate$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj2) {
                return ((C19691811uL) obj2).LJI;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS916S0100000_32(this, 4));
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget
    public final void Ih(boolean z, DetailPageViewItemProps data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }
}
