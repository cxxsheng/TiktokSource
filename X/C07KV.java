package X;

import Y.AConsumerS91S0100000_3;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.LiveXTabDialog;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07KV, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07KV extends LiveRecyclableWidget {
    public WeakReference<LiveXTabDialog> a;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        LiveXTabDialog liveXTabDialog;
        WeakReference<LiveXTabDialog> weakReference = this.a;
        if (weakReference != null && (liveXTabDialog = weakReference.get()) != null) {
            liveXTabDialog.dismissAllowingStateLoss();
        }
    }

    public final void onEvent(C07KW event) {
        LiveXTabDialog liveXTabDialog;
        Intrinsics.checkNotNullParameter(event, "event");
        WeakReference<LiveXTabDialog> weakReference = this.a;
        if (weakReference != null && (liveXTabDialog = weakReference.get()) != null) {
            liveXTabDialog.dismissAllowingStateLoss();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        registerRxBus(C1809806w9.class, new AConsumerS91S0100000_3(this, 583));
        registerRxBus(C07KW.class, new AConsumerS91S0100000_3(this, 584));
    }

    public final void onEvent(C1809806w9 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("multi_horizontab_open_time", Long.valueOf(System.currentTimeMillis()));
        }
        C07KX c07kx = LiveXTabDialog.Companion;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        DataCenter dataCenter2 = this.dataCenter;
        Long l = event.LIZ;
        c07kx.getClass();
        this.a = new WeakReference<>(C07KX.LIZ(context, dataCenter2, l));
    }

    public final <T> void registerRxBus(Class<T> cls, Consumer<T> consumer) {
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(cls).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZ(consumer);
    }
}
