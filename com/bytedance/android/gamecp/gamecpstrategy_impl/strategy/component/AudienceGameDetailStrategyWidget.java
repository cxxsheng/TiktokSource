package com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.component;

import X.C1109904Fq;
import X.C1300004w7;
import X.C19661211pP;
import X.C19705311wW;
import X.C826900WPd;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget;
import com.bytedance.android.gamecp.common.ui.DouyinLoadingLayout;
import com.bytedance.android.gamecp.common.ui.LoadingStatusView;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.adapter.GamePromoteStrategyContentAdapterV2;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.adapter.GamePromoteStrategyTabAdapter;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes35.dex */
public final class AudienceGameDetailStrategyWidget extends BaseGameDetailWidget<C19705311wW> {
    public String A;
    public final boolean n;
    public final boolean o;
    public GamePromoteStrategyTabAdapter p;
    public RecyclerView q;
    public GamePromoteStrategyContentAdapterV2 r;
    public LoadingStatusView s;

    /* renamed from: t, reason: collision with root package name */
    public RecyclerView f5498t;
    public TextView u;
    public TextView v;
    public ImageView w;
    public View x;
    public View y;
    public final int z;

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        if (this.n) {
            return R.layout.__res_0x7f0d13e9;
        }
        return R.layout.__res_0x7f0d13e8;
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        super.onPause();
        GamePromoteStrategyContentAdapterV2 gamePromoteStrategyContentAdapterV2 = this.r;
        if (gamePromoteStrategyContentAdapterV2 != null) {
            gamePromoteStrategyContentAdapterV2.onPause();
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        GamePromoteStrategyContentAdapterV2 gamePromoteStrategyContentAdapterV2 = this.r;
        if (gamePromoteStrategyContentAdapterV2 != null) {
            gamePromoteStrategyContentAdapterV2.onResume();
        }
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    public final void onUnMount() {
        super.onUnMount();
        GamePromoteStrategyContentAdapterV2 gamePromoteStrategyContentAdapterV2 = this.r;
        if (gamePromoteStrategyContentAdapterV2 != null) {
            gamePromoteStrategyContentAdapterV2.onDestroy();
        }
    }

    public final void Jh() {
        if (this.s == null) {
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            C1109904Fq c1109904Fq = new C1109904Fq(context);
            c1109904Fq.setMsgText(C826900WPd.LJIIJ(R.string.__res_0x7f113581));
            c1109904Fq.setMsgTextColor(C826900WPd.LIZJ(R.color.__res_0x7f060cd9));
            c1109904Fq.setGravity(17);
            View containerView = c1109904Fq.getContainerView();
            if (containerView != null) {
                containerView.setPadding(0, 0, 0, 0);
                ViewGroup.LayoutParams layoutParams = containerView.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = -2;
                }
            }
            Context context2 = this.context;
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            C1300004w7 c1300004w7 = new C1300004w7(context2);
            TextView textView = c1300004w7.b;
            if (textView != null) {
                textView.setVisibility(8);
            }
            c1300004w7.setMsgTextColor(C826900WPd.LIZJ(R.color.__res_0x7f060cd9));
            this.s = new LoadingStatusView(this.context, null);
            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.mf2);
            if (viewGroup != null) {
                viewGroup.addView(this.s);
            }
            LoadingStatusView loadingStatusView = this.s;
            if (loadingStatusView != null) {
                C19661211pP c19661211pPLIZ = C19661211pP.LIZ(this.context);
                c19661211pPLIZ.LIZLLL = c1300004w7;
                c19661211pPLIZ.LIZJ = c1109904Fq;
                c19661211pPLIZ.LIZIZ = new DouyinLoadingLayout(this.context);
                loadingStatusView.setBuilder(c19661211pPLIZ);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0235  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Lh() {
        /*
            Method dump skipped, instructions count: 571
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.component.AudienceGameDetailStrategyWidget.Lh():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00fe A[PHI: r5
      0x00fe: PHI (r5v6 android.view.View) = (r5v3 android.view.View), (r5v7 android.view.View) binds: [B:51:0x020d, B:31:0x00fc] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMount() {
        /*
            Method dump skipped, instructions count: 560
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.component.AudienceGameDetailStrategyWidget.onMount():void");
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, X.InterfaceC19672311rC
    /* renamed from: Kh, reason: merged with bridge method [inline-methods] */
    public final void J4(C19705311wW props) {
        Intrinsics.checkNotNullParameter(props, "props");
        super.J4(props);
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.component.AudienceGameDetailStrategyWidget$onUpdate$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19705311wW) obj).LIZJ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 310));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.component.AudienceGameDetailStrategyWidget$onUpdate$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C19705311wW) obj).LJ);
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 311));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.component.AudienceGameDetailStrategyWidget$onUpdate$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19705311wW) obj).LJFF;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS512S0200000_39(props, this, 112));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.component.AudienceGameDetailStrategyWidget$onUpdate$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C19705311wW) obj).LIZLLL);
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 312));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.component.AudienceGameDetailStrategyWidget$onUpdate$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19705311wW) obj).LJI;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 303));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.component.AudienceGameDetailStrategyWidget$onUpdate$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19705311wW) obj).LIZIZ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 304));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.component.AudienceGameDetailStrategyWidget$onUpdate$13
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19705311wW) obj).LJII;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 305));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.component.AudienceGameDetailStrategyWidget$onUpdate$15
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19705311wW) obj).LJIIIIZZ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 306));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.component.AudienceGameDetailStrategyWidget$onUpdate$17
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19705311wW) obj).LJIIIZ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 307));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.component.AudienceGameDetailStrategyWidget$onUpdate$19
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19705311wW) obj).LJIIJ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS512S0200000_39(props, this, 111));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.component.AudienceGameDetailStrategyWidget$onUpdate$21
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19705311wW) obj).LJIIJJI;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 308));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.component.AudienceGameDetailStrategyWidget$onUpdate$23
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19705311wW) obj).LJIILIIL;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 309));
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget
    public final void Ih(boolean z, DetailPageViewItemProps data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudienceGameDetailStrategyWidget(int i, boolean z, boolean z2) {
        super(null, null, null, 4);
        z = (i & 2) != 0 ? false : z;
        z2 = (i & 4) != 0 ? false : z2;
        this.n = z;
        this.o = z2;
        this.z = z ? 0 : UtilityKotlinExtentionsKt.LIZJ(12);
    }
}
