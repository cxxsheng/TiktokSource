package com.bytedance.android.livesdk.gift.vs.tray.view;

import X.C1621630sBy;
import X.C1637760sbz;
import X.C1638430sd4;
import X.C1638440sd5;
import X.C1638490sdA;
import X.C1639220seL;
import X.InterfaceC1637740sbx;
import X.InterfaceC1640540sgT;
import Y.AObjectS169S0100000_32;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.livesdk.gift.platform.business.tray2.VSGiftMessageManager;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdk.gift.vs.tray.viewmodel.VSGiftTrayViewModel;
import com.bytedance.android.livesdk.message.model.IGiftMessage;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.info.WidgetInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* loaded from: classes27.dex */
public final class VSGiftTrayWidget extends LiveRecyclableWidget implements Observer<KVData>, InterfaceC1640540sgT, ViewModelProvider.Factory {
    public C1637760sbz c;
    public Disposable g;
    public WidgetInfo h;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 198));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 197));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 196));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(179));
    public float f = C1621630sBy.LIZIZ(477.0f);
    public final C1638430sd4 i = new InterfaceC1637740sbx() { // from class: X.0sd4
        @Override // X.InterfaceC1637740sbx
        public final void LIZ() {
            this.LIZ.Jg().Yk1(C1638500sdB.LIZ);
        }

        @Override // X.InterfaceC1637740sbx
        public final void LIZIZ() {
            this.LIZ.Jg().Yk1(C1638480sd9.LIZ);
        }

        @Override // X.InterfaceC1637740sbx
        public final void onExit() {
            this.LIZ.Jg().Yk1(C1638490sdA.LIZ);
        }
    };

    @Override // X.InterfaceC1640540sgT
    public final void L5(IGiftMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
        return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
        return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d43b3;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final FrameLayout Ig() {
        return (FrameLayout) this.b.getValue();
    }

    public final VSGiftTrayViewModel Jg() {
        return (VSGiftTrayViewModel) this.a.getValue();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        C1637760sbz c1637760sbz = this.c;
        if (c1637760sbz != null) {
            c1637760sbz.LIZLLL();
            c1637760sbz.i = null;
            c1637760sbz.j = null;
            Disposable disposable = c1637760sbz.e;
            if (disposable != null) {
                disposable.dispose();
            }
            c1637760sbz.e = null;
            c1637760sbz.f = true;
            c1637760sbz.getGiftIconAnimationView().LIZJ();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(Ig(), c1637760sbz);
        }
        this.c = null;
        Jg().Yk1(C1638490sdA.LIZ);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        Disposable disposable2 = this.g;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.h = null;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            TextUtils.isEmpty(kVData.getKey());
        }
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final <T extends ViewModel> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return new VSGiftTrayViewModel(this.dataCenter);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        Jg().e.observe(this, new AObjectS169S0100000_32(this, 49));
        Jg().d.observe(this, new AObjectS169S0100000_32(this, 50));
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.observe("data_vs_interactive_widget_shown", this, true);
        }
        if (((Boolean) this.e.getValue()).booleanValue()) {
            Ig().setVisibility(8);
        } else {
            Ig().setVisibility(0);
        }
        WidgetInfo widgetInfo = this.h;
        if (widgetInfo != null) {
            if (this.contentView == null) {
                this.h = widgetInfo;
            } else {
                float contentViewHeight = widgetInfo.getContentViewHeight() - C1621630sBy.LIZIZ(13.0f);
                if (contentViewHeight >= C1621630sBy.LIZIZ(50.0f)) {
                    this.f = contentViewHeight;
                    ViewGroup.LayoutParams layoutParams = Ig().getLayoutParams();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = (int) this.f;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(Ig(), layoutParams);
                }
            }
        }
        if (GiftUtilsKt.LJIILLIIL()) {
            VSGiftTrayViewModel vSGiftTrayViewModelJg = Jg();
            vSGiftTrayViewModelJg.d.setValue(C1639220seL.LIZ);
            Lazy<VSGiftMessageManager> lazy = VSGiftMessageManager.LJ;
            C1638440sd5.LIZ().LIZ = vSGiftTrayViewModelJg.f;
        }
    }
}
