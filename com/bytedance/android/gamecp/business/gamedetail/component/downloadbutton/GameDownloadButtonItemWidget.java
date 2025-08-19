package com.bytedance.android.gamecp.business.gamedetail.component.downloadbutton;

import X.C19619511ig;
import X.C19623911jO;
import X.C19624211jR;
import X.C19626811jr;
import X.C19629711kK;
import X.C19630311kQ;
import X.C19725011zh;
import X.C1EWE;
import X.C407120Fr1;
import X.C407990FsQ;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDownloadButtonWidget;
import com.bytedance.android.gamecp.business.gamedetail.component.GameCpViewWrapper;
import com.bytedance.android.gamecp.business.gamedetail.view.DetailDownLoadViewV2;
import com.bytedance.ies.sve_list.RecyclerViewItemWidget;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes35.dex */
public final class GameDownloadButtonItemWidget extends BaseGameDownloadButtonWidget<C19630311kQ> {
    public View A;
    public TextView B;
    public View C;
    public TextView D;
    public FrameLayout E;
    public GameCpViewWrapper F;
    public GameCpViewWrapper G;
    public boolean H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public DownloadButtonAnimation f5435J;
    public LinearLayout K;
    public LinearLayout L;
    public TextView M;
    public final C19629711kK w;
    public final Function1<? super RecyclerViewItemWidget<C19630311kQ>, ? extends Object> x;
    public ConstraintLayout y;
    public FrameLayout z;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d13ca;
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDownloadButtonWidget, com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003e  */
    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDownloadButtonWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Jh() {
        /*
            r3 = this;
            android.view.View r1 = r3.contentView
            r0 = 2131366679(0x7f0a1317, float:1.8353258E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            com.bytedance.android.gamecp.business.gamedetail.view.DetailDownLoadViewV2 r0 = (com.bytedance.android.gamecp.business.gamedetail.view.DetailDownLoadViewV2) r0
            r3.r = r0
            android.view.View r1 = r3.contentView
            r0 = 2131368991(0x7f0a1c1f, float:1.8357948E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            androidx.constraintlayout.widget.ConstraintLayout r0 = (androidx.constraintlayout.widget.ConstraintLayout) r0
            r3.s = r0
            com.bytedance.android.gamecp.business.gamedetail.view.DetailDownLoadViewV2 r2 = r3.r
            if (r2 == 0) goto L39
            X.0Fqw r0 = X.C407070Fqw.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L3e
            int r0 = r0.intValue()
            r1 = 1
            if (r0 != r1) goto L3e
        L2f:
            r2.L0 = r1
            if (r1 == 0) goto L3a
            r0 = 2131864633(0x7f11ac39, float:1.936323E38)
        L36:
            r2.setDownloadedText(r0)
        L39:
            return
        L3a:
            r0 = 2131857445(0x7f119025, float:1.934865E38)
            goto L36
        L3e:
            r1 = 0
            goto L2f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.component.downloadbutton.GameDownloadButtonItemWidget.Jh():void");
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDownloadButtonWidget, com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    public final void onUnMount() {
        super.onUnMount();
        DownloadButtonAnimation downloadButtonAnimation = this.f5435J;
        if (downloadButtonAnimation != null) {
            C1EWE.LIZIZ(3, "DownloadButtonAnimation", "clear");
            if (downloadButtonAnimation.LIZIZ) {
                QmiHandler.removeCallbacksAndMessages2(downloadButtonAnimation.LJIILIIL, null);
                C19725011zh c19725011zh = downloadButtonAnimation.LJIILJJIL;
                if (c19725011zh != null) {
                    c19725011zh.LIZ();
                }
                C19725011zh c19725011zh2 = downloadButtonAnimation.LJIILL;
                if (c19725011zh2 != null) {
                    c19725011zh2.LIZ();
                }
                C19725011zh c19725011zh3 = downloadButtonAnimation.LJIILLIIL;
                if (c19725011zh3 != null) {
                    c19725011zh3.LIZ();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ec  */
    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDownloadButtonWidget, com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMount() {
        /*
            Method dump skipped, instructions count: 321
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.component.downloadbutton.GameDownloadButtonItemWidget.onMount():void");
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDownloadButtonWidget
    public final void Mh(boolean z) {
        DetailDownLoadViewV2 detailDownLoadViewV2;
        if (z && (detailDownLoadViewV2 = this.r) != null) {
            detailDownLoadViewV2.setDownloadBtnReadyText(R.string.__res_0x7f11344b);
        }
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDownloadButtonWidget
    /* renamed from: Oh, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final void J4(C19630311kQ props) {
        Intrinsics.checkNotNullParameter(props, "props");
        super.J4(props);
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.downloadbutton.GameDownloadButtonItemWidget$onUpdate$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19624211jR) obj).LJ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS512S0200000_39(this, props, 53));
    }

    public final boolean Nh(C19619511ig c19619511ig) {
        if (!this.I || this.z == null) {
            if (C407990FsQ.LIZ.getValue().contains(c19619511ig.LIZ) && c19619511ig.LJIIJ == 0 && C407120Fr1.LIZ.getValue().booleanValue()) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget
    public final void Ih(boolean z, DetailPageViewItemProps data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameDownloadButtonItemWidget(C19623911jO uiStyle, C19626811jr c19626811jr, C19629711kK itemLayoutStyle, boolean z) {
        super(uiStyle, c19626811jr, itemLayoutStyle, z, null);
        Intrinsics.checkNotNullParameter(uiStyle, "uiStyle");
        Intrinsics.checkNotNullParameter(itemLayoutStyle, "itemLayoutStyle");
        this.w = itemLayoutStyle;
        this.x = null;
        new AtomicBoolean(false);
    }
}
