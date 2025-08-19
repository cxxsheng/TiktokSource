package com.bytedance.android.live.broadcast.widget;

import X.C062K;
import X.C068T;
import X.InterfaceC1162204Zt;
import X.InterfaceC1635106Lq;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class PreviewStartZoomWidget extends AbsPreviewWidget {
    public C068T p;
    public final Lazy q = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS312S0000000_15.get$arr$(35));

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return "PreviewStartZoomWidget";
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d43a0;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final void Jb() {
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        C068T c068t = this.p;
        if (c068t != null) {
            MainThreadPostUtils.LIZLLL(c068t.LIZLLL);
        }
        this.p = null;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtVl1;
        Disposable disposableLIZ;
        InterfaceC1162204Zt<C062K> interfaceC1162204ZtJl1;
        Disposable disposableLIZ2;
        super.onCreate();
        C068T.LJIIIZ = 1.0f;
        ViewGroup containerView = this.containerView;
        Intrinsics.checkNotNullExpressionValue(containerView, "containerView");
        this.p = new C068T(containerView, "live_take_page", new InterfaceC1635106Lq() { // from class: X.063a
            @Override // X.InterfaceC1635106Lq
            public final void LIZ(float f) {
                InterfaceC1162204Zt<C062K> interfaceC1162204ZtJl12;
                StartLiveViewModel startLiveViewModel = (StartLiveViewModel) this.LIZ.q.getValue();
                if (startLiveViewModel != null && (interfaceC1162204ZtJl12 = startLiveViewModel.jl1()) != null) {
                    C062K currentRatioEntry = interfaceC1162204ZtJl12.getValue();
                    Intrinsics.checkNotNullParameter(currentRatioEntry, "currentRatioEntry");
                    if (C068X.LJ()) {
                        currentRatioEntry.LIZ = f;
                    } else {
                        currentRatioEntry.LIZIZ = f;
                    }
                    currentRatioEntry.LIZJ = f;
                    interfaceC1162204ZtJl12.setValue(interfaceC1162204ZtJl12.getValue());
                }
            }
        });
        StartLiveViewModel startLiveViewModel = (StartLiveViewModel) this.q.getValue();
        if (startLiveViewModel != null && (interfaceC1162204ZtJl1 = startLiveViewModel.jl1()) != null && (disposableLIZ2 = DataContextExtensionKt.LIZ(interfaceC1162204ZtJl1, new ALambdaS899S0100000_15(this, 68))) != null) {
            IPreviewWidget.DefaultImpls.LIZ(this, disposableLIZ2);
        }
        StartLiveViewModel startLiveViewModel2 = (StartLiveViewModel) this.q.getValue();
        if (startLiveViewModel2 != null && (interfaceC1162204ZtVl1 = startLiveViewModel2.vl1()) != null && (disposableLIZ = DataContextExtensionKt.LIZ(interfaceC1162204ZtVl1, new ALambdaS887S0100000_3(this, 40))) != null) {
            IPreviewWidget.DefaultImpls.LIZ(this, disposableLIZ);
        }
        Jb();
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget
    public final void th(LiveMode liveMode) {
        Jb();
    }
}
