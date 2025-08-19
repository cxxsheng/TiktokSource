package com.bytedance.android.live.broadcast.widget;

import X.C07NN;
import X.C0Q7I;
import X.C1441520nVT;
import X.C1480900oWz;
import X.C945160aat;
import X.InterfaceC1162204Zt;
import X.ViewOnClickListenerC945140aar;
import Y.AConsumerS117S0100000_30;
import Y.AObjectS167S0100000_30;
import android.content.Intent;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.live.broadcast.preview.StartLiveEventViewModel;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.AbsRecyclablePreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.browser.webview.fragment.BaseWebDialogFragment;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes25.dex */
public class PreviewCoverPickerWidget extends AbsRecyclablePreviewWidget {
    public static final /* synthetic */ KProperty<Object>[] x;
    public Fragment o;
    public ViewOnClickListenerC945140aar r;
    public BaseWebDialogFragment u;
    public HybridDialog v;
    public boolean w;
    public final Lazy p = IPreviewWidget.DefaultImpls.LIZIZ(this, StartLiveViewModel.class);
    public final Lazy q = IPreviewWidget.DefaultImpls.LIZIZ(this, StartLiveEventViewModel.class);
    public final int s = 10;

    /* renamed from: t, reason: collision with root package name */
    public final int f5677t = 8;

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return "PreviewCoverPickerWidget";
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3879;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a120";
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsRecyclablePreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public int uh() {
        return this.s;
    }

    public int vh() {
        return this.f5677t;
    }

