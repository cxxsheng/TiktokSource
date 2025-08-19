package com.bytedance.android.live.broadcast.widget;

import X.C0PBC;
import X.C1408760med;
import X.InterfaceC1162304Zu;
import Y.AConsumerS117S0100000_30;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.api.model.PreviewSourceParam;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.broadcast.viewmodel.PreviewAudioInteractModeViewModel;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;

/* loaded from: classes25.dex */
public final class PreviewAudioInteractModeWidget extends AbsPreviewWidget {
    public final String p = "PreviewAudioInteractModeWidget";

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return this.p;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        Integer scene;
        Integer uiLayout;
        PropertyOwner propertyOwner;
        Observable observableLIZJ;
        Disposable disposableSubscribe;
        super.onCreate();
        StartLiveViewModel startLiveViewModel = (StartLiveViewModel) IPreviewWidget.DefaultImpls.LIZIZ(this, StartLiveViewModel.class).getValue();
        if (startLiveViewModel.al1().hasValue()) {
            return;
        }
        PreviewSourceParam value = startLiveViewModel.Vl1().getValue();
        String quickLiveSource = null;
        if (value != null) {
            scene = value.getScene();
        } else {
            scene = null;
        }
        PreviewSourceParam value2 = startLiveViewModel.Vl1().getValue();
        if (value2 != null) {
            uiLayout = value2.getUiLayout();
        } else {
            uiLayout = null;
        }
        PreviewSourceParam value3 = startLiveViewModel.Vl1().getValue();
        if (value3 != null) {
            quickLiveSource = value3.getQuickLiveSource();
        }
        startLiveViewModel.al1().LIZLLL(new PreviewAudioInteractModeViewModel(scene, uiLayout, quickLiveSource, this.f));
        if (C1408760med.LIZ.getValue().booleanValue()) {
            ((InterfaceC1162304Zu) startLiveViewModel.I.LIZ(startLiveViewModel, StartLiveViewModel.B4[30])).setValue(Boolean.TRUE);
        }
        PreviewAudioInteractModeViewModel value4 = startLiveViewModel.al1().getValue();
        if (value4 != null && (propertyOwner = value4.b) != null && (observableLIZJ = C0PBC.LIZJ(propertyOwner)) != null && (disposableSubscribe = observableLIZJ.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(startLiveViewModel, 362), 182))) != null) {
            IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe);
        }
    }
}
