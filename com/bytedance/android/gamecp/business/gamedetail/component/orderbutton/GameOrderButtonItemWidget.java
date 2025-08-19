package com.bytedance.android.gamecp.business.gamedetail.component.orderbutton;

import X.C0WPS;
import X.C1758950vlS;
import X.C19625711jg;
import X.C19626811jr;
import X.C19629711kK;
import X.C19638211lh;
import X.C19647411nB;
import X.C19647911nG;
import X.C19650911nk;
import X.C197290120v;
import X.C826900WPd;
import X.InterfaceC19618411iV;
import X.InterfaceC19626311jm;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.AudienceReserveSmallBtnConfig;
import com.bytedance.android.gamecp.base.gamedetail.AudienceReverseBtnConfig;
import com.bytedance.android.gamecp.base.gamedetail.AudienceReverseUnsupportBtnConfig;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.gamedetail.ItemViewLayoutStyle;
import com.bytedance.android.gamecp.base.gamedetail.ReverseBtnConfig;
import com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget;
import com.bytedance.android.gamecp.business.gamedetail.view.ReserveButton;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.track.TrackRegisterStrategy;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes35.dex */
public final class GameOrderButtonItemWidget extends BaseGameDetailWidget<C19647411nB> {
    public final boolean n;
    public final AudienceReverseUnsupportBtnConfig.BtnUIStyle o;
    public final AudienceReverseBtnConfig.BtnUIStyle p;
    public final AudienceReserveSmallBtnConfig.BtnUIStyle q;
    public final C19629711kK r;
    public final boolean s;

