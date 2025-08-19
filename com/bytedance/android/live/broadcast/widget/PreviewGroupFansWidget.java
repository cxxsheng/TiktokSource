package com.bytedance.android.live.broadcast.widget;

import X.C07S3;
import X.C07S7;
import X.C07SA;
import Y.AConsumerS91S0100000_3;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.widget.PreviewGroupFansWidget;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IMiddlewareHostAction;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdk.utils.SettingKeyUtils;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;

/* loaded from: classes34.dex */
public final class PreviewGroupFansWidget extends AbsPreviewWidget {
    public DialogFragment p;
    public Disposable q;
    public String r;
    public final C07SA s = C07SA.LIZ;

    /* renamed from: t, reason: collision with root package name */
    public final C07S7 f5683t = new IMiddlewareHostAction.IMFansGroupManagerClickCallback() { // from class: X.07S7
        @Override // com.bytedance.android.livehostapi.platform.IMiddlewareHostAction.IMFansGroupManagerClickCallback
        public final void onLeftTitleClick(Object obj) {
            PreviewGroupFansWidget previewGroupFansWidget = this.LIZ;
            String str = previewGroupFansWidget.r;
            if (str != null) {
                ((IBaseLiveActionHandler) ServiceManager.LJIIJ(ILiveActionHandler.class)).handle(previewGroupFansWidget.getContext(), str);
            }
        }
    };

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return "PreviewGroupFansWidget";
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        DialogFragment dialogFragment;
        super.onDestroy();
        Disposable disposable = this.q;
        if (disposable != null) {
            disposable.dispose();
        }
        SettingKeyUtils.LIZIZ();
        DialogFragment dialogFragment2 = this.p;
        if (dialogFragment2 != null && dialogFragment2.getFragmentManager() != null && (dialogFragment = this.p) != null) {
            dialogFragment.dismiss();
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        this.q = RxBus.LIZJ().LIZIZ(C07S3.class).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 37), 21), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(21), 21));
    }
}
