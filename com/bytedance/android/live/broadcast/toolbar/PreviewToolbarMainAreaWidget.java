package com.bytedance.android.live.broadcast.toolbar;

import X.AbstractC1444290nZw;
import X.C1441520nVT;
import X.C1444350na2;
import X.C280670AsY;
import X.InterfaceC1442170nWW;
import X.InterfaceC1444130nZg;
import X.InterfaceC1445080nbD;
import Y.AConsumerS117S0100000_30;
import android.graphics.Rect;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.ss.android.ugc.aweme.R;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class PreviewToolbarMainAreaWidget extends AbsPreviewWidget implements InterfaceC1442170nWW {
    public GridLayoutManager q;
    public PreviewToolbarDataContext r;
    public PreviewToolMainAreaAdapter s;
    public InterfaceC1444130nZg v;
    public final Lazy p = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS328S0000000_30.get$arr$(173));

    /* renamed from: t, reason: collision with root package name */
    public boolean f5644t = true;
    public final int u = UtilityKotlinExtentionsKt.LJIIJ(16);

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return "PreviewToolbarMainAreaWidget";
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d4040;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        this.s = null;
        this.q = null;
    }

    @Override // X.InterfaceC1442170nWW
    public final String XZ0() {
        PreviewToolbarDataContext previewToolbarDataContext = this.r;
        if (previewToolbarDataContext != null) {
            return previewToolbarDataContext.q.get(previewToolbarDataContext.LIZLLL());
        }
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        C280670AsY c280670AsYLIZIZ;
        super.onCreate();
        this.q = new GridLayoutManager(this.context, 5);
        PreviewToolbarDataContext previewToolbarDataContext = this.r;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (previewToolbarDataContext != null) {
            PreviewToolMainAreaAdapter previewToolMainAreaAdapter = new PreviewToolMainAreaAdapter(previewToolbarDataContext);
            ALambdaS914S0100000_30 aLambdaS914S0100000_30 = new ALambdaS914S0100000_30(this, 269);
            aLambdaS914S0100000_30.invoke(Integer.valueOf(((ArrayList) previewToolMainAreaAdapter.a.n).size()));
            previewToolMainAreaAdapter.c = aLambdaS914S0100000_30;
            previewToolbarDataContext.g = previewToolMainAreaAdapter;
            this.s = previewToolMainAreaAdapter;
        } else {
            previewToolbarDataContext = null;
        }
        this.r = previewToolbarDataContext;
        View view = this.contentView;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wq2);
        }
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(this.q);
            PreviewToolMainAreaAdapter previewToolMainAreaAdapter2 = this.s;
            if (previewToolMainAreaAdapter2 != null) {
                previewToolMainAreaAdapter2.b = recyclerView;
            }
            recyclerView.setAdapter(previewToolMainAreaAdapter2);
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0nia
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                    int iLJIIJ;
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view2, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    if (parent.getChildAdapterPosition(view2) >= 5) {
                        if (C649420PSn.LIZJ()) {
                            iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(19);
                        } else {
                            iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(20);
                        }
                        outRect.top = iLJIIJ;
                    }
                    int i = this.a.u / 2;
                    outRect.left = i;
                    outRect.right = i;
                }
            });
        }
        if (C1441520nVT.LJIIIZ(Jg().tl1().getValue().booleanValue(), Jg().sl1().getValue().booleanValue()) && (C1441520nVT.LIZJ().booleanValue() || new SSettingKey<Boolean>() { // from class: X.0Op4
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue())) {
            this.v = new InterfaceC1444130nZg() { // from class: X.0PMK
                @Override // X.InterfaceC1444130nZg
                public final void LIZ(int i) {
                    PreviewWidgetContext previewWidgetContextJg = this.LIZ.Jg();
                    ((InterfaceC1162304Zu) previewWidgetContextJg.B.LIZ(previewWidgetContextJg, PreviewWidgetContext.I[25])).setValue(Integer.valueOf(i));
                }
            };
        }
        Disposable disposableSubscribe = ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).registerJsEventSubscriber("ecom.fansclub.update.config").observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS358S0000000_6.get$arr$(22), 155));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe);
        Disposable disposableSubscribe2 = ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).registerJsEventSubscriber("preview_setting_item_state_changed").observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 270), 155));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe2);
        InterfaceC1445080nbD interfaceC1445080nbD = this.f;
        if (interfaceC1445080nbD != null && (c280670AsYLIZIZ = interfaceC1445080nbD.LIZIZ()) != null) {
            c280670AsYLIZIZ.LIZ(InterfaceC1442170nWW.class, this);
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget
    public final void uh(AbstractC1444290nZw titleType) {
        View view;
        Intrinsics.checkNotNullParameter(titleType, "titleType");
        if ((titleType instanceof C1444350na2) && (view = this.contentView) != null) {
            view.setVisibility(4);
        }
    }
}
