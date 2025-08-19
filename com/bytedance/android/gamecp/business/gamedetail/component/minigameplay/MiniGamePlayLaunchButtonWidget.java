package com.bytedance.android.gamecp.business.gamedetail.component.minigameplay;

import X.C19624311jS;
import X.C19624911jY;
import X.C19629711kK;
import X.C19670511qu;
import X.C826900WPd;
import X.InterfaceC19625111ja;
import Y.ACListenerS51S0200000_39;
import android.text.TextPaint;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.gamedetail.ItemViewLayoutStyle;
import com.bytedance.android.gamecp.business.gamedetail.base.config.ImmediatePlayBtnConfig;
import com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.ies.sve_list.RecyclerViewItemWidget;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes35.dex */
public final class MiniGamePlayLaunchButtonWidget extends BaseGameDetailWidget<C19624311jS> {
    public final C19629711kK n;
    public final InterfaceC19625111ja o;
    public final boolean p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f5443t;
    public final Lazy u;
    public final Lazy v;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d13d7;
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final LinearLayout Jh() {
        return (LinearLayout) this.q.getValue();
    }

    public final TextView Kh() {
        return (TextView) this.s.getValue();
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    public final void onMount() {
        int i;
        TextPaint paint;
        TextPaint paint2;
        ItemViewLayoutStyle itemViewLayoutStyle;
        super.onMount();
        C19629711kK c19629711kK = this.n;
        if (c19629711kK != null && (itemViewLayoutStyle = c19629711kK.LIZ) != null) {
            i = C19624911jY.LIZ[itemViewLayoutStyle.ordinal()];
        } else {
            i = -1;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        LinearLayout linearLayoutJh = Jh();
                        Intrinsics.checkNotNullExpressionValue(linearLayoutJh, "<get-container>(...)");
                        C19670511qu.LJFF(linearLayoutJh, 0);
                        LinearLayout linearLayoutJh2 = Jh();
                        Intrinsics.checkNotNullExpressionValue(linearLayoutJh2, "<get-container>(...)");
                        C19670511qu.LJI(linearLayoutJh2, 0);
                    }
                } else {
                    LinearLayout linearLayoutJh3 = Jh();
                    Intrinsics.checkNotNullExpressionValue(linearLayoutJh3, "<get-container>(...)");
                    C19670511qu.LJFF(linearLayoutJh3, 0);
                    LinearLayout linearLayoutJh4 = Jh();
                    Intrinsics.checkNotNullExpressionValue(linearLayoutJh4, "<get-container>(...)");
                    C19670511qu.LJI(linearLayoutJh4, 0);
                }
            } else {
                LinearLayout linearLayoutJh5 = Jh();
                Intrinsics.checkNotNullExpressionValue(linearLayoutJh5, "<get-container>(...)");
                C19670511qu.LJFF(linearLayoutJh5, 0);
                LinearLayout linearLayoutJh6 = Jh();
                Intrinsics.checkNotNullExpressionValue(linearLayoutJh6, "<get-container>(...)");
                C19670511qu.LJI(linearLayoutJh6, 0);
            }
        } else {
            LinearLayout linearLayoutJh7 = Jh();
            Intrinsics.checkNotNullExpressionValue(linearLayoutJh7, "<get-container>(...)");
            C19670511qu.LJFF(linearLayoutJh7, UtilityKotlinExtentionsKt.LIZJ(20));
            LinearLayout linearLayoutJh8 = Jh();
            Intrinsics.checkNotNullExpressionValue(linearLayoutJh8, "<get-container>(...)");
            C19670511qu.LJI(linearLayoutJh8, UtilityKotlinExtentionsKt.LIZJ(20));
        }
        ImmediatePlayBtnConfig immediatePlayBtnConfig = new ImmediatePlayBtnConfig(ImmediatePlayBtnConfig.Type.MiniPlay, this.o);
        LinearLayout linearLayoutJh9 = Jh();
        if (linearLayoutJh9 != null) {
            linearLayoutJh9.setBackgroundResource(immediatePlayBtnConfig.LIZIZ.LIZ(immediatePlayBtnConfig.LIZ));
        }
        TextView textViewKh = Kh();
        if (textViewKh != null) {
            textViewKh.setTextColor(C826900WPd.LIZJ(immediatePlayBtnConfig.LIZ()));
        }
        View view = (View) this.f5443t.getValue();
        if (view != null) {
            view.setBackgroundResource(immediatePlayBtnConfig.LIZIZ.LIZ(immediatePlayBtnConfig.LIZ));
        }
        TextView textView = (TextView) this.v.getValue();
        if (textView != null) {
            textView.setTextColor(C826900WPd.LIZJ(immediatePlayBtnConfig.LIZ()));
        }
        ImageView imageView = (ImageView) this.u.getValue();
        if (imageView != null) {
            imageView.setImageResource(immediatePlayBtnConfig.LIZIZ.LIZJ(immediatePlayBtnConfig.LIZ));
        }
        if (this.p) {
            TextView textView2 = (TextView) this.v.getValue();
            if (textView2 != null && (paint2 = textView2.getPaint()) != null) {
                paint2.setFakeBoldText(true);
            }
            TextView textViewKh2 = Kh();
            if (textViewKh2 != null && (paint = textViewKh2.getPaint()) != null) {
                paint.setFakeBoldText(true);
            }
        }
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, X.InterfaceC19672311rC
    /* renamed from: Lh, reason: merged with bridge method [inline-methods] */
    public final void J4(C19624311jS props) {
        Intrinsics.checkNotNullParameter(props, "props");
        super.J4(props);
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.minigameplay.MiniGamePlayLaunchButtonWidget$onUpdate$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19624311jS) obj).LIZJ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS512S0200000_39(this, props, 65));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.minigameplay.MiniGamePlayLaunchButtonWidget$onUpdate$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19624311jS) obj).LIZIZ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS512S0200000_39(props, this, 66));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(Jh(), new ACListenerS51S0200000_39(props, this, 3));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.f5443t.getValue(), new ACListenerS51S0200000_39(props, this, 4));
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget
    public final void Ih(boolean z, DetailPageViewItemProps data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniGamePlayLaunchButtonWidget(C19629711kK c19629711kK, InterfaceC19625111ja buttonUIStyle, boolean z, Function1<? super RecyclerViewItemWidget<C19624311jS>, ? extends Object> function1) {
        super(null, function1, null, 4);
        Intrinsics.checkNotNullParameter(buttonUIStyle, "buttonUIStyle");
        this.n = c19629711kK;
        this.o = buttonUIStyle;
        this.p = z;
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 11));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 104));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 12));
        this.f5443t = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 13));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 14));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 15));
    }
}