    /* renamed from: t, reason: collision with root package name */
    public ReserveButton f5456t;
    public View u;
    public boolean v;
    public Disposable w;
    public int x;
    public final boolean y;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d1354;
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    public final void onUnMount() {
        Disposable disposable;
        super.onUnMount();
        Disposable disposable2 = this.w;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.w) != null) {
            disposable.dispose();
        }
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    public final void onMount() {
        ViewGroup.LayoutParams layoutParams;
        ReserveButton reserveButton;
        TextView textView;
        TextPaint paint;
        super.onMount();
        this.f5456t = (ReserveButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.clt);
        this.u = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.root_view);
        ItemViewLayoutStyle itemViewLayoutStyle = this.r.LIZ;
        if (itemViewLayoutStyle == ItemViewLayoutStyle.TwoButtonLayout || itemViewLayoutStyle == ItemViewLayoutStyle.InRowTwoButton || itemViewLayoutStyle == ItemViewLayoutStyle.InRowSingleButton) {
            this.x = 0;
            ReserveButton reserveButton2 = this.f5456t;
            if (reserveButton2 != null) {
                layoutParams = reserveButton2.getLayoutParams();
            } else {
                layoutParams = null;
            }
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.leftMargin = 0;
            marginLayoutParams.setMarginStart(0);
            marginLayoutParams.rightMargin = 0;
            marginLayoutParams.setMarginEnd(0);
            marginLayoutParams.bottomMargin = 0;
            ReserveButton reserveButton3 = this.f5456t;
            if (reserveButton3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(reserveButton3, marginLayoutParams);
            }
        }
        if (this.s && (reserveButton = this.f5456t) != null && (textView = reserveButton.b) != null && (paint = textView.getPaint()) != null) {
            paint.setFakeBoldText(true);
        }
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, X.InterfaceC19672311rC
    /* renamed from: Lh, reason: merged with bridge method [inline-methods] */
    public final void J4(C19647411nB props) {
        Intrinsics.checkNotNullParameter(props, "props");
        super.J4(props);
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.orderbutton.GameOrderButtonItemWidget$onUpdate$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C19647411nB) obj).LIZJ);
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS512S0200000_39(props, this, 79));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.orderbutton.GameOrderButtonItemWidget$onUpdate$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C19647411nB) obj).LIZLLL);
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 204));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.orderbutton.GameOrderButtonItemWidget$onUpdate$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19647411nB) obj).LJIIIIZZ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 205));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.orderbutton.GameOrderButtonItemWidget$onUpdate$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19647411nB) obj).LJ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 206));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.orderbutton.GameOrderButtonItemWidget$onUpdate$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19647411nB) obj).LJIIIZ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 203));
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget
    public final void Ih(boolean z, DetailPageViewItemProps data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public final void Kh(final ReserveButton reserveButton, boolean z) {
        boolean z2;
        if (reserveButton != null && !this.v) {
            if (z) {
                GamecpTracker gamecpTracker = GamecpTracker.LIZ;
                z2 = true;
                GamecpTracker.LJIIZILJ(reserveButton, "book", MapsKt__MapsKt.emptyMap(), new TrackRegisterStrategy() { // from class: X.11nS
                    @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                    public final int getAutoReportStrategy() {
                        return 7;
                    }

                    @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                    public final C11H5 getGPTrackShowConfig() {
                        return new C11H5(true, 2);
                    }

                    @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                    public final Map<String, String> getClickTempExtraAttrs() {
                        String str;
                        Pair[] pairArr = new Pair[2];
                        if (this.LIZ.Jh(reserveButton, false)) {
                            str = "book";
                        } else {
                            str = "booked";
                        }
                        pairArr[0] = TuplesKt.to("status", str);
                        pairArr[1] = TuplesKt.to("button_type", "top");
                        return MapsKt__MapsKt.mapOf(pairArr);
                    }

                    @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                    public final Map<String, String> getShowExtraAttrs() {
                        String str;
                        Pair[] pairArr = new Pair[2];
                        if (this.LIZ.Jh(reserveButton, true)) {
                            str = "book";
                        } else {
                            str = "booked";
                        }
                        pairArr[0] = TuplesKt.to("status", str);
                        pairArr[1] = TuplesKt.to("button_type", "top");
                        return MapsKt__MapsKt.mapOf(pairArr);
                    }
                }, true, 32);
            } else {
                GamecpTracker gamecpTracker2 = GamecpTracker.LIZ;
                z2 = true;
                GamecpTracker.LJIIZILJ(reserveButton, "book", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("status", "grayed")), new TrackRegisterStrategy() { // from class: X.11nV
                    @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                    public final int getAutoReportStrategy() {
                        return 3;
                    }

                    @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                    public final C11H5 getGPTrackShowConfig() {
                        return new C11H5(true, 2);
                    }
                }, true, 32);
            }
            this.v = z2;
        }
    }

    public final boolean Jh(ReserveButton reserveButton, boolean z) {
        C1758950vlS c1758950vlS;
        C19647911nG c19647911nG;
        ReverseBtnConfig config = reserveButton.getConfig();
        if (!(config instanceof AudienceReverseBtnConfig)) {
            config = null;
        }
        if (config == null) {
            return false;
        }
        AudienceReverseBtnConfig audienceReverseBtnConfig = (AudienceReverseBtnConfig) config;
        if (z) {
            Pair<InterfaceC19618411iV<S>, Function1<InterfaceC19626311jm, Unit>> pairUseState = useState(C19625711jg.LIZ(), null);
            InterfaceC19618411iV interfaceC19618411iV = (InterfaceC19618411iV) pairUseState.getFirst();
            pairUseState.getSecond();
            C19647911nG c19647911nG2 = (C19647911nG) interfaceC19618411iV.LIZIZ();
            if (c19647911nG2 != null && (c1758950vlS = c19647911nG2.LIZ) != null && c1758950vlS.LIZ && (c19647911nG = (C19647911nG) interfaceC19618411iV.LIZIZ()) != null && c19647911nG.LIZJ) {
                return true;
            }
        }
        AudienceReverseBtnConfig.State state = audienceReverseBtnConfig.LIZ;
        if (state != AudienceReverseBtnConfig.State.IMMEDIATE_RESERVE && state != AudienceReverseBtnConfig.State.RESERVE) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameOrderButtonItemWidget(C19626811jr c19626811jr, boolean z, AudienceReverseUnsupportBtnConfig.BtnUIStyle unsupportBtnStyle, C197290120v orderButtonStyle, AudienceReserveSmallBtnConfig.BtnUIStyle orderSmallBtnStyle, C19629711kK itemLayoutStyle, boolean z2, Function1 function1) {
        C19638211lh c19638211lhLIZJ;
        C19650911nk c19650911nkLIZIZ;
        super(null, function1, null, 4);
        Intrinsics.checkNotNullParameter(unsupportBtnStyle, "unsupportBtnStyle");
        Intrinsics.checkNotNullParameter(orderButtonStyle, "orderButtonStyle");
        Intrinsics.checkNotNullParameter(orderSmallBtnStyle, "orderSmallBtnStyle");
        Intrinsics.checkNotNullParameter(itemLayoutStyle, "itemLayoutStyle");
        this.n = z;
        this.o = unsupportBtnStyle;
        this.p = orderButtonStyle;
        this.q = orderSmallBtnStyle;
        this.r = itemLayoutStyle;
        this.s = z2;
        this.x = C826900WPd.LIZIZ(8.0f);
        this.y = !C0WPS.LIZ();
        if (c19626811jr != null && (c19638211lhLIZJ = c19626811jr.LIZJ()) != null && (c19650911nkLIZIZ = c19638211lhLIZJ.LIZIZ()) != null) {
            c19650911nkLIZIZ.LJ();
        }
    }
}