    public final StartLiveViewModel wh() {
        return (StartLiveViewModel) IPreviewWidget.DefaultImpls.LIZLLL(this.p, this, x[0]);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsRecyclablePreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onClear() {
        super.onClear();
        this.o = null;
        ViewOnClickListenerC945140aar viewOnClickListenerC945140aar = this.r;
        if (viewOnClickListenerC945140aar != null) {
            C0Q7I c0q7i = viewOnClickListenerC945140aar.d;
            if (c0q7i != null) {
                ((C1480900oWz) c0q7i).LIZIZ();
                viewOnClickListenerC945140aar.d = null;
            }
            viewOnClickListenerC945140aar.e = null;
        }
        this.r = null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        ViewOnClickListenerC945140aar viewOnClickListenerC945140aar = this.r;
        if (viewOnClickListenerC945140aar != null) {
            C0Q7I c0q7i = viewOnClickListenerC945140aar.d;
            if (c0q7i != null) {
                ((C1480900oWz) c0q7i).LIZIZ();
                viewOnClickListenerC945140aar.d = null;
            }
            viewOnClickListenerC945140aar.e = null;
        }
        this.r = null;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PreviewCoverPickerWidget.class, "startLiveViewModel", "getStartLiveViewModel()Lcom/bytedance/android/live/broadcast/preview/StartLiveViewModel;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(PreviewCoverPickerWidget.class, "startLiveEventViewModel", "getStartLiveEventViewModel()Lcom/bytedance/android/live/broadcast/preview/StartLiveEventViewModel;", 0);
        Reflection.property1(propertyReference1Impl2);
        x = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public final void Ah() {
        ViewOnClickListenerC945140aar viewOnClickListenerC945140aar = new ViewOnClickListenerC945140aar(this.contentView, this.o, wh(), vh(), uh());
        this.r = viewOnClickListenerC945140aar;
        LiveMode value = Ig().gl1().getValue();
        if (viewOnClickListenerC945140aar.g == null && value != null) {
            viewOnClickListenerC945140aar.g = value;
            viewOnClickListenerC945140aar.LIZJ();
        }
        Disposable disposableSubscribe = RxBus.LIZJ().LIZIZ(C945160aat.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 378), 187));
        if (disposableSubscribe != null) {
            IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe);
        }
        IPreviewWidget.DefaultImpls.LIZ(this, Ig().bl1(new ALambdaS914S0100000_30(this, 379)));
        if (C1441520nVT.LJIIIIZZ(Ig().tl1().getValue().booleanValue(), Ig().sl1().getValue().booleanValue())) {
            IPreviewWidget.DefaultImpls.LIZ(this, Ig().al1(new ALambdaS914S0100000_30(this, 380)));
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsRecyclablePreviewWidget
    public final void Jg(LiveMode liveMode) {
        ViewOnClickListenerC945140aar viewOnClickListenerC945140aar = this.r;
        if (viewOnClickListenerC945140aar != null && liveMode != viewOnClickListenerC945140aar.g) {
            viewOnClickListenerC945140aar.g = liveMode;
            viewOnClickListenerC945140aar.LIZJ();
        }
        xh(liveMode);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsRecyclablePreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        super.onInit(objArr);
        this.w = false;
        zh(objArr);
        if (this.isViewValid) {
            Ah();
        }
    }

    public final void zh(Object[] objArr) {
        Fragment fragment;
        Fragment fragment2 = this.o;
        if ((fragment2 == null || fragment2.getContext() == null) && objArr != null) {
            Object obj = objArr[0];
            if ((obj instanceof Fragment) && (fragment = (Fragment) obj) != null) {
                this.o = fragment;
            }
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsRecyclablePreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        long jLongValue;
        StartLiveViewModel startLiveViewModelWh;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtAl1;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtAl12;
        super.onLoad(objArr);
        zh(objArr);
        if (this.r == null) {
            Ah();
        }
        ((LiveData) ((StartLiveEventViewModel) IPreviewWidget.DefaultImpls.LIZLLL(this.q, this, x[1])).j.getValue()).observe(this, new AObjectS167S0100000_30(this, 28));
        DataContextExtensionKt.LIZ(wh().Fl1(), new ALambdaS914S0100000_30(this, 377));
        long jCurrentTimeMillis = System.currentTimeMillis();
        StartLiveViewModel startLiveViewModelWh2 = wh();
        if (startLiveViewModelWh2 != null && (interfaceC1162204ZtAl12 = startLiveViewModelWh2.Al1()) != null) {
            jLongValue = interfaceC1162204ZtAl12.getValue().longValue();
        } else {
            jLongValue = 0;
        }
        if (jCurrentTimeMillis > jLongValue && (startLiveViewModelWh = wh()) != null && (interfaceC1162204ZtAl1 = startLiveViewModelWh.Al1()) != null) {
            interfaceC1162204ZtAl1.setValue(Long.valueOf(System.currentTimeMillis()));
        }
    }

    public final void xh(LiveMode liveMode) {
        int iIntValue = wh().Fl1().getValue().intValue();
        if (C1441520nVT.LIZJ().booleanValue()) {
            if (iIntValue != 0 && C1441520nVT.LIZ(liveMode)) {
                ViewGroup viewGroup = this.containerView;
                if (viewGroup != null) {
                    UtilityKotlinExtentionsKt.LJIJJ(viewGroup);
                    return;
                }
                return;
            }
            ViewGroup viewGroup2 = this.containerView;
            if (viewGroup2 == null) {
                return;
            }
            UtilityKotlinExtentionsKt.LJIL(viewGroup2);
            return;
        }
        if (iIntValue != 0 && C07NN.LIZLLL(this.dataCenter).LIZJ().LJFF(liveMode)) {
            ViewGroup viewGroup3 = this.containerView;
            if (viewGroup3 == null) {
                return;
            }
            UtilityKotlinExtentionsKt.LJIJJ(viewGroup3);
            return;
        }
        ViewGroup viewGroup4 = this.containerView;
        if (viewGroup4 == null) {
            return;
        }
        UtilityKotlinExtentionsKt.LJIL(viewGroup4);
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onActivityResult(int i, int i2, Intent intent) {
        ViewOnClickListenerC945140aar viewOnClickListenerC945140aar = this.r;
        if (viewOnClickListenerC945140aar != null) {
            ((C1480900oWz) viewOnClickListenerC945140aar.d).LJIILJJIL(i, i2, intent);
        }
    }
}
