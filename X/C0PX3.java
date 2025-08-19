package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.android.livesdk.ktvapi.AbsKtvControlWidget;
import com.bytedance.android.livesdk.ktvimpl.base.frame.AbsKWidgetViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvStageWidget;
import java.lang.ref.WeakReference;

/* renamed from: X.0PX3, reason: invalid class name */
/* loaded from: classes8.dex */
public abstract class C0PX3<T extends AbsKWidgetViewModel> extends C0PR3 implements C0PX8<T> {
    public T d;
    public final WeakReference<InterfaceC269770Aay> e = null;

    public abstract AbsKtvControlWidget.WidgetType Jg();

    @Override // X.C0PR3, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public T Kg() {
        return (T) C650930PYi.LIZ(this);
    }

    @Override // X.C0PX8
    public ViewModelProvider.Factory getViewModelFactory() {
        return new ViewModelProvider.NewInstanceFactory();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onCreate() {
        super.onCreate();
        this.d = (T) Kg();
        ((KtvStageWidget) this).xh();
    }

    public final void Lg() {
        InterfaceC269770Aay interfaceC269770Aay;
        WeakReference<InterfaceC269770Aay> weakReference = this.e;
        if (weakReference != null && (interfaceC269770Aay = weakReference.get()) != null) {
            interfaceC269770Aay.LIZ(Jg(), this);
        }
    }

    @Override // X.C0PX8
    public final void onUnLoad() {
        InterfaceC269770Aay interfaceC269770Aay;
        getViewModelStore().clear();
        WeakReference<InterfaceC269770Aay> weakReference = this.e;
        if (weakReference != null && (interfaceC269770Aay = weakReference.get()) != null) {
            interfaceC269770Aay.LLILLIZIL(this);
        }
    }
}
