package com.bytedance.android.gamecp.business.gamedetail.component.titlebar.downloadbtn;

import X.C19540711Qk;
import X.C19545211Sd;
import X.C19602811fz;
import X.C19623911jO;
import X.C19624111jQ;
import X.C19626811jr;
import X.C19638211lh;
import android.text.TextPaint;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget;
import com.bytedance.android.gamecp.business.gamedetail.view.TitleDownloadView;
import com.bytedance.ies.sve_list.RecyclerViewItemWidget;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes35.dex */
public abstract class BaseTitleDownloadBtnWidget<T extends C19624111jQ> extends BaseGameDetailWidget<T> {
    public final C19623911jO n;
    public final C19626811jr o;
    public final boolean p;
    public final Function1<? super RecyclerViewItemWidget<T>, ? extends Object> q;
    public TitleDownloadView r;
    public C19545211Sd s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f5471t;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d13f5;
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    public final void onUnMount() {
        super.onUnMount();
        C19545211Sd c19545211Sd = this.s;
        if (c19545211Sd != null) {
            C19540711Qk.LIZ.LJIIJ(this.context, c19545211Sd);
        }
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    public final void onMount() {
        TitleDownloadView titleDownloadView;
        int i;
        TextPaint paint;
        C19638211lh c19638211lhLIZJ;
        super.onMount();
        View view = this.contentView;
        if (view != null) {
            titleDownloadView = (TitleDownloadView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jrf);
        } else {
            titleDownloadView = null;
        }
        this.r = titleDownloadView;
        C19602811fz c19602811fz = this.n.LIZIZ;
        int i2 = c19602811fz.LJ;
        int i3 = c19602811fz.LJFF;
        if (this.p) {
            C19626811jr c19626811jr = this.o;
            if (c19626811jr != null && (c19638211lhLIZJ = c19626811jr.LIZJ()) != null && c19638211lhLIZJ.LJIIIIZZ()) {
                i2 = R.drawable.__res_0x7f0858ec;
                i3 = R.color.__res_0x7f060cd1;
            } else {
                i2 = R.drawable.__res_0x7f0858ee;
                i3 = R.color.__res_0x7f060c6f;
            }
            TitleDownloadView titleDownloadView2 = this.r;
            if (titleDownloadView2 != null) {
                TextView downloadTv = titleDownloadView2.getDownloadTv();
                if (downloadTv != null) {
                    downloadTv.setTextSize(1, 13.0f);
                }
                TextView downloadTv2 = titleDownloadView2.getDownloadTv();
                if (downloadTv2 != null && (paint = downloadTv2.getPaint()) != null) {
                    paint.setFakeBoldText(true);
                }
            }
            i = R.drawable.__res_0x7f082294;
        } else {
            i = R.drawable.__res_0x7f0858d1;
        }
        this.contentView.setBackgroundResource(i);
        TitleDownloadView titleDownloadView3 = this.r;
        if (titleDownloadView3 != null) {
            C19602811fz c19602811fz2 = this.n.LIZIZ;
            titleDownloadView3.setUIStyle(new C19602811fz(c19602811fz2.LIZ, c19602811fz2.LIZIZ, c19602811fz2.LIZJ, c19602811fz2.LIZLLL, i2, i3, c19602811fz2.LJI));
        }
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, X.InterfaceC19672311rC
    /* renamed from: Jh, reason: merged with bridge method [inline-methods] */
    public void J4(T props) {
        Intrinsics.checkNotNullParameter(props, "props");
        super.J4(props);
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.titlebar.downloadbtn.BaseTitleDownloadBtnWidget$onUpdate$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19624111jQ) obj).LIZLLL;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39((BaseTitleDownloadBtnWidget) this, 238));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.titlebar.downloadbtn.BaseTitleDownloadBtnWidget$onUpdate$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19624111jQ) obj).LIZJ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS512S0200000_39(this, (BaseTitleDownloadBtnWidget<int>) props, 96));
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget
    public final void Ih(boolean z, DetailPageViewItemProps data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseTitleDownloadBtnWidget(C19623911jO uiStyle, C19626811jr c19626811jr, boolean z, Function1<? super RecyclerViewItemWidget<T>, ? extends Object> function1) {
        super(null, function1, null, 4);
        Intrinsics.checkNotNullParameter(uiStyle, "uiStyle");
        this.n = uiStyle;
        this.o = c19626811jr;
        this.p = z;
        this.q = function1;
        this.f5471t = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39((BaseTitleDownloadBtnWidget) this, (BaseTitleDownloadBtnWidget<C19624111jQ>) 118));
    }
}
